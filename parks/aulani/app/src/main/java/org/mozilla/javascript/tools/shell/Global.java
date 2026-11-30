package org.mozilla.javascript.tools.shell;

import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.ErrorReporter;
import org.mozilla.javascript.EvaluatorException;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.ImporterTopLevel;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Synchronizer;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.Wrapper;
import org.mozilla.javascript.commonjs.module.Require;
import org.mozilla.javascript.commonjs.module.RequireBuilder;
import org.mozilla.javascript.commonjs.module.provider.SoftCachingModuleScriptProvider;
import org.mozilla.javascript.commonjs.module.provider.UrlModuleSourceProvider;
import org.mozilla.javascript.serialize.ScriptableInputStream;
import org.mozilla.javascript.serialize.ScriptableOutputStream;
import org.mozilla.javascript.tools.ToolErrorReporter;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class Global extends ImporterTopLevel {
    static final long serialVersionUID = 4029130780977538005L;
    boolean attemptedJLineLoad;
    private HashMap<String, String> doctestCanonicalizations;
    private PrintStream errStream;
    NativeArray history;
    private InputStream inStream;
    boolean initialized;
    private PrintStream outStream;
    private QuitAction quitAction;
    private boolean sealedStdLib = false;
    private String[] prompts = {"js> ", "  > "};

    public Global() {
    }

    public Global(Context context) {
        init(context);
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void initQuitAction(QuitAction quitAction) {
        if (quitAction == null) {
            throw new IllegalArgumentException("quitAction is null");
        }
        if (this.quitAction != null) {
            throw new IllegalArgumentException("The method is once-call.");
        }
        this.quitAction = quitAction;
    }

    public void init(ContextFactory contextFactory) {
        contextFactory.call(new ContextAction() { // from class: org.mozilla.javascript.tools.shell.Global.1
            public Object run(Context context) {
                Global.this.init(context);
                return null;
            }
        });
    }

    public void init(Context context) {
        initStandardObjects(context, this.sealedStdLib);
        defineFunctionProperties(new String[]{"defineClass", "deserialize", "doctest", "gc", "help", "load", "loadClass", "print", "quit", "readFile", "readUrl", "runCommand", "seal", "serialize", "spawn", "sync", "toint32", "version"}, Global.class, 2);
        Environment.defineClass(this);
        defineProperty("environment", new Environment(this), 2);
        NativeArray nativeArrayNewArray = context.newArray(this, 0);
        this.history = nativeArrayNewArray;
        defineProperty("history", nativeArrayNewArray, 2);
        this.initialized = true;
    }

    public Require installRequire(Context context, List<String> list, boolean z) {
        RequireBuilder requireBuilder = new RequireBuilder();
        requireBuilder.setSandboxed(z);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                try {
                    URI uri = new URI(str);
                    if (!uri.isAbsolute()) {
                        uri = new File(str).toURI().resolve("");
                    }
                    if (!uri.toString().endsWith("/")) {
                        uri = new URI(uri + "/");
                    }
                    arrayList.add(uri);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        requireBuilder.setModuleScriptProvider(new SoftCachingModuleScriptProvider(new UrlModuleSourceProvider(arrayList, (Iterable) null)));
        Require requireCreateRequire = requireBuilder.createRequire(context, this);
        requireCreateRequire.install(this);
        return requireCreateRequire;
    }

    public static void help(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        getInstance(function).getOut().println(ToolErrorReporter.getMessage("msg.help"));
    }

    public static void gc(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        System.gc();
    }

    public static Object print(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        PrintStream out = getInstance(function).getOut();
        for (int i = 0; i < objArr.length; i++) {
            if (i > 0) {
                out.print(" ");
            }
            out.print(Context.toString(objArr[i]));
        }
        out.println();
        return Context.getUndefinedValue();
    }

    public static void quit(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Global global = getInstance(function);
        if (global.quitAction != null) {
            global.quitAction.quit(context, objArr.length != 0 ? ScriptRuntime.toInt32(objArr[0]) : 0);
        }
    }

    public static double version(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        double languageVersion = context.getLanguageVersion();
        if (objArr.length > 0) {
            context.setLanguageVersion((int) Context.toNumber(objArr[0]));
        }
        return languageVersion;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EvaluatorException */
    public static void load(Context context, Scriptable scriptable, Object[] objArr, Function function) throws EvaluatorException {
        for (Object obj : objArr) {
            String string = Context.toString(obj);
            try {
                Main.processFile(context, scriptable, string);
            } catch (IOException e) {
                throw Context.reportRuntimeError(ToolErrorReporter.getMessage("msg.couldnt.read.source", string, e.getMessage()));
            } catch (VirtualMachineError e2) {
                e2.printStackTrace();
                throw Context.reportRuntimeError(ToolErrorReporter.getMessage("msg.uncaughtJSException", e2.toString()));
            }
        }
    }

    public static void defineClass(Context context, Scriptable scriptable, Object[] objArr, Function function) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Class<?> cls = getClass(objArr);
        if (!Scriptable.class.isAssignableFrom(cls)) {
            throw reportRuntimeError("msg.must.implement.Scriptable");
        }
        ScriptableObject.defineClass(scriptable, cls);
    }

    public static void loadClass(Context context, Scriptable scriptable, Object[] objArr, Function function) throws IllegalAccessException, InstantiationException {
        Class<?> cls = getClass(objArr);
        if (!Script.class.isAssignableFrom(cls)) {
            throw reportRuntimeError("msg.must.implement.Script");
        }
        ((Script) cls.newInstance()).exec(context, scriptable);
    }

    private static Class<?> getClass(Object[] objArr) {
        if (objArr.length == 0) {
            throw reportRuntimeError("msg.expected.string.arg");
        }
        Object obj = objArr[0];
        if (obj instanceof Wrapper) {
            Object objUnwrap = ((Wrapper) obj).unwrap();
            if (objUnwrap instanceof Class) {
                return (Class) objUnwrap;
            }
        }
        String string = Context.toString(objArr[0]);
        try {
            return Class.forName(string);
        } catch (ClassNotFoundException unused) {
            throw reportRuntimeError("msg.class.not.found", string);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EvaluatorException */
    public static void serialize(Context context, Scriptable scriptable, Object[] objArr, Function function) throws EvaluatorException, IOException {
        if (objArr.length < 2) {
            throw Context.reportRuntimeError("Expected an object to serialize and a filename to write the serialization to");
        }
        Object obj = objArr[0];
        ScriptableOutputStream scriptableOutputStream = new ScriptableOutputStream(new FileOutputStream(Context.toString(objArr[1])), ScriptableObject.getTopLevelScope(scriptable));
        scriptableOutputStream.writeObject(obj);
        scriptableOutputStream.close();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EvaluatorException */
    public static Object deserialize(Context context, Scriptable scriptable, Object[] objArr, Function function) throws EvaluatorException, ClassNotFoundException, IOException {
        if (objArr.length < 1) {
            throw Context.reportRuntimeError("Expected a filename to read the serialization from");
        }
        FileInputStream fileInputStream = new FileInputStream(Context.toString(objArr[0]));
        Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
        ScriptableInputStream scriptableInputStream = new ScriptableInputStream(fileInputStream, topLevelScope);
        Object object = scriptableInputStream.readObject();
        scriptableInputStream.close();
        return Context.toObject(object, topLevelScope);
    }

    public String[] getPrompts(Context context) {
        if (ScriptableObject.hasProperty(this, "prompts")) {
            Object property = ScriptableObject.getProperty(this, "prompts");
            if (property instanceof Scriptable) {
                Scriptable scriptable = (Scriptable) property;
                if (ScriptableObject.hasProperty(scriptable, 0) && ScriptableObject.hasProperty(scriptable, 1)) {
                    Object property2 = ScriptableObject.getProperty(scriptable, 0);
                    if (property2 instanceof Function) {
                        property2 = ((Function) property2).call(context, this, scriptable, new Object[0]);
                    }
                    this.prompts[0] = Context.toString(property2);
                    Object property3 = ScriptableObject.getProperty(scriptable, 1);
                    if (property3 instanceof Function) {
                        property3 = ((Function) property3).call(context, this, scriptable, new Object[0]);
                    }
                    this.prompts[1] = Context.toString(property3);
                }
            }
        }
        return this.prompts;
    }

    public static Object doctest(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length == 0) {
            return Boolean.FALSE;
        }
        String string = Context.toString(objArr[0]);
        Scriptable global = getInstance(function);
        return new Integer(global.runDoctest(context, global, string, null, 0));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.mozilla.javascript.EvaluatorException */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    public int runDoctest(Context context, Scriptable scriptable, String str, String str2, int i) throws EvaluatorException {
        StringBuilder sb;
        this.doctestCanonicalizations = new HashMap<>();
        String[] strArrSplit = str.split("[\n\r]+");
        boolean z = false;
        String strTrim = this.prompts[0].trim();
        boolean z2 = true;
        String strTrim2 = this.prompts[1].trim();
        int i2 = 0;
        while (i2 < strArrSplit.length && !strArrSplit[i2].trim().startsWith(strTrim)) {
            i2++;
        }
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String str3 = strArrSplit[i2].trim().substring(strTrim.length()) + "\n";
            while (true) {
                i2++;
                if (i2 >= strArrSplit.length || !strArrSplit[i2].trim().startsWith(strTrim2)) {
                    break;
                }
                str3 = (str3 + strArrSplit[i2].trim().substring(strTrim2.length())) + "\n";
            }
            String string = "";
            int i4 = i2;
            String str4 = "";
            while (i4 < strArrSplit.length && !strArrSplit[i4].trim().startsWith(strTrim)) {
                str4 = str4 + strArrSplit[i4] + "\n";
                i4++;
            }
            PrintStream out = getOut();
            boolean z3 = z2;
            PrintStream err = getErr();
            String str5 = str4;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            setOut(new PrintStream(byteArrayOutputStream));
            setErr(new PrintStream(byteArrayOutputStream2));
            ErrorReporter errorReporter = context.getErrorReporter();
            context.setErrorReporter(new ToolErrorReporter(z, getErr()));
            int i5 = i3 + 1;
            int i6 = i4;
            String[] strArr = strArrSplit;
            String str6 = strTrim;
            try {
                try {
                    Object objEvaluateString = context.evaluateString(scriptable, str3, "doctest input", 1, (Object) null);
                    if (objEvaluateString != Context.getUndefinedValue() && (!(objEvaluateString instanceof Function) || !str3.trim().startsWith("function"))) {
                        string = Context.toString(objEvaluateString);
                    }
                    setOut(out);
                    setErr(err);
                    context.setErrorReporter(errorReporter);
                    sb = new StringBuilder().append(string);
                } catch (Throwable th) {
                    setOut(out);
                    setErr(err);
                    context.setErrorReporter(errorReporter);
                    String str7 = "" + byteArrayOutputStream2.toString() + byteArrayOutputStream.toString();
                    throw th;
                }
            } catch (RhinoException e) {
                ToolErrorReporter.reportException(context.getErrorReporter(), e);
                setOut(out);
                setErr(err);
                context.setErrorReporter(errorReporter);
                sb = new StringBuilder("");
            }
            String string2 = sb.append(byteArrayOutputStream2.toString()).append(byteArrayOutputStream.toString()).toString();
            if (!doctestOutputMatches(str5, string2)) {
                String str8 = "doctest failure running:\n" + str3 + "expected: " + str5 + "actual: " + string2 + "\n";
                if (str2 != null) {
                    throw Context.reportRuntimeError(str8, str2, (i + i6) - 1, (String) null, 0);
                }
                throw Context.reportRuntimeError(str8);
            }
            z2 = z3;
            i2 = i6;
            i3 = i5;
            strArrSplit = strArr;
            strTrim = str6;
            z = false;
        }
        return i3;
    }

    private boolean doctestOutputMatches(String str, String str2) {
        String strTrim = str.trim();
        String strReplace = str2.trim().replace("\r\n", "\n");
        if (strTrim.equals(strReplace)) {
            return true;
        }
        for (Map.Entry<String, String> entry : this.doctestCanonicalizations.entrySet()) {
            strTrim = strTrim.replace(entry.getKey(), entry.getValue());
        }
        if (strTrim.equals(strReplace)) {
            return true;
        }
        Pattern patternCompile = Pattern.compile("@[0-9a-fA-F]+");
        Matcher matcher = patternCompile.matcher(strTrim);
        Matcher matcher2 = patternCompile.matcher(strReplace);
        while (matcher.find() && matcher2.find() && matcher2.start() == matcher.start()) {
            int iStart = matcher.start();
            if (!strTrim.substring(0, iStart).equals(strReplace.substring(0, iStart))) {
                return false;
            }
            String strGroup = matcher.group();
            String strGroup2 = matcher2.group();
            String str3 = this.doctestCanonicalizations.get(strGroup);
            if (str3 == null) {
                this.doctestCanonicalizations.put(strGroup, strGroup2);
                strTrim = strTrim.replace(strGroup, strGroup2);
            } else if (!strGroup2.equals(str3)) {
                return false;
            }
            if (strTrim.equals(strReplace)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    public static Object spawn(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Runner runner;
        Object[] elements;
        Scriptable parentScope = function.getParentScope();
        if (objArr.length != 0 && (objArr[0] instanceof Function)) {
            if (objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof Scriptable) {
                    elements = context.getElements((Scriptable) obj);
                } else {
                    elements = null;
                }
            } else {
                elements = null;
            }
            if (elements == null) {
                elements = ScriptRuntime.emptyArgs;
            }
            runner = new Runner(parentScope, (Function) objArr[0], elements);
        } else if (objArr.length != 0 && (objArr[0] instanceof Script)) {
            runner = new Runner(parentScope, (Script) objArr[0]);
        } else {
            throw reportRuntimeError("msg.spawn.args");
        }
        runner.factory = context.getFactory();
        Thread thread = new Thread(runner);
        thread.start();
        return thread;
    }

    public static Object sync(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length >= 1 && objArr.length <= 2 && (objArr[0] instanceof Function)) {
            return new Synchronizer((Function) objArr[0], (objArr.length != 2 || objArr[1] == Undefined.instance) ? null : objArr[1]);
        }
        throw reportRuntimeError("msg.sync.args");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static Object runCommand(Context context, Scriptable scriptable, Object[] objArr, Function function) throws IOException {
        Object[] elements;
        Scriptable scriptable2;
        String[] strArr;
        InputStream inputStream;
        Object property;
        ?? r11;
        Object property2;
        OutputStream err;
        ?? r14;
        OutputStream outputStream;
        OutputStream outputStream2;
        OutputStream outputStream3;
        Object property3;
        String str;
        int length = objArr.length;
        if (length == 0 || (length == 1 && (objArr[0] instanceof Scriptable))) {
            throw reportRuntimeError("msg.runCommand.bad.args");
        }
        Object obj = objArr[length - 1];
        OutputStream out = null;
        if (obj instanceof Scriptable) {
            scriptable2 = (Scriptable) obj;
            length--;
            Object property4 = ScriptableObject.getProperty(scriptable2, "env");
            if (property4 == Scriptable.NOT_FOUND) {
                strArr = null;
            } else if (property4 == null) {
                strArr = new String[0];
            } else {
                if (!(property4 instanceof Scriptable)) {
                    throw reportRuntimeError("msg.runCommand.bad.env");
                }
                Scriptable scriptable3 = (Scriptable) property4;
                Object[] propertyIds = ScriptableObject.getPropertyIds(scriptable3);
                String[] strArr2 = new String[propertyIds.length];
                for (int i = 0; i != propertyIds.length; i++) {
                    Object obj2 = propertyIds[i];
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                        property3 = ScriptableObject.getProperty(scriptable3, str);
                    } else {
                        int iIntValue = ((Number) obj2).intValue();
                        String string = Integer.toString(iIntValue);
                        property3 = ScriptableObject.getProperty(scriptable3, iIntValue);
                        str = string;
                    }
                    if (property3 == ScriptableObject.NOT_FOUND) {
                        property3 = Undefined.instance;
                    }
                    strArr2[i] = str + '=' + ScriptRuntime.toString(property3);
                }
                strArr = strArr2;
            }
            Object property5 = ScriptableObject.getProperty(scriptable2, "input");
            inputStream = property5 != Scriptable.NOT_FOUND ? toInputStream(property5) : null;
            property = ScriptableObject.getProperty(scriptable2, "output");
            if (property != Scriptable.NOT_FOUND) {
                outputStream = toOutputStream(property);
                if (outputStream == null) {
                    outputStream = new ByteArrayOutputStream();
                } else {
                    outputStream2 = null;
                }
                property2 = ScriptableObject.getProperty(scriptable2, "err");
                if (property2 != Scriptable.NOT_FOUND) {
                    err = toOutputStream(property2);
                    if (err == null) {
                        err = new ByteArrayOutputStream();
                    } else {
                        outputStream3 = null;
                    }
                    Object property6 = ScriptableObject.getProperty(scriptable2, "args");
                    elements = property6 != Scriptable.NOT_FOUND ? context.getElements(Context.toObject(property6, getTopLevelScope(scriptable))) : null;
                    out = outputStream;
                    r11 = outputStream2;
                    r14 = outputStream3;
                } else {
                    err = null;
                }
                outputStream3 = err;
                Object property7 = ScriptableObject.getProperty(scriptable2, "args");
                elements = property7 != Scriptable.NOT_FOUND ? context.getElements(Context.toObject(property7, getTopLevelScope(scriptable))) : null;
                out = outputStream;
                r11 = outputStream2;
                r14 = outputStream3;
            } else {
                outputStream = null;
            }
            outputStream2 = outputStream;
            property2 = ScriptableObject.getProperty(scriptable2, "err");
            if (property2 != Scriptable.NOT_FOUND) {
                err = toOutputStream(property2);
                if (err == null) {
                    err = new ByteArrayOutputStream();
                } else {
                    outputStream3 = null;
                }
                Object property8 = ScriptableObject.getProperty(scriptable2, "args");
                elements = property8 != Scriptable.NOT_FOUND ? context.getElements(Context.toObject(property8, getTopLevelScope(scriptable))) : null;
                out = outputStream;
                r11 = outputStream2;
                r14 = outputStream3;
            } else {
                err = null;
            }
            outputStream3 = err;
            Object property9 = ScriptableObject.getProperty(scriptable2, "args");
            elements = property9 != Scriptable.NOT_FOUND ? context.getElements(Context.toObject(property9, getTopLevelScope(scriptable))) : null;
            out = outputStream;
            r11 = outputStream2;
            r14 = outputStream3;
        } else {
            elements = null;
            scriptable2 = null;
            strArr = null;
            inputStream = null;
            property = null;
            r11 = 0;
            property2 = null;
            err = null;
            r14 = 0;
        }
        Global global = getInstance(function);
        if (out == null) {
            out = global != null ? global.getOut() : System.out;
        }
        if (err == null) {
            err = global != null ? global.getErr() : System.err;
        }
        String[] strArr3 = new String[elements == null ? length : elements.length + length];
        for (int i2 = 0; i2 != length; i2++) {
            strArr3[i2] = ScriptRuntime.toString(objArr[i2]);
        }
        if (elements != null) {
            for (int i3 = 0; i3 != elements.length; i3++) {
                strArr3[length + i3] = ScriptRuntime.toString(elements[i3]);
            }
        }
        int iRunProcess = runProcess(strArr3, strArr, inputStream, out, err);
        if (r11 != 0) {
            ScriptableObject.putProperty(scriptable2, "output", ScriptRuntime.toString(property) + r11.toString());
        }
        if (r14 != 0) {
            ScriptableObject.putProperty(scriptable2, "err", ScriptRuntime.toString(property2) + r14.toString());
        }
        return new Integer(iRunProcess);
    }

    public static void seal(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        for (int i = 0; i != objArr.length; i++) {
            Object obj = objArr[i];
            if (!(obj instanceof ScriptableObject) || obj == Undefined.instance) {
                if (!(obj instanceof Scriptable) || obj == Undefined.instance) {
                    throw reportRuntimeError("msg.shell.seal.not.object");
                }
                throw reportRuntimeError("msg.shell.seal.not.scriptable");
            }
        }
        for (int i2 = 0; i2 != objArr.length; i2++) {
            ((ScriptableObject) objArr[i2]).sealObject();
        }
    }

    public static Object readFile(Context context, Scriptable scriptable, Object[] objArr, Function function) throws IOException {
        if (objArr.length == 0) {
            throw reportRuntimeError("msg.shell.readFile.bad.args");
        }
        return readUrl(ScriptRuntime.toString(objArr[0]), objArr.length >= 2 ? ScriptRuntime.toString(objArr[1]) : null, true);
    }

    public static Object readUrl(Context context, Scriptable scriptable, Object[] objArr, Function function) throws IOException {
        if (objArr.length == 0) {
            throw reportRuntimeError("msg.shell.readUrl.bad.args");
        }
        return readUrl(ScriptRuntime.toString(objArr[0]), objArr.length >= 2 ? ScriptRuntime.toString(objArr[1]) : null, false);
    }

    public static Object toint32(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Object obj = objArr.length != 0 ? objArr[0] : Undefined.instance;
        return obj instanceof Integer ? obj : ScriptRuntime.wrapInt(ScriptRuntime.toInt32(obj));
    }

    public InputStream getIn() {
        if (this.inStream == null && !this.attemptedJLineLoad) {
            InputStream stream = ShellLine.getStream(this);
            if (stream != null) {
                this.inStream = stream;
            }
            this.attemptedJLineLoad = true;
        }
        InputStream inputStream = this.inStream;
        return inputStream == null ? System.in : inputStream;
    }

    public void setIn(InputStream inputStream) {
        this.inStream = inputStream;
    }

    public PrintStream getOut() {
        PrintStream printStream = this.outStream;
        return printStream == null ? System.out : printStream;
    }

    public void setOut(PrintStream printStream) {
        this.outStream = printStream;
    }

    public PrintStream getErr() {
        PrintStream printStream = this.errStream;
        return printStream == null ? System.err : printStream;
    }

    public void setErr(PrintStream printStream) {
        this.errStream = printStream;
    }

    public void setSealedStdLib(boolean z) {
        this.sealedStdLib = z;
    }

    private static Global getInstance(Function function) {
        Global parentScope = function.getParentScope();
        if (!(parentScope instanceof Global)) {
            throw reportRuntimeError("msg.bad.shell.function.scope", String.valueOf(parentScope));
        }
        return parentScope;
    }

    private static int runProcess(String[] strArr, String[] strArr2, InputStream inputStream, OutputStream outputStream, OutputStream outputStream2) throws IOException {
        Process processExec;
        PipeThread pipeThread;
        PipeThread pipeThread2;
        if (strArr2 == null) {
            processExec = Runtime.getRuntime().exec(strArr);
        } else {
            processExec = Runtime.getRuntime().exec(strArr, strArr2);
        }
        PipeThread pipeThread3 = null;
        try {
            if (inputStream != null) {
                pipeThread = new PipeThread(false, inputStream, processExec.getOutputStream());
                pipeThread.start();
            } else {
                processExec.getOutputStream().close();
                pipeThread = null;
            }
            if (outputStream != null) {
                pipeThread2 = new PipeThread(true, processExec.getInputStream(), outputStream);
                pipeThread2.start();
            } else {
                processExec.getInputStream().close();
                pipeThread2 = null;
            }
            if (outputStream2 != null) {
                pipeThread3 = new PipeThread(true, processExec.getErrorStream(), outputStream2);
                pipeThread3.start();
            } else {
                processExec.getErrorStream().close();
            }
            while (true) {
                try {
                    processExec.waitFor();
                    if (pipeThread2 != null) {
                        pipeThread2.join();
                    }
                    if (pipeThread != null) {
                        pipeThread.join();
                    }
                    if (pipeThread3 == null) {
                        break;
                    }
                    pipeThread3.join();
                    break;
                } catch (InterruptedException unused) {
                }
            }
            int iExitValue = processExec.exitValue();
            processExec.destroy();
            return iExitValue;
        } catch (Throwable th) {
            processExec.destroy();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025 A[Catch: IOException -> 0x002c, TRY_ENTER, TryCatch #3 {IOException -> 0x002c, blocks: (B:17:0x0025, B:18:0x0029), top: B:36:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0029 A[Catch: IOException -> 0x002c, TRY_LEAVE, TryCatch #3 {IOException -> 0x002c, blocks: (B:17:0x0025, B:18:0x0029), top: B:36:0x0023 }] */
    static void pipe(boolean z, InputStream inputStream, OutputStream outputStream) throws IOException {
        int i;
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                if (!z) {
                    i = inputStream.read(bArr, 0, 4096);
                } else {
                    i = inputStream.read(bArr, 0, 4096);
                }
                if (i < 0) {
                    break;
                }
                if (z) {
                    outputStream.write(bArr, 0, i);
                    outputStream.flush();
                } else {
                    try {
                        outputStream.write(bArr, 0, i);
                        outputStream.flush();
                    } catch (IOException unused) {
                        try {
                            if (z) {
                                inputStream.close();
                            } else {
                                outputStream.close();
                            }
                        } catch (IOException unused2) {
                            return;
                        }
                    }
                }
            }
            if (z) {
                inputStream.close();
            } else {
                outputStream.close();
            }
        } catch (Throwable th) {
            try {
                if (z) {
                    inputStream.close();
                } else {
                    outputStream.close();
                }
            } catch (IOException unused3) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    private static InputStream toInputStream(Object obj) throws IOException {
        String string;
        InputStream inputStream = null;
        if (obj instanceof Wrapper) {
            Object objUnwrap = ((Wrapper) obj).unwrap();
            if (objUnwrap instanceof InputStream) {
                inputStream = (InputStream) objUnwrap;
                string = null;
            } else if (objUnwrap instanceof byte[]) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[]) objUnwrap);
                string = null;
                inputStream = byteArrayInputStream;
            } else if (objUnwrap instanceof Reader) {
                string = readReader((Reader) objUnwrap);
            } else if (objUnwrap instanceof char[]) {
                string = new String((char[]) objUnwrap);
            } else {
                string = null;
            }
        } else {
            string = null;
        }
        if (inputStream != null) {
            return inputStream;
        }
        if (string == null) {
            string = ScriptRuntime.toString(obj);
        }
        return new ByteArrayInputStream(string.getBytes());
    }

    private static OutputStream toOutputStream(Object obj) {
        if (!(obj instanceof Wrapper)) {
            return null;
        }
        Object objUnwrap = ((Wrapper) obj).unwrap();
        if (objUnwrap instanceof OutputStream) {
            return (OutputStream) objUnwrap;
        }
        return null;
    }

    private static String readUrl(String str, String str2, boolean z) throws IOException {
        int contentLength;
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        String contentType;
        InputStream inputStream2 = null;
        try {
            if (!z) {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
                inputStream = uRLConnectionOpenConnection.getInputStream();
                contentLength = uRLConnectionOpenConnection.getContentLength();
                if (contentLength <= 0) {
                    contentLength = 1024;
                }
                if (str2 == null && (contentType = uRLConnectionOpenConnection.getContentType()) != null) {
                    str2 = getCharCodingFromType(contentType);
                }
            } else {
                File file = new File(str);
                if (!file.exists()) {
                    throw new FileNotFoundException("File not found: " + str);
                }
                if (!file.canRead()) {
                    throw new IOException("Cannot read file: " + str);
                }
                long length = file.length();
                int i = (int) length;
                if (i != length) {
                    throw new IOException("Too big file size: " + length);
                }
                if (i == 0) {
                    return "";
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                contentLength = i;
                inputStream = fileInputStream;
            }
            if (str2 == null) {
                inputStreamReader = new InputStreamReader(inputStream);
            } else {
                inputStreamReader = new InputStreamReader(inputStream, str2);
            }
            String reader = readReader(inputStreamReader, contentLength);
            if (inputStream != null) {
                inputStream.close();
            }
            return reader;
        } catch (Throwable th) {
            if (0 != 0) {
                inputStream2.close();
            }
            throw th;
        }
    }

    private static String getCharCodingFromType(String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            return null;
        }
        int length = str.length();
        int i = iIndexOf + 1;
        while (i != length && str.charAt(i) <= ' ') {
            i++;
        }
        if (!"charset".regionMatches(true, 0, str, i, "charset".length())) {
            return null;
        }
        int length2 = i + "charset".length();
        while (length2 != length && str.charAt(length2) <= ' ') {
            length2++;
        }
        if (length2 == length || str.charAt(length2) != '=') {
            return null;
        }
        do {
            length2++;
            if (length2 == length) {
                break;
            }
        } while (str.charAt(length2) <= ' ');
        if (length2 == length) {
            return null;
        }
        while (str.charAt(length - 1) <= ' ') {
            length--;
        }
        return str.substring(length2, length);
    }

    private static String readReader(Reader reader) throws IOException {
        return readReader(reader, 4096);
    }

    private static String readReader(Reader reader, int i) throws IOException {
        char[] cArr = new char[i];
        int i2 = 0;
        while (true) {
            int i3 = reader.read(cArr, i2, cArr.length - i2);
            if (i3 >= 0) {
                i2 += i3;
                if (i2 == cArr.length) {
                    char[] cArr2 = new char[cArr.length * 2];
                    System.arraycopy(cArr, 0, cArr2, 0, i2);
                    cArr = cArr2;
                }
            } else {
                return new String(cArr, 0, i2);
            }
        }
    }

    static RuntimeException reportRuntimeError(String str) {
        return Context.reportRuntimeError(ToolErrorReporter.getMessage(str));
    }

    static RuntimeException reportRuntimeError(String str, String str2) {
        return Context.reportRuntimeError(ToolErrorReporter.getMessage(str, str2));
    }
}
