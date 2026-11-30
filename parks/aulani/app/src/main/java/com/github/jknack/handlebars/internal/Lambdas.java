package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Lambda;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class Lambdas {
    private Lambdas() {
    }

    public static CharSequence merge(Handlebars handlebars, Lambda<Object, Object> lambda, Context context, Template template) throws IOException {
        return compile(handlebars, lambda, context, template).apply(context);
    }

    public static Template compile(Handlebars handlebars, Lambda<Object, Object> lambda, Context context, Template template) throws IOException {
        return compile(handlebars, lambda, context, template, "{{", "}}");
    }

    public static Template compile(Handlebars handlebars, Lambda<Object, Object> lambda, Context context, Template template, String str, String str2) throws IOException {
        Object objApply = lambda.apply(context, template);
        if (objApply instanceof CharSequence) {
            return handlebars.compileInline(objApply.toString(), str, str2);
        }
        return new Variable(handlebars, "$$lambda", objApply, TagType.TRIPLE_VAR);
    }
}
