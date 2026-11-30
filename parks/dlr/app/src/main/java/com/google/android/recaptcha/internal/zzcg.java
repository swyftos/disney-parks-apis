package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaErrorCode;
import com.google.android.recaptcha.RecaptchaException;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzcg extends Exception {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final Map zzb;

    @NotNull
    private final zzce zzc;

    @NotNull
    private final zzcd zzd;

    @Nullable
    private final String zze;

    @Nullable
    private final Exception zzf;

    @NotNull
    private final Map zzg;

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Pair pair = TuplesKt.to(zzzk.JS_NETWORK_ERROR, new zzcg(zzce.zzc, zzcd.zzd, null, null, 12, defaultConstructorMarker));
        zzzk zzzkVar = zzzk.JS_INTERNAL_ERROR;
        zzce zzceVar = zzce.zzb;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        Pair pair2 = TuplesKt.to(zzzkVar, new zzcg(zzceVar, zzcd.zzc, null, defaultConstructorMarker, 12, defaultConstructorMarker2));
        int i = 12;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        String str = null;
        Pair pair3 = TuplesKt.to(zzzk.JS_INVALID_SITE_KEY, new zzcg(zzce.zzd, zzcd.zze, str, defaultConstructorMarker2, i, defaultConstructorMarker3));
        Pair pair4 = TuplesKt.to(zzzk.JS_INVALID_SITE_KEY_TYPE, new zzcg(zzce.zze, zzcd.zzf, str, defaultConstructorMarker2, i, defaultConstructorMarker3));
        Exception exc = null;
        zzb = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(zzzk.JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED, new zzcg(zzce.zzf, zzcd.zzg, defaultConstructorMarker2, exc, 12, null)), TuplesKt.to(zzzk.JS_INVALID_ACTION, new zzcg(zzce.zzg, zzcd.zzh, null, null, 12, null)), TuplesKt.to(zzzk.JS_PROGRAM_ERROR, new zzcg(zzceVar, zzcd.zzj, null, null, 12, exc))});
    }

    public zzcg(@NotNull zzce zzceVar, @NotNull zzcd zzcdVar, @Nullable String str, @Nullable Exception exc) {
        this.zzc = zzceVar;
        this.zzd = zzcdVar;
        this.zze = str;
        this.zzf = exc;
        zzce zzceVar2 = zzce.zzc;
        RecaptchaErrorCode recaptchaErrorCode = RecaptchaErrorCode.NETWORK_ERROR;
        this.zzg = MapsKt.mapOf(new Pair[]{TuplesKt.to(zzceVar2, new RecaptchaException(recaptchaErrorCode, null, 2, null)), TuplesKt.to(zzce.zzh, new RecaptchaException(recaptchaErrorCode, null, 2, null)), TuplesKt.to(zzce.zzi, new RecaptchaException(recaptchaErrorCode, null, 2, null)), TuplesKt.to(zzce.zzd, new RecaptchaException(RecaptchaErrorCode.INVALID_SITEKEY, null, 2, null)), TuplesKt.to(zzce.zze, new RecaptchaException(RecaptchaErrorCode.INVALID_KEYTYPE, null, 2, null)), TuplesKt.to(zzce.zzf, new RecaptchaException(RecaptchaErrorCode.INVALID_PACKAGE_NAME, null, 2, null)), TuplesKt.to(zzce.zzg, new RecaptchaException(RecaptchaErrorCode.INVALID_ACTION, null, 2, null)), TuplesKt.to(zzce.zzb, new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null)), TuplesKt.to(zzce.zzj, new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null))});
    }

    @Override // java.lang.Throwable
    public final /* synthetic */ Throwable getCause() {
        return this.zzf;
    }

    @NotNull
    public final zzcd zza() {
        return this.zzd;
    }

    @NotNull
    public final zzce zzb() {
        return this.zzc;
    }

    @NotNull
    public final RecaptchaException zzc() {
        zzcd zzcdVar = this.zzd;
        if (Intrinsics.areEqual(zzcdVar, zzcd.zzI)) {
            return new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null);
        }
        if (Intrinsics.areEqual(zzcdVar, zzcd.zzao)) {
            return new RecaptchaException(RecaptchaErrorCode.NO_NETWORK_FOUND, null, 2, null);
        }
        RecaptchaException recaptchaException = (RecaptchaException) this.zzg.get(this.zzc);
        return recaptchaException == null ? new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null) : recaptchaException;
    }

    @Nullable
    public final String zzd() {
        return this.zze;
    }

    public /* synthetic */ zzcg(zzce zzceVar, zzcd zzcdVar, String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(zzceVar, zzcdVar, (i & 4) != 0 ? null : str, null);
    }
}
