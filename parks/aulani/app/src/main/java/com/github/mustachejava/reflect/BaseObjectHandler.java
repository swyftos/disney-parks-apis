package com.github.mustachejava.reflect;

import com.github.mustachejava.Binding;
import com.github.mustachejava.Code;
import com.github.mustachejava.Iteration;
import com.github.mustachejava.ObjectHandler;
import com.github.mustachejava.TemplateContext;
import java.io.Writer;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class BaseObjectHandler implements ObjectHandler {
    @Override // com.github.mustachejava.ObjectHandler
    public Object coerce(Object obj) {
        return obj;
    }

    @Override // com.github.mustachejava.ObjectHandler
    public abstract Binding createBinding(String str, TemplateContext templateContext, Code code);

    @Override // com.github.mustachejava.ObjectHandler
    public Writer falsey(Iteration iteration, Writer writer, Object obj, Object[] objArr) {
        return (obj == null || (!(obj instanceof Boolean) ? !(obj instanceof String) ? !(!(obj instanceof List) ? !(!(obj instanceof Iterable) ? !(!(obj instanceof Iterator) ? !(!obj.getClass().isArray() || Array.getLength(obj) > 0) : !((Iterator) obj).hasNext()) : !((Iterable) obj).iterator().hasNext()) : ((List) obj).size() <= 0) : obj.toString().equals("") : ((Boolean) obj).booleanValue())) ? iteration.next(writer, obj, objArr) : writer;
    }

    @Override // com.github.mustachejava.ObjectHandler
    public Writer iterate(Iteration iteration, Writer writer, Object obj, Object[] objArr) {
        if (obj == null || (((obj instanceof Boolean) && !((Boolean) obj).booleanValue()) || ((obj instanceof String) && obj.toString().equals("")))) {
            return writer;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                writer = iteration.next(writer, coerce(it.next()), objArr);
            }
            return writer;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                writer = iteration.next(writer, coerce(it2.next()), objArr);
            }
            return writer;
        }
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                writer = iteration.next(writer, coerce(Array.get(obj, i)), objArr);
            }
            return writer;
        }
        return iteration.next(writer, obj, objArr);
    }

    protected Field getField(Class cls, String str) throws NoSuchFieldException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            checkField(declaredField);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException e) {
            Class superclass = cls.getSuperclass();
            if (superclass != null && superclass != Object.class) {
                return getField(superclass, str);
            }
            throw e;
        }
    }

    protected Method getMethod(Class cls, String str, Class... clsArr) throws NoSuchMethodException {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            checkMethod(declaredMethod);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException e) {
            Class superclass = cls.getSuperclass();
            if (superclass != null && superclass != Object.class) {
                return getMethod(superclass, str, new Class[0]);
            }
            throw e;
        }
    }

    protected AccessibleObject findMember(Class cls, String str) {
        try {
            return getMethod(cls, str, new Class[0]);
        } catch (NoSuchMethodException unused) {
            String str2 = str.substring(0, 1).toUpperCase() + (str.length() > 1 ? str.substring(1) : "");
            try {
                try {
                    try {
                        return getMethod(cls, "get" + str2, new Class[0]);
                    } catch (NoSuchMethodException unused2) {
                        return getField(cls, str);
                    }
                } catch (NoSuchFieldException unused3) {
                    return null;
                }
            } catch (NoSuchMethodException unused4) {
                return getMethod(cls, "is" + str2, new Class[0]);
            }
        }
    }

    protected void checkMethod(Method method) throws NoSuchMethodException {
        if ((method.getModifiers() & 2) == 2) {
            throw new NoSuchMethodException("Only public, protected and package members allowed");
        }
    }

    protected void checkField(Field field) throws NoSuchFieldException {
        if ((field.getModifiers() & 2) == 2) {
            throw new NoSuchFieldException("Only public, protected and package members allowed");
        }
    }

    @Override // com.github.mustachejava.ObjectHandler
    public String stringify(Object obj) {
        return obj.toString();
    }
}
