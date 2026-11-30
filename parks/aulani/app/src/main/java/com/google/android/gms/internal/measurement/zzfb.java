package com.google.android.gms.internal.measurement;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class zzfb<K, V> extends zzew<K, V> implements zzfg<K, V> {
    private final transient zzey<V> zza;

    zzfb(zzeu<K, zzey<V>> zzeuVar, int i, @NullableDecl Comparator<? super V> comparator) {
        super(zzeuVar, i);
        this.zza = comparator == null ? zzft.zza : zzfd.zza(comparator);
    }
}
