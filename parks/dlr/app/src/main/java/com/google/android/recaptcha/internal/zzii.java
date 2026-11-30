package com.google.android.recaptcha.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public final class zzii {

    @NotNull
    private final Lazy zza;

    public zzii() {
        int i = zzby.zza;
        this.zza = LazyKt.lazy(zzih.zza);
    }

    @NotNull
    public final HttpURLConnection zza(@NotNull String str) throws IOException, zzcg {
        if (!((zzig) this.zza.getValue()).zzb(str)) {
            throw new zzcg(zzce.zzc, zzcd.zzQ, null, null, 12, null);
        }
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }
}
