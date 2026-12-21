package com.go.disney.disneycruise.dcl_vga.util;

import android.content.Context;
import co.ujet.android.UjetErrorCode;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.vga.R$string;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/util/Utils;", "", "<init>", "()V", "", "isDebuggable", "()Z", "Landroid/content/Context;", "context", "", "getPartialCompanyKey", "(Landroid/content/Context;)Ljava/lang/String;", "getPartialCompanyUrl", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "getUjetErrorName", "(I)Ljava/lang/String;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class Utils {
    public static final Utils INSTANCE = new Utils();

    public final boolean isDebuggable() {
        return false;
    }

    private Utils() {
    }

    public final String getPartialCompanyKey(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R$string.vga_company_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.takeLast(string, 3);
    }

    public final String getPartialCompanyUrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R$string.vga_company_url);
        Intrinsics.checkNotNull(string);
        if (!StringsKt.contains$default(string, "://", false, 2, (Object) null)) {
            return "";
        }
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(StringsKt.substringAfter$default(string, "://", (String) null, 2, (Object) null), new String[]{"."}, false, 0, 6, (Object) null));
        return StringsKt.take(str != null ? str : "", 5);
    }

    public final String getUjetErrorName(int errorCode) {
        if (errorCode == UjetErrorCode.NETWORK_ERROR.getErrorCode()) {
            return "NETWORK_ERROR";
        }
        if (errorCode == UjetErrorCode.AUTHENTICATION_ERROR.getErrorCode()) {
            return "AUTHENTICATION_ERROR";
        }
        if (errorCode == UjetErrorCode.AUTHENTICATION_JWT_ERROR.getErrorCode()) {
            return "AUTHENTICATION_JWT_ERROR";
        }
        if (errorCode == UjetErrorCode.CHAT_LIBRARY_NOT_FOUND.getErrorCode()) {
            return "CHAT_LIBRARY_NOT_FOUND";
        }
        return "UNKNOWN:" + this;
    }
}
