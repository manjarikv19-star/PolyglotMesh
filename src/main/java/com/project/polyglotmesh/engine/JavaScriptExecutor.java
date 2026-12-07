
package com.project.polyglotmesh.engine;

public class JavaScriptExecutor implements LanguageExecutor {

    @Override
    public ExecutionResult execute(String code) {

        return PolyglotExecutionRunner.execute("js", code);
    }
}
