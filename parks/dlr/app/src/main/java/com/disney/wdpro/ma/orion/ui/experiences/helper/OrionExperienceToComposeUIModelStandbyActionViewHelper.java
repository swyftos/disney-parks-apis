package com.disney.wdpro.ma.orion.ui.experiences.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.NavigateToStandByDetailsData;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import j3.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001!B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJp\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper;", "", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "standbyTypeResolver", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionExperiencesNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "facilityConsumableDataSource", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;)V", "configureStandByActionView", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "standByWait", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "standByContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;", "nextShowOfferContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "parkName", "", "partySize", "", "currentItemIndex", "itemCount", "currentExperienceIndex", "section", "experienceName", "accessibilityCurrentItemIndex", "moduleTitle", "StandbyButton", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceToComposeUIModelStandbyActionViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceToComposeUIModelStandbyActionViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,241:1\n1574#2:242\n1394#2,6:243\n1394#2,6:249\n1574#2:255\n1394#2,6:256\n1574#2:262\n1394#2,6:263\n1394#2,6:269\n1574#2:275\n1394#2,6:276\n1574#2:282\n1394#2,6:283\n*S KotlinDebug\n*F\n+ 1 OrionExperienceToComposeUIModelStandbyActionViewHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper\n*L\n103#1:242\n104#1:243,6\n109#1:249,6\n117#1:255\n118#1:256,6\n127#1:262\n128#1:263,6\n133#1:269,6\n190#1:275\n191#1:276,6\n216#1:282\n217#1:283,6\n*E\n"})
public final class OrionExperienceToComposeUIModelStandbyActionViewHelper {
    public static final int $stable = 0;

    @NotNull
    private final OrionActionItemAccessibilityHelper actionItemAccessibilityHelper;

    @NotNull
    private final OrionFacilityConsumableDataSource facilityConsumableDataSource;

    @NotNull
    private final OrionExperiencesNavOutputs orionExperiencesNavOutputs;

    @NotNull
    private final OrionStandbyTypeResolver standbyTypeResolver;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper$StandbyButton;", "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "timeText", "", "heading", "btnText", "stateText", "actionItemAccessibilityPlaceholder", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTimeText", "()Ljava/lang/String;", "getHeading", "getBtnText", "getStateText", "getActionItemAccessibilityPlaceholder", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class StandbyButton {

        @NotNull
        private final String actionItemAccessibilityPlaceholder;

        @NotNull
        private final String btnText;

        @NotNull
        private final String heading;

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final String stateText;

        @NotNull
        private final String timeText;

