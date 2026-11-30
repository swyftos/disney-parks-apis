package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.HandlebarsError;
import com.github.jknack.handlebars.HandlebarsException;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;
import java.io.Writer;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class Partial extends BaseTemplate {
    private String context;
    private String endDelimiter;
    private Handlebars handlebars;
    private String indent;
    private String path;
    private String startDelimiter;

    public Partial(Handlebars handlebars, String str, String str2) {
        this.handlebars = (Handlebars) Validate.notNull(handlebars, "The handlebars is required.", new Object[0]);
        this.path = (String) Validate.notEmpty(str, "The path is required.", new Object[0]);
        this.context = str2;
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate
    public void merge(Context context, Writer writer) throws IOException {
        String str;
        String str2;
        TemplateLoader loader = this.handlebars.getLoader();
        try {
            LinkedList linkedList = (LinkedList) context.data(Context.INVOCATION_STACK);
            TemplateSource templateSourceSourceAt = loader.sourceAt(this.path);
            if (exists(linkedList, templateSourceSourceAt.filename())) {
                TemplateSource templateSource = (TemplateSource) linkedList.removeLast();
                Collections.reverse(linkedList);
                if (linkedList.isEmpty()) {
                    str = String.format("infinite loop detected, partial '%s' is calling itself", templateSourceSourceAt.filename());
                    str2 = String.format("%s:%s:%s: %s", templateSource.filename(), Integer.valueOf(this.line), Integer.valueOf(this.column), str);
                } else {
                    str = String.format("infinite loop detected, partial '%s' was previously loaded", templateSourceSourceAt.filename());
                    str2 = String.format("%s:%s:%s: %s\n%s", templateSource.filename(), Integer.valueOf(this.line), Integer.valueOf(this.column), str, "at " + StringUtils.join(linkedList, "\nat "));
                }
                throw new HandlebarsException(new HandlebarsError(templateSource.filename(), this.line, this.column, str, text(), str2));
            }
            String str3 = this.indent;
            if (str3 != null) {
                templateSourceSourceAt = partial(templateSourceSourceAt, str3);
            }
            Template templateCompile = this.handlebars.compile(templateSourceSourceAt);
            String str4 = this.context;
            if (str4 != null && !str4.equals("this")) {
                templateCompile.apply(Context.newContext(context, context.get(this.context)), writer);
                return;
            }
            templateCompile.apply(context, writer);
        } catch (IOException unused) {
            String str5 = String.format("The partial '%s' could not be found", loader.resolve(this.path));
            throw new HandlebarsException(new HandlebarsError(this.filename, this.line, this.column, str5, text(), String.format("%s:%s:%s: %s", this.filename, Integer.valueOf(this.line), Integer.valueOf(this.column), str5)));
        }
    }

    private static boolean exists(List<TemplateSource> list, String str) {
        Iterator<TemplateSource> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().filename().equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static TemplateSource partial(final TemplateSource templateSource, final String str) {
        return new TemplateSource() { // from class: com.github.jknack.handlebars.internal.Partial.1
            @Override // com.github.jknack.handlebars.io.TemplateSource
            public long lastModified() {
                return templateSource.lastModified();
            }

            @Override // com.github.jknack.handlebars.io.TemplateSource
            public String filename() {
                return templateSource.filename();
            }

            @Override // com.github.jknack.handlebars.io.TemplateSource
            public String content() throws IOException {
                return partialInput(templateSource.content(), str);
            }

            public int hashCode() {
                return templateSource.hashCode();
            }

            public boolean equals(Object obj) {
                return templateSource.equals(obj);
            }

            public String toString() {
                return templateSource.toString();
            }

            private String partialInput(String str2, String str3) {
                StringBuilder sb = new StringBuilder(str2.length() + str3.length());
                sb.append(str3);
                int length = str2.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str2.charAt(i);
                    sb.append(cCharAt);
                    if (cCharAt == '\n' && i < length - 1) {
                        sb.append(str3);
                    }
                }
                return sb.toString();
            }
        };
    }

    @Override // com.github.jknack.handlebars.Template
    public String text() {
        StringBuilder sbAppend = new StringBuilder(this.startDelimiter).append('>').append(this.path);
        if (this.context != null) {
            sbAppend.append(' ').append(this.context);
        }
        sbAppend.append(this.endDelimiter);
        return sbAppend.toString();
    }

    public Partial endDelimiter(String str) {
        this.endDelimiter = str;
        return this;
    }

    public Partial startDelimiter(String str) {
        this.startDelimiter = str;
        return this;
    }

    public String startDelimiter() {
        return this.startDelimiter;
    }

    public String endDelimiter() {
        return this.endDelimiter;
    }

    public Partial indent(String str) {
        this.indent = str;
        return this;
    }
}
