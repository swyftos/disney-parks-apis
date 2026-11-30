package com.github.mustachejava.reflect;

import com.github.mustachejava.MustacheException;
import com.github.mustachejava.ObjectHandler;
import com.github.mustachejava.util.GuardException;
import com.github.mustachejava.util.Wrapper;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ReflectionWrapper extends GuardedWrapper {
    protected final Object[] arguments;
    protected final Field field;
    protected final Method method;
    protected final ObjectHandler oh;
    protected final int scopeIndex;
    protected final Wrapper[] wrappers;

    public ReflectionWrapper(int i, Wrapper[] wrapperArr, Guard[] guardArr, AccessibleObject accessibleObject, Object[] objArr, ObjectHandler objectHandler) {
        super(guardArr);
        this.wrappers = wrapperArr;
        this.oh = objectHandler;
        if (accessibleObject instanceof Field) {
            this.method = null;
            this.field = (Field) accessibleObject;
        } else {
            this.method = (Method) accessibleObject;
            this.field = null;
        }
        this.arguments = objArr;
        this.scopeIndex = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReflectionWrapper(ReflectionWrapper reflectionWrapper) {
        int i = reflectionWrapper.scopeIndex;
        Wrapper[] wrapperArr = reflectionWrapper.wrappers;
        Guard[] guardArr = reflectionWrapper.guards;
        AccessibleObject accessibleObject = reflectionWrapper.method;
        this(i, wrapperArr, guardArr, accessibleObject == null ? reflectionWrapper.field : accessibleObject, reflectionWrapper.arguments, reflectionWrapper.oh);
    }

    protected Object unwrap(Object[] objArr) {
        Wrapper[] wrapperArr = this.wrappers;
        if (wrapperArr == null || wrapperArr.length == 0) {
            return objArr[this.scopeIndex];
        }
        return ReflectionObjectHandler.unwrap(this.oh, this.scopeIndex, wrapperArr, objArr);
    }

    @Override // com.github.mustachejava.reflect.GuardedWrapper, com.github.mustachejava.util.Wrapper
    public Object call(Object[] objArr) throws GuardException {
        guardCall(objArr);
        Object objCoerce = this.oh.coerce(unwrap(objArr));
        if (objCoerce == null) {
            return null;
        }
        try {
            Method method = this.method;
            if (method == null) {
                return this.field.get(objCoerce);
            }
            return method.invoke(objCoerce, this.arguments);
        } catch (IllegalAccessException e) {
            throw new MustacheException("Failed to execute method: " + this.method, e);
        } catch (IllegalArgumentException e2) {
            throw new MustacheException("Wrong method for object: " + this.method + " on " + objCoerce, e2);
        } catch (InvocationTargetException e3) {
            throw new MustacheException("Failed to execute method: " + this.method, e3.getTargetException());
        }
    }

    public Method getMethod() {
        return this.method;
    }

    public Field getField() {
        return this.field;
    }

    public Object[] getArguments() {
        return this.arguments;
    }

    @Override // com.github.mustachejava.reflect.GuardedWrapper
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Field field = this.field;
        if (field == null) {
            sb.append(this.method.toString());
            Object[] objArr = this.arguments;
            if (objArr != null) {
                for (Object obj : objArr) {
                    sb.append(",").append(obj);
                }
            }
        } else {
            sb.append(field);
        }
        return sb.toString();
    }

    public Wrapper[] getWrappers() {
        return this.wrappers;
    }
}