        public StandbyButton(@Nullable MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "timeText");
            Intrinsics.checkNotNullParameter(str2, "heading");
            Intrinsics.checkNotNullParameter(str3, "btnText");
            Intrinsics.checkNotNullParameter(str4, "stateText");
            Intrinsics.checkNotNullParameter(str5, "actionItemAccessibilityPlaceholder");
            this.productIcon = mAAssetType;
            this.timeText = str;
            this.heading = str2;
            this.btnText = str3;
            this.stateText = str4;
            this.actionItemAccessibilityPlaceholder = str5;
        }

        public static /* synthetic */ StandbyButton copy$default(StandbyButton standbyButton, MAAssetType mAAssetType, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = standbyButton.productIcon;
            }
            if ((i & 2) != 0) {
                str = standbyButton.timeText;
            }
            if ((i & 4) != 0) {
                str2 = standbyButton.heading;
            }
            if ((i & 8) != 0) {
                str3 = standbyButton.btnText;
            }
            if ((i & 16) != 0) {
                str4 = standbyButton.stateText;
            }
            if ((i & 32) != 0) {
                str5 = standbyButton.actionItemAccessibilityPlaceholder;
            }
            String str6 = str4;
            String str7 = str5;
            return standbyButton.copy(mAAssetType, str, str2, str3, str6, str7);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTimeText() {
            return this.timeText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBtnText() {
            return this.btnText;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getActionItemAccessibilityPlaceholder() {
            return this.actionItemAccessibilityPlaceholder;
        }

        @NotNull
        public final StandbyButton copy(@Nullable MAAssetType productIcon, @NotNull String timeText, @NotNull String heading, @NotNull String btnText, @NotNull String stateText, @NotNull String actionItemAccessibilityPlaceholder) {
            Intrinsics.checkNotNullParameter(timeText, "timeText");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(btnText, "btnText");
            Intrinsics.checkNotNullParameter(stateText, "stateText");
            Intrinsics.checkNotNullParameter(actionItemAccessibilityPlaceholder, "actionItemAccessibilityPlaceholder");
            return new StandbyButton(productIcon, timeText, heading, btnText, stateText, actionItemAccessibilityPlaceholder);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyButton)) {
                return false;
            }
            StandbyButton standbyButton = (StandbyButton) other;
            return Intrinsics.areEqual(this.productIcon, standbyButton.productIcon) && Intrinsics.areEqual(this.timeText, standbyButton.timeText) && Intrinsics.areEqual(this.heading, standbyButton.heading) && Intrinsics.areEqual(this.btnText, standbyButton.btnText) && Intrinsics.areEqual(this.stateText, standbyButton.stateText) && Intrinsics.areEqual(this.actionItemAccessibilityPlaceholder, standbyButton.actionItemAccessibilityPlaceholder);
        }

        @NotNull
        public final String getActionItemAccessibilityPlaceholder() {
            return this.actionItemAccessibilityPlaceholder;
        }

        @NotNull
        public final String getBtnText() {
            return this.btnText;
        }

        @NotNull
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        public final String getTimeText() {
            return this.timeText;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.productIcon;
            return ((((((((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.timeText.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.btnText.hashCode()) * 31) + this.stateText.hashCode()) * 31) + this.actionItemAccessibilityPlaceholder.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandbyButton(productIcon=" + this.productIcon + ", timeText=" + this.timeText + ", heading=" + this.heading + ", btnText=" + this.btnText + ", stateText=" + this.stateText + ", actionItemAccessibilityPlaceholder=" + this.actionItemAccessibilityPlaceholder + ")";
        }
    }

    @Inject
    public OrionExperienceToComposeUIModelStandbyActionViewHelper(@NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @NotNull OrionExperiencesNavOutputs orionExperiencesNavOutputs, @NotNull OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        Intrinsics.checkNotNullParameter(orionActionItemAccessibilityHelper, "actionItemAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "standbyTypeResolver");
        Intrinsics.checkNotNullParameter(orionExperiencesNavOutputs, "orionExperiencesNavOutputs");
        Intrinsics.checkNotNullParameter(orionFacilityConsumableDataSource, "facilityConsumableDataSource");
        this.actionItemAccessibilityHelper = orionActionItemAccessibilityHelper;
        this.standbyTypeResolver = orionStandbyTypeResolver;
        this.orionExperiencesNavOutputs = orionExperiencesNavOutputs;
        this.facilityConsumableDataSource = orionFacilityConsumableDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureStandByActionView$lambda$4(OrionExperienceToComposeUIModelStandbyActionViewHelper orionExperienceToComposeUIModelStandbyActionViewHelper, OrionFacilityInfo orionFacilityInfo, OrionStandbyWait orionStandbyWait, String str, String str2, OrionStandbyTypeResolver.OrionStandbyType orionStandbyType, int i, int i2, int i3, String str3, String str4) {
        orionExperienceToComposeUIModelStandbyActionViewHelper.facilityConsumableDataSource.put(orionFacilityInfo);
        orionExperienceToComposeUIModelStandbyActionViewHelper.orionExperiencesNavOutputs.navigateToStandByDetails(new NavigateToStandByDetailsData(orionStandbyWait, orionFacilityInfo, str, str2, orionStandbyType, i, i2, i3, str3, str4));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:15:0x007c A[PHI: r14
  0x007c: PHI (r14v12 java.lang.String) = (r14v11 java.lang.String), (r14v17 java.lang.String) binds: [B:9:0x006d, B:13:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    public final OrionActionItemConfigurationModel configureStandByActionView(@NotNull final OrionStandbyWait standByWait, @NotNull final OrionFacilityInfo facilityInfo, @NotNull OrionTipBoardScreenContent.OrionStandByOfferContent standByContent, @NotNull OrionTipBoardScreenContent.OrionNextShowOfferContent nextShowOfferContent, @NotNull final String parkName, final int partySize, final int currentItemIndex, int itemCount, final int currentExperienceIndex, @NotNull final String section, @NotNull final String experienceName, int accessibilityCurrentItemIndex, @NotNull final String moduleTitle) throws NoWhenBranchMatchedException {
        StandbyButton standbyButton;
        String accessibility;
        String stateText;
        String linkText;
        String stateText2;
        String stateText3;
        e eVarX;
        String str;
        String accessibility2;
        String stateText4;
        String linkText2;
        Intrinsics.checkNotNullParameter(standByWait, "standByWait");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(standByContent, "standByContent");
        Intrinsics.checkNotNullParameter(nextShowOfferContent, "nextShowOfferContent");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        final OrionStandbyTypeResolver.OrionStandbyType standbyState = this.standbyTypeResolver.getStandbyState(standByWait);
        boolean z = standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime;
        String str2 = "";
        if (z) {
            String title = standByContent.getTitle();
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent = standByWait.getWaitTime() != null ? (OrionTipBoardScreenContent.OfferButtonStateContent) standByContent.getStates().get("AVAILABLE") : (OrionTipBoardScreenContent.OfferButtonStateContent) standByContent.getStates().get("AVAILABLE_WAIT_TIME_SUPPRESSED");
            String waitTime = standByWait.getWaitTime();
            if (waitTime != null) {
                str = waitTime;
            } else {
                waitTime = offerButtonStateContent != null ? offerButtonStateContent.getStateText() : null;
                if (waitTime == null) {
                    str = "";
                } else {
                    str = waitTime;
                }
            }
            standbyButton = new StandbyButton(standByContent.getProductIcon(), str, title, (offerButtonStateContent == null || (linkText2 = offerButtonStateContent.getLinkText()) == null) ? "" : linkText2, (offerButtonStateContent == null || (stateText4 = offerButtonStateContent.getStateText()) == null) ? "" : stateText4, (offerButtonStateContent == null || (accessibility2 = offerButtonStateContent.getAccessibility()) == null) ? "" : accessibility2);
        } else {
            if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
                throw new NoWhenBranchMatchedException();
            }
            String title2 = nextShowOfferContent.getTitle();
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) nextShowOfferContent.getStates().get("AVAILABLE");
            String displayNextShowTime = standByWait.getDisplayNextShowTime();
            standbyButton = new StandbyButton(standByContent.getProductIcon(), displayNextShowTime == null ? "" : displayNextShowTime, title2, (offerButtonStateContent2 == null || (linkText = offerButtonStateContent2.getLinkText()) == null) ? "" : linkText, (offerButtonStateContent2 == null || (stateText = offerButtonStateContent2.getStateText()) == null) ? "" : stateText, (offerButtonStateContent2 == null || (accessibility = offerButtonStateContent2.getAccessibility()) == null) ? "" : accessibility);
        }
        if (!standByWait.isAvailable()) {
            if (z) {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent3 = (OrionTipBoardScreenContent.OfferButtonStateContent) standByContent.getStates().get("UNAVAILABLE");
                String accessibility3 = offerButtonStateContent3 != null ? offerButtonStateContent3.getAccessibility() : null;
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent4 = (OrionTipBoardScreenContent.OfferButtonStateContent) standByContent.getStates().get("UNAVAILABLE");
                if (offerButtonStateContent4 != null && (stateText3 = offerButtonStateContent4.getStateText()) != null) {
                    str2 = stateText3;
                }
                e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
                OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
                int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
                try {
                    bVar.n(str2);
                    Unit unit = Unit.INSTANCE;
                    return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, standByContent.getTitle(), (String) null, false, false, bVar.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, this.actionItemAccessibilityHelper.getStandByOfferUnavailableAccessibilityText(accessibility3, accessibilityCurrentItemIndex, itemCount, standByContent.getTitle(), str2), (String) null, (Function0) null, 3357, (DefaultConstructorMarker) null);
                } finally {
                    bVar.s(iW);
                }
            }
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent5 = (OrionTipBoardScreenContent.OfferButtonStateContent) nextShowOfferContent.getStates().get("UNAVAILABLE");
            String accessibility4 = offerButtonStateContent5 != null ? offerButtonStateContent5.getAccessibility() : null;
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent6 = (OrionTipBoardScreenContent.OfferButtonStateContent) nextShowOfferContent.getStates().get("UNAVAILABLE");
            if (offerButtonStateContent6 != null && (stateText2 = offerButtonStateContent6.getStateText()) != null) {
                str2 = stateText2;
            }
            e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
            OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults2 = OrionTipBoardActionItemComposableDefaults.INSTANCE;
            int iW2 = bVar2.w(orionTipBoardActionItemComposableDefaults2.getHeavyFont14SpanStyle());
            try {
                bVar2.n(str2);
                Unit unit2 = Unit.INSTANCE;
                return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, nextShowOfferContent.getTitle(), (String) null, false, false, bVar2.x(), orionTipBoardActionItemComposableDefaults2.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, this.actionItemAccessibilityHelper.getStandByOfferUnavailableAccessibilityText(accessibility4, accessibilityCurrentItemIndex, itemCount, standByContent.getTitle(), str2), (String) null, (Function0) null, 3357, (DefaultConstructorMarker) null);
            } finally {
                bVar2.s(iW2);
            }
        }
        if (z) {
            if (standByWait.getWaitTime() != null) {
                e.b bVar3 = new e.b(0, 1, (DefaultConstructorMarker) null);
                OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults3 = OrionTipBoardActionItemComposableDefaults.INSTANCE;
                int iW3 = bVar3.w(orionTipBoardActionItemComposableDefaults3.getBlackFont18SpanStyle());
                try {
                    bVar3.n(standbyButton.getTimeText());
                    Unit unit3 = Unit.INSTANCE;
                    bVar3.s(iW3);
                    int iW4 = bVar3.w(orionTipBoardActionItemComposableDefaults3.getRomanFont14SpanStyle());
                    try {
                        bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                        bVar3.n(standbyButton.getStateText());
                        bVar3.s(iW4);
                        eVarX = bVar3.x();
                    } catch (Throwable th) {
                        bVar3.s(iW4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    bVar3.s(iW3);
                    throw th2;
                }
            } else {
                e.b bVar4 = new e.b(0, 1, (DefaultConstructorMarker) null);
                int iW5 = bVar4.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar4.n(standbyButton.getStateText());
                    Unit unit4 = Unit.INSTANCE;
                    bVar4.s(iW5);
                    eVarX = bVar4.x();
                } catch (Throwable th3) {
                    bVar4.s(iW5);
                    throw th3;
                }
            }
        } else {
            if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
                throw new NoWhenBranchMatchedException();
            }
            e.b bVar5 = new e.b(0, 1, (DefaultConstructorMarker) null);
            OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults4 = OrionTipBoardActionItemComposableDefaults.INSTANCE;
            int iW6 = bVar5.w(orionTipBoardActionItemComposableDefaults4.getBlackFont18SpanStyle());
            try {
                bVar5.n(standbyButton.getTimeText());
                Unit unit5 = Unit.INSTANCE;
                bVar5.s(iW6);
                int iW7 = bVar5.w(orionTipBoardActionItemComposableDefaults4.getRomanFont14SpanStyle());
                try {
                    bVar5.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    bVar5.n(standbyButton.getStateText());
                    bVar5.s(iW7);
                    eVarX = bVar5.x();
                } catch (Throwable th4) {
                    bVar5.s(iW7);
                    throw th4;
                }
            } catch (Throwable th5) {
                bVar5.s(iW6);
                throw th5;
            }
        }
        e eVar = eVarX;
        MAAssetType productIcon = standbyButton.getProductIcon();
        return new OrionActionItemConfigurationModel(productIcon != null ? new OrionActionItemIconConfiguration(productIcon, productIcon) : null, standbyButton.getHeading(), standbyButton.getBtnText(), false, false, eVar, OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation(), true, (Boolean) null, this.actionItemAccessibilityHelper.getStandByOfferAvailableAccessibilityText(standbyButton.getActionItemAccessibilityPlaceholder(), accessibilityCurrentItemIndex, itemCount, standbyButton.getHeading(), standbyButton.getTimeText() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + standbyButton.getStateText(), standbyButton.getBtnText()), (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.helper.c
            public final Object invoke() {
                return OrionExperienceToComposeUIModelStandbyActionViewHelper.configureStandByActionView$lambda$4(this.a, facilityInfo, standByWait, experienceName, parkName, standbyState, partySize, currentExperienceIndex, currentItemIndex, section, moduleTitle);
            }
        }, 1304, (DefaultConstructorMarker) null);
    }
}
