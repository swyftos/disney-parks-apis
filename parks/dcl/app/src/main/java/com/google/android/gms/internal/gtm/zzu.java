package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@ShowFirstParty
public final class zzu extends com.google.android.gms.analytics.zzi<zzu> {
    private final Map<String, Object> zztc = new HashMap();

    public final String toString() {
        return com.google.android.gms.analytics.zzi.zza((Object) this.zztc);
    }

    public final void set(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        if (str != null && str.startsWith("&")) {
            str = str.substring(1);
        }
        Preconditions.checkNotEmpty(str, "Name can not be empty or \"&\"");
        this.zztc.put(str, str2);
    }

    public final Map<String, Object> zzbm() {
        return Collections.unmodifiableMap(this.zztc);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzu zzuVar = (zzu) zziVar;
        Preconditions.checkNotNull(zzuVar);
        zzuVar.zztc.putAll(this.zztc);
    }
}
