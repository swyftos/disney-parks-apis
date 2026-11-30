package com.github.mustachejava.codes;

import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.FragmentKey;
import com.github.mustachejava.MustacheException;
import com.github.mustachejava.TemplateContext;
import com.github.mustachejava.util.LatchedWriter;
import com.github.mustachejava.util.Node;
import com.github.mustachejava.util.NodeValue;
import com.google.common.base.Function;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ValueCode extends DefaultCode {
    private Pattern compiledAppended;
    private final boolean encoded;
    private final ExecutorService les;

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public void identity(Writer writer) {
        try {
            if (this.name != null) {
                writer.write(this.tc.startChars());
                if (!this.encoded) {
                    writer.write("{");
                }
                writer.write(this.type);
                writer.write(this.name);
                if (!this.encoded) {
                    writer.write("}");
                }
                writer.write(this.tc.endChars());
            }
            appendText(writer);
        } catch (IOException e) {
            throw new MustacheException(e);
        }
    }

    public ValueCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, String str, boolean z) {
        super(templateContext, defaultMustacheFactory, null, str, "");
        this.encoded = z;
        this.les = defaultMustacheFactory.getExecutorService();
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Writer execute(Writer writer, Object[] objArr) {
        Object obj = get(objArr);
        if (obj != null) {
            try {
                if (obj instanceof Function) {
                    handleFunction(writer, (Function) obj, objArr);
                } else {
                    if (obj instanceof Callable) {
                        return handleCallable(writer, (Callable) obj, objArr);
                    }
                    execute(writer, this.oh.stringify(obj));
                }
            } catch (Exception e) {
                throw new MustacheException("Failed to get value for " + this.name + " at line " + this.tc.file() + ":" + this.tc.line(), e);
            }
        }
        return super.execute(writer, objArr);
    }

    protected Writer handleCallable(final Writer writer, final Callable callable, Object[] objArr) throws Exception {
        if (this.les == null) {
            Object objCall = callable.call();
            execute(writer, objCall == null ? null : this.oh.stringify(objCall));
            return super.execute(writer, objArr);
        }
        try {
            writer.flush();
            final LatchedWriter latchedWriter = new LatchedWriter(writer);
            this.les.execute(new Runnable() { // from class: com.github.mustachejava.codes.ValueCode.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Object objCall2 = callable.call();
                        ValueCode valueCode = ValueCode.this;
                        valueCode.execute(writer, objCall2 == null ? null : valueCode.oh.stringify(objCall2));
                        latchedWriter.done();
                    } catch (Throwable th) {
                        latchedWriter.failed(th);
                    }
                }
            });
            return super.execute((Writer) latchedWriter, objArr);
        } catch (IOException e) {
            throw new MustacheException("Failed to flush writer", e);
        }
    }

    protected void handleFunction(Writer writer, Function function, Object[] objArr) throws IOException {
        String string;
        Object objApply = function.apply((Object) null);
        if (objApply == null) {
            string = "";
        } else {
            String string2 = objApply.toString();
            StringWriter stringWriter = new StringWriter();
            this.df.getFragment(new FragmentKey(new TemplateContext("{{", "}}", this.tc.file(), this.tc.line(), this.tc.startOfLine()), string2)).execute((Writer) stringWriter, objArr).close();
            string = stringWriter.toString();
        }
        execute(writer, string);
    }

    protected void execute(Writer writer, String str) throws IOException {
        if (str != null) {
            if (this.encoded) {
                this.df.encode(str, writer);
            } else {
                writer.write(str);
            }
        }
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Node invert(Node node, String str, AtomicInteger atomicInteger) {
        if (this.compiledAppended == null) {
            if (this.appended == null) {
                this.compiledAppended = Pattern.compile("$");
            } else {
                this.compiledAppended = Pattern.compile(this.appended);
            }
        }
        int i = atomicInteger.get();
        Matcher matcher = this.compiledAppended.matcher(str);
        if (!matcher.find(atomicInteger.get())) {
            return null;
        }
        String strSubstring = str.substring(i, matcher.start());
        atomicInteger.set(matcher.start() + matcher.group(0).length());
        node.put(this.name, NodeValue.value(strSubstring));
        return node;
    }
}
