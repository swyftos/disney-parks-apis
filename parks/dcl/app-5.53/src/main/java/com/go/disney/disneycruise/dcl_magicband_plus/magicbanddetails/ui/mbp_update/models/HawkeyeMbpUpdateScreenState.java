package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common.model.HawkeyeTextWithIcon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "", "<init>", "()V", "UpdateAvailable", "Loading", "ConnectionSuccessState", "UpdateInProgress", "Troubleshoot", "FindingBand", "UpdateSucceeded", "GeneralErrorState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$ConnectionSuccessState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$FindingBand;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$GeneralErrorState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$Loading;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$Troubleshoot;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateInProgress;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateSucceeded;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class HawkeyeMbpUpdateScreenState {
    public /* synthetic */ HawkeyeMbpUpdateScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeMbpUpdateScreenState() {
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable$ProblemInformation;", "problemInformation", "updateAvailableHeader", "mbpIdText", "releaseNotes", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "updateInformation", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "mainCtaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable$ProblemInformation;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable$ProblemInformation;", "getProblemInformation", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable$ProblemInformation;", "getUpdateAvailableHeader", "getMbpIdText", "getReleaseNotes", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMbpAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getUpdateInformation", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "getMainCtaText", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "ProblemInformation", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UpdateAvailable extends HawkeyeMbpUpdateScreenState {
        private final HawkeyeMbpUpdateMainCta mainCtaText;
        private final MAAssetType mbpAsset;
        private final TextWithAccessibility mbpIdText;
        private final ProblemInformation problemInformation;
        private final TextWithAccessibility releaseNotes;
        private final TextWithAccessibility screenTitle;
        private final TextWithAccessibility updateAvailableHeader;
        private final TextWithAccessibility updateInformation;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAvailable)) {
                return false;
            }
            UpdateAvailable updateAvailable = (UpdateAvailable) other;
            return Intrinsics.areEqual(this.screenTitle, updateAvailable.screenTitle) && Intrinsics.areEqual(this.problemInformation, updateAvailable.problemInformation) && Intrinsics.areEqual(this.updateAvailableHeader, updateAvailable.updateAvailableHeader) && Intrinsics.areEqual(this.mbpIdText, updateAvailable.mbpIdText) && Intrinsics.areEqual(this.releaseNotes, updateAvailable.releaseNotes) && Intrinsics.areEqual(this.mbpAsset, updateAvailable.mbpAsset) && Intrinsics.areEqual(this.updateInformation, updateAvailable.updateInformation) && Intrinsics.areEqual(this.mainCtaText, updateAvailable.mainCtaText);
        }

        public int hashCode() {
            int iHashCode = this.screenTitle.hashCode() * 31;
            ProblemInformation problemInformation = this.problemInformation;
            return ((((((((((((iHashCode + (problemInformation == null ? 0 : problemInformation.hashCode())) * 31) + this.updateAvailableHeader.hashCode()) * 31) + this.mbpIdText.hashCode()) * 31) + this.releaseNotes.hashCode()) * 31) + this.mbpAsset.hashCode()) * 31) + this.updateInformation.hashCode()) * 31) + this.mainCtaText.hashCode();
        }

        public String toString() {
            return "UpdateAvailable(screenTitle=" + this.screenTitle + ", problemInformation=" + this.problemInformation + ", updateAvailableHeader=" + this.updateAvailableHeader + ", mbpIdText=" + this.mbpIdText + ", releaseNotes=" + this.releaseNotes + ", mbpAsset=" + this.mbpAsset + ", updateInformation=" + this.updateInformation + ", mainCtaText=" + this.mainCtaText + ")";
        }

        public final ProblemInformation getProblemInformation() {
            return this.problemInformation;
        }

        public final TextWithAccessibility getUpdateAvailableHeader() {
            return this.updateAvailableHeader;
        }

        public final TextWithAccessibility getMbpIdText() {
            return this.mbpIdText;
        }

        public final TextWithAccessibility getReleaseNotes() {
            return this.releaseNotes;
        }

        public final MAAssetType getMbpAsset() {
            return this.mbpAsset;
        }

        public final TextWithAccessibility getUpdateInformation() {
            return this.updateInformation;
        }

        public final HawkeyeMbpUpdateMainCta getMainCtaText() {
            return this.mainCtaText;
        }

        /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable$ProblemInformation;", "", "", "isError", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "content", "<init>", "(ZLcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "getContent", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class ProblemInformation {
            private final HawkeyeTextWithIcon content;
            private final boolean isError;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProblemInformation)) {
                    return false;
                }
                ProblemInformation problemInformation = (ProblemInformation) other;
                return this.isError == problemInformation.isError && Intrinsics.areEqual(this.content, problemInformation.content);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.isError) * 31) + this.content.hashCode();
            }

            public String toString() {
                return "ProblemInformation(isError=" + this.isError + ", content=" + this.content + ")";
            }

            public ProblemInformation(boolean z, HawkeyeTextWithIcon hawkeyeTextWithIcon) {
                Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "content");
                this.isError = z;
                this.content = hawkeyeTextWithIcon;
            }

            /* JADX INFO: renamed from: isError, reason: from getter */
            public final boolean getIsError() {
                return this.isError;
            }

            public final HawkeyeTextWithIcon getContent() {
                return this.content;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateAvailable(TextWithAccessibility textWithAccessibility, ProblemInformation problemInformation, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility5, HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mbpIdText");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "releaseNotes");
            Intrinsics.checkNotNullParameter(mAAssetType, "mbpAsset");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "updateInformation");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateMainCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.problemInformation = problemInformation;
            this.updateAvailableHeader = textWithAccessibility2;
            this.mbpIdText = textWithAccessibility3;
            this.releaseNotes = textWithAccessibility4;
            this.mbpAsset = mAAssetType;
            this.updateInformation = textWithAccessibility5;
            this.mainCtaText = hawkeyeMbpUpdateMainCta;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$Loading;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Loading extends HawkeyeMbpUpdateScreenState {
        private final TextWithAccessibility screenTitle;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.areEqual(this.screenTitle, ((Loading) other).screenTitle);
        }

        public int hashCode() {
            return this.screenTitle.hashCode();
        }

        public String toString() {
            return "Loading(screenTitle=" + this.screenTitle + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            this.screenTitle = textWithAccessibility;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$ConnectionSuccessState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class ConnectionSuccessState extends HawkeyeMbpUpdateScreenState {
        private final TextWithAccessibility screenTitle;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConnectionSuccessState) && Intrinsics.areEqual(this.screenTitle, ((ConnectionSuccessState) other).screenTitle);
        }

        public int hashCode() {
            return this.screenTitle.hashCode();
        }

        public String toString() {
            return "ConnectionSuccessState(screenTitle=" + this.screenTitle + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionSuccessState(TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            this.screenTitle = textWithAccessibility;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b,\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateInProgress;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "problemInformation", "updateAvailableHeader", "mbpIdText", "releaseNotes", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "loadingStage", "estimatedTimeText", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "mainCtaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "getProblemInformation", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "getUpdateAvailableHeader", "getMbpIdText", "getReleaseNotes", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMbpAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "getLoadingStage", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "getEstimatedTimeText", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "getMainCtaText", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UpdateInProgress extends HawkeyeMbpUpdateScreenState {
        private final TextWithAccessibility estimatedTimeText;
        private final HawkeyeLoadingStage loadingStage;
        private final HawkeyeMbpUpdateMainCta mainCtaText;
        private final MAAssetType mbpAsset;
        private final TextWithAccessibility mbpIdText;
        private final HawkeyeTextWithIcon problemInformation;
        private final TextWithAccessibility releaseNotes;
        private final TextWithAccessibility screenTitle;
        private final TextWithAccessibility updateAvailableHeader;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateInProgress)) {
                return false;
            }
            UpdateInProgress updateInProgress = (UpdateInProgress) other;
            return Intrinsics.areEqual(this.screenTitle, updateInProgress.screenTitle) && Intrinsics.areEqual(this.problemInformation, updateInProgress.problemInformation) && Intrinsics.areEqual(this.updateAvailableHeader, updateInProgress.updateAvailableHeader) && Intrinsics.areEqual(this.mbpIdText, updateInProgress.mbpIdText) && Intrinsics.areEqual(this.releaseNotes, updateInProgress.releaseNotes) && Intrinsics.areEqual(this.mbpAsset, updateInProgress.mbpAsset) && Intrinsics.areEqual(this.loadingStage, updateInProgress.loadingStage) && Intrinsics.areEqual(this.estimatedTimeText, updateInProgress.estimatedTimeText) && Intrinsics.areEqual(this.mainCtaText, updateInProgress.mainCtaText);
        }

        public int hashCode() {
            int iHashCode = this.screenTitle.hashCode() * 31;
            HawkeyeTextWithIcon hawkeyeTextWithIcon = this.problemInformation;
            return ((((((((((((((iHashCode + (hawkeyeTextWithIcon == null ? 0 : hawkeyeTextWithIcon.hashCode())) * 31) + this.updateAvailableHeader.hashCode()) * 31) + this.mbpIdText.hashCode()) * 31) + this.releaseNotes.hashCode()) * 31) + this.mbpAsset.hashCode()) * 31) + this.loadingStage.hashCode()) * 31) + this.estimatedTimeText.hashCode()) * 31) + this.mainCtaText.hashCode();
        }

        public String toString() {
            return "UpdateInProgress(screenTitle=" + this.screenTitle + ", problemInformation=" + this.problemInformation + ", updateAvailableHeader=" + this.updateAvailableHeader + ", mbpIdText=" + this.mbpIdText + ", releaseNotes=" + this.releaseNotes + ", mbpAsset=" + this.mbpAsset + ", loadingStage=" + this.loadingStage + ", estimatedTimeText=" + this.estimatedTimeText + ", mainCtaText=" + this.mainCtaText + ")";
        }

        public final HawkeyeTextWithIcon getProblemInformation() {
            return this.problemInformation;
        }

        public final TextWithAccessibility getUpdateAvailableHeader() {
            return this.updateAvailableHeader;
        }

        public final TextWithAccessibility getMbpIdText() {
            return this.mbpIdText;
        }

        public final TextWithAccessibility getReleaseNotes() {
            return this.releaseNotes;
        }

        public final MAAssetType getMbpAsset() {
            return this.mbpAsset;
        }

        public final HawkeyeLoadingStage getLoadingStage() {
            return this.loadingStage;
        }

        public final TextWithAccessibility getEstimatedTimeText() {
            return this.estimatedTimeText;
        }

        public final HawkeyeMbpUpdateMainCta getMainCtaText() {
            return this.mainCtaText;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateInProgress(TextWithAccessibility textWithAccessibility, HawkeyeTextWithIcon hawkeyeTextWithIcon, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, MAAssetType mAAssetType, HawkeyeLoadingStage hawkeyeLoadingStage, TextWithAccessibility textWithAccessibility5, HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mbpIdText");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "releaseNotes");
            Intrinsics.checkNotNullParameter(mAAssetType, "mbpAsset");
            Intrinsics.checkNotNullParameter(hawkeyeLoadingStage, "loadingStage");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "estimatedTimeText");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateMainCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.problemInformation = hawkeyeTextWithIcon;
            this.updateAvailableHeader = textWithAccessibility2;
            this.mbpIdText = textWithAccessibility3;
            this.releaseNotes = textWithAccessibility4;
            this.mbpAsset = mAAssetType;
            this.loadingStage = hawkeyeLoadingStage;
            this.estimatedTimeText = textWithAccessibility5;
            this.mainCtaText = hawkeyeMbpUpdateMainCta;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$Troubleshoot;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "errorMessage", "", "bullets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "mainCtaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Ljava/util/List;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "getErrorMessage", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "Ljava/util/List;", "getBullets", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "getMainCtaText", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Troubleshoot extends HawkeyeMbpUpdateScreenState {
        private final List<TextWithAccessibility> bullets;
        private final HawkeyeTextWithIcon errorMessage;
        private final HawkeyeMbpUpdateMainCta mainCtaText;
        private final TextWithAccessibility screenTitle;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Troubleshoot)) {
                return false;
            }
            Troubleshoot troubleshoot = (Troubleshoot) other;
            return Intrinsics.areEqual(this.screenTitle, troubleshoot.screenTitle) && Intrinsics.areEqual(this.errorMessage, troubleshoot.errorMessage) && Intrinsics.areEqual(this.bullets, troubleshoot.bullets) && Intrinsics.areEqual(this.mainCtaText, troubleshoot.mainCtaText);
        }

        public int hashCode() {
            return (((((this.screenTitle.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.bullets.hashCode()) * 31) + this.mainCtaText.hashCode();
        }

        public String toString() {
            return "Troubleshoot(screenTitle=" + this.screenTitle + ", errorMessage=" + this.errorMessage + ", bullets=" + this.bullets + ", mainCtaText=" + this.mainCtaText + ")";
        }

        public final HawkeyeTextWithIcon getErrorMessage() {
            return this.errorMessage;
        }

        public final List<TextWithAccessibility> getBullets() {
            return this.bullets;
        }

        public final HawkeyeMbpUpdateMainCta getMainCtaText() {
            return this.mainCtaText;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Troubleshoot(TextWithAccessibility textWithAccessibility, HawkeyeTextWithIcon hawkeyeTextWithIcon, List<TextWithAccessibility> list, HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "errorMessage");
            Intrinsics.checkNotNullParameter(list, "bullets");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateMainCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.errorMessage = hawkeyeTextWithIcon;
            this.bullets = list;
            this.mainCtaText = hawkeyeMbpUpdateMainCta;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$FindingBand;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "loaderText", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "mainCtaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "getMainCtaText", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class FindingBand extends HawkeyeMbpUpdateScreenState {
        private final TextWithAccessibility loaderText;
        private final HawkeyeMbpUpdateMainCta mainCtaText;
        private final TextWithAccessibility screenTitle;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FindingBand)) {
                return false;
            }
            FindingBand findingBand = (FindingBand) other;
            return Intrinsics.areEqual(this.screenTitle, findingBand.screenTitle) && Intrinsics.areEqual(this.loaderText, findingBand.loaderText) && Intrinsics.areEqual(this.mainCtaText, findingBand.mainCtaText);
        }

        public int hashCode() {
            return (((this.screenTitle.hashCode() * 31) + this.loaderText.hashCode()) * 31) + this.mainCtaText.hashCode();
        }

        public String toString() {
            return "FindingBand(screenTitle=" + this.screenTitle + ", loaderText=" + this.loaderText + ", mainCtaText=" + this.mainCtaText + ")";
        }

        public final TextWithAccessibility getLoaderText() {
            return this.loaderText;
        }

        public final HawkeyeMbpUpdateMainCta getMainCtaText() {
            return this.mainCtaText;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindingBand(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateMainCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.loaderText = textWithAccessibility2;
            this.mainCtaText = hawkeyeMbpUpdateMainCta;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateSucceeded;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "bandUpToDateHeader", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "updateCompleteAsset", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "loadingStage", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "mainCtaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBandUpToDateHeader", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getUpdateCompleteAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "getLoadingStage", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "getMainCtaText", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UpdateSucceeded extends HawkeyeMbpUpdateScreenState {
        private final TextWithAccessibility bandUpToDateHeader;
        private final HawkeyeLoadingStage loadingStage;
        private final HawkeyeMbpUpdateMainCta mainCtaText;
        private final TextWithAccessibility screenTitle;
        private final MAAssetType.MALottieAsset updateCompleteAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateSucceeded)) {
                return false;
            }
            UpdateSucceeded updateSucceeded = (UpdateSucceeded) other;
            return Intrinsics.areEqual(this.screenTitle, updateSucceeded.screenTitle) && Intrinsics.areEqual(this.bandUpToDateHeader, updateSucceeded.bandUpToDateHeader) && Intrinsics.areEqual(this.updateCompleteAsset, updateSucceeded.updateCompleteAsset) && Intrinsics.areEqual(this.loadingStage, updateSucceeded.loadingStage) && Intrinsics.areEqual(this.mainCtaText, updateSucceeded.mainCtaText);
        }

        public int hashCode() {
            return (((((((this.screenTitle.hashCode() * 31) + this.bandUpToDateHeader.hashCode()) * 31) + this.updateCompleteAsset.hashCode()) * 31) + this.loadingStage.hashCode()) * 31) + this.mainCtaText.hashCode();
        }

        public String toString() {
            return "UpdateSucceeded(screenTitle=" + this.screenTitle + ", bandUpToDateHeader=" + this.bandUpToDateHeader + ", updateCompleteAsset=" + this.updateCompleteAsset + ", loadingStage=" + this.loadingStage + ", mainCtaText=" + this.mainCtaText + ")";
        }

        public final TextWithAccessibility getBandUpToDateHeader() {
            return this.bandUpToDateHeader;
        }

        public final MAAssetType.MALottieAsset getUpdateCompleteAsset() {
            return this.updateCompleteAsset;
        }

        public final HawkeyeLoadingStage getLoadingStage() {
            return this.loadingStage;
        }

        public final HawkeyeMbpUpdateMainCta getMainCtaText() {
            return this.mainCtaText;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSucceeded(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType.MALottieAsset mALottieAsset, HawkeyeLoadingStage hawkeyeLoadingStage, HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "bandUpToDateHeader");
            Intrinsics.checkNotNullParameter(mALottieAsset, "updateCompleteAsset");
            Intrinsics.checkNotNullParameter(hawkeyeLoadingStage, "loadingStage");
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateMainCta, "mainCtaText");
            this.screenTitle = textWithAccessibility;
            this.bandUpToDateHeader = textWithAccessibility2;
            this.updateCompleteAsset = mALottieAsset;
            this.loadingStage = hawkeyeLoadingStage;
            this.mainCtaText = hawkeyeMbpUpdateMainCta;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$GeneralErrorState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "getBannerConfig", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class GeneralErrorState extends HawkeyeMbpUpdateScreenState {
        private final MABannerConfig bannerConfig;
        private final TextWithAccessibility screenTitle;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeneralErrorState)) {
                return false;
            }
            GeneralErrorState generalErrorState = (GeneralErrorState) other;
            return Intrinsics.areEqual(this.screenTitle, generalErrorState.screenTitle) && Intrinsics.areEqual(this.bannerConfig, generalErrorState.bannerConfig);
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.bannerConfig.hashCode();
        }

        public String toString() {
            return "GeneralErrorState(screenTitle=" + this.screenTitle + ", bannerConfig=" + this.bannerConfig + ")";
        }

        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeneralErrorState(TextWithAccessibility textWithAccessibility, MABannerConfig mABannerConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
            this.screenTitle = textWithAccessibility;
            this.bannerConfig = mABannerConfig;
        }
    }
}
