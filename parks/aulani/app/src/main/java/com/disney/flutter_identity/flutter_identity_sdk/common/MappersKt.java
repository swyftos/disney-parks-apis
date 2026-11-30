package com.disney.flutter_identity.flutter_identity_sdk.common;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.APIResult;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.model.GuestResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mappers.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u001a,\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¨\u0006\n"}, d2 = {"getProfileMap", "", "", "profile", "Lcom/disney/id/android/APIResult;", "Lcom/disney/id/android/model/GuestResult;", "token", "Lcom/disney/id/android/core/token/Token;", "getSessionMap", "Lcom/disney/id/android/core/guest/Guest;", "flutter_identity_sdk_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MappersKt {
    public static final Map<String, ?> getProfileMap(APIResult<GuestResult> aPIResult, APIResult<Token> aPIResult2) {
        Guest guest;
        Intrinsics.checkNotNullParameter(aPIResult, "profile");
        Intrinsics.checkNotNullParameter(aPIResult2, "token");
        Pair[] pairArr = new Pair[3];
        GuestResult value = aPIResult.getValue();
        boolean z = false;
        pairArr[0] = TuplesKt.to("guest", (value == null || (guest = value.getGuest()) == null) ? null : ExtensionsKt.toMap(guest));
        Token value2 = aPIResult2.getValue();
        pairArr[1] = TuplesKt.to("token", value2 != null ? ExtensionsKt.toMap(value2) : null);
        GuestResult value3 = aPIResult.getValue();
        if (value3 != null && value3.getAccountCreated()) {
            z = true;
        }
        pairArr[2] = TuplesKt.to("accountCreated", Boolean.valueOf(z));
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> getSessionMap(APIResult<Guest> aPIResult, APIResult<Token> aPIResult2) {
        Intrinsics.checkNotNullParameter(aPIResult, "profile");
        Intrinsics.checkNotNullParameter(aPIResult2, "token");
        Pair[] pairArr = new Pair[2];
        Guest value = aPIResult.getValue();
        pairArr[0] = TuplesKt.to("guest", value != null ? ExtensionsKt.toMap(value) : null);
        Token value2 = aPIResult2.getValue();
        pairArr[1] = TuplesKt.to("token", value2 != null ? ExtensionsKt.toMap(value2) : null);
        return MapsKt.mapOf(pairArr);
    }
}
