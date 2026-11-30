package com.github.jknack.handlebars.context;

import com.github.jknack.handlebars.ValueResolver;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class MemberValueResolver<M extends Member> implements ValueResolver {
    private final Map<String, Object> cache = new ConcurrentHashMap();

    protected abstract Object invokeMember(M m, Object obj);

    public abstract boolean matches(M m, String str);

    protected abstract String memberName(M m);

    protected abstract Set<M> members(Class<?> cls);

    @Override // com.github.jknack.handlebars.ValueResolver
    public final Object resolve(Object obj, String str) {
        String strKey = key(obj, str);
        Object obj2 = this.cache.get(strKey);
        if (obj2 == UNRESOLVED) {
            return obj2;
        }
        Object objFind = (Member) obj2;
        if (objFind == null) {
            objFind = find(obj.getClass(), str);
            if (objFind == null) {
                this.cache.put(strKey, UNRESOLVED);
                return UNRESOLVED;
            }
            if (objFind instanceof AccessibleObject) {
                ((AccessibleObject) objFind).setAccessible(true);
            }
            this.cache.put(strKey, objFind);
        }
        return invokeMember(objFind, obj);
    }

    @Override // com.github.jknack.handlebars.ValueResolver
    public Object resolve(Object obj) {
        return UNRESOLVED;
    }

    protected final M find(Class<?> cls, String str) {
        for (M m : membersFromCache(cls)) {
            if (matches(m, str)) {
                return m;
            }
        }
        return null;
    }

    protected boolean isPublic(M m) {
        return Modifier.isPublic(m.getModifiers());
    }

    protected boolean isPrivate(M m) {
        return Modifier.isPrivate(m.getModifiers());
    }

    protected boolean isProtected(M m) {
        return Modifier.isProtected(m.getModifiers());
    }

    protected boolean isStatic(M m) {
        return Modifier.isStatic(m.getModifiers());
    }

    private String key(Object obj, String str) {
        return obj.getClass().getName() + "#" + str;
    }

    protected Set<M> membersFromCache(Class<?> cls) {
        String name = cls.getName();
        Set<M> set = (Set) this.cache.get(name);
        if (set != null) {
            return set;
        }
        Set<M> setMembers = members(cls);
        this.cache.put(name, setMembers);
        return setMembers;
    }

    @Override // com.github.jknack.handlebars.ValueResolver
    public Set<Map.Entry<String, Object>> propertySet(Object obj) {
        Validate.notNull(obj, "The context is required.", new Object[0]);
        if (obj instanceof Map) {
            return Collections.emptySet();
        }
        if (obj instanceof Collection) {
            return Collections.emptySet();
        }
        Set<M> setMembersFromCache = membersFromCache(obj.getClass());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<M> it = setMembersFromCache.iterator();
        while (it.hasNext()) {
            String strMemberName = memberName(it.next());
            linkedHashMap.put(strMemberName, resolve(obj, strMemberName));
        }
        return linkedHashMap.entrySet();
    }
}
