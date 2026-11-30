package com.github.jknack.handlebars.context;

import com.github.jknack.handlebars.ValueResolver;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FieldValueResolver extends MemberValueResolver<FieldWrapper> {
    public static final ValueResolver INSTANCE = new FieldValueResolver();

    public interface FieldWrapper extends Member {
        Object get(Object obj) throws IllegalAccessException;
    }

    private static class FieldMember extends AccessibleObject implements FieldWrapper {
        private Field field;

        public FieldMember(Field field) {
            this.field = field;
        }

        @Override // java.lang.reflect.Member
        public Class<?> getDeclaringClass() {
            return this.field.getDeclaringClass();
        }

        @Override // java.lang.reflect.Member
        public String getName() {
            return this.field.getName();
        }

        @Override // java.lang.reflect.Member
        public int getModifiers() {
            return this.field.getModifiers();
        }

        @Override // java.lang.reflect.Member
        public boolean isSynthetic() {
            return this.field.isSynthetic();
        }

        @Override // com.github.jknack.handlebars.context.FieldValueResolver.FieldWrapper
        public Object get(Object obj) throws IllegalAccessException {
            return this.field.get(obj);
        }

        public String toString() {
            return this.field.toString();
        }

        @Override // java.lang.reflect.AccessibleObject
        public boolean isAccessible() {
            return this.field.isAccessible();
        }

        @Override // java.lang.reflect.AccessibleObject
        public void setAccessible(boolean z) {
            this.field.setAccessible(z);
        }
    }

    private static final class ArrayLengthMember implements FieldWrapper {
        public static final FieldWrapper LENGTH = new ArrayLengthMember();

        @Override // java.lang.reflect.Member
        public Class<?> getDeclaringClass() {
            return null;
        }

        @Override // java.lang.reflect.Member
        public int getModifiers() {
            return 1;
        }

        @Override // java.lang.reflect.Member
        public boolean isSynthetic() {
            return false;
        }

        private ArrayLengthMember() {
        }

        @Override // java.lang.reflect.Member
        public String getName() {
            return SessionDescription.ATTR_LENGTH;
        }

        @Override // com.github.jknack.handlebars.context.FieldValueResolver.FieldWrapper
        public Object get(Object obj) throws IllegalAccessException {
            return Integer.valueOf(Array.getLength(obj));
        }
    }

    @Override // com.github.jknack.handlebars.context.MemberValueResolver
    public boolean matches(FieldWrapper fieldWrapper, String str) {
        return !isStatic(fieldWrapper) && fieldWrapper.getName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.jknack.handlebars.context.MemberValueResolver
    public Object invokeMember(FieldWrapper fieldWrapper, Object obj) {
        try {
            return fieldWrapper.get(obj);
        } catch (Exception e) {
            throw new IllegalStateException("Shouldn't be illegal to access field '" + fieldWrapper.getName() + "'", e);
        }
    }

    @Override // com.github.jknack.handlebars.context.MemberValueResolver
    protected Set<FieldWrapper> members(Class<?> cls) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (cls.isArray()) {
            linkedHashSet.add(ArrayLengthMember.LENGTH);
            return linkedHashSet;
        }
        do {
            for (Field field : cls.getDeclaredFields()) {
                FieldMember fieldMember = new FieldMember(field);
                if (matches((FieldWrapper) fieldMember, memberName((FieldWrapper) fieldMember))) {
                    linkedHashSet.add(fieldMember);
                }
            }
            cls = cls.getSuperclass();
            if (cls == null) {
                break;
            }
        } while (cls != Object.class);
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.jknack.handlebars.context.MemberValueResolver
    public String memberName(FieldWrapper fieldWrapper) {
        return fieldWrapper.getName();
    }
}
