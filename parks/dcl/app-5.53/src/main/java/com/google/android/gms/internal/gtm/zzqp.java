package com.google.android.gms.internal.gtm;

import com.google.protobuf.Extension;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class zzqp {
    private static volatile boolean zzaxh = false;
    private static volatile zzqp zzaxj;
    private final Map<zza, zzrc.zzd<?, ?>> zzaxl;
    private static final Class<?> zzaxi = zzop();
    static final zzqp zzaxk = new zzqp(true);

    private static Class<?> zzop() {
        return Extension.class;
    }

    static final class zza {
        private final int number;
        private final Object object;

        zza(Object obj, int i) {
            this.object = obj;
            this.number = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.object == zzaVar.object && this.number == zzaVar.number;
        }
    }

    public static zzqp zzoq() {
        return zzqo.zzon();
    }

    public static zzqp zzor() {
        zzqp zzqpVarZzoo;
        zzqp zzqpVar = zzaxj;
        if (zzqpVar != null) {
            return zzqpVar;
        }
        synchronized (zzqp.class) {
            try {
                zzqpVarZzoo = zzaxj;
                if (zzqpVarZzoo == null) {
                    zzqpVarZzoo = zzqo.zzoo();
                    zzaxj = zzqpVarZzoo;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzqpVarZzoo;
    }

    static zzqp zzoo() {
        return zzra.zzd(zzqp.class);
    }

    public final <ContainingType extends zzsk> zzrc.zzd<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzrc.zzd) this.zzaxl.get(new zza(containingtype, i));
    }

    zzqp() {
        this.zzaxl = new HashMap();
    }

    private zzqp(boolean z) {
        this.zzaxl = Collections.EMPTY_MAP;
    }
}
