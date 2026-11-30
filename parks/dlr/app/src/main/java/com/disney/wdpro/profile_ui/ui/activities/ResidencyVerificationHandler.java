package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationHandler;", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "activity", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "<init>", "(Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;)V", "getActivity", "()Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "onMessage", "", "commandName", "data", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class ResidencyVerificationHandler extends CallbackHandler<String> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String ERROR_CODE = "errorCode";

    @NotNull
    public static final String HOUSEHOLD_COUNT = "householdCount";
    public static final int HTTP_STATUS_CODE_BAD_GATEWAY = 502;
    public static final int HTTP_STATUS_CODE_FORBIDDEN = 403;
    public static final int HTTP_STATUS_CODE_GATEWAY_TIMEOUT = 504;
    public static final int HTTP_STATUS_CODE_INTERNAL_SERVER_ERROR = 500;
    public static final int HTTP_STATUS_CODE_NOT_FOUND = 404;

    @NotNull
    public static final String STATUS = "status";

    @NotNull
    public static final String SWID = "swid";

    @NotNull
    public static final String VALIDITY_END_DATE = "validityEndDate";

    @NotNull
    private final ResidencyVerificationActivity activity;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationHandler$Companion;", "", "<init>", "()V", "SWID", "", "STATUS", "ERROR_CODE", "HOUSEHOLD_COUNT", "VALIDITY_END_DATE", "HTTP_STATUS_CODE_FORBIDDEN", "", "HTTP_STATUS_CODE_NOT_FOUND", "HTTP_STATUS_CODE_INTERNAL_SERVER_ERROR", "HTTP_STATUS_CODE_BAD_GATEWAY", "HTTP_STATUS_CODE_GATEWAY_TIMEOUT", "jsonDataToResidencyVerificationResponse", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;", "data", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ResidencyVerificationResponse jsonDataToResidencyVerificationResponse(@NotNull String data) throws JSONException {
            Intrinsics.checkNotNullParameter(data, "data");
            JSONObject jSONObject = new JSONObject(StringsKt.replace$default(StringsKt.trim(data, new char[]{'\"'}), "\\", "", false, 4, (Object) null));
            String string = jSONObject.getString("swid");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ResidencyVerificationStatus.Companion companion = ResidencyVerificationStatus.INSTANCE;
            String string2 = jSONObject.getString("status");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return new ResidencyVerificationResponse(string, companion.enumValue(string2), jSONObject.optInt(ResidencyVerificationHandler.HOUSEHOLD_COUNT), jSONObject.optString(ResidencyVerificationHandler.VALIDITY_END_DATE, null), jSONObject.optString(ResidencyVerificationHandler.ERROR_CODE, null));
        }

        private Companion() {
        }
    }

    public ResidencyVerificationHandler(@NotNull ResidencyVerificationActivity residencyVerificationActivity) {
        Intrinsics.checkNotNullParameter(residencyVerificationActivity, "activity");
        this.activity = residencyVerificationActivity;
    }

    @NotNull
    public final ResidencyVerificationActivity getActivity() {
        return this.activity;
    }

    public void onMessage(@NotNull String commandName, @NotNull String data) {
        Intrinsics.checkNotNullParameter(commandName, "commandName");
        Intrinsics.checkNotNullParameter(data, "data");
        this.activity.handleResidencyVerificationResponse(INSTANCE.jsonDataToResidencyVerificationResponse(data));
    }
}
