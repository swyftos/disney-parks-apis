package com.disney.id.android.bridge;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.model.NewslettersResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityBridge.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult;", "", "flow", "", "<init>", "(Ljava/lang/String;)V", "getFlow", "()Ljava/lang/String;", "EmailVerificationSuccess", "LoginSuccess", "ProfileSuccess", "NewslettersSuccess", "ReauthSuccess", "RegisterSuccess", "Timeout", "UserCancelled", "Error", "Lcom/disney/id/android/bridge/FlowResult$EmailVerificationSuccess;", "Lcom/disney/id/android/bridge/FlowResult$Error;", "Lcom/disney/id/android/bridge/FlowResult$LoginSuccess;", "Lcom/disney/id/android/bridge/FlowResult$NewslettersSuccess;", "Lcom/disney/id/android/bridge/FlowResult$ProfileSuccess;", "Lcom/disney/id/android/bridge/FlowResult$ReauthSuccess;", "Lcom/disney/id/android/bridge/FlowResult$RegisterSuccess;", "Lcom/disney/id/android/bridge/FlowResult$Timeout;", "Lcom/disney/id/android/bridge/FlowResult$UserCancelled;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class FlowResult {
    public static final int $stable = 0;
    private final String flow;

    public /* synthetic */ FlowResult(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$EmailVerificationSuccess;", "Lcom/disney/id/android/bridge/FlowResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class EmailVerificationSuccess extends FlowResult {
        public static final int $stable = 0;
        public static final EmailVerificationSuccess INSTANCE = new EmailVerificationSuccess();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmailVerificationSuccess)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 402348975;
        }

        public String toString() {
            return "EmailVerificationSuccess";
        }

        private EmailVerificationSuccess() {
            super("email-verification", null);
        }
    }

    private FlowResult(String str) {
        this.flow = str;
    }

    public String getFlow() {
        return this.flow;
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$LoginSuccess;", "Lcom/disney/id/android/bridge/FlowResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class LoginSuccess extends FlowResult {
        public static final int $stable = 0;
        public static final LoginSuccess INSTANCE = new LoginSuccess();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginSuccess)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -270304163;
        }

        public String toString() {
            return "LoginSuccess";
        }

        private LoginSuccess() {
            super(BridgeResult.ID_FLOW, null);
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$ProfileSuccess;", "Lcom/disney/id/android/bridge/FlowResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class ProfileSuccess extends FlowResult {
        public static final int $stable = 0;
        public static final ProfileSuccess INSTANCE = new ProfileSuccess();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProfileSuccess)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1580328285;
        }

        public String toString() {
            return "ProfileSuccess";
        }

        private ProfileSuccess() {
            super("profile", null);
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$NewslettersSuccess;", "Lcom/disney/id/android/bridge/FlowResult;", BridgeResult.NEWSLETTERS, "Lcom/disney/id/android/model/NewslettersResult;", "<init>", "(Lcom/disney/id/android/model/NewslettersResult;)V", "getNewsletters", "()Lcom/disney/id/android/model/NewslettersResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class NewslettersSuccess extends FlowResult {
        public static final int $stable = 8;
        private final NewslettersResult newsletters;

        public static /* synthetic */ NewslettersSuccess copy$default(NewslettersSuccess newslettersSuccess, NewslettersResult newslettersResult, int i, Object obj) {
            if ((i & 1) != 0) {
                newslettersResult = newslettersSuccess.newsletters;
            }
            return newslettersSuccess.copy(newslettersResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NewslettersResult getNewsletters() {
            return this.newsletters;
        }

        public final NewslettersSuccess copy(NewslettersResult newsletters) {
            Intrinsics.checkNotNullParameter(newsletters, BridgeResult.NEWSLETTERS);
            return new NewslettersSuccess(newsletters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewslettersSuccess) && Intrinsics.areEqual(this.newsletters, ((NewslettersSuccess) other).newsletters);
        }

        public int hashCode() {
            return this.newsletters.hashCode();
        }

        public String toString() {
            return "NewslettersSuccess(newsletters=" + this.newsletters + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public NewslettersSuccess(NewslettersResult newslettersResult) {
            String str = BridgeResult.NEWSLETTERS;
            Intrinsics.checkNotNullParameter(newslettersResult, BridgeResult.NEWSLETTERS);
            super(str, null);
            this.newsletters = newslettersResult;
        }

        public final NewslettersResult getNewsletters() {
            return this.newsletters;
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$ReauthSuccess;", "Lcom/disney/id/android/bridge/FlowResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class ReauthSuccess extends FlowResult {
        public static final int $stable = 0;
        public static final ReauthSuccess INSTANCE = new ReauthSuccess();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReauthSuccess)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1677223301;
        }

        public String toString() {
            return "ReauthSuccess";
        }

        private ReauthSuccess() {
            super(BridgeResult.REAUTH, null);
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$RegisterSuccess;", "Lcom/disney/id/android/bridge/FlowResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class RegisterSuccess extends FlowResult {
        public static final int $stable = 0;
        public static final RegisterSuccess INSTANCE = new RegisterSuccess();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisterSuccess)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1713130749;
        }

        public String toString() {
            return "RegisterSuccess";
        }

        private RegisterSuccess() {
            super(BridgeResult.ID_FLOW, null);
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$Timeout;", "Lcom/disney/id/android/bridge/FlowResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Timeout extends FlowResult {
        public static final int $stable = 0;
        public static final Timeout INSTANCE = new Timeout();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Timeout)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 690457470;
        }

        public String toString() {
            return "Timeout";
        }

        private Timeout() {
            super("timeout", null);
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$UserCancelled;", "Lcom/disney/id/android/bridge/FlowResult;", "flow", "", "<init>", "(Ljava/lang/String;)V", "getFlow", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class UserCancelled extends FlowResult {
        public static final int $stable = 0;
        private final String flow;

        public static /* synthetic */ UserCancelled copy$default(UserCancelled userCancelled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userCancelled.flow;
            }
            return userCancelled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFlow() {
            return this.flow;
        }

        public final UserCancelled copy(String flow) {
            Intrinsics.checkNotNullParameter(flow, "flow");
            return new UserCancelled(flow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserCancelled) && Intrinsics.areEqual(this.flow, ((UserCancelled) other).flow);
        }

        public int hashCode() {
            return this.flow.hashCode();
        }

        public String toString() {
            return "UserCancelled(flow=" + this.flow + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserCancelled(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "flow");
            this.flow = str;
        }

        @Override // com.disney.id.android.bridge.FlowResult
        public String getFlow() {
            return this.flow;
        }
    }

    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/bridge/FlowResult$Error;", "Lcom/disney/id/android/bridge/FlowResult;", "code", "Lcom/disney/id/android/error/TelemetryErrorCode;", "category", "Lcom/disney/id/android/error/TelemetryErrorCategory;", Guest.DATA, "", "<init>", "(Lcom/disney/id/android/error/TelemetryErrorCode;Lcom/disney/id/android/error/TelemetryErrorCategory;Ljava/lang/String;)V", "getCode", "()Lcom/disney/id/android/error/TelemetryErrorCode;", "getCategory", "()Lcom/disney/id/android/error/TelemetryErrorCategory;", "getData", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Error extends FlowResult {
        public static final int $stable = 0;
        private final TelemetryErrorCategory category;
        private final TelemetryErrorCode code;
        private final String data;

        public static /* synthetic */ Error copy$default(Error error, TelemetryErrorCode telemetryErrorCode, TelemetryErrorCategory telemetryErrorCategory, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryErrorCode = error.code;
            }
            if ((i & 2) != 0) {
                telemetryErrorCategory = error.category;
            }
            if ((i & 4) != 0) {
                str = error.data;
            }
            return error.copy(telemetryErrorCode, telemetryErrorCategory, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryErrorCode getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TelemetryErrorCategory getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getData() {
            return this.data;
        }

        public final Error copy(TelemetryErrorCode code, TelemetryErrorCategory category, String data) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(category, "category");
            return new Error(code, category, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.code == error.code && this.category == error.category && Intrinsics.areEqual(this.data, error.data);
        }

        public int hashCode() {
            int iHashCode = ((this.code.hashCode() * 31) + this.category.hashCode()) * 31;
            String str = this.data;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Error(code=" + this.code + ", category=" + this.category + ", data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(TelemetryErrorCode telemetryErrorCode, TelemetryErrorCategory telemetryErrorCategory, String str) {
            super("error", null);
            Intrinsics.checkNotNullParameter(telemetryErrorCode, "code");
            Intrinsics.checkNotNullParameter(telemetryErrorCategory, "category");
            this.code = telemetryErrorCode;
            this.category = telemetryErrorCategory;
            this.data = str;
        }

        public /* synthetic */ Error(TelemetryErrorCode telemetryErrorCode, TelemetryErrorCategory telemetryErrorCategory, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(telemetryErrorCode, telemetryErrorCategory, (i & 4) != 0 ? null : str);
        }

        public final TelemetryErrorCategory getCategory() {
            return this.category;
        }

        public final TelemetryErrorCode getCode() {
            return this.code;
        }

        public final String getData() {
            return this.data;
        }
    }
}
