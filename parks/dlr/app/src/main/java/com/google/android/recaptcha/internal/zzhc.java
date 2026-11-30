package com.google.android.recaptcha.internal;

import android.net.TrafficStats;
import android.webkit.URLUtil;
import com.google.android.gms.maps.model.PinConfig;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.android.gms.vision.face.Contour;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public final class zzhc implements zzha {

    @NotNull
    private final Lazy zza;

    public zzhc() {
        int i = zzby.zza;
        this.zza = LazyKt.lazy(zzhb.zza);
    }

    private static final void zzb(byte[] bArr) {
        for (zzwn zzwnVar : zzwq.zzk(bArr).zzl()) {
            String str = "INIT_TOTAL";
            List listListOf = CollectionsKt.listOf(new String[]{"INIT_TOTAL", "EXECUTE_TOTAL"});
            switch (zzwnVar.zzaa()) {
                case 2:
                    str = "UNKNOWN";
                    break;
                case 3:
                    str = "INIT_NATIVE";
                    break;
                case 4:
                    str = "INIT_NETWORK";
                    break;
                case 5:
                    str = "INIT_JS";
                    break;
                case 6:
                    break;
                case 7:
                    str = "EXECUTE_NATIVE";
                    break;
                case 8:
                    str = "EXECUTE_JS";
                    break;
                case 9:
                    str = "EXECUTE_TOTAL";
                    break;
                case 10:
                    str = "CHALLENGE_ACCOUNT_NATIVE";
                    break;
                case 11:
                    str = "CHALLENGE_ACCOUNT_JS";
                    break;
                case 12:
                    str = "CHALLENGE_ACCOUNT_TOTAL";
                    break;
                case Contour.NOSE_BOTTOM /* 13 */:
                    str = "VERIFY_PIN_NATIVE";
                    break;
                case Contour.LEFT_CHEEK /* 14 */:
                    str = "VERIFY_PIN_JS";
                    break;
                case Contour.RIGHT_CHEEK /* 15 */:
                    str = "VERIFY_PIN_TOTAL";
                    break;
                case Barcode.DATA_MATRIX /* 16 */:
                    str = "RUN_PROGRAM";
                    break;
                case 17:
                    str = "FETCH_ALLOWLIST";
                    break;
                case 18:
                    str = "JS_LOAD";
                    break;
                case 19:
                    str = "WEB_VIEW_RELOAD_JS";
                    break;
                case 20:
                    str = "INIT_NETWORK_MRI_ACTION";
                    break;
                case 21:
                    str = "INIT_DOWNLOAD_JS";
                    break;
                case 22:
                    str = "VALIDATE_INPUT";
                    break;
                case 23:
                    str = "DOWNLOAD_JS";
                    break;
                case 24:
                    str = "SAVE_CACHE_JS";
                    break;
                case 25:
                    str = "LOAD_CACHE_JS";
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    str = "LOAD_WEBVIEW";
                    break;
                case 27:
                    str = "COLLECT_SIGNALS";
                    break;
                case 28:
                    str = "FETCH_TOKEN";
                    break;
                case 29:
                    str = "POST_EXECUTE";
                    break;
                case 30:
                    str = "SIGNAL_MANAGER_INITIALIZATION";
                    break;
                case 31:
                    str = "SIGNAL_MANAGER_COLLECT_SIGNALS";
                    break;
                case Barcode.EAN_13 /* 32 */:
                    str = "WEBVIEW_ENGINE_INITIALIATION";
                    break;
                case 33:
                    str = "WEBVIEW_ENGINE_SIGNAL_COLLECTION";
                    break;
                case 34:
                    str = "NATIVE_ENGINE_INITIALIZATION";
                    break;
                case 35:
                    str = "NATIVE_ENGINE_SIGNAL_COLLECTION";
                    break;
                case 36:
                    str = "NATIVE_SIGNAL_INITIALIZATION";
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    str = "NATIVE_SIGNAL_COLLECTION";
                    break;
                case 38:
                    str = "PIA_WARMUP";
                    break;
                case 39:
                    str = "GMSCORE_ENGINE_INITIALIZATION";
                    break;
                case 40:
                    str = "GMSCORE_ENGINE_SIGNAL_COLLECTION";
                    break;
                case 41:
                    str = "INIT_ATTEMPT";
                    break;
                case 42:
                    str = "WEBVIEW_INITIALIZATION";
                    break;
                case 43:
                    str = "ORCAS_ENGINE_INITIALIZATION";
                    break;
                case 44:
                    str = "ORCAS_ENGINE_SIGNAL_COLLECTION";
                    break;
                case 45:
                    str = "INIT_CLIENT_REUSE";
                    break;
                case 46:
                    str = "ORCAS_SIGNAL_COLLECTION";
                    break;
                case 47:
                    str = "ORCAS_SIGNAL_INITIALIZATION";
                    break;
                case 48:
                    str = "FETCH_TOKEN_ATTEMPT";
                    break;
                case 49:
                    str = "ORCAS_FETCH_VERIFICATION_KEY";
                    break;
                case 50:
                    str = "ORCAS_VALIDATE_SIGNATURE";
                    break;
                default:
                    str = "UNRECOGNIZED";
                    break;
            }
            if (listListOf.contains(str) && zzwnVar.zzY()) {
                zzwnVar.zzN();
                zzwnVar.zzO();
                zzwnVar.zzaa();
                zzwnVar.zzi().zzk();
                zzwnVar.zzi().zzf();
                zzwnVar.zzab();
            } else {
                zzwnVar.zzN();
                zzwnVar.zzO();
                zzwnVar.zzaa();
                zzwnVar.zzab();
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzha
    public final boolean zza(@NotNull byte[] bArr) {
        HttpURLConnection httpURLConnection;
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
            zzb(bArr);
            String strZzc = ((zzcy) this.zza.getValue()).zzc();
            if (URLUtil.isHttpUrl(strZzc)) {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(strZzc).openConnection());
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } else {
                if (!URLUtil.isHttpsUrl(strZzc)) {
                    throw new MalformedURLException("Recaptcha server url only allows using Http or Https.");
                }
                URLConnection uRLConnectionOpenConnection2 = URLConnectionInstrumentation.openConnection(new URL(strZzc).openConnection());
                Intrinsics.checkNotNull(uRLConnectionOpenConnection2, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                httpURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection2;
            }
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-protobuffer");
            httpURLConnection.connect();
            httpURLConnection.getOutputStream().write(bArr);
            return httpURLConnection.getResponseCode() == 200;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }
}
