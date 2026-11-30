package com.disney.hkdlcore.networks;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.bases.UDSErrorResponse;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlcore/networks/HKDLCoreApiErrorHelper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "T", "Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "response", C4Constants.LogDomain.DEFAULT, "pageName", "Lkotlin/Pair;", "getErrorTitleResAndDescriptionRes", "(Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;Ljava/lang/String;)Lkotlin/Pair;", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/hkdlcore/models/bases/UDSErrorResponse;", C4Constants.LogDomain.DEFAULT, "handleApiError", "(Landroidx/fragment/app/r;Lcom/disney/hkdlcore/models/bases/UDSErrorResponse;)V", "myActivity", "message", "showErrorDialog", "(Landroidx/fragment/app/r;Ljava/lang/String;)V", "title", "description", "(Landroidx/fragment/app/r;Ljava/lang/String;Ljava/lang/String;)V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCoreApiErrorHelper {
    public static final int $stable = 0;
    public static final HKDLCoreApiErrorHelper INSTANCE = new HKDLCoreApiErrorHelper();

    private HKDLCoreApiErrorHelper() {
    }

    public final <T> Pair<String, String> getErrorTitleResAndDescriptionRes(AkamaiUDSErrorResponse<T> response, String pageName) {
        Object obj;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            Result.Companion companion = Result.Companion;
            if (pageName != null) {
                Integer httpCode = response.getHttpCode();
                String errorCode = response.getErrorCode();
                Locale locale = Locale.ROOT;
                String lowerCase = errorCode.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = pageName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                str = httpCode + "_" + lowerCase + ".title." + lowerCase2 + ".text";
                Integer httpCode2 = response.getHttpCode();
                String lowerCase3 = response.getErrorCode().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = pageName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                str2 = httpCode2 + "_" + lowerCase3 + ".paragraph." + lowerCase4 + ".text";
            } else {
                str = "general_error.title.backend.text";
                str2 = "general_error.paragraph.backend.text";
            }
            obj = Result.constructor-impl(new Pair(str, str2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Pair<String, String> pair = (Pair) obj;
        return pair == null ? new Pair<>("general_error.title.backend.text", "general_error.paragraph.backend.text") : pair;
    }

    public final <T> void handleApiError(r activity, UDSErrorResponse<T> response) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(response, "response");
        Integer httpCode = response.getHttpCode();
        if (httpCode != null && httpCode.intValue() == 302) {
            showErrorDialog(activity, ViewKt.localize((Context) activity, "MAINTENANCE_MODE"));
            return;
        }
        if (httpCode == null || httpCode.intValue() != 401) {
            if (httpCode != null && httpCode.intValue() == 404) {
                showErrorDialog(activity, ViewKt.localize((Context) activity, "RESOURCE_NOT_FOUND"));
                return;
            }
            if (httpCode != null && httpCode.intValue() == 405) {
                showErrorDialog(activity, ViewKt.localize((Context) activity, "METHOD_NOT_ALLOWED"));
                return;
            } else if (httpCode != null && httpCode.intValue() == 500) {
                showErrorDialog(activity, ViewKt.localize((Context) activity, "RUNTIME_EXCEPTION"));
                return;
            } else {
                showErrorDialog(activity, ViewKt.localize((Context) activity, "RUNTIME_EXCEPTION"));
                return;
            }
        }
        String errorCode = response.getErrorCode();
        int iHashCode = errorCode.hashCode();
        if (iHashCode == -2024260512) {
            if (errorCode.equals(NetworkConstant.ERROR_DOWNSTREAM_AUTHORIZATION_FAILED)) {
                showErrorDialog(activity, ViewKt.localize((Context) activity, NetworkConstant.ERROR_DOWNSTREAM_AUTHORIZATION_FAILED));
            }
        } else if (iHashCode == -330094877) {
            if (errorCode.equals(NetworkConstant.ERROR_AUTHORIZATION_FAILED)) {
                showErrorDialog(activity, ViewKt.localize((Context) activity, NetworkConstant.ERROR_AUTHORIZATION_FAILED));
            }
        } else if (iHashCode == 1800184327 && errorCode.equals(NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED)) {
            showErrorDialog(activity, ViewKt.localize((Context) activity, NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED));
        }
    }

    public final void showErrorDialog(r myActivity, String message) {
        Intrinsics.checkNotNullParameter(myActivity, "myActivity");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            FragmentManager supportFragmentManager = myActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            new com.disney.wdpro.support.dialog.c.b(message, C4Constants.LogDomain.DEFAULT, myActivity).x().c(new ErrorBannerFragment.d() { // from class: com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper$showErrorDialog$errorBannerFragment$1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }
            }).e().showAllowingStateLoss(supportFragmentManager, "ERROR_BANNER_TAG");
        } catch (Throwable th) {
            th.getLocalizedMessage();
        }
    }

    public final void showErrorDialog(r activity, String title, String description) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        try {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(description, C4Constants.LogDomain.DEFAULT, activity);
            bVar.z(title);
            bVar.e().showAllowingStateLoss(supportFragmentManager, "ERROR_BANNER_TAG");
        } catch (Throwable th) {
            th.getLocalizedMessage();
        }
    }
}
