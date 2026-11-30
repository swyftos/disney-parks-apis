package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MethodHelper implements Helper<Object> {
    private Method method;
    private Object source;

    public MethodHelper(Method method, Object obj) {
        this.method = (Method) Validate.notNull(method, "A helper method is required.", new Object[0]);
        this.source = obj;
    }

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(Object obj, Options options) throws IOException {
        Class<?>[] parameterTypes = this.method.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        int i = 0;
        int i2 = 0;
        while (i < parameterTypes.length) {
            Class<?> cls = parameterTypes[i];
            Object obj2 = i == 0 ? obj : null;
            Options options2 = i == parameterTypes.length + (-1) ? options : null;
            Object objParam = options.param(i2, null);
            Object objArgument = argument(cls, objParam, obj2, options2);
            objArr[i] = objArgument;
            if (objParam == objArgument) {
                i2++;
            }
            i++;
        }
        try {
            return (CharSequence) this.method.invoke(this.source, objArr);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("could not execute helper: " + this.method.getName(), e);
        } catch (InvocationTargetException e2) {
            throw launderThrowable(e2.getCause());
        }
    }

    private RuntimeException launderThrowable(Throwable th) throws IOException {
        if (th instanceof RuntimeException) {
            return (RuntimeException) th;
        }
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        return new IllegalStateException("could not execute helper: " + this.method.getName(), th);
    }

    private Object argument(Class<?> cls, Object obj, Object obj2, Options options) {
        Object[] objArr = {obj2, obj, options};
        for (int i = 0; i < 3; i++) {
            Object obj3 = objArr[i];
            if (cls.isInstance(obj3) || wrap(cls).isInstance(obj3)) {
                return obj3;
            }
        }
        return null;
    }

    private static Class<?> wrap(Class<?> cls) {
        if (!cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Byte.TYPE ? Byte.class : cls;
    }
}
