
import { useState } from "react";
import Editor from "@monaco-editor/react";
import "./App.css";

const samples = {
  js: `// Welcome to PolyglotMesh
// JavaScript execution using GraalVM

const message = "Hello PolyglotMesh!";
console.log(message);

const a = 10;
const b = 20;

console.log("Sum:", a + b);`,

  python: `# Welcome to PolyglotMesh
# Python execution using GraalVM

message = "Hello PolyglotMesh!"
print(message)

a = 10
b = 20

print("Sum:", a + b)`
};

function App() {
  const [language, setLanguage] = useState("js");
  const [code, setCode] = useState(samples.js);
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  const changeLanguage = (newLanguage) => {
    setLanguage(newLanguage);
    setCode(samples[newLanguage]);
    setResult(null);
  };

  const runCode = async () => {
    setLoading(true);
    setResult(null);

    try {
      const response = await fetch(
        "http://localhost:8080/api/execute",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            language: language,
            code: code
          })
        }
      );

      const data = await response.json();

      if (!response.ok) {
        setResult({
          status: "ERROR",
          output: "",
          error: data.message || "Execution request failed.",
          executionTimeMs: null
        });
        return;
      }

      setResult(data);

    } catch (error) {
      setResult({
        status: "ERROR",
        output: "",
        error: "Cannot connect to backend. Make sure Spring Boot is running on port 8080.",
        executionTimeMs: null
      });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="app">
      <header className="topbar">
        <div className="brand">
          <span className="brand-icon">P</span>
          <div>
            <h1>PolyglotMesh</h1>
            <p>GraalVM Multi-Language Runtime Sandbox</p>
          </div>
        </div>

        <div className="backend-status">
          <span className="status-dot"></span>
          Backend API : localhost:8080
        </div>
      </header>

      <main className="workspace">
        <section className="editor-section">
          <div className="section-heading">
            <div>
              <h2>Code Editor</h2>
              <p>Write and execute your code</p>
            </div>

            <div className="language-tabs">
              <button
                className={language === "js" ? "active js-tab" : ""}
                onClick={() => changeLanguage("js")}
              >
                JavaScript
              </button>

              <button
                className={language === "python" ? "active python-tab" : ""}
                onClick={() => changeLanguage("python")}
              >
                Python
              </button>
            </div>
          </div>

          <div className="editor-container">
            <Editor
              height="480px"
              language={language === "js" ? "javascript" : "python"}
              theme="vs-dark"
              value={code}
              onChange={(value) => setCode(value || "")}
              options={{
                minimap: { enabled: false },
                fontSize: 15,
                automaticLayout: true,
                scrollBeyondLastLine: false,
                wordWrap: "on",
                padding: { top: 16 }
              }}
            />
          </div>

          <div className="editor-footer">
            <span>
              Language: {language === "js" ? "JavaScript" : "Python"}
            </span>

            <button
              className="run-button"
              onClick={runCode}
              disabled={loading || !code.trim()}
            >
              {loading ? "Running..." : "▶ Run Code"}
            </button>
          </div>
        </section>

        <section className="console-section">
          <div className="console-heading">
            <div>
              <h2>Execution Console</h2>
              <p>Program output and execution details</p>
            </div>

            {result && (
              <span
                className={`result-badge ${result.status?.toLowerCase()}`}
              >
                {result.status}
              </span>
            )}
          </div>

          <div className="console-output">
            {!result && (
              <p className="placeholder">
                Your program output will appear here...
              </p>
            )}

            {result?.output && (
              <pre className="output-text">{result.output}</pre>
            )}

            {result?.error && (
              <pre className="error-text">{result.error}</pre>
            )}
          </div>

          {result && (
            <div className="execution-details">
              <div>
                <span>Language</span>
                <strong>{result.language || language}</strong>
              </div>

              <div>
                <span>Status</span>
                <strong>{result.status}</strong>
              </div>

              <div>
                <span>Execution Time</span>
                <strong>
                  {result.executionTimeMs != null
                    ? `${result.executionTimeMs} ms`
                    : "N/A"}
                </strong>
              </div>
            </div>
          )}
        </section>
      </main>

      <footer className="footer">
        PolyglotMesh · Powered by Spring Boot and GraalVM
      </footer>
    </div>
  );
}

export default App;
