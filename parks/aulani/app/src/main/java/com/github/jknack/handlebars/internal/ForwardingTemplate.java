package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.TypeSafeTemplate;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class ForwardingTemplate implements Template {
    private final Template template;

    protected void afterApply(Context context) {
    }

    protected void beforeApply(Context context) {
    }

    public ForwardingTemplate(Template template) {
        this.template = (Template) Validate.notNull(template, "The template is required.", new Object[0]);
    }

    @Override // com.github.jknack.handlebars.Template
    public void apply(Object obj, Writer writer) throws IOException {
        apply(wrap(obj), writer);
    }

    @Override // com.github.jknack.handlebars.Template
    public String apply(Object obj) throws IOException {
        return apply(wrap(obj));
    }

    @Override // com.github.jknack.handlebars.Template
    public void apply(Context context, Writer writer) throws IOException {
        Context contextWrap = wrap(context);
        try {
            beforeApply(contextWrap);
            this.template.apply(contextWrap, writer);
        } finally {
            afterApply(contextWrap);
            if (contextWrap != context) {
                contextWrap.destroy();
            }
        }
    }

    @Override // com.github.jknack.handlebars.Template
    public String apply(Context context) throws IOException {
        Context contextWrap = wrap(context);
        try {
            beforeApply(contextWrap);
            return this.template.apply(contextWrap);
        } finally {
            afterApply(contextWrap);
            if (contextWrap != context) {
                contextWrap.destroy();
            }
        }
    }

    @Override // com.github.jknack.handlebars.Template
    public String text() {
        return this.template.text();
    }

    @Override // com.github.jknack.handlebars.Template
    public String toJavaScript() {
        return this.template.toJavaScript();
    }

    @Override // com.github.jknack.handlebars.Template
    public <T, S extends TypeSafeTemplate<T>> S as(Class<S> cls) {
        return (S) this.template.as(cls);
    }

    @Override // com.github.jknack.handlebars.Template
    public <T> TypeSafeTemplate<T> as() {
        return this.template.as();
    }

    @Override // com.github.jknack.handlebars.Template
    public String filename() {
        return this.template.filename();
    }

    @Override // com.github.jknack.handlebars.Template
    public int[] position() {
        return this.template.position();
    }

    public String toString() {
        return this.template.toString();
    }

    private static Context wrap(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return Context.newContext(obj);
    }

    @Override // com.github.jknack.handlebars.Template
    public List<String> collect(TagType... tagTypeArr) {
        return this.template.collect(tagTypeArr);
    }
}
