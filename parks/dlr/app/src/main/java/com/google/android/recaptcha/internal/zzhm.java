package com.google.android.recaptcha.internal;

import java.net.HttpURLConnection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzhm {

    @NotNull
    private final zzii zza;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzhm() {
        zzii zziiVar = null;
        this(zziiVar, 1, zziiVar);
    }

    @NotNull
    public final zzhl zza(@NotNull String str) throws zzcg {
        try {
            HttpURLConnection httpURLConnectionZza = this.zza.zza(str);
            httpURLConnectionZza.setRequestMethod("POST");
            httpURLConnectionZza.setDoOutput(true);
            httpURLConnectionZza.setRequestProperty("Content-Type", "application/x-protobuffer");
            return new zzhl(httpURLConnectionZza);
        } catch (zzcg e) {
            throw e;
        } catch (Exception e2) {
            throw new zzcg(zzce.zzc, zzcd.zzai, e2.getMessage(), null, 8, null);
        }
    }

    public /* synthetic */ zzhm(zzii zziiVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = new zzii();
    }
}
