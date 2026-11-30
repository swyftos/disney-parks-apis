package com.disney.commerce.hkdlcommercelib.features.mypurchase.guest;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"getMemberId", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "memberId", "isMasked", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GuestQRCodeAdapterKt {
    public static final String getMemberId(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "memberId");
        String strLocalize = ViewKt.localize(context, "my_purchases_detail_qr_code_page_vid");
        if (!z) {
            return strLocalize + str;
        }
        try {
            return strLocalize + StringsKt.repeat("*", str.length() > 7 ? str.length() - 7 : 0) + StringsKt.removeRange(str, 0, str.length() - 4).toString();
        } catch (Exception unused) {
            return strLocalize + str;
        }
    }
}
