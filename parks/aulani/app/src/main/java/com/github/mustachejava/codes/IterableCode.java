package com.github.mustachejava.codes;

import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.FragmentKey;
import com.github.mustachejava.Iteration;
import com.github.mustachejava.Mustache;
import com.github.mustachejava.MustacheException;
import com.github.mustachejava.TemplateContext;
import com.github.mustachejava.TemplateFunction;
import com.github.mustachejava.util.LatchedWriter;
import com.github.mustachejava.util.Node;
import com.github.mustachejava.util.NodeValue;
import com.google.common.base.Function;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class IterableCode extends DefaultCode implements Iteration {
    private final ExecutorService les;

    public IterableCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, Mustache mustache, String str, String str2) {
        super(templateContext, defaultMustacheFactory, mustache, str, str2);
        this.les = defaultMustacheFactory.getExecutorService();
    }

    public IterableCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, Mustache mustache, String str) {
        this(templateContext, defaultMustacheFactory, mustache, str, "#");
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Writer execute(Writer writer, Object[] objArr) {
        Writer writerHandle = handle(writer, get(objArr), objArr);
        appendText(writerHandle);
        return writerHandle;
    }

    protected Writer handle(Writer writer, Object obj, Object[] objArr) {
        if (obj == null) {
            return writer;
        }
        if (obj instanceof Function) {
            return handleFunction(writer, (Function) obj, objArr);
        }
        if (obj instanceof Callable) {
            return handleCallable(writer, (Callable) obj, objArr);
        }
        return execute(writer, obj, objArr);
    }

    protected Writer handleCallable(final Writer writer, final Callable callable, Object[] objArr) {
        if (this.les == null) {
            try {
                return execute(writer, callable.call(), objArr);
            } catch (Exception e) {
                throw new MustacheException(e);
            }
        }
        try {
            writer.flush();
            final LatchedWriter latchedWriter = new LatchedWriter(writer);
            final Object[] objArr2 = (Object[]) objArr.clone();
            this.les.execute(new Runnable() { // from class: com.github.mustachejava.codes.IterableCode.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Writer writerHandle = IterableCode.this.handle(writer, callable.call(), objArr2);
                        if (writerHandle instanceof LatchedWriter) {
                            ((LatchedWriter) writerHandle).await();
                        }
                        latchedWriter.done();
                    } catch (Throwable th) {
                        latchedWriter.failed(th);
                    }
                }
            });
            return latchedWriter;
        } catch (IOException e2) {
            throw new MustacheException("Failed to flush writer", e2);
        }
    }

    protected Writer handleFunction(Writer writer, Function function, Object[] objArr) {
        StringWriter stringWriter = new StringWriter();
        runIdentity(stringWriter);
        if (function instanceof TemplateFunction) {
            Object objApply = function.apply(stringWriter.toString());
            if (objApply != null) {
                return writeTemplate(writer, objApply.toString(), objArr);
            }
        } else {
            try {
                StringWriter stringWriter2 = new StringWriter();
                writeTemplate(stringWriter2, stringWriter.toString(), objArr).close();
                Object objApply2 = function.apply(stringWriter2.toString());
                if (objApply2 != null) {
                    writer.write(objApply2.toString());
                }
            } catch (IOException e) {
                throw new MustacheException("Failed to write function result", e);
            }
        }
        return writer;
    }

    protected Writer writeTemplate(Writer writer, String str, Object[] objArr) {
        return this.df.getFragment(new FragmentKey(this.tc, str)).execute(writer, objArr);
    }

    protected Writer execute(Writer writer, Object obj, Object[] objArr) {
        return this.oh.iterate(this, writer, obj, objArr);
    }

    @Override // com.github.mustachejava.Iteration
    public Writer next(Writer writer, Object obj, Object... objArr) {
        return run(writer, addScope(objArr, obj));
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Node invert(Node node, String str, AtomicInteger atomicInteger) {
        int i = atomicInteger.get();
        ArrayList arrayList = new ArrayList();
        while (true) {
            Node nodeInvert = this.mustache.invert(new Node(), str, atomicInteger);
            if (nodeInvert == null) {
                break;
            }
            arrayList.add(nodeInvert);
        }
        node.put(this.name, NodeValue.list(arrayList));
        if (this.appended == null) {
            return node;
        }
        if (str.substring(atomicInteger.get()).startsWith(this.appended)) {
            atomicInteger.addAndGet(this.appended.length());
            return node;
        }
        atomicInteger.set(i);
        return null;
    }
}
