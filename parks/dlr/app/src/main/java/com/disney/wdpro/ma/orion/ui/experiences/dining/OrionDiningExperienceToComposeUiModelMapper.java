package com.disney.wdpro.ma.orion.ui.experiences.dining;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceActionItemColorInformation;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceHeaderDetailsContentConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningMobileOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningNextAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningReservation;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningWalkUp;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionStringExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardExperienceComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.OrionDiningExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import j3.g3;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JY\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$JY\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010$JQ\u0010(\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020**\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\u00020-*\u00020\fH\u0002¢\u0006\u0004\b.\u0010/JJ\u00103\u001a\u0002022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0086\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010:R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperienceToComposeUiModelMapper;", "", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "navigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "internalDeepLinks", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "actionItemAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "experience", "", "getActionItemsCount", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;)I", "", "parkName", "", "isPreferred", "partySize", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "screenContent", "currentItemIndex", "actionItemsCount", "currentExperienceIndex", "accessibilityCurrentItemIndex", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "configureWalkupActionView", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;Ljava/lang/String;ZILcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;IIII)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "configureMobileOrderActionView", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "configureReservationActionView", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;ZIIII)Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getFacilityInfo", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "Ljava/time/LocalTime;", "toLocalTime", "(Lcom/disney/wdpro/commons/x;)Ljava/time/LocalTime;", "currentDiningExperienceIndex", "section", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "invoke", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;ZILjava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionActionItemAccessibilityHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDiningExperienceToComposeUiModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDiningExperienceToComposeUiModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperienceToComposeUiModelMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 4 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,760:1\n1#2:761\n1574#3:762\n1394#3,6:763\n1394#3,6:769\n1394#3,6:775\n1574#3:781\n1394#3,6:782\n1394#3,6:788\n1574#3:794\n1394#3,6:795\n1574#3:801\n1394#3,6:802\n1394#3,6:808\n1394#3,6:814\n1574#3:820\n1394#3,6:821\n1574#3:827\n1394#3,6:828\n1574#3:834\n1394#3,6:835\n1394#3,6:841\n1394#3,6:847\n1574#3:853\n1394#3,6:854\n27#4,5:860\n*S KotlinDebug\n*F\n+ 1 OrionDiningExperienceToComposeUiModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperienceToComposeUiModelMapper\n*L\n260#1:762\n262#1:763,6\n267#1:769,6\n271#1:775,6\n329#1:781\n331#1:782,6\n336#1:788,6\n388#1:794\n389#1:795,6\n450#1:801\n452#1:802,6\n457#1:808,6\n462#1:814,6\n517#1:820\n518#1:821,6\n566#1:827\n568#1:828,6\n655#1:834\n657#1:835,6\n663#1:841,6\n670#1:847,6\n729#1:853\n730#1:854,6\n152#1:860,5\n*E\n"})
public final class OrionDiningExperienceToComposeUiModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final OrionActionItemAccessibilityHelper actionItemAccessibilityHelper;

    @NotNull
    private final OrionDiningExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private final OrionInternalDeepLinks internalDeepLinks;

    @NotNull
    private final ScreenNavigationHelper navigationHelper;

    @NotNull
    private final x time;

    @Inject
    public OrionDiningExperienceToComposeUiModelMapper(@NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, @NotNull OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper, @NotNull x xVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "navigationHelper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "internalDeepLinks");
        Intrinsics.checkNotNullParameter(orionActionItemAccessibilityHelper, "actionItemAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionDiningExperienceAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.navigationHelper = screenNavigationHelper;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.internalDeepLinks = orionInternalDeepLinks;
        this.actionItemAccessibilityHelper = orionActionItemAccessibilityHelper;
        this.analyticsHelper = orionDiningExperienceAnalyticsHelper;
        this.time = xVar;
        this.crashHelper = oVar;
    }

    private final OrionActionItemConfigurationModel configureMobileOrderActionView(final OrionDiningExperience experience, final String parkName, final boolean isPreferred, final int partySize, final OrionTipBoardScreenContent screenContent, final int currentItemIndex, int actionItemsCount, final int currentExperienceIndex, int accessibilityCurrentItemIndex) {
        String stateText;
        String text;
        String linkText;
        TextWithAccessibility text2;
        String stateText2;
        OrionTipBoardScreenContent.OrionMobileOrderOfferContent mobileOrderOffer = screenContent.getMobileOrderOffer();
        final OrionDiningMobileOrder mobileOrder = experience.getMobileOrder();
        if (mobileOrder == null) {
            return null;
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(mobileOrderOffer.getTitle(), (String) null, 2, (DefaultConstructorMarker) null);
        String str = "";
        if (!mobileOrder.getAvailable()) {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) mobileOrderOffer.getStates().get("UNAVAILABLE");
            String accessibility = offerButtonStateContent != null ? offerButtonStateContent.getAccessibility() : null;
            if (offerButtonStateContent != null && (stateText = offerButtonStateContent.getStateText()) != null) {
                str = stateText;
            }
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
            int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
            try {
                bVar.n(str);
                Unit unit = Unit.INSTANCE;
                return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, textWithAccessibility.getText(), (String) null, false, false, bVar.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, this.actionItemAccessibilityHelper.getMobileOrderOfferUnavailableAccessibilityText(accessibility, accessibilityCurrentItemIndex, actionItemsCount, mobileOrderOffer.getTitle(), str), (String) null, (Function0) null, 3357, (DefaultConstructorMarker) null);
            } finally {
                bVar.s(iW);
            }
        }
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) mobileOrderOffer.getStates().get("AVAILABLE");
        String accessibility2 = offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null;
        if (!mobileOrder.getPreExistingPlan() && offerButtonStateContent2 != null && (stateText2 = offerButtonStateContent2.getStateText()) != null) {
            str = stateText2;
        }
        OrionDiningNextAvailableTime nextAvailableTime = mobileOrder.getNextAvailableTime();
        String displayStartTime = nextAvailableTime != null ? nextAvailableTime.getDisplayStartTime() : null;
        OrionDiningNextAvailableTime nextAvailableTime2 = mobileOrder.getNextAvailableTime();
        String nbspString = OrionStringExtensionsKt.toNbspString(displayStartTime + " - " + (nextAvailableTime2 != null ? nextAvailableTime2.getDisplayEndTime() : null));
        if (mobileOrder.getPreExistingPlan()) {
            offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) mobileOrderOffer.getStates().get("BOOKED");
            OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) screenContent.getEntitlements().get("MOBILE_ORDER");
            if (orionTextWithIcon == null || (text2 = orionTextWithIcon.getText()) == null || (text = text2.getText()) == null) {
                text = "Ordered";
            }
        } else {
            text = null;
        }
        OrionExperienceActionItemColorInformation bookedStateActionItemColorInformation = mobileOrder.getPreExistingPlan() ? OrionTipBoardActionItemComposableDefaults.INSTANCE.getBookedStateActionItemColorInformation() : OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
        j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
        if (text != null) {
            int iW2 = bVar2.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
            try {
                bVar2.n(text);
                bVar2.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                Unit unit2 = Unit.INSTANCE;
                bVar2.s(iW2);
            } catch (Throwable th) {
                bVar2.s(iW2);
                throw th;
            }
        }
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults2 = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW3 = bVar2.w(orionTipBoardActionItemComposableDefaults2.getRomanFont14SpanStyle());
        try {
            bVar2.n(str);
            bVar2.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
            Unit unit3 = Unit.INSTANCE;
            bVar2.s(iW3);
            if (!mobileOrder.getPreExistingPlan()) {
                int iW4 = bVar2.w(orionTipBoardActionItemComposableDefaults2.getBlackFont18SpanStyle());
                try {
                    bVar2.n(nbspString);
                    bVar2.s(iW4);
                } catch (Throwable th2) {
                    bVar2.s(iW4);
                    throw th2;
                }
            }
            j3.e eVarX = bVar2.x();
            String text3 = textWithAccessibility.getText();
            if (offerButtonStateContent2 == null || (linkText = offerButtonStateContent2.getLinkText()) == null) {
                linkText = "Order Food";
            }
            return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, text3, linkText, false, !(text == null || text.length() == 0), eVarX, bookedStateActionItemColorInformation, true, (Boolean) null, this.actionItemAccessibilityHelper.getMobileOrderOfferAvailableAccessibilityText(accessibility2, accessibilityCurrentItemIndex, actionItemsCount, mobileOrderOffer.getTitle(), str + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + nbspString, offerButtonStateContent2 != null ? offerButtonStateContent2.getLinkText() : null), (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.d
                public final Object invoke() {
                    return OrionDiningExperienceToComposeUiModelMapper.configureMobileOrderActionView$lambda$0$1(this.a, mobileOrder, experience, parkName, isPreferred, partySize, currentExperienceIndex, currentItemIndex, screenContent);
                }
            }, 1289, (DefaultConstructorMarker) null);
        } catch (Throwable th3) {
            bVar2.s(iW3);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit configureMobileOrderActionView$lambda$0$1(OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionDiningMobileOrder orionDiningMobileOrder, OrionDiningExperience orionDiningExperience, String str, boolean z, int i, int i2, int i3, OrionTipBoardScreenContent orionTipBoardScreenContent) throws NoWhenBranchMatchedException {
        String text;
        OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionDiningExperienceToComposeUiModelMapper.analyticsHelper;
        String name = orionDiningExperience.getName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
        OrionDiningNextAvailableTime nextAvailableTime = orionDiningMobileOrder.getNextAvailableTime();
        LocalTime origStartTime = nextAvailableTime != null ? nextAvailableTime.getOrigStartTime() : null;
        OrionDiningNextAvailableTime nextAvailableTime2 = orionDiningMobileOrder.getNextAvailableTime();
        LocalTime origEndTime = nextAvailableTime2 != null ? nextAvailableTime2.getOrigEndTime() : null;
        String id = orionDiningExperience.getId();
        boolean preExistingPlan = orionDiningMobileOrder.getPreExistingPlan();
        if (z) {
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText();
        }
        orionDiningExperienceAnalyticsHelper.trackActionDiningMobileOrderCtaClicked(orionDiningMobileOrder, name, str, z, i, localDate, origStartTime, origEndTime, id, preExistingPlan, i2, i3, text);
        com.disney.wdpro.aligator.c navigator = orionDiningExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(orionDiningExperienceToComposeUiModelMapper.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DiningMobileOrder(orionDiningExperienceToComposeUiModelMapper.getFacilityInfo(orionDiningExperience), orionDiningMobileOrder.getWindowId(), orionDiningExperienceToComposeUiModelMapper.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null)))));
        }
        return Unit.INSTANCE;
    }

    private final OrionActionItemConfigurationModel configureReservationActionView(final OrionDiningExperience experience, final OrionTipBoardScreenContent screenContent, final OrionParkUiModel park, final boolean isPreferred, final int currentItemIndex, int actionItemsCount, final int currentExperienceIndex, int accessibilityCurrentItemIndex) {
        String stateText;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent;
        String linkText;
        String str;
        String displayNextAvailableTime;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2;
        OrionTipBoardScreenContent.OrionDineReservationOfferContent dineReservationOffer = screenContent.getDineReservationOffer();
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(dineReservationOffer.getTitle(), (String) null, 2, (DefaultConstructorMarker) null);
        final OrionDiningReservation dine = experience.getDine();
        if (dine == null) {
            return null;
        }
        if (!dine.getAvailable() && dine.getPreExistingPlan()) {
            if (dine.getPreExistingPlan()) {
                offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("BOOKED");
            } else {
                offerButtonStateContent2 = park.isOnboarded() ? (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("AVAILABLE_ONBOARDED") : (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("AVAILABLE_NOT_ONBOARDED");
            }
            String accessibility = offerButtonStateContent2 != null ? offerButtonStateContent2.getAccessibility() : null;
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent3 = (OrionTipBoardScreenContent.OfferButtonStateContent) screenContent.getDineReservationOffer().getStates().get("BOOKED");
            String enhancedStateText = offerButtonStateContent3 != null ? offerButtonStateContent3.getEnhancedStateText() : null;
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            if (enhancedStateText != null) {
                int iW = bVar.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar.n(enhancedStateText);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    bVar.s(iW);
                }
            }
            return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, textWithAccessibility.getText(), "", false, true, bVar.x(), OrionTipBoardActionItemComposableDefaults.INSTANCE.getBookedStateActionItemColorInformation(), true, (Boolean) null, this.actionItemAccessibilityHelper.getReservationOfferAvailableAccessibilityText(accessibility, accessibilityCurrentItemIndex, actionItemsCount, dineReservationOffer.getTitle(), enhancedStateText, ""), (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.e
                public final Object invoke() {
                    return OrionDiningExperienceToComposeUiModelMapper.configureReservationActionView$lambda$0$1(this.a, experience, park, dine, isPreferred, screenContent, currentExperienceIndex, currentItemIndex);
                }
            }, 1289, (DefaultConstructorMarker) null);
        }
        String str2 = "";
        if (!dine.getAvailable()) {
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent4 = (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("UNAVAILABLE");
            String accessibility2 = offerButtonStateContent4 != null ? offerButtonStateContent4.getAccessibility() : null;
            if (offerButtonStateContent4 != null && (stateText = offerButtonStateContent4.getStateText()) != null) {
                str2 = stateText;
            }
            j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
            int iW2 = bVar2.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
            try {
                bVar2.n(str2);
                Unit unit2 = Unit.INSTANCE;
                return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, textWithAccessibility.getText(), (String) null, false, false, bVar2.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, this.actionItemAccessibilityHelper.getReservationOfferUnavailableAccessibilityText(accessibility2, accessibilityCurrentItemIndex, actionItemsCount, dineReservationOffer.getTitle(), str2), (String) null, (Function0) null, 3357, (DefaultConstructorMarker) null);
            } finally {
                bVar2.s(iW2);
            }
        }
        if (dine.getPreExistingPlan()) {
            offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("BOOKED");
        } else {
            offerButtonStateContent = park.isOnboarded() ? (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("AVAILABLE_ONBOARDED") : (OrionTipBoardScreenContent.OfferButtonStateContent) dineReservationOffer.getStates().get("AVAILABLE_NOT_ONBOARDED");
        }
        if (offerButtonStateContent == null || (linkText = offerButtonStateContent.getLinkText()) == null) {
            linkText = "Make a Reservation";
        }
        String str3 = linkText;
        String accessibility3 = offerButtonStateContent != null ? offerButtonStateContent.getAccessibility() : null;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent5 = (OrionTipBoardScreenContent.OfferButtonStateContent) screenContent.getDineReservationOffer().getStates().get("BOOKED");
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(offerButtonStateContent5 != null ? offerButtonStateContent5.getEnhancedStateText() : null, "");
        TextWithAccessibility textWithAccessibility2 = dine.getPreExistingPlan() ? accessibilityText : null;
        String stateText2 = (dine.getPreExistingPlan() || offerButtonStateContent == null) ? null : offerButtonStateContent.getStateText();
        String displayNextAvailableTime2 = dine.getDisplayNextAvailableTime();
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(displayNextAvailableTime2 != null ? displayNextAvailableTime2 : "", (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(R.style.OrionTipboardTimeStyle), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        if (!park.isOnboarded() || dine.getPreExistingPlan()) {
            mATextStyleConfig = null;
        }
        OrionExperienceActionItemColorInformation bookedStateActionItemColorInformation = dine.getPreExistingPlan() ? OrionTipBoardActionItemComposableDefaults.INSTANCE.getBookedStateActionItemColorInformation() : OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
        j3.e.b bVar3 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
        if (textWithAccessibility2 != null) {
            int iW3 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
            try {
                bVar3.n(textWithAccessibility2.getText());
                bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                Unit unit3 = Unit.INSTANCE;
                bVar3.s(iW3);
            } catch (Throwable th) {
                bVar3.s(iW3);
                throw th;
            }
        }
        if (stateText2 != null) {
            int iW4 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
            try {
                bVar3.n(stateText2);
                bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                Unit unit4 = Unit.INSTANCE;
                bVar3.s(iW4);
            } catch (Throwable th2) {
                bVar3.s(iW4);
                throw th2;
            }
        }
        if (park.isOnboarded() && !dine.getPreExistingPlan() && (displayNextAvailableTime = dine.getDisplayNextAvailableTime()) != null) {
            int iW5 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getBlackFont18SpanStyle());
            try {
                bVar3.n(displayNextAvailableTime);
                Unit unit5 = Unit.INSTANCE;
                bVar3.s(iW5);
            } catch (Throwable th3) {
                bVar3.s(iW5);
                throw th3;
            }
        }
        j3.e eVarX = bVar3.x();
        String text = textWithAccessibility.getText();
        OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper = this.actionItemAccessibilityHelper;
        String title = dineReservationOffer.getTitle();
        if (mATextStyleConfig != null) {
            str = accessibilityText.getText() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + stateText2 + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + mATextStyleConfig.getTextWithAccessibility().getAccessibilityText();
        } else {
            str = accessibilityText.getText() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + stateText2;
        }
        String reservationOfferAvailableAccessibilityText = orionActionItemAccessibilityHelper.getReservationOfferAvailableAccessibilityText(accessibility3, accessibilityCurrentItemIndex, actionItemsCount, title, str, str3);
        String text2 = textWithAccessibility2 != null ? textWithAccessibility2.getText() : null;
        return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, text, str3, false, !(text2 == null || text2.length() == 0), eVarX, bookedStateActionItemColorInformation, false, (Boolean) null, reservationOfferAvailableAccessibilityText, (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.f
            public final Object invoke() {
                return OrionDiningExperienceToComposeUiModelMapper.configureReservationActionView$lambda$0$5(this.a, experience, park, dine, isPreferred, screenContent, currentExperienceIndex, currentItemIndex);
            }
        }, 1417, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit configureReservationActionView$lambda$0$1(OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionDiningExperience orionDiningExperience, OrionParkUiModel orionParkUiModel, OrionDiningReservation orionDiningReservation, boolean z, OrionTipBoardScreenContent orionTipBoardScreenContent, int i, int i2) throws NoWhenBranchMatchedException {
        String text;
        OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionDiningExperienceToComposeUiModelMapper.analyticsHelper;
        String name = orionDiningExperience.getName();
        String parkName = orionParkUiModel.getParkName();
        int size = orionParkUiModel.getOnboardedGuests().size();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
        String nextAvailableTime = orionDiningReservation.getNextAvailableTime();
        String id = orionDiningExperience.getId();
        String displayNextAvailableTime = orionDiningReservation.getDisplayNextAvailableTime();
        boolean preExistingPlan = orionDiningReservation.getPreExistingPlan();
        if (z) {
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText();
        }
        orionDiningExperienceAnalyticsHelper.trackActionDiningReservationCtaClicked(orionDiningReservation, name, parkName, z, size, localDate, nextAvailableTime, displayNextAvailableTime, id, preExistingPlan, i, i2, text);
        com.disney.wdpro.aligator.c navigator = orionDiningExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            OrionExternalDeepLinkFactory orionExternalDeepLinkFactory = orionDiningExperienceToComposeUiModelMapper.deepLinkFactory;
            OrionFacilityInfo facilityInfo = orionDiningExperienceToComposeUiModelMapper.getFacilityInfo(orionDiningExperience);
            String string = orionDiningExperienceToComposeUiModelMapper.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
            Integer numValueOf = Integer.valueOf(orionParkUiModel.getOnboardedGuests().size());
            navigator.o(orionExternalDeepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DiningReservation(facilityInfo, string, numValueOf.intValue() > 0 ? numValueOf : null)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit configureReservationActionView$lambda$0$5(OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionDiningExperience orionDiningExperience, OrionParkUiModel orionParkUiModel, OrionDiningReservation orionDiningReservation, boolean z, OrionTipBoardScreenContent orionTipBoardScreenContent, int i, int i2) throws NoWhenBranchMatchedException {
        String text;
        OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionDiningExperienceToComposeUiModelMapper.analyticsHelper;
        String name = orionDiningExperience.getName();
        String parkName = orionParkUiModel.getParkName();
        int size = orionParkUiModel.getOnboardedGuests().size();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
        String nextAvailableTime = orionDiningReservation.getNextAvailableTime();
        String id = orionDiningExperience.getId();
        String displayNextAvailableTime = orionDiningReservation.getDisplayNextAvailableTime();
        boolean preExistingPlan = orionDiningReservation.getPreExistingPlan();
        if (z) {
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText();
        }
        orionDiningExperienceAnalyticsHelper.trackActionDiningReservationCtaClicked(orionDiningReservation, name, parkName, z, size, localDate, nextAvailableTime, displayNextAvailableTime, id, preExistingPlan, i, i2, text);
        com.disney.wdpro.aligator.c navigator = orionDiningExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            OrionExternalDeepLinkFactory orionExternalDeepLinkFactory = orionDiningExperienceToComposeUiModelMapper.deepLinkFactory;
            OrionFacilityInfo facilityInfo = orionDiningExperienceToComposeUiModelMapper.getFacilityInfo(orionDiningExperience);
            String string = orionDiningExperienceToComposeUiModelMapper.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null));
            Integer numValueOf = Integer.valueOf(orionParkUiModel.getOnboardedGuests().size());
            navigator.o(orionExternalDeepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DiningReservation(facilityInfo, string, numValueOf.intValue() > 0 ? numValueOf : null)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    private final OrionActionItemConfigurationModel configureWalkupActionView(final OrionDiningExperience experience, final String parkName, final boolean isPreferred, final int partySize, final OrionTipBoardScreenContent screenContent, final int currentItemIndex, int actionItemsCount, final int currentExperienceIndex, int accessibilityCurrentItemIndex) {
        String stateText;
        String linkText;
        String linkText2;
        String text;
        TextWithAccessibility text2;
        final OrionFacilityInfo facilityInfo = getFacilityInfo(experience);
        OrionTipBoardScreenContent.OrionWalkUpOfferContent walkUpOffer = screenContent.getWalkUpOffer();
        final OrionDiningWalkUp walkUp = experience.getWalkUp();
        if (walkUp == null) {
            return null;
        }
        String title = walkUpOffer.getTitle();
        String str = "";
        if (!walkUp.getAvailable()) {
            if (walkUp.getAvailable() || !walkUp.getPreExistingPlan()) {
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent = (OrionTipBoardScreenContent.OfferButtonStateContent) walkUpOffer.getStates().get("UNAVAILABLE");
                String accessibility = offerButtonStateContent != null ? offerButtonStateContent.getAccessibility() : null;
                OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent2 = (OrionTipBoardScreenContent.OfferButtonStateContent) walkUpOffer.getStates().get("UNAVAILABLE");
                if (offerButtonStateContent2 != null && (stateText = offerButtonStateContent2.getStateText()) != null) {
                    str = stateText;
                }
                j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
                int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getHeavyFont14SpanStyle());
                try {
                    bVar.n(str);
                    Unit unit = Unit.INSTANCE;
                    return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, title, (String) null, false, false, bVar.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), false, (Boolean) null, this.actionItemAccessibilityHelper.getWalkUpOfferUnavailableAccessibilityText(accessibility, accessibilityCurrentItemIndex, actionItemsCount, walkUpOffer.getTitle(), str), (String) null, (Function0) null, 3357, (DefaultConstructorMarker) null);
                } finally {
                    bVar.s(iW);
                }
            }
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent3 = (OrionTipBoardScreenContent.OfferButtonStateContent) walkUpOffer.getStates().get("BOOKED");
            String accessibility2 = offerButtonStateContent3 != null ? offerButtonStateContent3.getAccessibility() : null;
            OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent4 = (OrionTipBoardScreenContent.OfferButtonStateContent) walkUpOffer.getStates().get("BOOKED");
            String str2 = (offerButtonStateContent4 == null || (linkText = offerButtonStateContent4.getLinkText()) == null) ? "" : linkText;
            String enhancedStateText = offerButtonStateContent4 != null ? offerButtonStateContent4.getEnhancedStateText() : null;
            j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            if (enhancedStateText != null) {
                int iW2 = bVar2.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
                try {
                    bVar2.n(enhancedStateText);
                    bVar2.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    Unit unit2 = Unit.INSTANCE;
                    bVar2.s(iW2);
                } catch (Throwable th) {
                    bVar2.s(iW2);
                    throw th;
                }
            }
            OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults2 = OrionTipBoardActionItemComposableDefaults.INSTANCE;
            int iW3 = bVar2.w(orionTipBoardActionItemComposableDefaults2.getRomanFont14SpanStyle());
            try {
                bVar2.n("");
                Unit unit3 = Unit.INSTANCE;
                bVar2.s(iW3);
                return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, title, !walkUp.getPreExistingPlan() ? str2 : "", false, !(enhancedStateText == null || enhancedStateText.length() == 0), bVar2.x(), orionTipBoardActionItemComposableDefaults2.getBookedStateActionItemColorInformation(), true, (Boolean) null, this.actionItemAccessibilityHelper.getWalkUpOfferAvailableAccessibilityText(accessibility2, accessibilityCurrentItemIndex, actionItemsCount, walkUpOffer.getTitle(), "", str2), (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.c
                    public final Object invoke() {
                        return OrionDiningExperienceToComposeUiModelMapper.configureWalkupActionView$lambda$0$5(this.a, experience, isPreferred, screenContent, walkUp, parkName, partySize, currentExperienceIndex, currentItemIndex, facilityInfo);
                    }
                }, 1289, (DefaultConstructorMarker) null);
            } catch (Throwable th2) {
                bVar2.s(iW3);
                throw th2;
            }
        }
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent5 = (OrionTipBoardScreenContent.OfferButtonStateContent) walkUpOffer.getStates().get("AVAILABLE");
        String accessibility3 = offerButtonStateContent5 != null ? offerButtonStateContent5.getAccessibility() : null;
        OrionTipBoardScreenContent.OfferButtonStateContent offerButtonStateContent6 = (OrionTipBoardScreenContent.OfferButtonStateContent) walkUpOffer.getStates().get("AVAILABLE");
        String waitTime = walkUp.getWaitTime();
        if (waitTime == null) {
            waitTime = "";
        } else {
            if (walkUp.getPreExistingPlan()) {
                waitTime = null;
            }
            if (waitTime == null) {
                waitTime = "";
            }
        }
        String stateText2 = offerButtonStateContent6 != null ? offerButtonStateContent6.getStateText() : null;
        if (walkUp.getPreExistingPlan()) {
            stateText2 = null;
        }
        if (stateText2 == null) {
            stateText2 = "";
        }
        if (offerButtonStateContent6 == null || (linkText2 = offerButtonStateContent6.getLinkText()) == null) {
            linkText2 = "Join List";
        }
        String str3 = linkText2;
        if (walkUp.getPreExistingPlan()) {
            OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) screenContent.getEntitlements().get("WALK_UP");
            if (orionTextWithIcon == null || (text2 = orionTextWithIcon.getText()) == null || (text = text2.getText()) == null) {
                text = "Joined";
            }
        } else {
            text = null;
        }
        OrionExperienceActionItemColorInformation bookedStateActionItemColorInformation = walkUp.getPreExistingPlan() ? OrionTipBoardActionItemComposableDefaults.INSTANCE.getBookedStateActionItemColorInformation() : OrionTipBoardActionItemComposableDefaults.INSTANCE.getNonBookedStateActionItemColorInformation();
        j3.e.b bVar3 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
        if (text != null) {
            int iW4 = bVar3.w(OrionTipBoardActionItemComposableDefaults.INSTANCE.getRomanFont14SpanStyle());
            try {
                bVar3.n(text);
                bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                Unit unit4 = Unit.INSTANCE;
                bVar3.s(iW4);
            } catch (Throwable th3) {
                bVar3.s(iW4);
                throw th3;
            }
        }
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults3 = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW5 = bVar3.w(orionTipBoardActionItemComposableDefaults3.getBlackFont18SpanStyle());
        try {
            bVar3.n(waitTime);
            bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
            Unit unit5 = Unit.INSTANCE;
            bVar3.s(iW5);
            int iW6 = bVar3.w(orionTipBoardActionItemComposableDefaults3.getRomanFont14SpanStyle());
            try {
                bVar3.n(stateText2);
                bVar3.s(iW6);
                j3.e eVarX = bVar3.x();
                final String str4 = waitTime;
                return new OrionActionItemConfigurationModel((OrionActionItemIconConfiguration) null, title, !walkUp.getPreExistingPlan() ? str3 : "", false, !(text == null || text.length() == 0), eVarX, bookedStateActionItemColorInformation, true, (Boolean) null, this.actionItemAccessibilityHelper.getWalkUpOfferAvailableAccessibilityText(accessibility3, accessibilityCurrentItemIndex, actionItemsCount, walkUpOffer.getTitle(), waitTime + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + stateText2, str3), (String) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.b
                    public final Object invoke() {
                        return OrionDiningExperienceToComposeUiModelMapper.configureWalkupActionView$lambda$0$3(this.a, experience, isPreferred, screenContent, walkUp, parkName, partySize, str4, currentExperienceIndex, currentItemIndex, facilityInfo);
                    }
                }, 1289, (DefaultConstructorMarker) null);
            } catch (Throwable th4) {
                bVar3.s(iW6);
                throw th4;
            }
        } catch (Throwable th5) {
            bVar3.s(iW5);
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit configureWalkupActionView$lambda$0$3(OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionDiningExperience orionDiningExperience, boolean z, OrionTipBoardScreenContent orionTipBoardScreenContent, OrionDiningWalkUp orionDiningWalkUp, String str, int i, String str2, int i2, int i3, OrionFacilityInfo orionFacilityInfo) throws NoWhenBranchMatchedException {
        String text;
        OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionDiningExperienceToComposeUiModelMapper.analyticsHelper;
        String name = orionDiningExperience.getName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
        String id = orionDiningExperience.getId();
        AnalyticsViewType viewType = OrionCommonAnalyticsKt.getViewType(orionDiningExperience);
        if (z) {
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText();
        }
        orionDiningExperienceAnalyticsHelper.trackActionWalkUpListJoinListCtaClicked(orionDiningWalkUp, name, z, str, i, localDate, str2, viewType, id, i2, i3, text);
        com.disney.wdpro.aligator.c navigator = orionDiningExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(orionDiningExperienceToComposeUiModelMapper.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DiningWalkUp(orionFacilityInfo, orionDiningExperienceToComposeUiModelMapper.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null)))));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit configureWalkupActionView$lambda$0$5(OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionDiningExperience orionDiningExperience, boolean z, OrionTipBoardScreenContent orionTipBoardScreenContent, OrionDiningWalkUp orionDiningWalkUp, String str, int i, int i2, int i3, OrionFacilityInfo orionFacilityInfo) throws NoWhenBranchMatchedException {
        String text;
        OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionDiningExperienceToComposeUiModelMapper.analyticsHelper;
        String name = orionDiningExperience.getName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
        String id = orionDiningExperience.getId();
        AnalyticsViewType viewType = OrionCommonAnalyticsKt.getViewType(orionDiningExperience);
        if (z) {
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            text = orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText();
        }
        orionDiningExperienceAnalyticsHelper.trackActionWalkUpListJoinListCtaClicked(orionDiningWalkUp, name, z, str, i, localDate, "", viewType, id, i2, i3, text);
        com.disney.wdpro.aligator.c navigator = orionDiningExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(orionDiningExperienceToComposeUiModelMapper.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DiningWalkUp(orionFacilityInfo, orionDiningExperienceToComposeUiModelMapper.internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null)))));
        }
        return Unit.INSTANCE;
    }

    private final int getActionItemsCount(OrionDiningExperience experience) {
        int i = experience.getWalkUp() != null ? 1 : 0;
        if (experience.getMobileOrder() != null) {
            i++;
        }
        return experience.getDine() != null ? i + 1 : i;
    }

    private final OrionFacilityInfo getFacilityInfo(OrionDiningExperience orionDiningExperience) {
        return new OrionFacilityInfo(orionDiningExperience.getId(), orionDiningExperience.getType(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionDiningExperience orionDiningExperience, OrionFacilityInfo orionFacilityInfo, int i, String str, Integer num) {
        LocalDateTime localDateTimeNow;
        String waitTime;
        LocalTime localTime;
        LocalTime localTime2;
        OrionDiningNextAvailableTime nextAvailableTime;
        o oVar = orionDiningExperienceToComposeUiModelMapper.crashHelper;
        try {
            if (orionDiningExperience.getMobileOrder() != null) {
                LocalDate localDate = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
                OrionDiningMobileOrder mobileOrder = orionDiningExperience.getMobileOrder();
                if (mobileOrder == null || (nextAvailableTime = mobileOrder.getNextAvailableTime()) == null || (localTime2 = nextAvailableTime.getOrigStartTime()) == null) {
                    localTime2 = orionDiningExperienceToComposeUiModelMapper.toLocalTime(orionDiningExperienceToComposeUiModelMapper.time);
                }
                localDateTimeNow = LocalDateTime.of(localDate, localTime2);
            } else if (orionDiningExperience.getDine() != null) {
                LocalDate localDate2 = TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time);
                OrionDiningReservation dine = orionDiningExperience.getDine();
                if (dine == null || (localTime = dine.getOrigNextAvailableTime()) == null) {
                    localTime = orionDiningExperienceToComposeUiModelMapper.toLocalTime(orionDiningExperienceToComposeUiModelMapper.time);
                }
                localDateTimeNow = LocalDateTime.of(localDate2, localTime);
            } else if (orionDiningExperience.getWalkUp() != null) {
                OrionDiningWalkUp walkUp = orionDiningExperience.getWalkUp();
                if (walkUp == null || (waitTime = walkUp.getWaitTime()) == null) {
                    waitTime = "0";
                }
                localDateTimeNow = TimeExtensionsKt.toLocalDateTime(orionDiningExperienceToComposeUiModelMapper.time).plusMinutes(Long.parseLong(waitTime));
            } else {
                localDateTimeNow = LocalDateTime.now();
            }
            MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(new MAAnalyticsSearchDataFactory(orionDiningExperienceToComposeUiModelMapper.time), localDateTimeNow, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(orionDiningExperienceToComposeUiModelMapper.time), 2, (Object) null);
            OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper = orionDiningExperienceToComposeUiModelMapper.analyticsHelper;
            OrionDiningReservation dine2 = orionDiningExperience.getDine();
            orionDiningExperienceAnalyticsHelper.trackActionDiningExperienceClicked(orionDiningExperience, true, dine2 != null ? dine2.getPreExistingPlan() : false, i, mAAnalyticsSearchDataCreate$default, str, num, orionFacilityInfo);
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
        NavigationEntry<?> navigationEntry = orionDiningExperience.getMobileOrder() != null ? orionDiningExperienceToComposeUiModelMapper.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.OppDetails(orionFacilityInfo)) : orionDiningExperienceToComposeUiModelMapper.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetails(orionFacilityInfo));
        com.disney.wdpro.aligator.c navigator = orionDiningExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(navigationEntry);
        }
        return Unit.INSTANCE;
    }

    private final LocalTime toLocalTime(x xVar) {
        LocalTime localTime = TimeExtensionsKt.toLocalDateTime(xVar).toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        return localTime;
    }

    @NotNull
    public final OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel invoke(@NotNull final OrionDiningExperience experience, @NotNull OrionTipBoardScreenContent screenContent, @NotNull OrionParkUiModel park, boolean isPreferred, final int currentDiningExperienceIndex, @NotNull final String section, @Nullable final Integer partySize) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        int actionItemsCount = getActionItemsCount(experience);
        int i = 2;
        int i2 = 1;
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureWalkupActionView = configureWalkupActionView(experience, park.getParkName(), isPreferred, park.getOnboardedGuests().size(), screenContent, 2, actionItemsCount, currentDiningExperienceIndex, 1);
        if (orionActionItemConfigurationModelConfigureWalkupActionView != null) {
            i = 3;
            i2 = 2;
        }
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureMobileOrderActionView = configureMobileOrderActionView(experience, park.getParkName(), isPreferred, park.getOnboardedGuests().size(), screenContent, i, actionItemsCount, currentDiningExperienceIndex, i2);
        if (orionActionItemConfigurationModelConfigureMobileOrderActionView != null) {
            i++;
            i2++;
        }
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureReservationActionView = configureReservationActionView(experience, screenContent, park, isPreferred, i, actionItemsCount, currentDiningExperienceIndex, i2);
        final OrionFacilityInfo facilityInfo = getFacilityInfo(experience);
        String facets = experience.getFacets();
        String imageUrl = experience.getImageUrl();
        MAImageAssetType.MAImageUrl mAResourceImage = (imageUrl == null || imageUrl.length() <= 0) ? new MAImageAssetType.MAResourceImage(com.disney.wdpro.ma.orion.compose.ui.R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null) : new MAImageAssetType.MAImageUrl(imageUrl, Integer.valueOf(com.disney.wdpro.ma.orion.compose.ui.R.drawable.ic_avatar_default_square), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
        MAImageAssetType.MAImageUrl mAImageUrl = mAResourceImage;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (orionActionItemConfigurationModelConfigureWalkupActionView != null) {
            listCreateListBuilder.add(orionActionItemConfigurationModelConfigureWalkupActionView);
        }
        if (orionActionItemConfigurationModelConfigureMobileOrderActionView != null) {
            listCreateListBuilder.add(orionActionItemConfigurationModelConfigureMobileOrderActionView);
        }
        if (orionActionItemConfigurationModelConfigureReservationActionView != null) {
            listCreateListBuilder.add(orionActionItemConfigurationModelConfigureReservationActionView);
        }
        return new OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel(new OrionTipBoardExperienceCardDataConfig(new OrionExperienceHeaderDetailsContentConfig(mAImageUrl, experience.getName(), facets, (TextWithAccessibility) null, (g3) null, (g3) null, 56, (DefaultConstructorMarker) null), CollectionsKt.build(listCreateListBuilder), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.a
            public final Object invoke() {
                return OrionDiningExperienceToComposeUiModelMapper.invoke$lambda$2(this.a, experience, facilityInfo, currentDiningExperienceIndex, section, partySize);
            }
        }), facilityInfo);
    }
}
