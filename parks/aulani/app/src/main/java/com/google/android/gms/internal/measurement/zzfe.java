package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzfe {
    @NullableDecl
    public static <T> T zza(Iterator<? extends T> it, @NullableDecl T t) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }
}
