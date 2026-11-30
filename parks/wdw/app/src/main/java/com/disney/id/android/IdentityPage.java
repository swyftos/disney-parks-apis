package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.uxproxy.LaunchDSLFlow;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B#\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0006\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/IdentityPage;", C4Constants.LogDomain.DEFAULT, "dslFlowType", "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", UXProxyConstants.Telemetry.FLOW_KEY, C4Constants.LogDomain.DEFAULT, "loggedInRequirement", "Lcom/disney/id/android/LoggedInRequirement;", "<init>", "(Lcom/disney/id/android/uxproxy/LaunchDSLFlow;Ljava/lang/String;Lcom/disney/id/android/LoggedInRequirement;)V", "getDslFlowType", "()Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "getFlow", "()Ljava/lang/String;", "getLoggedInRequirement", "()Lcom/disney/id/android/LoggedInRequirement;", "EmailVerification", "IdentityFlow", "Newsletters", "Ppu", "Profile", "Reauth", "Lcom/disney/id/android/IdentityPage$EmailVerification;", "Lcom/disney/id/android/IdentityPage$IdentityFlow;", "Lcom/disney/id/android/IdentityPage$Newsletters;", "Lcom/disney/id/android/IdentityPage$Ppu;", "Lcom/disney/id/android/IdentityPage$Profile;", "Lcom/disney/id/android/IdentityPage$Reauth;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class IdentityPage {
    public static final int $stable = 0;

    @NotNull
    private final LaunchDSLFlow dslFlowType;

    @NotNull
    private final String flow;

    @NotNull
    private final LoggedInRequirement loggedInRequirement;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$EmailVerification;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class EmailVerification extends IdentityPage {
        public static final int $stable = 0;

        @NotNull
        public static final EmailVerification INSTANCE = new EmailVerification();

        private EmailVerification() {
            super(LaunchDSLFlow.EMAIL_VERIFICATION, "email-verification", LoggedInRequirement.LOGGED_IN, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof EmailVerification);
        }

        public int hashCode() {
            return -408345125;
        }

        @NotNull
        public String toString() {
            return "EmailVerification";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$IdentityFlow;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class IdentityFlow extends IdentityPage {
        public static final int $stable = 0;

        @NotNull
        public static final IdentityFlow INSTANCE = new IdentityFlow();

        private IdentityFlow() {
            super(LaunchDSLFlow.IDENTITY, BridgeResult.ID_FLOW, LoggedInRequirement.NOT_LOGGED_IN, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof IdentityFlow);
        }

        public int hashCode() {
            return 2074995336;
        }

        @NotNull
        public String toString() {
            return "IdentityFlow";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/IdentityPage$Newsletters;", "Lcom/disney/id/android/IdentityPage;", "promotionId", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getPromotionId", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Newsletters extends IdentityPage {
        public static final int $stable = 0;

        @NotNull
        private final String promotionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Newsletters(@NotNull String str) {
            super(LaunchDSLFlow.NEWSLETTERS, BridgeResult.NEWSLETTERS, null, 4, null);
            Intrinsics.checkNotNullParameter(str, "promotionId");
            this.promotionId = str;
        }

        public static /* synthetic */ Newsletters copy$default(Newsletters newsletters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = newsletters.promotionId;
            }
            return newsletters.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPromotionId() {
            return this.promotionId;
        }

        @NotNull
        public final Newsletters copy(@NotNull String promotionId) {
            Intrinsics.checkNotNullParameter(promotionId, "promotionId");
            return new Newsletters(promotionId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Newsletters) && Intrinsics.areEqual(this.promotionId, ((Newsletters) other).promotionId);
        }

        @NotNull
        public final String getPromotionId() {
            return this.promotionId;
        }

        public int hashCode() {
            return this.promotionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Newsletters(promotionId=" + this.promotionId + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$Ppu;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Ppu extends IdentityPage {
        public static final int $stable = 0;

        @NotNull
        public static final Ppu INSTANCE = new Ppu();

        private Ppu() {
            super(LaunchDSLFlow.PPU, BridgeResult.PPU, null, 4, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Ppu);
        }

        public int hashCode() {
            return -28572807;
        }

        @NotNull
        public String toString() {
            return "Ppu";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$Profile;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Profile extends IdentityPage {
        public static final int $stable = 0;

        @NotNull
        public static final Profile INSTANCE = new Profile();

        private Profile() {
            super(LaunchDSLFlow.PROFILE, "profile", LoggedInRequirement.LOGGED_IN, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Profile);
        }

        public int hashCode() {
            return 746633389;
        }

        @NotNull
        public String toString() {
            return "Profile";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/IdentityPage$Reauth;", "Lcom/disney/id/android/IdentityPage;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Reauth extends IdentityPage {
        public static final int $stable = 0;

        @NotNull
        public static final Reauth INSTANCE = new Reauth();

        private Reauth() {
            super(LaunchDSLFlow.REAUTH, BridgeResult.REAUTH, LoggedInRequirement.LOGGED_IN, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Reauth);
        }

        public int hashCode() {
            return -762348841;
        }

        @NotNull
        public String toString() {
            return "Reauth";
        }
    }

    public /* synthetic */ IdentityPage(LaunchDSLFlow launchDSLFlow, String str, LoggedInRequirement loggedInRequirement, DefaultConstructorMarker defaultConstructorMarker) {
        this(launchDSLFlow, str, loggedInRequirement);
    }

    @NotNull
    public final LaunchDSLFlow getDslFlowType() {
        return this.dslFlowType;
    }

    @NotNull
    public final String getFlow() {
        return this.flow;
    }

    @NotNull
    public final LoggedInRequirement getLoggedInRequirement() {
        return this.loggedInRequirement;
    }

    private IdentityPage(LaunchDSLFlow launchDSLFlow, String str, LoggedInRequirement loggedInRequirement) {
        this.dslFlowType = launchDSLFlow;
        this.flow = str;
        this.loggedInRequirement = loggedInRequirement;
    }

    public /* synthetic */ IdentityPage(LaunchDSLFlow launchDSLFlow, String str, LoggedInRequirement loggedInRequirement, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(launchDSLFlow, str, (i & 4) != 0 ? LoggedInRequirement.EITHER : loggedInRequirement, null);
    }
}
