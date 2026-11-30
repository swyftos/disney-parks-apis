package com.github.mustachejava;

import com.github.mustachejava.codes.PartialCode;
import com.github.mustachejava.util.GuardException;
import com.github.mustachejava.util.Wrapper;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DeferringMustacheFactory extends DefaultMustacheFactory {
    public static final Object DEFERRED = new Object();

    public DeferringMustacheFactory() {
    }

    public DeferringMustacheFactory(String str) {
        super(str);
    }

    public DeferringMustacheFactory(File file) {
        super(file);
    }

    private static class Deferral {
        final Future<Object> future;
        final long id;

        Deferral(long j, Future<Object> future) {
            this.id = j;
            this.future = future;
        }
    }

    public static class DeferredCallable implements Callable<String> {
        private List<Deferral> deferrals = new ArrayList();

        public void add(Deferral deferral) {
            this.deferrals.add(deferral);
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            StringBuilder sb = new StringBuilder();
            for (Deferral deferral : this.deferrals) {
                Object obj = deferral.future.get();
                if (obj != null) {
                    DeferringMustacheFactory.writeDeferral(sb, deferral, obj);
                }
            }
            return sb.toString();
        }
    }

    @Override // com.github.mustachejava.DefaultMustacheFactory, com.github.mustachejava.MustacheFactory
    public MustacheVisitor createMustacheVisitor() {
        final AtomicLong atomicLong = new AtomicLong(0L);
        return new DefaultMustacheVisitor(this) { // from class: com.github.mustachejava.DeferringMustacheFactory.1
            @Override // com.github.mustachejava.DefaultMustacheVisitor, com.github.mustachejava.MustacheVisitor
            public void partial(TemplateContext templateContext, String str) {
                TemplateContext templateContext2 = new TemplateContext("{{", "}}", templateContext.file(), templateContext.line(), templateContext.startOfLine());
                final Long lValueOf = Long.valueOf(atomicLong.incrementAndGet());
                this.list.add(new PartialCode(templateContext2, this.df, str) { // from class: com.github.mustachejava.DeferringMustacheFactory.1.1
                    Wrapper deferredWrapper;

                    @Override // com.github.mustachejava.codes.PartialCode, com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
                    public Writer execute(Writer writer, final Object[] objArr) {
                        final Object obj = get(objArr);
                        DeferredCallable deferred = getDeferred(objArr);
                        if (obj == DeferringMustacheFactory.DEFERRED && deferred != null) {
                            try {
                                DeferringMustacheFactory.this.writeTarget(writer, lValueOf);
                                writer.append((CharSequence) this.appended);
                                deferred.add(new Deferral(lValueOf.longValue(), DeferringMustacheFactory.this.getExecutorService().submit(new Callable<Object>() { // from class: com.github.mustachejava.DeferringMustacheFactory.1.1.1
                                    @Override // java.util.concurrent.Callable
                                    public Object call() {
                                        try {
                                            StringWriter stringWriter = new StringWriter();
                                            C00061.this.partial.execute((Writer) stringWriter, addScope(objArr, obj)).close();
                                            return stringWriter.toString();
                                        } catch (IOException e) {
                                            throw new MustacheException("Failed to writer", e);
                                        }
                                    }
                                })));
                                return writer;
                            } catch (IOException e) {
                                throw new MustacheException("Failed to write", e);
                            }
                        }
                        return appendText(this.partial.execute(writer, objArr));
                    }

                    private DeferredCallable getDeferred(Object[] objArr) {
                        try {
                            if (this.deferredWrapper == null) {
                                this.deferredWrapper = DeferringMustacheFactory.this.getObjectHandler().find("deferred", objArr);
                            }
                            return (DeferredCallable) this.deferredWrapper.call(objArr);
                        } catch (GuardException unused) {
                            this.deferredWrapper = null;
                            return getDeferred(objArr);
                        }
                    }
                });
            }
        };
    }

    protected void writeTarget(Writer writer, Long l) throws IOException {
        writer.append("<div id=\"");
        writer.append((CharSequence) l.toString());
        writer.append("\"></div>");
    }

    protected static void writeDeferral(StringBuilder sb, Deferral deferral, Object obj) {
        sb.append("<script>document.getElementById(\"");
        sb.append(deferral.id);
        sb.append("\").innerHTML=\"");
        sb.append(obj.toString().replace("<", "&lt;").replace("\"", "\\\"").replace("\n", "\\n"));
        sb.append("\";</script>");
    }
}
