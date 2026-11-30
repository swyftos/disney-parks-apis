package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.review_order.OrionFlexModsReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MAOriginalFooterComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionPlansListDelegateAdapter;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001;B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0012JG\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020!H\u0002¢\u0006\u0004\b\u000f\u0010\"J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020#H\u0002¢\u0006\u0004\b\u000f\u0010$J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020%H\u0002¢\u0006\u0004\b\u000f\u0010&J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020'H\u0002¢\u0006\u0004\b\u000f\u0010(J\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020)H\u0002¢\u0006\u0004\b\u000f\u0010*J\u001b\u0010/\u001a\u00020.*\u00020+2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J4\u00105\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r03j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`42\u0006\u00102\u001a\u000201H\u0086\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;", "yourPartyViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;", "orionPlanMapper", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$CreatedOffer;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "transformToItems", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$CreatedOffer;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$AllGuestsIneligible;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$AllGuestsIneligible;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "facility", "", "isAvailable", "Ljava/time/LocalDate;", "validOn", "Lkotlin/Function0;", "", "onSeeImportantDetailsClicked", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;", "getExperienceDetailsDiffUtilItem", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;ZLjava/time/LocalDate;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferNotFound;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferNotFound;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$UnableToDisplay;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$UnableToDisplay;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "", "stateKey", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitleTextWithAccessibility", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/commons/x;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,442:1\n113#2:443\n113#2:444\n113#2:445\n113#2:446\n1563#3:447\n1634#3,3:448\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory\n*L\n157#1:443\n158#1:444\n159#1:445\n160#1:446\n177#1:447\n177#1:448,3\n*E\n"})
public final class OrionFlexModsReviewDetailsViewTypeFactory implements MACoreCollectionExtensions {
    public static final int $stable = 8;

    @NotNull
    private final OrionPlanMapper orionPlanMapper;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final x time;

    @NotNull
    private final OrionYourPartyViewTypeProvider yourPartyViewTypeProvider;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "CreatedOffer", "OfferFoundWithPlansLoading", "OfferFoundWithPlansRetrieved", "OfferFoundWithPlanServiceFailure", "AllGuestsIneligible", "OfferNotFound", "UnableToDisplay", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$CreatedOffer;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferNotFound;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionFlexModsReviewOrderScreenContent screenContent;

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003JS\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "facility", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "ineligiblePartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onChangePartyCtaClicked", "Lkotlin/Function0;", "", "usesAdmissionTypeIcons", "", "originalFooterType", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;Ljava/util/List;Lkotlin/jvm/functions/Function0;ZLcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "getFacility", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "getIneligiblePartyMembers", "()Ljava/util/List;", "getOnChangePartyCtaClicked", "()Lkotlin/jvm/functions/Function0;", "getUsesAdmissionTypeIcons", "()Z", "getOriginalFooterType", "()Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsIneligible extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFlexModsFacilityInfo facility;

            @NotNull
            private final List<OrionGuestModel> ineligiblePartyMembers;

            @NotNull
            private final Function0<Unit> onChangePartyCtaClicked;

