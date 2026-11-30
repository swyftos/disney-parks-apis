package com.github.mustachejava.codes;

import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.Mustache;
import com.github.mustachejava.TemplateContext;
import java.io.Writer;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class NotIterableCode extends IterableCode {
    public NotIterableCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, Mustache mustache, String str) {
        super(templateContext, defaultMustacheFactory, mustache, str, "^");
    }

    @Override // com.github.mustachejava.codes.IterableCode, com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Writer execute(Writer writer, Object[] objArr) {
        Writer writerHandle = handle(writer, get(objArr), objArr);
        appendText(writerHandle);
        return writerHandle;
    }

    @Override // com.github.mustachejava.codes.IterableCode
    protected Writer handle(Writer writer, Object obj, Object[] objArr) {
        if (obj instanceof Callable) {
            return handleCallable(writer, (Callable) obj, objArr);
        }
        return execute(writer, obj, objArr);
    }

    @Override // com.github.mustachejava.codes.IterableCode
    protected Writer execute(Writer writer, Object obj, Object[] objArr) {
        return this.oh.falsey(this, writer, obj, objArr);
    }

    @Override // com.github.mustachejava.codes.IterableCode, com.github.mustachejava.Iteration
    public Writer next(Writer writer, Object obj, Object[] objArr) {
        return run(writer, objArr);
    }
}
