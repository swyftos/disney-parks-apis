package com.disney.commerce.hkdlcommercelib.extensions;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"getLoginToken", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "Landroid/content/Context;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileXKt {
    public static final String getLoginToken(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        Context applicationContext = hKDLBaseViewModel.getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return getLoginToken(applicationContext);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String getLoginToken(Context context) throws NoWhenBranchMatchedException {
        String portalToken;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(context);
        if (Intrinsics.areEqual(boolIsLoggedIn, Boolean.TRUE)) {
            portalToken = HKDLProfileUtils.getPortalToken(context);
            Intrinsics.checkNotNullExpressionValue(portalToken, "getPortalToken(...)");
        } else {
            if (!Intrinsics.areEqual(boolIsLoggedIn, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            portalToken = C4Constants.LogDomain.DEFAULT;
        }
        if (portalToken.length() <= 0) {
            return portalToken;
        }
        String strSubstring = portalToken.substring(portalToken.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!Intrinsics.areEqual(strSubstring, ";")) {
            return portalToken;
        }
        String strSubstring2 = portalToken.substring(0, portalToken.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }
}
