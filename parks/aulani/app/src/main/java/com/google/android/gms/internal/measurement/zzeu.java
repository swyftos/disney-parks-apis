package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class zzeu<K, V> implements Serializable, Map<K, V> {
    private static final Map.Entry<?, ?>[] zza = new Map.Entry[0];
    private transient zzey<Map.Entry<K, V>> zzb;
    private transient zzey<K> zzc;
    private transient zzer<V> zzd;

    zzeu() {
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    abstract zzey<Map.Entry<K, V>> zza();

    abstract zzey<K> zzb();

    abstract zzer<V> zzc();

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        return ((zzer) values()).contains(obj);
    }

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public int hashCode() {
        return zzfv.zza((zzey) entrySet());
    }

    public String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException(new StringBuilder(String.valueOf("size").length() + 40).append("size cannot be negative but was: ").append(size).toString());
        }
        StringBuilder sbAppend = new StringBuilder((int) Math.min(((long) size) << 3, 1073741824L)).append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sbAppend.append(", ");
            }
            sbAppend.append(entry.getKey()).append('=').append(entry.getValue());
            z = false;
        }
        return sbAppend.append('}').toString();
    }

    @Override // java.util.Map
    public /* synthetic */ Set entrySet() {
        zzey<Map.Entry<K, V>> zzeyVar = this.zzb;
        if (zzeyVar != null) {
            return zzeyVar;
        }
        zzey<Map.Entry<K, V>> zzeyVarZza = zza();
        this.zzb = zzeyVarZza;
        return zzeyVarZza;
    }

    @Override // java.util.Map
    public /* synthetic */ Collection values() {
        zzer<V> zzerVar = this.zzd;
        if (zzerVar != null) {
            return zzerVar;
        }
        zzer<V> zzerVarZzc = zzc();
        this.zzd = zzerVarZzc;
        return zzerVarZzc;
    }

    @Override // java.util.Map
    public /* synthetic */ Set keySet() {
        zzey<K> zzeyVar = this.zzc;
        if (zzeyVar != null) {
            return zzeyVar;
        }
        zzey<K> zzeyVarZzb = zzb();
        this.zzc = zzeyVarZzb;
        return zzeyVarZzb;
    }
}
