package com.github.mustachejava.reflect;

import com.github.mustachejava.Binding;
import com.github.mustachejava.Code;
import com.github.mustachejava.MustacheException;
import com.github.mustachejava.TemplateContext;
import com.github.mustachejava.util.GuardException;
import com.github.mustachejava.util.Wrapper;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class SimpleObjectHandler extends BaseObjectHandler {
    private static AccessibleObject NONE;
    private Map<WrapperKey, AccessibleObject> cache = new ConcurrentHashMap();

    protected boolean areMethodsAccessible(Map<?, ?> map) {
        return false;
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Binding createBinding(String str, TemplateContext templateContext, Code code) {
        return new Binding(str) { // from class: com.github.mustachejava.reflect.SimpleObjectHandler.1
            final /* synthetic */ String val$name;
            private Wrapper wrapper;

            {
                this.val$name = str;
                this.wrapper = SimpleObjectHandler.this.find(str, null);
            }

            @Override // com.github.mustachejava.Binding
            public Object get(Object[] objArr) {
                return this.wrapper.call(objArr);
            }
        };
    }

    @Override // com.github.mustachejava.ObjectHandler
    public Wrapper find(final String str, Object[] objArr) {
        return new Wrapper() { // from class: com.github.mustachejava.reflect.SimpleObjectHandler.2
            /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: IllegalAccessException -> 0x005b, InvocationTargetException -> 0x007f, TryCatch #2 {IllegalAccessException -> 0x005b, InvocationTargetException -> 0x007f, blocks: (B:17:0x0037, B:19:0x0047, B:21:0x0050, B:23:0x0054), top: B:41:0x0037 }] */
            /* JADX WARN: Code duplicated, block: B:41:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:45:0x0047 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:46:0x0054 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:48:0x00d7 A[SYNTHETIC] */
            @Override // com.github.mustachejava.util.Wrapper
            public Object call(Object[] objArr2) throws GuardException {
                Object objCall;
                AccessibleObject accessibleObjectLookup;
                for (int length = objArr2.length - 1; length >= 0; length--) {
                    Object obj = objArr2[length];
                    if (obj != null) {
                        int iIndexOf = str.indexOf(".");
                        if (iIndexOf == -1) {
                            if (!(obj instanceof Map)) {
                                accessibleObjectLookup = SimpleObjectHandler.this.lookup(obj.getClass(), str);
                                if (accessibleObjectLookup instanceof Method) {
                                    return ((Method) accessibleObjectLookup).invoke(obj, new Object[0]);
                                }
                                if (accessibleObjectLookup instanceof Field) {
                                    return ((Field) accessibleObjectLookup).get(obj);
                                }
                            } else {
                                Map<?, ?> map = (Map) obj;
                                if (map.containsKey(str)) {
                                    return map.get(str);
                                }
                                if (SimpleObjectHandler.this.areMethodsAccessible(map)) {
                                    try {
                                        accessibleObjectLookup = SimpleObjectHandler.this.lookup(obj.getClass(), str);
                                        if (accessibleObjectLookup instanceof Method) {
                                            return ((Method) accessibleObjectLookup).invoke(obj, new Object[0]);
                                        }
                                        if (accessibleObjectLookup instanceof Field) {
                                            return ((Field) accessibleObjectLookup).get(obj);
                                        }
                                    } catch (IllegalAccessException e) {
                                        throw new MustacheException("Set accessible failed to get " + str + " from " + obj.getClass(), e);
                                    } catch (InvocationTargetException e2) {
                                        throw new MustacheException("Failed to get " + str + " from " + obj.getClass(), e2);
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            Object[] objArr3 = {obj};
                            Wrapper wrapperFind = SimpleObjectHandler.this.find(str.substring(0, iIndexOf), objArr3);
                            if (wrapperFind != null && (objCall = wrapperFind.call(objArr3)) != null) {
                                Object[] objArr4 = {objCall};
                                return SimpleObjectHandler.this.find(str.substring(iIndexOf + 1), new Object[]{objArr4}).call(objArr4);
                            }
                        }
                    }
                }
                return null;
            }
        };
    }

    private static class WrapperKey {
        private final Class aClass;
        private int hashcode;
        private final String name;

        WrapperKey(Class cls, String str) {
            this.aClass = cls;
            this.name = str;
            this.hashcode = cls.hashCode() + (str.hashCode() * 43);
        }

        public int hashCode() {
            return this.hashcode;
        }

        public boolean equals(Object obj) {
            if (obj instanceof WrapperKey) {
                WrapperKey wrapperKey = (WrapperKey) obj;
                if (this.aClass.equals(wrapperKey.aClass) && this.name.equals(wrapperKey.name)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        try {
            NONE = SimpleObjectHandler.class.getDeclaredField("NONE");
        } catch (NoSuchFieldException e) {
            throw new AssertionError("Failed to init: " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AccessibleObject lookup(Class cls, String str) {
        WrapperKey wrapperKey = new WrapperKey(cls, str);
        AccessibleObject accessibleObjectFindMember = this.cache.get(wrapperKey);
        if (accessibleObjectFindMember == null) {
            accessibleObjectFindMember = findMember(cls, str);
            this.cache.put(wrapperKey, accessibleObjectFindMember == null ? NONE : accessibleObjectFindMember);
        }
        if (accessibleObjectFindMember == NONE) {
            return null;
        }
        return accessibleObjectFindMember;
    }
}
