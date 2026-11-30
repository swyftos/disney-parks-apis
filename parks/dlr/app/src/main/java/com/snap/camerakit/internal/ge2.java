package com.snap.camerakit.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ge2 {
    public final HashMap a;
    public final g92 b = g92.a;

    public ge2(HashMap map) {
        this.a = map;
    }

    public final to0 a(np5 np5Var) {
        tf0 tf0Var;
        Type type = np5Var.b;
        Class cls = np5Var.a;
        if (this.a.get(type) != null) {
            throw new ClassCastException();
        }
        if (this.a.get(cls) != null) {
            throw new ClassCastException();
        }
        to0 mvVar = null;
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                this.b.a(declaredConstructor);
            }
            tf0Var = new tf0(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            tf0Var = null;
        }
        if (tf0Var != null) {
            return tf0Var;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                mvVar = new gq0();
            } else if (EnumSet.class.isAssignableFrom(cls)) {
                mvVar = new e01(type);
            } else if (Set.class.isAssignableFrom(cls)) {
                mvVar = new ca1();
            } else {
                mvVar = Queue.class.isAssignableFrom(cls) ? new ik1() : new eu1();
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                mvVar = new q42();
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                mvVar = new w0();
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                mvVar = new na();
            } else {
                mvVar = (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new np5(((ParameterizedType) type).getActualTypeArguments()[0]).a)) ? new mv() : new rk();
            }
        }
        return mvVar != null ? mvVar : new v50(cls, type);
    }

    public final String toString() {
        return this.a.toString();
    }
}
