package com.disney.wdpro.profile_ui.utils;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResidencyVerification.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "", "", "status", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "Companion", "SUCCESS", MMEConstants.ERROR, "CANCEL", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum ResidencyVerificationStatus {
    SUCCESS("Success"),
    ERROR(AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT),
    CANCEL(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.CANCEL);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String status;

    ResidencyVerificationStatus(String str) {
        this.status = str;
    }

    /* JADX INFO: compiled from: ResidencyVerification.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus$Companion;", "", "()V", "enumValue", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "str", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ResidencyVerificationStatus enumValue(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            String upperCase = str.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return ResidencyVerificationStatus.valueOf(upperCase);
        }
    }
}
