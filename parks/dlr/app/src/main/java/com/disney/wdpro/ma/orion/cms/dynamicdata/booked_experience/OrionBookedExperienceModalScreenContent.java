package com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001BB\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jµ\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001a¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "", "operationalDateToday", "", "getDetailsILL", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;", "getDetailsFlex", "modifyPlanFlex", "getDetailsVQ", "cancelPlan", "bookForAnotherGuest", "viewMyDayILL", "viewMyDayFlex", "viewMyDayVQ", "purchaseForAnotherGuest", "leaveQueue", "joinForAnotherGuest", "geniePlusNotCurrentlyOffered", "lightningLaneNotCurrentlyOffered", "virtualQueueNotAcceptingGuests", "redeem", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;)V", "getOperationalDateToday", "()Ljava/lang/String;", "getGetDetailsILL", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;", "getGetDetailsFlex", "getModifyPlanFlex", "getGetDetailsVQ", "getCancelPlan", "getBookForAnotherGuest", "getViewMyDayILL", "getViewMyDayFlex", "getViewMyDayVQ", "getPurchaseForAnotherGuest", "getLeaveQueue", "getJoinForAnotherGuest", "getGeniePlusNotCurrentlyOffered", "getLightningLaneNotCurrentlyOffered", "getVirtualQueueNotAcceptingGuests", "getRedeem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionBookedExperienceOption", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionBookedExperienceModalScreenContent {

    @NotNull
    private final OrionBookedExperienceOption bookForAnotherGuest;

    @NotNull
    private final OrionBookedExperienceOption cancelPlan;

    @NotNull
    private final OrionBookedExperienceOption geniePlusNotCurrentlyOffered;

    @NotNull
    private final OrionBookedExperienceOption getDetailsFlex;

    @NotNull
    private final OrionBookedExperienceOption getDetailsILL;

    @NotNull
    private final OrionBookedExperienceOption getDetailsVQ;

    @NotNull
    private final OrionBookedExperienceOption joinForAnotherGuest;

    @NotNull
    private final OrionBookedExperienceOption leaveQueue;

    @NotNull
    private final OrionBookedExperienceOption lightningLaneNotCurrentlyOffered;

    @NotNull
    private final OrionBookedExperienceOption modifyPlanFlex;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final OrionBookedExperienceOption purchaseForAnotherGuest;

    @Nullable
    private final OrionBookedExperienceOption redeem;

    @NotNull
    private final OrionBookedExperienceOption viewMyDayFlex;

    @NotNull
    private final OrionBookedExperienceOption viewMyDayILL;

    @NotNull
    private final OrionBookedExperienceOption viewMyDayVQ;

    @NotNull
    private final OrionBookedExperienceOption virtualQueueNotAcceptingGuests;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent$OrionBookedExperienceOption;", "", "optionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getOptionText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBookedExperienceOption {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility optionText;

        public OrionBookedExperienceOption(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "optionText");
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.optionText = textWithAccessibility;
            this.asset = mAAssetType;
        }

        public static /* synthetic */ OrionBookedExperienceOption copy$default(OrionBookedExperienceOption orionBookedExperienceOption, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionBookedExperienceOption.optionText;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionBookedExperienceOption.asset;
            }
            return orionBookedExperienceOption.copy(textWithAccessibility, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getOptionText() {
            return this.optionText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final OrionBookedExperienceOption copy(@NotNull TextWithAccessibility optionText, @NotNull MAAssetType asset) {
            Intrinsics.checkNotNullParameter(optionText, "optionText");
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new OrionBookedExperienceOption(optionText, asset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBookedExperienceOption)) {
                return false;
            }
            OrionBookedExperienceOption orionBookedExperienceOption = (OrionBookedExperienceOption) other;
            return Intrinsics.areEqual(this.optionText, orionBookedExperienceOption.optionText) && Intrinsics.areEqual(this.asset, orionBookedExperienceOption.asset);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getOptionText() {
            return this.optionText;
        }

        public int hashCode() {
            return (this.optionText.hashCode() * 31) + this.asset.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionBookedExperienceOption(optionText=" + this.optionText + ", asset=" + this.asset + ")";
        }
    }

    public OrionBookedExperienceModalScreenContent(@NotNull String str, @NotNull OrionBookedExperienceOption orionBookedExperienceOption, @NotNull OrionBookedExperienceOption orionBookedExperienceOption2, @NotNull OrionBookedExperienceOption orionBookedExperienceOption3, @NotNull OrionBookedExperienceOption orionBookedExperienceOption4, @NotNull OrionBookedExperienceOption orionBookedExperienceOption5, @NotNull OrionBookedExperienceOption orionBookedExperienceOption6, @NotNull OrionBookedExperienceOption orionBookedExperienceOption7, @NotNull OrionBookedExperienceOption orionBookedExperienceOption8, @NotNull OrionBookedExperienceOption orionBookedExperienceOption9, @NotNull OrionBookedExperienceOption orionBookedExperienceOption10, @NotNull OrionBookedExperienceOption orionBookedExperienceOption11, @NotNull OrionBookedExperienceOption orionBookedExperienceOption12, @NotNull OrionBookedExperienceOption orionBookedExperienceOption13, @NotNull OrionBookedExperienceOption orionBookedExperienceOption14, @NotNull OrionBookedExperienceOption orionBookedExperienceOption15, @Nullable OrionBookedExperienceOption orionBookedExperienceOption16) {
        Intrinsics.checkNotNullParameter(str, "operationalDateToday");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption, "getDetailsILL");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption2, "getDetailsFlex");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption3, "modifyPlanFlex");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption4, "getDetailsVQ");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption5, "cancelPlan");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption6, "bookForAnotherGuest");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption7, "viewMyDayILL");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption8, "viewMyDayFlex");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption9, "viewMyDayVQ");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption10, "purchaseForAnotherGuest");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption11, "leaveQueue");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption12, "joinForAnotherGuest");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption13, "geniePlusNotCurrentlyOffered");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption14, "lightningLaneNotCurrentlyOffered");
        Intrinsics.checkNotNullParameter(orionBookedExperienceOption15, "virtualQueueNotAcceptingGuests");
        this.operationalDateToday = str;
        this.getDetailsILL = orionBookedExperienceOption;
        this.getDetailsFlex = orionBookedExperienceOption2;
        this.modifyPlanFlex = orionBookedExperienceOption3;
        this.getDetailsVQ = orionBookedExperienceOption4;
        this.cancelPlan = orionBookedExperienceOption5;
        this.bookForAnotherGuest = orionBookedExperienceOption6;
        this.viewMyDayILL = orionBookedExperienceOption7;
        this.viewMyDayFlex = orionBookedExperienceOption8;
        this.viewMyDayVQ = orionBookedExperienceOption9;
        this.purchaseForAnotherGuest = orionBookedExperienceOption10;
        this.leaveQueue = orionBookedExperienceOption11;
        this.joinForAnotherGuest = orionBookedExperienceOption12;
        this.geniePlusNotCurrentlyOffered = orionBookedExperienceOption13;
        this.lightningLaneNotCurrentlyOffered = orionBookedExperienceOption14;
        this.virtualQueueNotAcceptingGuests = orionBookedExperienceOption15;
        this.redeem = orionBookedExperienceOption16;
    }

    public static /* synthetic */ OrionBookedExperienceModalScreenContent copy$default(OrionBookedExperienceModalScreenContent orionBookedExperienceModalScreenContent, String str, OrionBookedExperienceOption orionBookedExperienceOption, OrionBookedExperienceOption orionBookedExperienceOption2, OrionBookedExperienceOption orionBookedExperienceOption3, OrionBookedExperienceOption orionBookedExperienceOption4, OrionBookedExperienceOption orionBookedExperienceOption5, OrionBookedExperienceOption orionBookedExperienceOption6, OrionBookedExperienceOption orionBookedExperienceOption7, OrionBookedExperienceOption orionBookedExperienceOption8, OrionBookedExperienceOption orionBookedExperienceOption9, OrionBookedExperienceOption orionBookedExperienceOption10, OrionBookedExperienceOption orionBookedExperienceOption11, OrionBookedExperienceOption orionBookedExperienceOption12, OrionBookedExperienceOption orionBookedExperienceOption13, OrionBookedExperienceOption orionBookedExperienceOption14, OrionBookedExperienceOption orionBookedExperienceOption15, OrionBookedExperienceOption orionBookedExperienceOption16, int i, Object obj) {
        OrionBookedExperienceOption orionBookedExperienceOption17;
        OrionBookedExperienceOption orionBookedExperienceOption18;
        String str2 = (i & 1) != 0 ? orionBookedExperienceModalScreenContent.operationalDateToday : str;
        OrionBookedExperienceOption orionBookedExperienceOption19 = (i & 2) != 0 ? orionBookedExperienceModalScreenContent.getDetailsILL : orionBookedExperienceOption;
        OrionBookedExperienceOption orionBookedExperienceOption20 = (i & 4) != 0 ? orionBookedExperienceModalScreenContent.getDetailsFlex : orionBookedExperienceOption2;
        OrionBookedExperienceOption orionBookedExperienceOption21 = (i & 8) != 0 ? orionBookedExperienceModalScreenContent.modifyPlanFlex : orionBookedExperienceOption3;
        OrionBookedExperienceOption orionBookedExperienceOption22 = (i & 16) != 0 ? orionBookedExperienceModalScreenContent.getDetailsVQ : orionBookedExperienceOption4;
        OrionBookedExperienceOption orionBookedExperienceOption23 = (i & 32) != 0 ? orionBookedExperienceModalScreenContent.cancelPlan : orionBookedExperienceOption5;
        OrionBookedExperienceOption orionBookedExperienceOption24 = (i & 64) != 0 ? orionBookedExperienceModalScreenContent.bookForAnotherGuest : orionBookedExperienceOption6;
        OrionBookedExperienceOption orionBookedExperienceOption25 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionBookedExperienceModalScreenContent.viewMyDayILL : orionBookedExperienceOption7;
        OrionBookedExperienceOption orionBookedExperienceOption26 = (i & 256) != 0 ? orionBookedExperienceModalScreenContent.viewMyDayFlex : orionBookedExperienceOption8;
        OrionBookedExperienceOption orionBookedExperienceOption27 = (i & 512) != 0 ? orionBookedExperienceModalScreenContent.viewMyDayVQ : orionBookedExperienceOption9;
        OrionBookedExperienceOption orionBookedExperienceOption28 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionBookedExperienceModalScreenContent.purchaseForAnotherGuest : orionBookedExperienceOption10;
        OrionBookedExperienceOption orionBookedExperienceOption29 = (i & 2048) != 0 ? orionBookedExperienceModalScreenContent.leaveQueue : orionBookedExperienceOption11;
        OrionBookedExperienceOption orionBookedExperienceOption30 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionBookedExperienceModalScreenContent.joinForAnotherGuest : orionBookedExperienceOption12;
        OrionBookedExperienceOption orionBookedExperienceOption31 = (i & 8192) != 0 ? orionBookedExperienceModalScreenContent.geniePlusNotCurrentlyOffered : orionBookedExperienceOption13;
        String str3 = str2;
        OrionBookedExperienceOption orionBookedExperienceOption32 = (i & 16384) != 0 ? orionBookedExperienceModalScreenContent.lightningLaneNotCurrentlyOffered : orionBookedExperienceOption14;
        OrionBookedExperienceOption orionBookedExperienceOption33 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionBookedExperienceModalScreenContent.virtualQueueNotAcceptingGuests : orionBookedExperienceOption15;
        if ((i & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            orionBookedExperienceOption18 = orionBookedExperienceOption33;
            orionBookedExperienceOption17 = orionBookedExperienceModalScreenContent.redeem;
        } else {
            orionBookedExperienceOption17 = orionBookedExperienceOption16;
            orionBookedExperienceOption18 = orionBookedExperienceOption33;
        }
        return orionBookedExperienceModalScreenContent.copy(str3, orionBookedExperienceOption19, orionBookedExperienceOption20, orionBookedExperienceOption21, orionBookedExperienceOption22, orionBookedExperienceOption23, orionBookedExperienceOption24, orionBookedExperienceOption25, orionBookedExperienceOption26, orionBookedExperienceOption27, orionBookedExperienceOption28, orionBookedExperienceOption29, orionBookedExperienceOption30, orionBookedExperienceOption31, orionBookedExperienceOption32, orionBookedExperienceOption18, orionBookedExperienceOption17);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final OrionBookedExperienceOption getViewMyDayVQ() {
        return this.viewMyDayVQ;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionBookedExperienceOption getPurchaseForAnotherGuest() {
        return this.purchaseForAnotherGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionBookedExperienceOption getLeaveQueue() {
        return this.leaveQueue;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrionBookedExperienceOption getJoinForAnotherGuest() {
        return this.joinForAnotherGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OrionBookedExperienceOption getGeniePlusNotCurrentlyOffered() {
        return this.geniePlusNotCurrentlyOffered;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final OrionBookedExperienceOption getLightningLaneNotCurrentlyOffered() {
        return this.lightningLaneNotCurrentlyOffered;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final OrionBookedExperienceOption getVirtualQueueNotAcceptingGuests() {
        return this.virtualQueueNotAcceptingGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final OrionBookedExperienceOption getRedeem() {
        return this.redeem;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionBookedExperienceOption getGetDetailsILL() {
        return this.getDetailsILL;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionBookedExperienceOption getGetDetailsFlex() {
        return this.getDetailsFlex;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionBookedExperienceOption getModifyPlanFlex() {
        return this.modifyPlanFlex;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionBookedExperienceOption getGetDetailsVQ() {
        return this.getDetailsVQ;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionBookedExperienceOption getCancelPlan() {
        return this.cancelPlan;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionBookedExperienceOption getBookForAnotherGuest() {
        return this.bookForAnotherGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionBookedExperienceOption getViewMyDayILL() {
        return this.viewMyDayILL;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionBookedExperienceOption getViewMyDayFlex() {
        return this.viewMyDayFlex;
    }

    @NotNull
    public final OrionBookedExperienceModalScreenContent copy(@NotNull String operationalDateToday, @NotNull OrionBookedExperienceOption getDetailsILL, @NotNull OrionBookedExperienceOption getDetailsFlex, @NotNull OrionBookedExperienceOption modifyPlanFlex, @NotNull OrionBookedExperienceOption getDetailsVQ, @NotNull OrionBookedExperienceOption cancelPlan, @NotNull OrionBookedExperienceOption bookForAnotherGuest, @NotNull OrionBookedExperienceOption viewMyDayILL, @NotNull OrionBookedExperienceOption viewMyDayFlex, @NotNull OrionBookedExperienceOption viewMyDayVQ, @NotNull OrionBookedExperienceOption purchaseForAnotherGuest, @NotNull OrionBookedExperienceOption leaveQueue, @NotNull OrionBookedExperienceOption joinForAnotherGuest, @NotNull OrionBookedExperienceOption geniePlusNotCurrentlyOffered, @NotNull OrionBookedExperienceOption lightningLaneNotCurrentlyOffered, @NotNull OrionBookedExperienceOption virtualQueueNotAcceptingGuests, @Nullable OrionBookedExperienceOption redeem) {
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        Intrinsics.checkNotNullParameter(getDetailsILL, "getDetailsILL");
        Intrinsics.checkNotNullParameter(getDetailsFlex, "getDetailsFlex");
        Intrinsics.checkNotNullParameter(modifyPlanFlex, "modifyPlanFlex");
        Intrinsics.checkNotNullParameter(getDetailsVQ, "getDetailsVQ");
        Intrinsics.checkNotNullParameter(cancelPlan, "cancelPlan");
        Intrinsics.checkNotNullParameter(bookForAnotherGuest, "bookForAnotherGuest");
        Intrinsics.checkNotNullParameter(viewMyDayILL, "viewMyDayILL");
        Intrinsics.checkNotNullParameter(viewMyDayFlex, "viewMyDayFlex");
        Intrinsics.checkNotNullParameter(viewMyDayVQ, "viewMyDayVQ");
        Intrinsics.checkNotNullParameter(purchaseForAnotherGuest, "purchaseForAnotherGuest");
        Intrinsics.checkNotNullParameter(leaveQueue, "leaveQueue");
        Intrinsics.checkNotNullParameter(joinForAnotherGuest, "joinForAnotherGuest");
        Intrinsics.checkNotNullParameter(geniePlusNotCurrentlyOffered, "geniePlusNotCurrentlyOffered");
        Intrinsics.checkNotNullParameter(lightningLaneNotCurrentlyOffered, "lightningLaneNotCurrentlyOffered");
        Intrinsics.checkNotNullParameter(virtualQueueNotAcceptingGuests, "virtualQueueNotAcceptingGuests");
        return new OrionBookedExperienceModalScreenContent(operationalDateToday, getDetailsILL, getDetailsFlex, modifyPlanFlex, getDetailsVQ, cancelPlan, bookForAnotherGuest, viewMyDayILL, viewMyDayFlex, viewMyDayVQ, purchaseForAnotherGuest, leaveQueue, joinForAnotherGuest, geniePlusNotCurrentlyOffered, lightningLaneNotCurrentlyOffered, virtualQueueNotAcceptingGuests, redeem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionBookedExperienceModalScreenContent)) {
            return false;
        }
        OrionBookedExperienceModalScreenContent orionBookedExperienceModalScreenContent = (OrionBookedExperienceModalScreenContent) other;
        return Intrinsics.areEqual(this.operationalDateToday, orionBookedExperienceModalScreenContent.operationalDateToday) && Intrinsics.areEqual(this.getDetailsILL, orionBookedExperienceModalScreenContent.getDetailsILL) && Intrinsics.areEqual(this.getDetailsFlex, orionBookedExperienceModalScreenContent.getDetailsFlex) && Intrinsics.areEqual(this.modifyPlanFlex, orionBookedExperienceModalScreenContent.modifyPlanFlex) && Intrinsics.areEqual(this.getDetailsVQ, orionBookedExperienceModalScreenContent.getDetailsVQ) && Intrinsics.areEqual(this.cancelPlan, orionBookedExperienceModalScreenContent.cancelPlan) && Intrinsics.areEqual(this.bookForAnotherGuest, orionBookedExperienceModalScreenContent.bookForAnotherGuest) && Intrinsics.areEqual(this.viewMyDayILL, orionBookedExperienceModalScreenContent.viewMyDayILL) && Intrinsics.areEqual(this.viewMyDayFlex, orionBookedExperienceModalScreenContent.viewMyDayFlex) && Intrinsics.areEqual(this.viewMyDayVQ, orionBookedExperienceModalScreenContent.viewMyDayVQ) && Intrinsics.areEqual(this.purchaseForAnotherGuest, orionBookedExperienceModalScreenContent.purchaseForAnotherGuest) && Intrinsics.areEqual(this.leaveQueue, orionBookedExperienceModalScreenContent.leaveQueue) && Intrinsics.areEqual(this.joinForAnotherGuest, orionBookedExperienceModalScreenContent.joinForAnotherGuest) && Intrinsics.areEqual(this.geniePlusNotCurrentlyOffered, orionBookedExperienceModalScreenContent.geniePlusNotCurrentlyOffered) && Intrinsics.areEqual(this.lightningLaneNotCurrentlyOffered, orionBookedExperienceModalScreenContent.lightningLaneNotCurrentlyOffered) && Intrinsics.areEqual(this.virtualQueueNotAcceptingGuests, orionBookedExperienceModalScreenContent.virtualQueueNotAcceptingGuests) && Intrinsics.areEqual(this.redeem, orionBookedExperienceModalScreenContent.redeem);
    }

    @NotNull
    public final OrionBookedExperienceOption getBookForAnotherGuest() {
        return this.bookForAnotherGuest;
    }

    @NotNull
    public final OrionBookedExperienceOption getCancelPlan() {
        return this.cancelPlan;
    }

    @NotNull
    public final OrionBookedExperienceOption getGeniePlusNotCurrentlyOffered() {
        return this.geniePlusNotCurrentlyOffered;
    }

    @NotNull
    public final OrionBookedExperienceOption getGetDetailsFlex() {
        return this.getDetailsFlex;
    }

    @NotNull
    public final OrionBookedExperienceOption getGetDetailsILL() {
        return this.getDetailsILL;
    }

    @NotNull
    public final OrionBookedExperienceOption getGetDetailsVQ() {
        return this.getDetailsVQ;
    }

    @NotNull
    public final OrionBookedExperienceOption getJoinForAnotherGuest() {
        return this.joinForAnotherGuest;
    }

    @NotNull
    public final OrionBookedExperienceOption getLeaveQueue() {
        return this.leaveQueue;
    }

    @NotNull
    public final OrionBookedExperienceOption getLightningLaneNotCurrentlyOffered() {
        return this.lightningLaneNotCurrentlyOffered;
    }

    @NotNull
    public final OrionBookedExperienceOption getModifyPlanFlex() {
        return this.modifyPlanFlex;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final OrionBookedExperienceOption getPurchaseForAnotherGuest() {
        return this.purchaseForAnotherGuest;
    }

    @Nullable
    public final OrionBookedExperienceOption getRedeem() {
        return this.redeem;
    }

    @NotNull
    public final OrionBookedExperienceOption getViewMyDayFlex() {
        return this.viewMyDayFlex;
    }

    @NotNull
    public final OrionBookedExperienceOption getViewMyDayILL() {
        return this.viewMyDayILL;
    }

    @NotNull
    public final OrionBookedExperienceOption getViewMyDayVQ() {
        return this.viewMyDayVQ;
    }

    @NotNull
    public final OrionBookedExperienceOption getVirtualQueueNotAcceptingGuests() {
        return this.virtualQueueNotAcceptingGuests;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((this.operationalDateToday.hashCode() * 31) + this.getDetailsILL.hashCode()) * 31) + this.getDetailsFlex.hashCode()) * 31) + this.modifyPlanFlex.hashCode()) * 31) + this.getDetailsVQ.hashCode()) * 31) + this.cancelPlan.hashCode()) * 31) + this.bookForAnotherGuest.hashCode()) * 31) + this.viewMyDayILL.hashCode()) * 31) + this.viewMyDayFlex.hashCode()) * 31) + this.viewMyDayVQ.hashCode()) * 31) + this.purchaseForAnotherGuest.hashCode()) * 31) + this.leaveQueue.hashCode()) * 31) + this.joinForAnotherGuest.hashCode()) * 31) + this.geniePlusNotCurrentlyOffered.hashCode()) * 31) + this.lightningLaneNotCurrentlyOffered.hashCode()) * 31) + this.virtualQueueNotAcceptingGuests.hashCode()) * 31;
        OrionBookedExperienceOption orionBookedExperienceOption = this.redeem;
        return iHashCode + (orionBookedExperienceOption == null ? 0 : orionBookedExperienceOption.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionBookedExperienceModalScreenContent(operationalDateToday=" + this.operationalDateToday + ", getDetailsILL=" + this.getDetailsILL + ", getDetailsFlex=" + this.getDetailsFlex + ", modifyPlanFlex=" + this.modifyPlanFlex + ", getDetailsVQ=" + this.getDetailsVQ + ", cancelPlan=" + this.cancelPlan + ", bookForAnotherGuest=" + this.bookForAnotherGuest + ", viewMyDayILL=" + this.viewMyDayILL + ", viewMyDayFlex=" + this.viewMyDayFlex + ", viewMyDayVQ=" + this.viewMyDayVQ + ", purchaseForAnotherGuest=" + this.purchaseForAnotherGuest + ", leaveQueue=" + this.leaveQueue + ", joinForAnotherGuest=" + this.joinForAnotherGuest + ", geniePlusNotCurrentlyOffered=" + this.geniePlusNotCurrentlyOffered + ", lightningLaneNotCurrentlyOffered=" + this.lightningLaneNotCurrentlyOffered + ", virtualQueueNotAcceptingGuests=" + this.virtualQueueNotAcceptingGuests + ", redeem=" + this.redeem + ")";
    }

    public /* synthetic */ OrionBookedExperienceModalScreenContent(String str, OrionBookedExperienceOption orionBookedExperienceOption, OrionBookedExperienceOption orionBookedExperienceOption2, OrionBookedExperienceOption orionBookedExperienceOption3, OrionBookedExperienceOption orionBookedExperienceOption4, OrionBookedExperienceOption orionBookedExperienceOption5, OrionBookedExperienceOption orionBookedExperienceOption6, OrionBookedExperienceOption orionBookedExperienceOption7, OrionBookedExperienceOption orionBookedExperienceOption8, OrionBookedExperienceOption orionBookedExperienceOption9, OrionBookedExperienceOption orionBookedExperienceOption10, OrionBookedExperienceOption orionBookedExperienceOption11, OrionBookedExperienceOption orionBookedExperienceOption12, OrionBookedExperienceOption orionBookedExperienceOption13, OrionBookedExperienceOption orionBookedExperienceOption14, OrionBookedExperienceOption orionBookedExperienceOption15, OrionBookedExperienceOption orionBookedExperienceOption16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, orionBookedExperienceOption, orionBookedExperienceOption2, orionBookedExperienceOption3, orionBookedExperienceOption4, orionBookedExperienceOption5, orionBookedExperienceOption6, orionBookedExperienceOption7, orionBookedExperienceOption8, orionBookedExperienceOption9, orionBookedExperienceOption10, orionBookedExperienceOption11, orionBookedExperienceOption12, orionBookedExperienceOption13, orionBookedExperienceOption14, orionBookedExperienceOption15, (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : orionBookedExperienceOption16);
    }
}
