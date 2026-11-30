package com.github.jknack.handlebars;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class Options {
    public final Context context;
    public final Template fn;
    public final Handlebars handlebars;
    public final Map<String, Object> hash;
    public final String helperName;
    public final Template inverse;
    public final Object[] params;
    public final TagType tagType;

    public static class Builder {
        private static Object[] EMPTY_PARAMS = new Object[0];
        private Context context;
        private Template fn;
        private Handlebars handlebars;
        private String helperName;
        private TagType tagType;
        private Template inverse = Template.EMPTY;
        private Object[] params = EMPTY_PARAMS;
        private Map<String, Object> hash = Collections.emptyMap();

        public Builder(Handlebars handlebars, String str, TagType tagType, Context context, Template template) {
            this.handlebars = (Handlebars) Validate.notNull(handlebars, "The handlebars is required.", new Object[0]);
            this.helperName = (String) Validate.notEmpty(str, "The helperName is required.", new Object[0]);
            this.tagType = (TagType) Validate.notNull(tagType, "The tag type is required.", new Object[0]);
            this.context = (Context) Validate.notNull(context, "The context is required.", new Object[0]);
            this.fn = (Template) Validate.notNull(template, "The fn template is required.", new Object[0]);
        }

        public Options build() {
            Options options = new Options(this.handlebars, this.helperName, this.tagType, this.context, this.fn, this.inverse, this.params, this.hash);
            this.handlebars = null;
            this.tagType = null;
            this.context = null;
            this.fn = null;
            this.inverse = null;
            this.params = null;
            this.hash = null;
            return options;
        }

        public Builder setHash(Map<String, Object> map) {
            this.hash = (Map) Validate.notNull(map, "The hash is required.", new Object[0]);
            return this;
        }

        public Builder setInverse(Template template) {
            this.inverse = (Template) Validate.notNull(template, "The inverse is required.", new Object[0]);
            return this;
        }

        public Builder setParams(Object[] objArr) {
            this.params = (Object[]) Validate.notNull(objArr, "The params is required.", new Object[0]);
            return this;
        }
    }

    public Options(Handlebars handlebars, String str, TagType tagType, Context context, Template template, Template template2, Object[] objArr, Map<String, Object> map) {
        this.handlebars = (Handlebars) Validate.notNull(handlebars, "The handlebars is required.", new Object[0]);
        this.helperName = (String) Validate.notEmpty(str, "The helperName is required.", new Object[0]);
        this.tagType = (TagType) Validate.notNull(tagType, "The tag type is required.", new Object[0]);
        this.context = (Context) Validate.notNull(context, "The context is required", new Object[0]);
        this.fn = (Template) Validate.notNull(template, "The template is required.", new Object[0]);
        this.inverse = (Template) Validate.notNull(template2, "The inverse template is required.", new Object[0]);
        this.params = (Object[]) Validate.notNull(objArr, "The parameters are required.", new Object[0]);
        this.hash = (Map) Validate.notNull(map, "The hash are required.", new Object[0]);
    }

    public CharSequence fn() throws IOException {
        return fn(this.context);
    }

    public CharSequence fn(Object obj) throws IOException {
        return apply(this.fn, obj);
    }

    public CharSequence inverse() throws IOException {
        return inverse(this.context);
    }

    public CharSequence inverse(Object obj) throws IOException {
        return apply(this.inverse, obj);
    }

    public CharSequence apply(Template template, Object obj) throws IOException {
        return template.apply(wrap(obj));
    }

    public CharSequence apply(Template template) throws IOException {
        return apply(template, this.context);
    }

    public <T> T param(int i) {
        return (T) this.params[i];
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000a  */
    public <T> T param(int i, T t) {
        T t2;
        if (i >= 0) {
            Object[] objArr = this.params;
            if (i < objArr.length) {
                t2 = (T) objArr[i];
            } else {
                t2 = null;
            }
        } else {
            t2 = null;
        }
        return t2 == null ? t : t2;
    }

    public <T> T get(String str, T t) {
        T t2 = (T) this.context.get(str);
        return t2 == null ? t : t2;
    }

    public <T> T get(String str) {
        return (T) get(str, null);
    }

    public Template partial(String str) {
        return partials().get(str);
    }

    public void partial(String str, Template template) {
        partials().put(str, template);
    }

    public <T> T hash(String str) {
        return (T) hash(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T hash(String str, Object obj) {
        T t = (T) this.hash.get(str);
        return t == null ? obj : t;
    }

    public boolean isFalsy(Object obj) {
        return Handlebars.Utils.isEmpty(obj);
    }

    public Context wrap(Object obj) {
        Context context = this.context;
        if (obj == context) {
            return context;
        }
        if (obj == context.model()) {
            return this.context;
        }
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return Context.newContext(this.context, obj);
    }

    public <T> T data(String str) {
        return (T) this.context.data(str);
    }

    public void data(String str, Object obj) {
        this.context.data(str, obj);
    }

    public Set<Map.Entry<String, Object>> propertySet(Object obj) {
        Context context = this.context;
        if (obj instanceof Context) {
            obj = ((Context) obj).model();
        }
        return context.propertySet(obj);
    }

    private Map<String, Template> partials() {
        return (Map) data(Context.PARTIALS);
    }
}
