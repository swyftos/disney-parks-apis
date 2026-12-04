package jp.tokyodisneyresort.portalapp.utils;

import android.util.Log;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: GeneralUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\t\"\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000e\u0010\b\"\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"", "tag", "Lkotlin/Function0;", "Lza/G;", "runnable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "d", "(Ljava/lang/String;LKa/a;)Ljava/lang/Exception;", "", "errorCodes", "Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "b", "(Ljava/lang/String;[Ljava/lang/String;LKa/a;)Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "c", "", "a", "()Z", "isForeground", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class O {
    public static final boolean a() {
        return androidx.lifecycle.x.i.a().getLifecycle().b().b(androidx.lifecycle.h.b.d);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException */
    public static final ApiException b(String tag, String[] errorCodes, Ka.a<p079za.G> runnable) throws ApiException {
        C1346t.f(tag, "tag");
        C1346t.f(errorCodes, "errorCodes");
        C1346t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (Exception e) {
            Log.e(tag, e.getMessage(), e);
            if (e instanceof ApiException) {
                ApiException apiException = e;
                if (apiException.c((String[]) Arrays.copyOf(errorCodes, errorCodes.length))) {
                    return apiException;
                }
            }
            throw e;
        }
    }

    public static final Exception c(String tag, Ka.a<p079za.G> runnable) {
        C1346t.f(tag, "tag");
        C1346t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (Exception e) {
            Log.e(tag, e.getMessage(), e);
            return e;
        }
    }

    public static final Exception d(String tag, Ka.a<p079za.G> runnable) {
        C1346t.f(tag, "tag");
        C1346t.f(runnable, "runnable");
        try {
            runnable.invoke();
            return null;
        } catch (Exception e) {
            Log.e(tag, e.getMessage(), e);
            return e;
        }
    }
}
