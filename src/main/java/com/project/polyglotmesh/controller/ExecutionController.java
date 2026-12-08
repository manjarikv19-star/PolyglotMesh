
package com.project.polyglotmesh.controller;

import com.project.polyglotmesh.engine.ExecutionResult;
import com.project.polyglotmesh.engine.JavaScriptExecutor;
import com.project.polyglotmesh.engine.PythonExecutor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ExecutionController {

    private final JavaScriptExecutor javaScriptExecutor;
    private final PythonExecutor pythonExecutor;

    public ExecutionController() {
        this.javaScriptExecutor = new JavaScriptExecutor();
        this.pythonExecutor = new PythonExecutor();
    }

    @PostMapping("/execute")
    public ExecutionResult executeCode(
            @Valid @RequestBody ExecutionRequest request) {

        String language = request.getLanguage();

        switch (language.trim().toLowerCase()) {

            case "js":
            case "javascript":
                return javaScriptExecutor.execute(request.getCode());

            case "python":
                return pythonExecutor.execute(request.getCode());

            default:
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Unsupported language: " + language
                );
        }
    }

    public static class ExecutionRequest {

        @NotBlank(message = "Language cannot be empty.")
        private String language;

        @NotBlank(message = "Code cannot be empty.")
        private String code;

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            this.language = language;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }
    }
}