            @Nullable
            private final OrionReviewOriginalFooterType originalFooterType;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;
            private final boolean usesAdmissionTypeIcons;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsIneligible(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, @NotNull OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, @NotNull List<OrionGuestModel> list, @NotNull Function0<Unit> function0, boolean z, @Nullable OrionReviewOriginalFooterType orionReviewOriginalFooterType) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionFlexModsFacilityInfo, "facility");
                Intrinsics.checkNotNullParameter(list, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(function0, "onChangePartyCtaClicked");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
                this.facility = orionFlexModsFacilityInfo;
                this.ineligiblePartyMembers = list;
                this.onChangePartyCtaClicked = function0;
                this.usesAdmissionTypeIcons = z;
                this.originalFooterType = orionReviewOriginalFooterType;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsIneligible copy$default(AllGuestsIneligible allGuestsIneligible, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, List list, Function0 function0, boolean z, OrionReviewOriginalFooterType orionReviewOriginalFooterType, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsReviewOrderScreenContent = allGuestsIneligible.screenContent;
                }
                if ((i & 2) != 0) {
                    orionFlexModsFacilityInfo = allGuestsIneligible.facility;
                }
                if ((i & 4) != 0) {
                    list = allGuestsIneligible.ineligiblePartyMembers;
                }
                if ((i & 8) != 0) {
                    function0 = allGuestsIneligible.onChangePartyCtaClicked;
                }
                if ((i & 16) != 0) {
                    z = allGuestsIneligible.usesAdmissionTypeIcons;
                }
                if ((i & 32) != 0) {
                    orionReviewOriginalFooterType = allGuestsIneligible.originalFooterType;
                }
                boolean z2 = z;
                OrionReviewOriginalFooterType orionReviewOriginalFooterType2 = orionReviewOriginalFooterType;
                return allGuestsIneligible.copy(orionFlexModsReviewOrderScreenContent, orionFlexModsFacilityInfo, list, function0, z2, orionReviewOriginalFooterType2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFlexModsFacilityInfo getFacility() {
                return this.facility;
            }

            @NotNull
            public final List<OrionGuestModel> component3() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.onChangePartyCtaClicked;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getUsesAdmissionTypeIcons() {
                return this.usesAdmissionTypeIcons;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final OrionReviewOriginalFooterType getOriginalFooterType() {
                return this.originalFooterType;
            }

            @NotNull
            public final AllGuestsIneligible copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent, @NotNull OrionFlexModsFacilityInfo facility, @NotNull List<OrionGuestModel> ineligiblePartyMembers, @NotNull Function0<Unit> onChangePartyCtaClicked, boolean usesAdmissionTypeIcons, @Nullable OrionReviewOriginalFooterType originalFooterType) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(facility, "facility");
                Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
                return new AllGuestsIneligible(screenContent, facility, ineligiblePartyMembers, onChangePartyCtaClicked, usesAdmissionTypeIcons, originalFooterType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsIneligible)) {
                    return false;
                }
                AllGuestsIneligible allGuestsIneligible = (AllGuestsIneligible) other;
                return Intrinsics.areEqual(this.screenContent, allGuestsIneligible.screenContent) && Intrinsics.areEqual(this.facility, allGuestsIneligible.facility) && Intrinsics.areEqual(this.ineligiblePartyMembers, allGuestsIneligible.ineligiblePartyMembers) && Intrinsics.areEqual(this.onChangePartyCtaClicked, allGuestsIneligible.onChangePartyCtaClicked) && this.usesAdmissionTypeIcons == allGuestsIneligible.usesAdmissionTypeIcons && Intrinsics.areEqual(this.originalFooterType, allGuestsIneligible.originalFooterType);
            }

            @NotNull
            public final OrionFlexModsFacilityInfo getFacility() {
                return this.facility;
            }

            @NotNull
            public final List<OrionGuestModel> getIneligiblePartyMembers() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final Function0<Unit> getOnChangePartyCtaClicked() {
                return this.onChangePartyCtaClicked;
            }

            @Nullable
            public final OrionReviewOriginalFooterType getOriginalFooterType() {
                return this.originalFooterType;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public final boolean getUsesAdmissionTypeIcons() {
                return this.usesAdmissionTypeIcons;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.screenContent.hashCode() * 31) + this.facility.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + this.onChangePartyCtaClicked.hashCode()) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31;
                OrionReviewOriginalFooterType orionReviewOriginalFooterType = this.originalFooterType;
                return iHashCode + (orionReviewOriginalFooterType == null ? 0 : orionReviewOriginalFooterType.hashCode());
            }

            @NotNull
            public String toString() {
                return "AllGuestsIneligible(screenContent=" + this.screenContent + ", facility=" + this.facility + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", onChangePartyCtaClicked=" + this.onChangePartyCtaClicked + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", originalFooterType=" + this.originalFooterType + ")";
            }
        }

        @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003J\t\u0010=\u001a\u00020\u0011HÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013HÆ\u0003J\t\u0010B\u001a\u00020\u001aHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u001cHÆ\u0003J½\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001J\u0013\u0010E\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020KHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006L"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$CreatedOffer;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "validOn", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_END_TIME, "timeChangedWarning", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "eligiblePartyMembers", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "ineligiblePartyMembers", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "facility", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "onSeeImportantDetailsClicked", "onChangePartyCtaClicked", "usesAdmissionTypeIcons", "", "originalFooterType", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "getValidOn", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getTimeChangedWarning", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getEligiblePartyMembers", "()Ljava/util/List;", "getIneligiblePartyMembers", "getFacility", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "getOnSeeImportantDetailsClicked", "getOnChangePartyCtaClicked", "getUsesAdmissionTypeIcons", "()Z", "getOriginalFooterType", "()Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CreatedOffer extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers;

            @NotNull
            private final LocalTime endTime;

            @NotNull
            private final OrionFlexModsFacilityInfo facility;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final List<OrionGuestModel> ineligiblePartyMembers;

            @NotNull
            private final Function0<Unit> onChangePartyCtaClicked;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @Nullable
            private final OrionReviewOriginalFooterType originalFooterType;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;

            @NotNull
            private final LocalTime startTime;

            @Nullable
            private final OrionTextWithIcon timeChangedWarning;
            private final boolean usesAdmissionTypeIcons;

            @NotNull
            private final LocalDate validOn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CreatedOffer(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @Nullable OrionTextWithIcon orionTextWithIcon, @NotNull List<MAPartyMemberAdapter.MAPartyGuestModel> list, @NotNull List<OrionGuestModel> list2, @NotNull OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, boolean z, @Nullable OrionReviewOriginalFooterType orionReviewOriginalFooterType) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(localDate, "validOn");
                Intrinsics.checkNotNullParameter(localTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
                Intrinsics.checkNotNullParameter(localTime2, ServicesConstants.URL_PARAM_MENU_END_TIME);
                Intrinsics.checkNotNullParameter(list, "eligiblePartyMembers");
                Intrinsics.checkNotNullParameter(list2, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(orionFlexModsFacilityInfo, "facility");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(function2, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(function3, "onChangePartyCtaClicked");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
                this.validOn = localDate;
                this.startTime = localTime;
                this.endTime = localTime2;
                this.timeChangedWarning = orionTextWithIcon;
                this.eligiblePartyMembers = list;
                this.ineligiblePartyMembers = list2;
                this.facility = orionFlexModsFacilityInfo;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
                this.onSeeImportantDetailsClicked = function2;
                this.onChangePartyCtaClicked = function3;
                this.usesAdmissionTypeIcons = z;
                this.originalFooterType = orionReviewOriginalFooterType;
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component10() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final Function0<Unit> component11() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            public final Function0<Unit> component12() {
                return this.onChangePartyCtaClicked;
            }

            /* JADX INFO: renamed from: component13, reason: from getter */
            public final boolean getUsesAdmissionTypeIcons() {
                return this.usesAdmissionTypeIcons;
            }

            @Nullable
            /* JADX INFO: renamed from: component14, reason: from getter */
            public final OrionReviewOriginalFooterType getOriginalFooterType() {
                return this.originalFooterType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LocalDate getValidOn() {
                return this.validOn;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LocalTime getStartTime() {
                return this.startTime;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final LocalTime getEndTime() {
                return this.endTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final OrionTextWithIcon getTimeChangedWarning() {
                return this.timeChangedWarning;
            }

            @NotNull
            public final List<MAPartyMemberAdapter.MAPartyGuestModel> component6() {
                return this.eligiblePartyMembers;
            }

            @NotNull
            public final List<OrionGuestModel> component7() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final OrionFlexModsFacilityInfo getFacility() {
                return this.facility;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component9() {
                return this.getContainerState;
            }

            @NotNull
            public final CreatedOffer copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent, @NotNull LocalDate validOn, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @Nullable OrionTextWithIcon timeChangedWarning, @NotNull List<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers, @NotNull List<OrionGuestModel> ineligiblePartyMembers, @NotNull OrionFlexModsFacilityInfo facility, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function0<Unit> onSeeImportantDetailsClicked, @NotNull Function0<Unit> onChangePartyCtaClicked, boolean usesAdmissionTypeIcons, @Nullable OrionReviewOriginalFooterType originalFooterType) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(validOn, "validOn");
                Intrinsics.checkNotNullParameter(startTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
                Intrinsics.checkNotNullParameter(endTime, ServicesConstants.URL_PARAM_MENU_END_TIME);
                Intrinsics.checkNotNullParameter(eligiblePartyMembers, "eligiblePartyMembers");
                Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(facility, "facility");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
                return new CreatedOffer(screenContent, validOn, startTime, endTime, timeChangedWarning, eligiblePartyMembers, ineligiblePartyMembers, facility, getContainerState, onContainerStateChange, onSeeImportantDetailsClicked, onChangePartyCtaClicked, usesAdmissionTypeIcons, originalFooterType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CreatedOffer)) {
                    return false;
                }
                CreatedOffer createdOffer = (CreatedOffer) other;
                return Intrinsics.areEqual(this.screenContent, createdOffer.screenContent) && Intrinsics.areEqual(this.validOn, createdOffer.validOn) && Intrinsics.areEqual(this.startTime, createdOffer.startTime) && Intrinsics.areEqual(this.endTime, createdOffer.endTime) && Intrinsics.areEqual(this.timeChangedWarning, createdOffer.timeChangedWarning) && Intrinsics.areEqual(this.eligiblePartyMembers, createdOffer.eligiblePartyMembers) && Intrinsics.areEqual(this.ineligiblePartyMembers, createdOffer.ineligiblePartyMembers) && Intrinsics.areEqual(this.facility, createdOffer.facility) && Intrinsics.areEqual(this.getContainerState, createdOffer.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, createdOffer.onContainerStateChange) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, createdOffer.onSeeImportantDetailsClicked) && Intrinsics.areEqual(this.onChangePartyCtaClicked, createdOffer.onChangePartyCtaClicked) && this.usesAdmissionTypeIcons == createdOffer.usesAdmissionTypeIcons && Intrinsics.areEqual(this.originalFooterType, createdOffer.originalFooterType);
            }

            @NotNull
            public final List<MAPartyMemberAdapter.MAPartyGuestModel> getEligiblePartyMembers() {
                return this.eligiblePartyMembers;
            }

            @NotNull
            public final LocalTime getEndTime() {
                return this.endTime;
            }

            @NotNull
            public final OrionFlexModsFacilityInfo getFacility() {
                return this.facility;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getGetContainerState() {
                return this.getContainerState;
            }

            @NotNull
            public final List<OrionGuestModel> getIneligiblePartyMembers() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final Function0<Unit> getOnChangePartyCtaClicked() {
                return this.onChangePartyCtaClicked;
            }

            @NotNull
            public final Function0<Unit> getOnContainerStateChange() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final Function0<Unit> getOnSeeImportantDetailsClicked() {
                return this.onSeeImportantDetailsClicked;
            }

            @Nullable
            public final OrionReviewOriginalFooterType getOriginalFooterType() {
                return this.originalFooterType;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final LocalTime getStartTime() {
                return this.startTime;
            }

            @Nullable
            public final OrionTextWithIcon getTimeChangedWarning() {
                return this.timeChangedWarning;
            }

            public final boolean getUsesAdmissionTypeIcons() {
                return this.usesAdmissionTypeIcons;
            }

            @NotNull
            public final LocalDate getValidOn() {
                return this.validOn;
            }

            public int hashCode() {
                int iHashCode = ((((((this.screenContent.hashCode() * 31) + this.validOn.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31;
                OrionTextWithIcon orionTextWithIcon = this.timeChangedWarning;
                int iHashCode2 = (((((((((((((((((iHashCode + (orionTextWithIcon == null ? 0 : orionTextWithIcon.hashCode())) * 31) + this.eligiblePartyMembers.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + this.facility.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode()) * 31) + this.onChangePartyCtaClicked.hashCode()) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31;
                OrionReviewOriginalFooterType orionReviewOriginalFooterType = this.originalFooterType;
                return iHashCode2 + (orionReviewOriginalFooterType != null ? orionReviewOriginalFooterType.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "CreatedOffer(screenContent=" + this.screenContent + ", validOn=" + this.validOn + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", timeChangedWarning=" + this.timeChangedWarning + ", eligiblePartyMembers=" + this.eligiblePartyMembers + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", facility=" + this.facility + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ", onChangePartyCtaClicked=" + this.onChangePartyCtaClicked + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", originalFooterType=" + this.originalFooterType + ")";
            }
        }

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "onRetry", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "getOnRetry", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferFoundWithPlanServiceFailure extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final Function0<Unit> onRetry;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFoundWithPlanServiceFailure(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(function2, "onRetry");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
                this.existingViewTypes = list;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
                this.onRetry = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFoundWithPlanServiceFailure copy$default(OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, List list, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsReviewOrderScreenContent = offerFoundWithPlanServiceFailure.screenContent;
                }
                if ((i & 2) != 0) {
                    list = offerFoundWithPlanServiceFailure.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    function0 = offerFoundWithPlanServiceFailure.getContainerState;
                }
                if ((i & 8) != 0) {
                    function1 = offerFoundWithPlanServiceFailure.onContainerStateChange;
                }
                if ((i & 16) != 0) {
                    function2 = offerFoundWithPlanServiceFailure.onRetry;
                }
                Function0 function3 = function2;
                Function0 function4 = function0;
                return offerFoundWithPlanServiceFailure.copy(orionFlexModsReviewOrderScreenContent, list, function4, function1, function3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component3() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.onRetry;
            }

            @NotNull
            public final OfferFoundWithPlanServiceFailure copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function0<Unit> onRetry) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(onRetry, "onRetry");
                return new OfferFoundWithPlanServiceFailure(screenContent, existingViewTypes, getContainerState, onContainerStateChange, onRetry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferFoundWithPlanServiceFailure)) {
                    return false;
                }
                OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure = (OfferFoundWithPlanServiceFailure) other;
                return Intrinsics.areEqual(this.screenContent, offerFoundWithPlanServiceFailure.screenContent) && Intrinsics.areEqual(this.existingViewTypes, offerFoundWithPlanServiceFailure.existingViewTypes) && Intrinsics.areEqual(this.getContainerState, offerFoundWithPlanServiceFailure.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, offerFoundWithPlanServiceFailure.onContainerStateChange) && Intrinsics.areEqual(this.onRetry, offerFoundWithPlanServiceFailure.onRetry);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getGetContainerState() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> getOnContainerStateChange() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode()) * 31) + this.onRetry.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferFoundWithPlanServiceFailure(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ", onRetry=" + this.onRetry + ")";
            }
        }

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferFoundWithPlansLoading extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFoundWithPlansLoading(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
                this.existingViewTypes = list;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFoundWithPlansLoading copy$default(OfferFoundWithPlansLoading offerFoundWithPlansLoading, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, List list, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsReviewOrderScreenContent = offerFoundWithPlansLoading.screenContent;
                }
                if ((i & 2) != 0) {
                    list = offerFoundWithPlansLoading.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    function0 = offerFoundWithPlansLoading.getContainerState;
                }
                if ((i & 8) != 0) {
                    function1 = offerFoundWithPlansLoading.onContainerStateChange;
                }
                return offerFoundWithPlansLoading.copy(orionFlexModsReviewOrderScreenContent, list, function0, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component3() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final OfferFoundWithPlansLoading copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                return new OfferFoundWithPlansLoading(screenContent, existingViewTypes, getContainerState, onContainerStateChange);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferFoundWithPlansLoading)) {
                    return false;
                }
                OfferFoundWithPlansLoading offerFoundWithPlansLoading = (OfferFoundWithPlansLoading) other;
                return Intrinsics.areEqual(this.screenContent, offerFoundWithPlansLoading.screenContent) && Intrinsics.areEqual(this.existingViewTypes, offerFoundWithPlansLoading.existingViewTypes) && Intrinsics.areEqual(this.getContainerState, offerFoundWithPlansLoading.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, offerFoundWithPlansLoading.onContainerStateChange);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getGetContainerState() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> getOnContainerStateChange() {
                return this.onContainerStateChange;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferFoundWithPlansLoading(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ")";
            }
        }

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "plans", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getPlans", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferFoundWithPlansRetrieved extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final List<OrionPlan> plans;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFoundWithPlansRetrieved(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull List<OrionPlan> list2, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(list2, "plans");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
                this.existingViewTypes = list;
                this.plans = list2;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFoundWithPlansRetrieved copy$default(OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, List list, List list2, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsReviewOrderScreenContent = offerFoundWithPlansRetrieved.screenContent;
                }
                if ((i & 2) != 0) {
                    list = offerFoundWithPlansRetrieved.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    list2 = offerFoundWithPlansRetrieved.plans;
                }
                if ((i & 8) != 0) {
                    function0 = offerFoundWithPlansRetrieved.getContainerState;
                }
                if ((i & 16) != 0) {
                    function1 = offerFoundWithPlansRetrieved.onContainerStateChange;
                }
                Function0 function2 = function1;
                List list3 = list2;
                return offerFoundWithPlansRetrieved.copy(orionFlexModsReviewOrderScreenContent, list, list3, function0, function2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @NotNull
            public final List<OrionPlan> component3() {
                return this.plans;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component4() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final OfferFoundWithPlansRetrieved copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull List<OrionPlan> plans, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                Intrinsics.checkNotNullParameter(plans, "plans");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                return new OfferFoundWithPlansRetrieved(screenContent, existingViewTypes, plans, getContainerState, onContainerStateChange);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferFoundWithPlansRetrieved)) {
                    return false;
                }
                OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved = (OfferFoundWithPlansRetrieved) other;
                return Intrinsics.areEqual(this.screenContent, offerFoundWithPlansRetrieved.screenContent) && Intrinsics.areEqual(this.existingViewTypes, offerFoundWithPlansRetrieved.existingViewTypes) && Intrinsics.areEqual(this.plans, offerFoundWithPlansRetrieved.plans) && Intrinsics.areEqual(this.getContainerState, offerFoundWithPlansRetrieved.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, offerFoundWithPlansRetrieved.onContainerStateChange);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getGetContainerState() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> getOnContainerStateChange() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final List<OrionPlan> getPlans() {
                return this.plans;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.plans.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferFoundWithPlansRetrieved(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", plans=" + this.plans + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$OfferNotFound;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "facility", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "getFacility", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferNotFound extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFlexModsFacilityInfo facility;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferNotFound(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, @NotNull OrionFlexModsFacilityInfo orionFlexModsFacilityInfo) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionFlexModsFacilityInfo, "facility");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
                this.facility = orionFlexModsFacilityInfo;
            }

            public static /* synthetic */ OfferNotFound copy$default(OfferNotFound offerNotFound, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsReviewOrderScreenContent = offerNotFound.screenContent;
                }
                if ((i & 2) != 0) {
                    orionFlexModsFacilityInfo = offerNotFound.facility;
                }
                return offerNotFound.copy(orionFlexModsReviewOrderScreenContent, orionFlexModsFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFlexModsFacilityInfo getFacility() {
                return this.facility;
            }

            @NotNull
            public final OfferNotFound copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent, @NotNull OrionFlexModsFacilityInfo facility) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(facility, "facility");
                return new OfferNotFound(screenContent, facility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferNotFound)) {
                    return false;
                }
                OfferNotFound offerNotFound = (OfferNotFound) other;
                return Intrinsics.areEqual(this.screenContent, offerNotFound.screenContent) && Intrinsics.areEqual(this.facility, offerNotFound.facility);
            }

            @NotNull
            public final OrionFlexModsFacilityInfo getFacility() {
                return this.facility;
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.facility.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferNotFound(screenContent=" + this.screenContent + ", facility=" + this.facility + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToDisplay extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFlexModsReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToDisplay(@NotNull OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent) {
                super(orionFlexModsReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsReviewOrderScreenContent, "screenContent");
                this.screenContent = orionFlexModsReviewOrderScreenContent;
            }

            public static /* synthetic */ UnableToDisplay copy$default(UnableToDisplay unableToDisplay, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsReviewOrderScreenContent = unableToDisplay.screenContent;
                }
                return unableToDisplay.copy(orionFlexModsReviewOrderScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final UnableToDisplay copy(@NotNull OrionFlexModsReviewOrderScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new UnableToDisplay(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnableToDisplay) && Intrinsics.areEqual(this.screenContent, ((UnableToDisplay) other).screenContent);
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.OrionFlexModsReviewDetailsViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnableToDisplay(screenContent=" + this.screenContent + ")";
            }
        }

        public /* synthetic */ ScreenState(OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionFlexModsReviewOrderScreenContent);
        }

        @NotNull
        public OrionFlexModsReviewOrderScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent) {
            this.screenContent = orionFlexModsReviewOrderScreenContent;
        }
    }

    @Inject
    public OrionFlexModsReviewDetailsViewTypeFactory(@NotNull OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, @NotNull OrionPlanMapper orionPlanMapper, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionYourPartyViewTypeProvider, "yourPartyViewTypeProvider");
        Intrinsics.checkNotNullParameter(orionPlanMapper, "orionPlanMapper");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.yourPartyViewTypeProvider = orionYourPartyViewTypeProvider;
        this.orionPlanMapper = orionPlanMapper;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.time = xVar;
    }

    private final OrionFlexModsReviewDetailsDelegateAdapter.Model getExperienceDetailsDiffUtilItem(OrionFlexModsReviewOrderScreenContent screenContent, OrionFlexModsFacilityInfo facility, boolean isAvailable, LocalDate validOn, Function0<Unit> onSeeImportantDetailsClicked) {
        OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState notAvailable;
        String experienceName = facility.getExperienceName();
        String experienceUrl = facility.getExperienceUrl();
        String height = facility.getHeight();
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(height, screenContent.getHeightRequirementText(height));
        if (isAvailable) {
            TextWithAccessibility header = screenContent.getNewEntitlementSection().getHeader();
            String parkName = facility.getParkName();
            String validDateWithTodayText = screenContent.getValidDateWithTodayText(validOn, this.time);
            TextWithAccessibility description = screenContent.getNewEntitlementSection().getDescription();
            TextWithAccessibility text = screenContent.getNewEntitlementSection().getImportantDetails().getText();
            if (onSeeImportantDetailsClicked == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            notAvailable = new OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState.Available(header, experienceName, accessibilityText, parkName, experienceUrl, validDateWithTodayText, description, text, onSeeImportantDetailsClicked, MAAccessibleViewType.Header.INSTANCE);
        } else {
            notAvailable = new OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState.NotAvailable(screenContent.getNewEntitlementSection().getHeader(), experienceName, experienceUrl, accessibilityText, facility.getParkName(), screenContent.getNewEntitlementSection().getDescription(), MAAccessibleViewType.Header.INSTANCE);
        }
        return new OrionFlexModsReviewDetailsDelegateAdapter.Model(notAvailable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ OrionFlexModsReviewDetailsDelegateAdapter.Model getExperienceDetailsDiffUtilItem$default(OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory, OrionFlexModsReviewOrderScreenContent orionFlexModsReviewOrderScreenContent, OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, boolean z, LocalDate localDate, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return orionFlexModsReviewDetailsViewTypeFactory.getExperienceDetailsDiffUtilItem(orionFlexModsReviewOrderScreenContent, orionFlexModsFacilityInfo, z, (i & 8) != 0 ? null : localDate, (i & 16) != 0 ? null : function0);
    }

    private final TextWithAccessibility getTitleTextWithAccessibility(OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, String str) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String title = orionOtherPlansSection.getTitle();
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) orionOtherPlansSection.getState().get(str);
        return companion.toAccessibilityText(title, otherPlanState != null ? otherPlanState.getSectionTitleAccessibility() : null);
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.CreatedOffer createdOffer) {
        MAWarningDelegateAdapter.Model model;
        ArrayList arrayList = new ArrayList();
        OrionFlexModsReviewDetailsDelegateAdapter.Model experienceDetailsDiffUtilItem = getExperienceDetailsDiffUtilItem(createdOffer.getScreenContent(), createdOffer.getFacility(), true, createdOffer.getValidOn(), createdOffer.getOnSeeImportantDetailsClicked());
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = createdOffer.getStartTime().format(hourMinsAMPMPattern);
        String str2 = createdOffer.getEndTime().format(hourMinsAMPMPattern);
        String strReplace$default = StringsKt.replace$default(createdOffer.getScreenContent().getOfferTime().getLabel().getText(), "{timeRange}", str + " – " + str2, false, 4, (Object) null);
        float f = (float) 16;
        float fH = x3.h.h(f);
        float f2 = (float) 20;
        float fH2 = x3.h.h(f2);
        float fH3 = x3.h.h(f);
        if (createdOffer.getTimeChangedWarning() != null) {
            f2 = 12;
        }
        MARedeemComposableDelegateAdapter.MARedeemComposableType mARedeemComposableType = new MARedeemComposableDelegateAdapter.MARedeemComposableType(strReplace$default, p2.h(fH, fH2, fH3, x3.h.h(f2)));
        OrionTextWithIcon timeChangedWarning = createdOffer.getTimeChangedWarning();
        if (timeChangedWarning != null) {
            MAAssetType assetType = timeChangedWarning.getAssetType();
            TextWithAccessibility text = timeChangedWarning.getText();
            int i = R.color.hyperion_violet_900;
            int i2 = R.color.hyperion_violet_200;
            int i3 = R.dimen.margin_normal;
            int i4 = R.dimen.zero_dimen;
            model = new MAWarningDelegateAdapter.Model(assetType, text, i, i2, new ViewMargins(i3, i4, i4, R.dimen.margin_large), true);
        } else {
            model = null;
        }
        OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider = this.yourPartyViewTypeProvider;
        OrionYourPartySection yourPartySection = createdOffer.getScreenContent().getYourPartySection();
        List<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers = createdOffer.getEligiblePartyMembers();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligiblePartyMembers, 10));
        Iterator<T> it = eligiblePartyMembers.iterator();
        while (it.hasNext()) {
            arrayList2.add(MAPartyMemberAdapter.MAPartyGuestModel.copy$default((MAPartyMemberAdapter.MAPartyGuestModel) it.next(), (MAAssetType) null, (String) null, (String) null, R.style.OrionFlexModsPartyMemberNameStyle, 7, (Object) null));
        }
        Set<MAPartyMemberAdapter.MAPartyGuestModel> set = CollectionsKt.toSet(arrayList2);
        Set<OrionGuestModel> set2 = CollectionsKt.toSet(createdOffer.getIneligiblePartyMembers());
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) createdOffer.getScreenContent().getYourPartySection().getState().get("EMPTY_ELIGIBLE_PARTY");
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon2 = orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon3 = (OrionTextWithIcon) createdOffer.getScreenContent().getYourPartySection().getState().get("INELIGIBLE_TO_BOOK");
        if (orionTextWithIcon3 == null) {
            orionTextWithIcon3 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        List<MADiffUtilAdapterItem> yourPartyViewTypes = orionYourPartyViewTypeProvider.getYourPartyViewTypes(yourPartySection, set, set2, orionTextWithIcon2, orionTextWithIcon3, createdOffer.getOnChangePartyCtaClicked(), new OrionFlexModsReviewDetailsViewTypeFactory$transformToItems$partyViewTypes$2(createdOffer.getScreenContent()), createdOffer.getUsesAdmissionTypeIcons(), "{partyCount}");
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i5 = R.dimen.margin_normal;
        int i6 = R.dimen.zero_dimen;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i5, i6, i5, i6), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        arrayList.add(experienceDetailsDiffUtilItem);
        arrayList.add(mAHorzLineViewType);
        arrayList.add(mARedeemComposableType);
        if (model != null) {
            arrayList.add(model);
        }
        int i7 = R.dimen.margin_normal;
        arrayList.add(MAHorzLineDelegateAdapter.MAHorzLineViewType.copy$default(mAHorzLineViewType, (MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i7, R.dimen.zero_dimen, i7, R.dimen.margin_xsmall), (Integer) null, (MADimensionSpec) null, 13, (Object) null));
        arrayList.add(new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Loading(getTitleTextWithAccessibility(createdOffer.getScreenContent().getOtherOffersSection(), "LOADING")), createdOffer.getOnContainerStateChange(), createdOffer.getGetContainerState())));
        int i8 = R.dimen.margin_normal;
        arrayList.add(MAHorzLineDelegateAdapter.MAHorzLineViewType.copy$default(mAHorzLineViewType, (MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i8, R.dimen.margin_10, i8, R.dimen.zero_dimen), (Integer) null, (MADimensionSpec) null, 13, (Object) null));
        arrayList.addAll(yourPartyViewTypes);
        OrionReviewOriginalFooterType originalFooterType = createdOffer.getOriginalFooterType();
        if (originalFooterType != null) {
            arrayList.add(new MAOriginalFooterComposeDelegateAdapter.MAOriginalFooterComposableType(originalFooterType));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$10(ScreenState.OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure, OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        MAAssetType violetInformationIcon;
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityEmpty2;
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(offerFoundWithPlanServiceFailure.getScreenContent().getOtherOffersSection().getTitle(), (String) null);
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) offerFoundWithPlanServiceFailure.getScreenContent().getOtherOffersSection().getState().get("FAILED_TO_RETRIEVE");
        if (otherPlanState == null || (violetInformationIcon = otherPlanState.getAsset()) == null) {
            violetInformationIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getVioletInformationIcon();
        }
        MAAssetType mAAssetType = violetInformationIcon;
        int i = R.color.hyperion_violet_900;
        int i2 = R.color.hyperion_violet_200;
        if (otherPlanState == null || (textWithAccessibilityEmpty = otherPlanState.getDescription()) == null) {
            textWithAccessibilityEmpty = companion.empty();
        }
        TextWithAccessibility textWithAccessibility = textWithAccessibilityEmpty;
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = orionFlexModsReviewDetailsViewTypeFactory.rendererFactory;
        int i3 = R.dimen.zero_dimen;
        ViewMargins viewMargins = new ViewMargins(i3, i3, i3, R.dimen.margin_normal);
        if (otherPlanState == null || (textWithAccessibilityEmpty2 = otherPlanState.getLink()) == null) {
            textWithAccessibilityEmpty2 = companion.empty();
        }
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Failure(accessibilityText, new MAWarningView.Config(mAAssetType, i, i2, textWithAccessibility, mAAssetTypeRendererFactory, viewMargins, false, 0, true, new MAWarningView.RetryAction(textWithAccessibilityEmpty2, offerFoundWithPlanServiceFailure.getOnRetry()), 192, (DefaultConstructorMarker) null), offerFoundWithPlanServiceFailure.getOnRetry()), offerFoundWithPlanServiceFailure.getOnContainerStateChange(), offerFoundWithPlanServiceFailure.getGetContainerState()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$5(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$6(OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory, ScreenState.OfferFoundWithPlansLoading offerFoundWithPlansLoading, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Loading(orionFlexModsReviewDetailsViewTypeFactory.getTitleTextWithAccessibility(offerFoundWithPlansLoading.getScreenContent().getOtherOffersSection(), "LOADING")), offerFoundWithPlansLoading.getOnContainerStateChange(), offerFoundWithPlansLoading.getGetContainerState()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$7(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final MADiffUtilAdapterItem transformToItems$lambda$8(OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory, ScreenState.OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved, MADiffUtilAdapterItem mADiffUtilAdapterItem) throws Exception {
        String sectionTitleAccessibility;
        String strReplace$default;
        TextWithAccessibility textWithAccessibilityEmpty;
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        Result.Success successInvoke = orionFlexModsReviewDetailsViewTypeFactory.orionPlanMapper.invoke(offerFoundWithPlansRetrieved.getPlans());
        if (!(successInvoke instanceof Result.Success)) {
            if (successInvoke instanceof Result.Failure) {
                throw ((Result.Failure) successInvoke).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        List list = (List) successInvoke.getData();
        String strReplace$default2 = null;
        if (list.isEmpty()) {
            OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) offerFoundWithPlansRetrieved.getScreenContent().getOtherOffersSection().getState().get("NO_PLANS");
            TextWithAccessibility titleTextWithAccessibility = orionFlexModsReviewDetailsViewTypeFactory.getTitleTextWithAccessibility(offerFoundWithPlansRetrieved.getScreenContent().getOtherOffersSection(), "NO_PLANS");
            TextWithAccessibility textWithAccessibilityCopy$default = TextWithAccessibility.copy$default(titleTextWithAccessibility, titleTextWithAccessibility.getText() + " (" + offerFoundWithPlansRetrieved.getPlans().size() + ")", (String) null, 2, (Object) null);
            if (otherPlanState == null || (textWithAccessibilityEmpty = otherPlanState.getDescription()) == null) {
                textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
            }
            return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.NoPlansFound(textWithAccessibilityCopy$default, textWithAccessibilityEmpty), offerFoundWithPlansRetrieved.getOnContainerStateChange(), offerFoundWithPlansRetrieved.getGetContainerState()));
        }
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState2 = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) offerFoundWithPlansRetrieved.getScreenContent().getOtherOffersSection().getState().get("WITH_PLANS");
        if (otherPlanState2 != null && (sectionTitleAccessibility = otherPlanState2.getSectionTitleAccessibility()) != null && (strReplace$default = StringsKt.replace$default(sectionTitleAccessibility, "{planCount}", String.valueOf(offerFoundWithPlansRetrieved.getPlans().size()), false, 4, (Object) null)) != null) {
            strReplace$default2 = StringsKt.replace$default(strReplace$default, "{plural}", offerFoundWithPlansRetrieved.getPlans().size() > 1 ? "s" : "", false, 4, (Object) null);
        }
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.PlansRetrieved(TextWithAccessibility.Companion.toAccessibilityText(offerFoundWithPlansRetrieved.getScreenContent().getOtherOffersSection().getTitle() + " (" + offerFoundWithPlansRetrieved.getPlans().size() + ")", strReplace$default2), list), offerFoundWithPlansRetrieved.getOnContainerStateChange(), offerFoundWithPlansRetrieved.getGetContainerState()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$9(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    @NotNull
    public final Result<List<MADiffUtilAdapterItem>> invoke(@NotNull ScreenState screenState) {
        List<MADiffUtilAdapterItem> listTransformToItems;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof ScreenState.CreatedOffer) {
                listTransformToItems = transformToItems((ScreenState.CreatedOffer) screenState);
            } else if (screenState instanceof ScreenState.OfferFoundWithPlansLoading) {
                listTransformToItems = transformToItems((ScreenState.OfferFoundWithPlansLoading) screenState);
            } else if (screenState instanceof ScreenState.OfferFoundWithPlansRetrieved) {
                listTransformToItems = transformToItems((ScreenState.OfferFoundWithPlansRetrieved) screenState);
            } else if (screenState instanceof ScreenState.OfferFoundWithPlanServiceFailure) {
                listTransformToItems = transformToItems((ScreenState.OfferFoundWithPlanServiceFailure) screenState);
            } else if (screenState instanceof ScreenState.OfferNotFound) {
                listTransformToItems = transformToItems((ScreenState.OfferNotFound) screenState);
            } else if (screenState instanceof ScreenState.AllGuestsIneligible) {
                listTransformToItems = transformToItems((ScreenState.AllGuestsIneligible) screenState);
            } else {
                if (!(screenState instanceof ScreenState.UnableToDisplay)) {
                    throw new NoWhenBranchMatchedException();
                }
                listTransformToItems = transformToItems((ScreenState.UnableToDisplay) screenState);
            }
            return new Result.Success(listTransformToItems);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    @NotNull
    public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        return super.toArrayList(collection);
    }

    @NotNull
    public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        return super.transformMapValue(map, function1);
    }

    @NotNull
    public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
        return super.update(list, function1, function2);
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.AllGuestsIneligible allGuestsIneligible) {
        ArrayList arrayList = new ArrayList();
        OrionFlexModsReviewDetailsDelegateAdapter.Model experienceDetailsDiffUtilItem$default = getExperienceDetailsDiffUtilItem$default(this, allGuestsIneligible.getScreenContent(), allGuestsIneligible.getFacility(), false, null, null, 28, null);
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i = R.dimen.margin_normal;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, R.dimen.margin_large, i, R.dimen.zero_dimen), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider = this.yourPartyViewTypeProvider;
        OrionYourPartySection yourPartySection = allGuestsIneligible.getScreenContent().getYourPartySection();
        Set<MAPartyMemberAdapter.MAPartyGuestModel> setEmptySet = SetsKt.emptySet();
        Set<OrionGuestModel> set = CollectionsKt.toSet(allGuestsIneligible.getIneligiblePartyMembers());
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) allGuestsIneligible.getScreenContent().getYourPartySection().getState().get("EMPTY_ELIGIBLE_PARTY");
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon2 = orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon3 = (OrionTextWithIcon) allGuestsIneligible.getScreenContent().getYourPartySection().getState().get("INELIGIBLE_TO_BOOK");
        if (orionTextWithIcon3 == null) {
            orionTextWithIcon3 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        List<MADiffUtilAdapterItem> yourPartyViewTypes = orionYourPartyViewTypeProvider.getYourPartyViewTypes(yourPartySection, setEmptySet, set, orionTextWithIcon2, orionTextWithIcon3, allGuestsIneligible.getOnChangePartyCtaClicked(), new OrionFlexModsReviewDetailsViewTypeFactory$transformToItems$partyViewTypes$3(allGuestsIneligible.getScreenContent()), allGuestsIneligible.getUsesAdmissionTypeIcons(), "{partyCount}");
        arrayList.add(experienceDetailsDiffUtilItem$default);
        arrayList.add(mAHorzLineViewType);
        arrayList.addAll(yourPartyViewTypes);
        OrionReviewOriginalFooterType originalFooterType = allGuestsIneligible.getOriginalFooterType();
        if (originalFooterType != null) {
            arrayList.add(new MAOriginalFooterComposeDelegateAdapter.MAOriginalFooterComposableType(originalFooterType));
        }
        return arrayList;
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.OfferFoundWithPlansLoading offerFoundWithPlansLoading) {
        return update(offerFoundWithPlansLoading.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.t
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionFlexModsReviewDetailsViewTypeFactory.transformToItems$lambda$5((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.u
            public final Object invoke(Object obj) {
                return OrionFlexModsReviewDetailsViewTypeFactory.transformToItems$lambda$6(this.a, offerFoundWithPlansLoading, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved) throws Exception {
        return update(offerFoundWithPlansRetrieved.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.r
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionFlexModsReviewDetailsViewTypeFactory.transformToItems$lambda$7((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.s
            public final Object invoke(Object obj) {
                return OrionFlexModsReviewDetailsViewTypeFactory.transformToItems$lambda$8(this.a, offerFoundWithPlansRetrieved, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure) {
        return update(offerFoundWithPlanServiceFailure.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionFlexModsReviewDetailsViewTypeFactory.transformToItems$lambda$9((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.q
            public final Object invoke(Object obj) {
                return OrionFlexModsReviewDetailsViewTypeFactory.transformToItems$lambda$10(offerFoundWithPlanServiceFailure, this, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.OfferNotFound offerNotFound) {
        OrionTextWithIcon experienceUnavailableRow = offerNotFound.getScreenContent().getSoldOutError().getExperienceUnavailableRow();
        MAAssetType assetType = experienceUnavailableRow.getAssetType();
        TextWithAccessibility text = experienceUnavailableRow.getText();
        int i = R.color.hyperion_color_orange_700;
        int i2 = R.color.hyperion_color_orange_100;
        int i3 = R.dimen.margin_normal;
        int i4 = R.dimen.zero_dimen;
        return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{new MAWarningDelegateAdapter.Model(assetType, text, i, i2, new ViewMargins(i3, i3, i4, i4), true), getExperienceDetailsDiffUtilItem$default(this, offerNotFound.getScreenContent(), offerNotFound.getFacility(), false, null, null, 28, null)});
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.UnableToDisplay unableToDisplay) {
        return CollectionsKt.listOf(new MAUnableToDisplayDelegateAdapter.Model(unableToDisplay.getScreenContent().getFailedToLoadAnythingError().getAssetType(), unableToDisplay.getScreenContent().getFailedToLoadAnythingError().getText()));
    }
}
