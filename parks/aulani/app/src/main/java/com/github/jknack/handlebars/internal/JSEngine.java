package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Template;
import java.io.IOException;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.tools.ToolErrorReporter;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
enum JSEngine {
    RHINO { // from class: com.github.jknack.handlebars.internal.JSEngine.1
        @Override // com.github.jknack.handlebars.internal.JSEngine
        public String toJavaScript(Template template) throws Throwable {
            Throwable th;
            Context contextNewContext;
            try {
                contextNewContext = newContext();
                try {
                    Scriptable scriptableNewScope = newScope(contextNewContext);
                    scriptableNewScope.put("template", scriptableNewScope, template.text());
                    String str = (String) contextNewContext.evaluateString(scriptableNewScope, "Handlebars.precompile(template);", template.toString(), 1, (Object) null);
                    if (contextNewContext != null) {
                        Context.exit();
                    }
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    if (contextNewContext == null) {
                        throw th;
                    }
                    Context.exit();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                contextNewContext = null;
            }
        }

        private Scriptable newScope(Context context) {
            Scriptable scriptableSharedScope = sharedScope(context);
            Scriptable scriptableNewObject = context.newObject(scriptableSharedScope);
            scriptableNewObject.setParentScope((Scriptable) null);
            scriptableNewObject.setPrototype(scriptableSharedScope);
            return scriptableNewObject;
        }

        private Context newContext() {
            Context contextEnter = Context.enter();
            contextEnter.setOptimizationLevel(-1);
            contextEnter.setErrorReporter(new ToolErrorReporter(false));
            contextEnter.setLanguageVersion(180);
            return contextEnter;
        }

        private Scriptable sharedScope(Context context) {
            ScriptableObject scriptableObjectInitStandardObjects = context.initStandardObjects();
            context.evaluateString(scriptableObjectInitStandardObjects, handlebarsScript(JSEngine.HBS_FILE), JSEngine.HBS_FILE, 1, (Object) null);
            return scriptableObjectInitStandardObjects;
        }

        private String handlebarsScript(String str) {
            try {
                return Files.read(str);
            } catch (IOException e) {
                throw new IllegalArgumentException("Unable to read file: " + str, e);
            }
        }
    };

    private static final String HBS_FILE = "/handlebars-v1.3.0.js";

    public abstract String toJavaScript(Template template);
}
