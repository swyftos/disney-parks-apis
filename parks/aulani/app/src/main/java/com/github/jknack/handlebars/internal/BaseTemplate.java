package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.HandlebarsError;
import com.github.jknack.handlebars.HandlebarsException;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.TypeSafeTemplate;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
abstract class BaseTemplate implements Template {
    protected int column;
    protected String filename;
    private String javaScript;
    private final Object jsLock = new Object();
    protected int line;

    protected void collect(Collection<String> collection, TagType tagType) {
    }

    protected abstract void merge(Context context, Writer writer) throws IOException;

    BaseTemplate() {
    }

    @Override // com.github.jknack.handlebars.Template
    public final String apply(Object obj) throws IOException {
        return apply(wrap(obj));
    }

    @Override // com.github.jknack.handlebars.Template
    public final void apply(Object obj, Writer writer) throws IOException {
        apply(wrap(obj), writer);
    }

    @Override // com.github.jknack.handlebars.Template
    public String apply(Context context) throws IOException {
        FastStringWriter fastStringWriter = new FastStringWriter();
        try {
            apply(context, (Writer) fastStringWriter);
            return fastStringWriter.toString();
        } finally {
            fastStringWriter.close();
        }
    }

    @Override // com.github.jknack.handlebars.Template
    public void apply(Context context, Writer writer) throws IOException {
        Validate.notNull(writer, "A writer is required.", new Object[0]);
        Context contextWrap = wrap(context);
        try {
            try {
                merge(contextWrap, writer);
                if (contextWrap != context) {
                    contextWrap.destroy();
                }
            } catch (HandlebarsException e) {
                throw e;
            } catch (Exception e2) {
                String string = toString();
                String string2 = e2.toString();
                HandlebarsException handlebarsException = new HandlebarsException(new HandlebarsError(this.filename, this.line, this.column, string2, string, (this.filename + ":" + this.line + ":" + this.column + ": " + string2 + "\n") + "    " + StringUtils.join(StringUtils.split(string, "\n"), "\n    ")), e2);
                handlebarsException.setStackTrace(e2.getStackTrace());
                throw handlebarsException;
            }
        } catch (Throwable th) {
            if (contextWrap == context) {
                throw th;
            }
            contextWrap.destroy();
            throw th;
        }
    }

    private static Context wrap(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return Context.newContext(obj);
    }

    public final String toString() {
        return this.filename + ":" + this.line + ":" + this.column;
    }

    public BaseTemplate filename(String str) {
        this.filename = str;
        return this;
    }

    @Override // com.github.jknack.handlebars.Template
    public String filename() {
        return this.filename;
    }

    @Override // com.github.jknack.handlebars.Template
    public int[] position() {
        return new int[]{this.line, this.column};
    }

    public BaseTemplate position(int i, int i2) {
        this.line = i;
        this.column = i2;
        return this;
    }

    @Override // com.github.jknack.handlebars.Template
    public <T, S extends TypeSafeTemplate<T>> S as(Class<S> cls) {
        Validate.notNull(cls, "The rootType can't be null.", new Object[0]);
        Validate.isTrue(cls.isInterface(), "Not an interface: %s", new Object[]{cls.getName()});
        return (S) newTypeSafeTemplate(cls, this);
    }

    @Override // com.github.jknack.handlebars.Template
    public <T> TypeSafeTemplate<T> as() {
        return (TypeSafeTemplate) newTypeSafeTemplate(TypeSafeTemplate.class, this);
    }

    private static Object newTypeSafeTemplate(Class<?> cls, final Template template) {
        return Proxy.newProxyInstance(template.getClass().getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.github.jknack.handlebars.internal.BaseTemplate.1
            private Map<String, Object> attributes = new HashMap();

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws IOException {
                String name = method.getName();
                if ("apply".equals(name)) {
                    Context contextBuild = Context.newBuilder(objArr[0]).combine(this.attributes).build();
                    this.attributes.clear();
                    if (objArr.length == 2) {
                        template.apply(contextBuild, (Writer) objArr[1]);
                        return null;
                    }
                    return template.apply(contextBuild);
                }
                if (Modifier.isPublic(method.getModifiers()) && name.startsWith("set")) {
                    String strUncapitalize = StringUtils.uncapitalize(name.substring("set".length()));
                    if (objArr != null && objArr.length == 1 && strUncapitalize.length() > 0) {
                        this.attributes.put(strUncapitalize, objArr[0]);
                        if (TypeSafeTemplate.class.isAssignableFrom(method.getReturnType())) {
                            return obj;
                        }
                        return null;
                    }
                }
                throw new UnsupportedOperationException(String.format("No handler method for: '%s(%s)', expected method signature is: 'setXxx(value)'", name, objArr == null ? "" : StringUtils.join(objArr, ", ")));
            }
        });
    }

    @Override // com.github.jknack.handlebars.Template
    public List<String> collect(TagType... tagTypeArr) {
        Validate.isTrue(tagTypeArr.length > 0, "At least one tag type is required.", new Object[0]);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (TagType tagType : tagTypeArr) {
            collect(linkedHashSet, tagType);
        }
        return new ArrayList(linkedHashSet);
    }

    @Override // com.github.jknack.handlebars.Template
    public String toJavaScript() {
        String str;
        synchronized (this.jsLock) {
            if (this.javaScript == null) {
                this.javaScript = JSEngine.RHINO.toJavaScript(this);
            }
            str = this.javaScript;
        }
        return str;
    }
}
