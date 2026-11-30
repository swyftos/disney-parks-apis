package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.bridge.BridgeResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Identity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u001b\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/IdentityPage;", "", "flow", "", "loggedInRequirement", "Lcom/disney/id/android/LoggedInRequirement;", "<init>", "(Ljava/lang/String;Lcom/disney/id/android/LoggedInRequirement;)V", "getFlow", "()Ljava/lang/String;", "getLoggedInRequirement", "()Lcom/disney/id/android/LoggedInRequirement;", "EmailVerification", "IdentityFlow", "Newsletters", "Profile", "Reauth", "Lcom/disney/id/android/IdentityPage$EmailVerification;", "Lcom/disney/id/android/IdentityPage$IdentityFlow;", "Lcom/disney/id/android/IdentityPage$Newsletters;", "Lcom/disney/id/android/IdentityPage$Profile;", "Lcom/disney/id/android/IdentityPage$Reauth;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class IdentityPage {
    public static final int $stable = 0;
    private final String flow;
    private final LoggedInRequirement loggedInRequirement;

    public /* synthetic */ IdentityPage(String str, LoggedInRequirement loggedInRequirement, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, loggedInRequirement);
    }

    private IdentityPage(String str, LoggedInRequirement loggedInRequirement) {
        this.flow = str;
        this.loggedInRequirement = loggedInRequirement;
    }

    public final String getFlow() {
        return this.flow;
    }

    public /* synthetic */ IdentityPage(String str, LoggedInRequirement loggedInRequirement, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? LoggedInRequirement.EITHER : loggedInRequirement, null);
    }

    public final LoggedInRequirement getLoggedInRequirement() {
        return this.loggedInRequirement;
    }

    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$EmailVerification;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class EmailVerification extends IdentityPage {
        public static final int $stable = 0;
        public static final EmailVerification INSTANCE = new EmailVerification();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmailVerification)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -408345125;
        }

        public String toString() {
            return "EmailVerification";
        }

        private EmailVerification() {
            super("email-verification", LoggedInRequirement.LOGGED_IN, null);
        }
    }

    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$IdentityFlow;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class IdentityFlow extends IdentityPage {
        public static final int $stable = 0;
        public static final IdentityFlow INSTANCE = new IdentityFlow();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityFlow)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2074995336;
        }

        public String toString() {
            return "IdentityFlow";
        }

        private IdentityFlow() {
            super(BridgeResult.ID_FLOW, LoggedInRequirement.NOT_LOGGED_IN, null);
        }
    }

    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/IdentityPage$Newsletters;", "Lcom/disney/id/android/IdentityPage;", "promotionId", "", "<init>", "(Ljava/lang/String;)V", "getPromotionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Newsletters extends IdentityPage {
        public static final int $stable = 0;
        private final String promotionId;

        public static /* synthetic */ Newsletters copy$default(Newsletters newsletters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = newsletters.promotionId;
            }
            return newsletters.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPromotionId() {
            return this.promotionId;
        }

        public final Newsletters copy(String promotionId) {
            Intrinsics.checkNotNullParameter(promotionId, "promotionId");
            return new Newsletters(promotionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Newsletters) && Intrinsics.areEqual(this.promotionId, ((Newsletters) other).promotionId);
        }

        public int hashCode() {
            return this.promotionId.hashCode();
        }

        public String toString() {
            return "Newsletters(promotionId=" + this.promotionId + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Newsletters(String str) {
            Intrinsics.checkNotNullParameter(str, "promotionId");
            LoggedInRequirement loggedInRequirement = null;
            super(BridgeResult.NEWSLETTERS, loggedInRequirement, 2, loggedInRequirement);
            this.promotionId = str;
        }

        public final String getPromotionId() {
            return this.promotionId;
        }
    }

    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$Profile;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Profile extends IdentityPage {
        public static final int $stable = 0;
        public static final Profile INSTANCE = new Profile();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 746633389;
        }

        public String toString() {
            return "Profile";
        }

        private Profile() {
            super("profile", LoggedInRequirement.LOGGED_IN, null);
        }
    }

    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$Reauth;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Reauth extends IdentityPage {
        public static final int $stable = 0;
        public static final Reauth INSTANCE = new Reauth();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reauth)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -762348841;
        }

        public String toString() {
            return "Reauth";
        }

        private Reauth() {
            super(BridgeResult.REAUTH, LoggedInRequirement.LOGGED_IN, null);
        }
    }
}
