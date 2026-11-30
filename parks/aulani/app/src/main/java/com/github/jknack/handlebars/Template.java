package com.github.jknack.handlebars;

import java.io.IOException;
import java.io.Writer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Template {
    public static final Template EMPTY = new Template() { // from class: com.github.jknack.handlebars.Template.1
        @Override // com.github.jknack.handlebars.Template
        public void apply(Context context, Writer writer) throws IOException {
        }

        @Override // com.github.jknack.handlebars.Template
        public void apply(Object obj, Writer writer) throws IOException {
        }

        @Override // com.github.jknack.handlebars.Template
        public String text() {
            return "";
        }

        @Override // com.github.jknack.handlebars.Template
        public String apply(Object obj) throws IOException {
            return "";
        }

        @Override // com.github.jknack.handlebars.Template
        public String apply(Context context) throws IOException {
            return "";
        }

        @Override // com.github.jknack.handlebars.Template
        public String toJavaScript() {
            return "";
        }

        @Override // com.github.jknack.handlebars.Template
        public String filename() {
            return "";
        }

        @Override // com.github.jknack.handlebars.Template
        public int[] position() {
            return new int[]{0, 0};
        }

        @Override // com.github.jknack.handlebars.Template
        public <T> TypeSafeTemplate<T> as() {
            return as(TypeSafeTemplate.class);
        }

        @Override // com.github.jknack.handlebars.Template
        public <T, S extends TypeSafeTemplate<T>> S as(Class<S> cls) {
            return new TypeSafeTemplate<T>() { // from class: com.github.jknack.handlebars.Template.1.1
                @Override // com.github.jknack.handlebars.TypeSafeTemplate
                public void apply(T t, Writer writer) throws IOException {
                }

                @Override // com.github.jknack.handlebars.TypeSafeTemplate
                public String apply(T t) throws IOException {
                    return "";
                }
            };
        }

        @Override // com.github.jknack.handlebars.Template
        public List<String> collect(TagType... tagTypeArr) {
            return Collections.emptyList();
        }
    };

    String apply(Context context) throws IOException;

    String apply(Object obj) throws IOException;

    void apply(Context context, Writer writer) throws IOException;

    void apply(Object obj, Writer writer) throws IOException;

    <T> TypeSafeTemplate<T> as();

    <T, S extends TypeSafeTemplate<T>> S as(Class<S> cls);

    List<String> collect(TagType... tagTypeArr);

    String filename();

    int[] position();

    String text();

    String toJavaScript();
}
