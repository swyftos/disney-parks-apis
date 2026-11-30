package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wf implements Map, Serializable {
    public static final wf g = new wf(null, new Object[0], 0);
    public transient lz5 a;
    public transient d96 b;
    public transient u5 c;
    public final transient int[] d;
    public final transient Object[] e;
    public final transient int f;

    public wf(int[] iArr, Object[] objArr, int i) {
        this.d = iArr;
        this.e = objArr;
        this.f = i;
    }

    public static wf b(Map map) {
        if ((map instanceof wf) && !(map instanceof SortedMap)) {
            return (wf) map;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        boolean z = setEntrySet instanceof Collection;
        we3 we3Var = new we3(z ? setEntrySet.size() : 4);
        if (z) {
            we3Var.c(setEntrySet.size());
        }
        for (Map.Entry entry : setEntrySet) {
            we3Var.b(entry.getKey(), entry.getValue());
        }
        return we3Var.a();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final xz3 entrySet() {
        lz5 lz5Var = this.a;
        if (lz5Var != null) {
            return lz5Var;
        }
        lz5 lz5Var2 = new lz5(this, this.e, this.f);
        this.a = lz5Var2;
        return lz5Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        u5 u5Var = this.c;
        if (u5Var == null) {
            u5Var = new u5(1, this.f, this.e);
            this.c = u5Var;
        }
        return u5Var.contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return iu4.a(this, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int[] iArr = this.d;
        Object[] objArr = this.e;
        int i = this.f;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return objArr[1];
            }
            return null;
        }
        if (iArr == null) {
            return null;
        }
        int length = iArr.length - 1;
        int iA = yx3.a(obj.hashCode());
        while (true) {
            int i2 = iA & length;
            int i3 = iArr[i2];
            if (i3 == -1) {
                return null;
            }
            if (objArr[i3].equals(obj)) {
                return objArr[i3 ^ 1];
            }
            iA = i2 + 1;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return ek5.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        d96 d96Var = this.b;
        if (d96Var != null) {
            return d96Var;
        }
        d96 d96Var2 = new d96(this, new u5(0, this.f, this.e));
        this.b = d96Var2;
        return d96Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f;
    }

    public final String toString() {
        int i = this.f;
        qr3.a(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
        sb.append('{');
        ee3 it = ((lz5) entrySet()).iterator();
        boolean z = true;
        while (true) {
            mk2 mk2Var = (mk2) it;
            if (!mk2Var.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) mk2Var.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        u5 u5Var = this.c;
        if (u5Var != null) {
            return u5Var;
        }
        u5 u5Var2 = new u5(1, this.f, this.e);
        this.c = u5Var2;
        return u5Var2;
    }
}
