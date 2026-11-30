package com.github.mustachejava;

import com.github.mustachejava.reflect.BaseObjectHandler;
import com.github.mustachejava.util.GuardException;
import com.github.mustachejava.util.Wrapper;
import java.io.Writer;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class TypeCheckingHandler extends BaseObjectHandler {
    @Override // com.github.mustachejava.ObjectHandler
    public Wrapper find(String str, Object[] objArr) {
        for (Object obj : objArr) {
            if (!(obj instanceof Class)) {
                throw new MustacheException("Only classes allowed with this object handler: " + obj);
            }
        }
        int length = objArr.length;
        if (length == 0) {
            throw new MustacheException("Empty scopes");
        }
        for (int i = length - 1; i >= 0; i--) {
            Object obj2 = objArr[i];
            if (obj2 == null || !(obj2 instanceof Class)) {
                throw new MustacheException("Invalid scope: " + obj2);
            }
            final AccessibleObject accessibleObjectFindMember = findMember((Class) obj2, str);
            if (accessibleObjectFindMember != null) {
                return new Wrapper() { // from class: com.github.mustachejava.TypeCheckingHandler.1
                    @Override // com.github.mustachejava.util.Wrapper
                    public Object call(Object[] objArr2) throws GuardException {
                        AccessibleObject accessibleObject = accessibleObjectFindMember;
                        if (accessibleObject instanceof Field) {
                            return ((Field) accessibleObject).getType();
                        }
                        if (accessibleObject instanceof Method) {
                            return ((Method) accessibleObject).getReturnType();
                        }
                        throw new MustacheException("Member not a field or method: " + accessibleObjectFindMember);
                    }
                };
            }
        }
        throw new MustacheException("Failed to find matching field or method: " + str + " in " + Arrays.asList(objArr));
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Binding createBinding(final String str, TemplateContext templateContext, Code code) {
        return new Binding() { // from class: com.github.mustachejava.TypeCheckingHandler.2
            @Override // com.github.mustachejava.Binding
            public Object get(Object[] objArr) {
                return TypeCheckingHandler.this.find(str, objArr).call(objArr);
            }
        };
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Writer falsey(Iteration iteration, Writer writer, Object obj, Object[] objArr) {
        return iterate(iteration, writer, obj, objArr);
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Writer iterate(Iteration iteration, Writer writer, Object obj, Object[] objArr) {
        return iteration.next(writer, obj, objArr);
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public String stringify(Object obj) {
        if (obj instanceof Class) {
            return "[" + ((Class) obj).getSimpleName() + "]";
        }
        throw new MustacheException("Object was not a class: " + obj);
    }
}
