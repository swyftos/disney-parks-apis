package com.github.jknack.handlebars.internal.js;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.HelperRegistry;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.internal.Files;
import com.github.jknack.handlebars.js.HandlebarsJs;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.ClassUtils;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.tools.ToolErrorReporter;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class RhinoHandlebars extends HandlebarsJs {
    private static final String HELPERS_ENV = envSource("/helpers.rhino.js");

    public interface JsHelper {
        Object apply(Object obj, Object obj2, OptionsJs optionsJs);
    }

    public static class JsContext extends ScriptableObject {
        private Context context;

        public JsContext(Context context) {
            this.context = context;
        }

        public String getClassName() {
            return "Object";
        }

        public Object get(String str, Scriptable scriptable) {
            return this.context.get(str);
        }

        public Object get(int i, Scriptable scriptable) {
            return this.context.get("" + i);
        }

        public Object[] getIds() {
            Set<Map.Entry<String, Object>> setPropertySet = this.context.propertySet();
            Object[] objArr = new Object[setPropertySet.size()];
            Iterator<Map.Entry<String, Object>> it = setPropertySet.iterator();
            int i = 0;
            while (it.hasNext()) {
                objArr[i] = it.next().getKey();
                i++;
            }
            return objArr;
        }
    }

    public static class OptionsJs {
        public NativeObject hash;
        private Options options;
        public NativeArray params;

        public OptionsJs(Options options) {
            this.options = options;
            this.hash = RhinoHandlebars.hash(options.hash);
            this.params = new NativeArray(options.params);
        }

        public CharSequence fn(Object obj) throws IOException {
            return this.options.fn(obj);
        }

        public CharSequence inverse(Object obj) throws IOException {
            return this.options.inverse(obj);
        }
    }

    public RhinoHandlebars(HelperRegistry helperRegistry) {
        super(helperRegistry);
    }

    public void registerHelper(String str, final JsHelper jsHelper) {
        this.registry.registerHelper(str, new Helper<Object>() { // from class: com.github.jknack.handlebars.internal.js.RhinoHandlebars.1
            @Override // com.github.jknack.handlebars.Helper
            public CharSequence apply(Object obj, Options options) throws IOException {
                JsContext jsContext = new JsContext(options.context);
                if (((Integer) options.data(Context.PARAM_SIZE)).intValue() != 0) {
                    if (!RhinoHandlebars.isSupportedType(obj)) {
                        if (Map.class.isInstance(obj)) {
                            obj = RhinoHandlebars.hash((Map) obj);
                        } else if (Collection.class.isInstance(obj)) {
                            obj = new NativeArray(((Collection) obj).toArray(new Object[0]));
                        }
                    }
                } else {
                    obj = "___NOT_SET_";
                }
                Object objApply = jsHelper.apply(jsContext, obj, new OptionsJs(options));
                if (objApply instanceof CharSequence) {
                    return (CharSequence) objApply;
                }
                if (objApply == null) {
                    return null;
                }
                return objApply.toString();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSupportedType(Object obj) {
        if (obj == null || CharSequence.class.isInstance(obj)) {
            return true;
        }
        return ClassUtils.isPrimitiveOrWrapper(obj.getClass());
    }

    @Override // com.github.jknack.handlebars.js.HandlebarsJs
    public void registerHelpers(String str, String str2) throws Exception {
        Throwable th;
        org.mozilla.javascript.Context context = null;
        try {
            org.mozilla.javascript.Context contextNewContext = newContext();
            try {
                Scriptable scriptableHelpersEnvScope = helpersEnvScope(contextNewContext);
                scriptableHelpersEnvScope.put("Handlebars_java", scriptableHelpersEnvScope, this);
                Scriptable scriptableNewObject = contextNewContext.newObject(scriptableHelpersEnvScope);
                scriptableNewObject.setParentScope((Scriptable) null);
                scriptableNewObject.setPrototype(scriptableHelpersEnvScope);
                contextNewContext.evaluateString(scriptableNewObject, str2, str, 1, (Object) null);
                if (contextNewContext != null) {
                    org.mozilla.javascript.Context.exit();
                }
            } catch (Throwable th2) {
                th = th2;
                context = contextNewContext;
                if (context == null) {
                    throw th;
                }
                org.mozilla.javascript.Context.exit();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private org.mozilla.javascript.Context newContext() {
        org.mozilla.javascript.Context contextEnter = org.mozilla.javascript.Context.enter();
        contextEnter.setOptimizationLevel(-1);
        contextEnter.setErrorReporter(new ToolErrorReporter(false));
        contextEnter.setLanguageVersion(180);
        return contextEnter;
    }

    private Scriptable helpersEnvScope(org.mozilla.javascript.Context context) {
        ScriptableObject scriptableObjectInitStandardObjects = context.initStandardObjects();
        context.evaluateString(scriptableObjectInitStandardObjects, HELPERS_ENV, "helpers.rhino.js", 1, (Object) null);
        return scriptableObjectInitStandardObjects;
    }

    private static String envSource(String str) {
        try {
            return Files.read(str);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read " + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static NativeObject hash(Map<String, Object> map) {
        NativeObject nativeObject = new NativeObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            nativeObject.defineProperty(entry.getKey(), entry.getValue(), 1);
        }
        return nativeObject;
    }
}
