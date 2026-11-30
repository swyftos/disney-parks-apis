package com.disney.hkdlprofile.extension;

import android.content.Context;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, d2 = {"profileService", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "Landroid/content/Context;", "getLoginToken", "", "hkdlprofile_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProfileXKt {
    public static final String getLoginToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String portalToken = HKDLProfileUtils.getPortalToken(context);
        String portalToken2 = (portalToken == null || portalToken.length() == 0) ? "" : HKDLProfileUtils.getPortalToken(context);
        Intrinsics.checkNotNull(portalToken2);
        if (!StringsKt.isBlank(portalToken2)) {
            Intrinsics.checkNotNull(portalToken2);
            String strSubstring = portalToken2.substring(portalToken2.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (Intrinsics.areEqual(strSubstring, ";")) {
                Intrinsics.checkNotNull(portalToken2);
                portalToken2 = portalToken2.substring(0, portalToken2.length() - 1);
                Intrinsics.checkNotNullExpressionValue(portalToken2, "substring(...)");
            }
        }
        Intrinsics.checkNotNull(portalToken2);
        return portalToken2;
    }

    public static final ProfileApiService profileService(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider");
        return ((HKDLProfileUIComponentProvider) applicationContext).getHKDLProfileUiComponent().hkdlProfileAPIService();
    }
}
