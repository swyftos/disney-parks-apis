package com.disney.wdpro.profile_ui.ui.activities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ResidencyVerificationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationHandler;", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", Guest.DATA, "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "activity", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "getActivity", "()Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class ResidencyVerificationHandler extends CallbackHandler<String> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ResidencyVerificationActivity activity;

    @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
    public void onMessage(String commandName, String data) {
        Intrinsics.checkNotNullParameter(commandName, "commandName");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        this.activity.handleResidencyVerificationResponse(INSTANCE.jsonDataToResidencyVerificationResponse(data));
    }

    /* JADX INFO: compiled from: ResidencyVerificationActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationHandler$Companion;", "", "()V", "ERROR_CODE", "", "HOUSEHOLD_COUNT", "HTTP_STATUS_CODE_BAD_GATEWAY", "", "HTTP_STATUS_CODE_FORBIDDEN", "HTTP_STATUS_CODE_GATEWAY_TIMEOUT", "HTTP_STATUS_CODE_INTERNAL_SERVER_ERROR", "HTTP_STATUS_CODE_NOT_FOUND", "STATUS", "SWID", "VALIDITY_END_DATE", "jsonDataToResidencyVerificationResponse", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;", Guest.DATA, "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ResidencyVerificationResponse jsonDataToResidencyVerificationResponse(String data) throws JSONException {
            Intrinsics.checkNotNullParameter(data, Guest.DATA);
            JSONObject jSONObject = new JSONObject(StringsKt.replace$default(StringsKt.trim(data, new char[]{'\"'}), "\\", "", false, 4, (Object) null));
            String string = jSONObject.getString("swid");
            Intrinsics.checkNotNullExpressionValue(string, "json.getString(SWID)");
            ResidencyVerificationStatus.Companion companion = ResidencyVerificationStatus.INSTANCE;
            String string2 = jSONObject.getString("status");
            Intrinsics.checkNotNullExpressionValue(string2, "json.getString(STATUS)");
            return new ResidencyVerificationResponse(string, companion.enumValue(string2), jSONObject.optInt("householdCount"), jSONObject.optString("validityEndDate", null), jSONObject.optString("errorCode", null));
        }
    }
}
