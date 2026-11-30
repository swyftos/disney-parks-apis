package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u001bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0012\u0010\t\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "", "guestId", "", "getGuestId", "()Ljava/lang/String;", "isSelected", "", "()Z", "isAccountHolder", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "getDisplayedText", "isCastIssuedPass", "admissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "getAdmissionType", "()Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "eligibilityState", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "getEligibilityState", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "segment", "getSegment", "OrionEligibilityState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyUIModel {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "", "<init>", "()V", "Eligible", "NotEligible", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState$Eligible;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState$NotEligible;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionEligibilityState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState$Eligible;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Eligible extends OrionEligibilityState {
            public static final int $stable = 8;

            @Nullable
            private final TextWithAccessibility message;

            /* JADX WARN: Illegal instructions before constructor call */
            public Eligible() {
                TextWithAccessibility textWithAccessibility = null;
                this(textWithAccessibility, 1, textWithAccessibility);
            }

            public static /* synthetic */ Eligible copy$default(Eligible eligible, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = eligible.message;
                }
                return eligible.copy(textWithAccessibility);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            public final Eligible copy(@Nullable TextWithAccessibility message) {
                return new Eligible(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Eligible) && Intrinsics.areEqual(this.message, ((Eligible) other).message);
            }

            @Nullable
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                TextWithAccessibility textWithAccessibility = this.message;
                if (textWithAccessibility == null) {
                    return 0;
                }
                return textWithAccessibility.hashCode();
            }

            @NotNull
            public String toString() {
                return "Eligible(message=" + this.message + ")";
            }

            public Eligible(@Nullable TextWithAccessibility textWithAccessibility) {
                super(null);
                this.message = textWithAccessibility;
            }

            public /* synthetic */ Eligible(TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : textWithAccessibility);
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState$NotEligible;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "notEligibleReason", "", "additionalReasonInfo", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getNotEligibleReason", "()Ljava/lang/String;", "getAdditionalReasonInfo", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NotEligible extends OrionEligibilityState {
            public static final int $stable = 8;

            @Nullable
            private final String additionalReasonInfo;

            @NotNull
            private final TextWithAccessibility message;

            @NotNull
            private final String notEligibleReason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotEligible(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @Nullable String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                Intrinsics.checkNotNullParameter(str, "notEligibleReason");
                this.message = textWithAccessibility;
                this.notEligibleReason = str;
                this.additionalReasonInfo = str2;
            }

            public static /* synthetic */ NotEligible copy$default(NotEligible notEligible, TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = notEligible.message;
                }
                if ((i & 2) != 0) {
                    str = notEligible.notEligibleReason;
                }
                if ((i & 4) != 0) {
                    str2 = notEligible.additionalReasonInfo;
                }
                return notEligible.copy(textWithAccessibility, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNotEligibleReason() {
                return this.notEligibleReason;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAdditionalReasonInfo() {
                return this.additionalReasonInfo;
            }

            @NotNull
            public final NotEligible copy(@NotNull TextWithAccessibility message, @NotNull String notEligibleReason, @Nullable String additionalReasonInfo) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(notEligibleReason, "notEligibleReason");
                return new NotEligible(message, notEligibleReason, additionalReasonInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotEligible)) {
                    return false;
                }
                NotEligible notEligible = (NotEligible) other;
                return Intrinsics.areEqual(this.message, notEligible.message) && Intrinsics.areEqual(this.notEligibleReason, notEligible.notEligibleReason) && Intrinsics.areEqual(this.additionalReasonInfo, notEligible.additionalReasonInfo);
            }

            @Nullable
            public final String getAdditionalReasonInfo() {
                return this.additionalReasonInfo;
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            public final String getNotEligibleReason() {
                return this.notEligibleReason;
            }

            public int hashCode() {
                int iHashCode = ((this.message.hashCode() * 31) + this.notEligibleReason.hashCode()) * 31;
                String str = this.additionalReasonInfo;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "NotEligible(message=" + this.message + ", notEligibleReason=" + this.notEligibleReason + ", additionalReasonInfo=" + this.additionalReasonInfo + ")";
            }
        }

        public /* synthetic */ OrionEligibilityState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionEligibilityState() {
        }
    }

    @Nullable
    OrionAdmissionType getAdmissionType();

    @NotNull
    String getDisplayedText();

    @NotNull
    OrionEligibilityState getEligibilityState();

    @NotNull
    String getGuestId();

    @NotNull
    MAAssetType getImageAssetType();

    @Nullable
    String getSegment();

    boolean isAccountHolder();

    boolean isCastIssuedPass();

    boolean isSelected();
}
