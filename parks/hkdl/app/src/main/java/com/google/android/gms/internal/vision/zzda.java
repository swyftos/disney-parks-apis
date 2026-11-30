package com.google.android.gms.internal.vision;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzda {
    private static final Logger zza = Logger.getLogger(zzda.class.getName());
    private static final zzdb zzb = new zza();

    private static final class zza {
        private zza() {
        }
    }

    private zzda() {
    }

    static String zza(@NullableDecl String str) {
        return str == null ? C4Constants.LogDomain.DEFAULT : str;
    }
}
