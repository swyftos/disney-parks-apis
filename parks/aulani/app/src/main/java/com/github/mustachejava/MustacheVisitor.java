package com.github.mustachejava;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface MustacheVisitor {
    void eof(TemplateContext templateContext);

    void extend(TemplateContext templateContext, String str, Mustache mustache);

    void iterable(TemplateContext templateContext, String str, Mustache mustache);

    Mustache mustache(TemplateContext templateContext);

    void name(TemplateContext templateContext, String str, Mustache mustache);

    void notIterable(TemplateContext templateContext, String str, Mustache mustache);

    void partial(TemplateContext templateContext, String str);

    void pragma(TemplateContext templateContext, String str, String str2);

    void value(TemplateContext templateContext, String str, boolean z);

    void write(TemplateContext templateContext, String str);
}
