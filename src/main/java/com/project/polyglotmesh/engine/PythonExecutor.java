
package com.project.polyglotmesh.engine;

public class PythonExecutor implements LanguageExecutor {

    @Override
    public ExecutionResult execute(String code) {

        return PolyglotExecutionRunner.execute("python", code);
    }
}
