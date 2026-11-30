package com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter;

import android.text.SpannableString;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.CollectionsExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionPlansListDelegateAdapter;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001:\u0001PB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0018\u0010!J!\u0010%\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020'H\u0002¢\u0006\u0004\b\u0013\u0010(J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020)H\u0002¢\u0006\u0004\b\u0013\u0010*J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020+H\u0002¢\u0006\u0004\b\u0013\u0010,J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020-H\u0002¢\u0006\u0004\b\u0013\u0010.J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020/H\u0002¢\u0006\u0004\b\u0013\u00100J9\u00109\u001a\u0002082\u0006\u0010\u001d\u001a\u00020\u001c2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604H\u0002¢\u0006\u0004\b9\u0010:JO\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\f\u0010;\u001a\b\u0012\u0004\u0012\u000202012\f\u0010=\u001a\b\u0012\u0004\u0012\u0002060<2\u0006\u0010>\u001a\u000205H\u0002¢\u0006\u0004\b?\u0010@J\u001b\u0010C\u001a\u00020\u001e*\u00020A2\u0006\u0010B\u001a\u00020\"H\u0002¢\u0006\u0004\bC\u0010DJ$\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110G2\u0006\u0010F\u001a\u00020EH\u0086\u0002¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010O¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory;", "", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;", "orionPlanMapper", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;", "yourPartyViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "guestsMapper", "<init>", "(Lyn/l;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;)V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$CreatedOffer;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "transformToItems", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$CreatedOffer;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$AllGuestsIneligible;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$AllGuestsIneligible;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "getExpDetailsDiffUtilItem", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$AllGuestsIneligible;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getFacilityHeightText", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$CreatedOffer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "", "totalPrice", "totalPriceAccessibility", "getTotalPriceText", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferNotFound;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferNotFound;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$UnableToDisplay;", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$UnableToDisplay;)Ljava/util/List;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "eligiblePartyMembers", "Lkotlin/Function1;", "", "", "onPartyContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;", "getExpandablePartyViewType", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;", "ineligibleGuests", "Lkotlin/Function0;", "onChangePartyCtaClicked", "usesAdmissionTypeIcons", "getPartyViewTypes", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/util/Set;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Z)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "stateKey", "getTitleTextWithAccessibility", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyn/l;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;", "Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewSelectionViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,513:1\n1573#2:514\n1604#2,4:515\n*S KotlinDebug\n*F\n+ 1 OrionReviewSelectionViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory\n*L\n477#1:514\n477#1:515,4\n*E\n"})
public final class OrionReviewSelectionViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final OrionGuestModelToMAPartyGuestModelMapper guestsMapper;

    @NotNull
    private final OrionPlanMapper orionPlanMapper;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final x time;

    @NotNull
    private final OrionYourPartyViewTypeProvider yourPartyViewTypeProvider;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "CreatedOffer", "AllGuestsIneligible", "OfferFoundWithPlansLoading", "OfferFoundWithPlansRetrieved", "OfferFoundWithPlanServiceFailure", "OfferNotFound", "UnableToDisplay", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$CreatedOffer;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferNotFound;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionReviewOrderScreenContent screenContent;

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "canChangeParty", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "ineligiblePartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onChangePartyCtaClicked", "Lkotlin/Function0;", "", "usesAdmissionTypeIcons", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Z)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "getCanChangeParty", "()Z", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getIneligiblePartyMembers", "()Ljava/util/Set;", "getOnChangePartyCtaClicked", "()Lkotlin/jvm/functions/Function0;", "getUsesAdmissionTypeIcons", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsIneligible extends ScreenState {
            public static final int $stable = 8;
            private final boolean canChangeParty;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @NotNull
            private final Set<OrionGuestModel> ineligiblePartyMembers;

            @NotNull
            private final Function0<Unit> onChangePartyCtaClicked;

            @NotNull
            private final OrionReviewOrderScreenContent screenContent;
            private final boolean usesAdmissionTypeIcons;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsIneligible(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent, boolean z, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull Set<OrionGuestModel> set, @NotNull Function0<Unit> function0, boolean z2) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(set, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(function0, "onChangePartyCtaClicked");
                this.screenContent = orionReviewOrderScreenContent;
                this.canChangeParty = z;
                this.facilityInfo = orionFacilityInfo;
                this.ineligiblePartyMembers = set;
                this.onChangePartyCtaClicked = function0;
                this.usesAdmissionTypeIcons = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsIneligible copy$default(AllGuestsIneligible allGuestsIneligible, OrionReviewOrderScreenContent orionReviewOrderScreenContent, boolean z, OrionFacilityInfo orionFacilityInfo, Set set, Function0 function0, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = allGuestsIneligible.screenContent;
                }
                if ((i & 2) != 0) {
                    z = allGuestsIneligible.canChangeParty;
                }
                if ((i & 4) != 0) {
                    orionFacilityInfo = allGuestsIneligible.facilityInfo;
                }
                if ((i & 8) != 0) {
                    set = allGuestsIneligible.ineligiblePartyMembers;
                }
                if ((i & 16) != 0) {
                    function0 = allGuestsIneligible.onChangePartyCtaClicked;
                }
                if ((i & 32) != 0) {
                    z2 = allGuestsIneligible.usesAdmissionTypeIcons;
                }
                Function0 function1 = function0;
                boolean z3 = z2;
                return allGuestsIneligible.copy(orionReviewOrderScreenContent, z, orionFacilityInfo, set, function1, z3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getCanChangeParty() {
                return this.canChangeParty;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final Set<OrionGuestModel> component4() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.onChangePartyCtaClicked;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getUsesAdmissionTypeIcons() {
                return this.usesAdmissionTypeIcons;
            }

            @NotNull
            public final AllGuestsIneligible copy(@NotNull OrionReviewOrderScreenContent screenContent, boolean canChangeParty, @NotNull OrionFacilityInfo facilityInfo, @NotNull Set<OrionGuestModel> ineligiblePartyMembers, @NotNull Function0<Unit> onChangePartyCtaClicked, boolean usesAdmissionTypeIcons) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
                return new AllGuestsIneligible(screenContent, canChangeParty, facilityInfo, ineligiblePartyMembers, onChangePartyCtaClicked, usesAdmissionTypeIcons);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsIneligible)) {
                    return false;
                }
                AllGuestsIneligible allGuestsIneligible = (AllGuestsIneligible) other;
                return Intrinsics.areEqual(this.screenContent, allGuestsIneligible.screenContent) && this.canChangeParty == allGuestsIneligible.canChangeParty && Intrinsics.areEqual(this.facilityInfo, allGuestsIneligible.facilityInfo) && Intrinsics.areEqual(this.ineligiblePartyMembers, allGuestsIneligible.ineligiblePartyMembers) && Intrinsics.areEqual(this.onChangePartyCtaClicked, allGuestsIneligible.onChangePartyCtaClicked) && this.usesAdmissionTypeIcons == allGuestsIneligible.usesAdmissionTypeIcons;
            }

            public final boolean getCanChangeParty() {
                return this.canChangeParty;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligiblePartyMembers() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final Function0<Unit> getOnChangePartyCtaClicked() {
                return this.onChangePartyCtaClicked;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public final boolean getUsesAdmissionTypeIcons() {
                return this.usesAdmissionTypeIcons;
            }

            public int hashCode() {
                return (((((((((this.screenContent.hashCode() * 31) + Boolean.hashCode(this.canChangeParty)) * 31) + this.facilityInfo.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + this.onChangePartyCtaClicked.hashCode()) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons);
            }

            @NotNull
            public String toString() {
                return "AllGuestsIneligible(screenContent=" + this.screenContent + ", canChangeParty=" + this.canChangeParty + ", facilityInfo=" + this.facilityInfo + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", onChangePartyCtaClicked=" + this.onChangePartyCtaClicked + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ")";
            }
        }

        @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00140\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0003J\u0015\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00140\u0016HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J»\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00140\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\b\b\u0002\u0010\u0019\u001a\u00020\rHÆ\u0001J\u0013\u0010?\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020EHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u0019\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&¨\u0006F"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$CreatedOffer;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "offer", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;", "validOn", "Ljava/time/LocalDate;", "eligiblePartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligiblePartyMembers", "canChangeParty", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "onPartyContainerState", "Lkotlin/Function1;", "onSeeImportantDetailsClicked", "onChangePartyCtaClicked", "useAdmissionTypeIcons", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;Ljava/time/LocalDate;Ljava/util/Set;Ljava/util/Set;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "getOffer", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;", "getValidOn", "()Ljava/time/LocalDate;", "getEligiblePartyMembers", "()Ljava/util/Set;", "getIneligiblePartyMembers", "getCanChangeParty", "()Z", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "getOnPartyContainerState", "()Lkotlin/jvm/functions/Function1;", "getOnSeeImportantDetailsClicked", "getOnChangePartyCtaClicked", "getUseAdmissionTypeIcons", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CreatedOffer extends ScreenState {
            public static final int $stable = 8;
            private final boolean canChangeParty;

            @NotNull
            private final Set<OrionGuestModel> eligiblePartyMembers;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final Set<OrionGuestModel> ineligiblePartyMembers;

            @NotNull
            private final OrionOffer.OrionSinglePurchaseOffer offer;

            @NotNull
            private final Function0<Unit> onChangePartyCtaClicked;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final Function1<Boolean, Unit> onPartyContainerState;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @NotNull
            private final OrionReviewOrderScreenContent screenContent;
            private final boolean useAdmissionTypeIcons;

            @NotNull
            private final LocalDate validOn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public CreatedOffer(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent, @NotNull OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer, @NotNull LocalDate localDate, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, boolean z, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1, @NotNull Function1<? super Boolean, Unit> function2, @NotNull Function0<Unit> function3, @NotNull Function0<Unit> function4, boolean z2) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionSinglePurchaseOffer, "offer");
                Intrinsics.checkNotNullParameter(localDate, "validOn");
                Intrinsics.checkNotNullParameter(set, "eligiblePartyMembers");
                Intrinsics.checkNotNullParameter(set2, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(function2, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(function3, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(function4, "onChangePartyCtaClicked");
                this.screenContent = orionReviewOrderScreenContent;
                this.offer = orionSinglePurchaseOffer;
                this.validOn = localDate;
                this.eligiblePartyMembers = set;
                this.ineligiblePartyMembers = set2;
                this.canChangeParty = z;
                this.facilityInfo = orionFacilityInfo;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
                this.onPartyContainerState = function2;
                this.onSeeImportantDetailsClicked = function3;
                this.onChangePartyCtaClicked = function4;
                this.useAdmissionTypeIcons = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CreatedOffer copy$default(CreatedOffer createdOffer, OrionReviewOrderScreenContent orionReviewOrderScreenContent, OrionOffer.OrionSinglePurchaseOffer orionSinglePurchaseOffer, LocalDate localDate, Set set, Set set2, boolean z, OrionFacilityInfo orionFacilityInfo, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function0 function4, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = createdOffer.screenContent;
                }
                return createdOffer.copy(orionReviewOrderScreenContent, (i & 2) != 0 ? createdOffer.offer : orionSinglePurchaseOffer, (i & 4) != 0 ? createdOffer.validOn : localDate, (i & 8) != 0 ? createdOffer.eligiblePartyMembers : set, (i & 16) != 0 ? createdOffer.ineligiblePartyMembers : set2, (i & 32) != 0 ? createdOffer.canChangeParty : z, (i & 64) != 0 ? createdOffer.facilityInfo : orionFacilityInfo, (i & 128) != 0 ? createdOffer.getContainerState : function0, (i & 256) != 0 ? createdOffer.onContainerStateChange : function1, (i & 512) != 0 ? createdOffer.onPartyContainerState : function2, (i & 1024) != 0 ? createdOffer.onSeeImportantDetailsClicked : function3, (i & 2048) != 0 ? createdOffer.onChangePartyCtaClicked : function4, (i & 4096) != 0 ? createdOffer.useAdmissionTypeIcons : z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function1<Boolean, Unit> component10() {
                return this.onPartyContainerState;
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
            public final boolean getUseAdmissionTypeIcons() {
                return this.useAdmissionTypeIcons;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionOffer.OrionSinglePurchaseOffer getOffer() {
                return this.offer;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LocalDate getValidOn() {
                return this.validOn;
            }

            @NotNull
            public final Set<OrionGuestModel> component4() {
                return this.eligiblePartyMembers;
            }

            @NotNull
            public final Set<OrionGuestModel> component5() {
                return this.ineligiblePartyMembers;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getCanChangeParty() {
                return this.canChangeParty;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component8() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> component9() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final CreatedOffer copy(@NotNull OrionReviewOrderScreenContent screenContent, @NotNull OrionOffer.OrionSinglePurchaseOffer offer, @NotNull LocalDate validOn, @NotNull Set<OrionGuestModel> eligiblePartyMembers, @NotNull Set<OrionGuestModel> ineligiblePartyMembers, boolean canChangeParty, @NotNull OrionFacilityInfo facilityInfo, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function1<? super Boolean, Unit> onPartyContainerState, @NotNull Function0<Unit> onSeeImportantDetailsClicked, @NotNull Function0<Unit> onChangePartyCtaClicked, boolean useAdmissionTypeIcons) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(offer, "offer");
                Intrinsics.checkNotNullParameter(validOn, "validOn");
                Intrinsics.checkNotNullParameter(eligiblePartyMembers, "eligiblePartyMembers");
                Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(onPartyContainerState, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
                return new CreatedOffer(screenContent, offer, validOn, eligiblePartyMembers, ineligiblePartyMembers, canChangeParty, facilityInfo, getContainerState, onContainerStateChange, onPartyContainerState, onSeeImportantDetailsClicked, onChangePartyCtaClicked, useAdmissionTypeIcons);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CreatedOffer)) {
                    return false;
                }
                CreatedOffer createdOffer = (CreatedOffer) other;
                return Intrinsics.areEqual(this.screenContent, createdOffer.screenContent) && Intrinsics.areEqual(this.offer, createdOffer.offer) && Intrinsics.areEqual(this.validOn, createdOffer.validOn) && Intrinsics.areEqual(this.eligiblePartyMembers, createdOffer.eligiblePartyMembers) && Intrinsics.areEqual(this.ineligiblePartyMembers, createdOffer.ineligiblePartyMembers) && this.canChangeParty == createdOffer.canChangeParty && Intrinsics.areEqual(this.facilityInfo, createdOffer.facilityInfo) && Intrinsics.areEqual(this.getContainerState, createdOffer.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, createdOffer.onContainerStateChange) && Intrinsics.areEqual(this.onPartyContainerState, createdOffer.onPartyContainerState) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, createdOffer.onSeeImportantDetailsClicked) && Intrinsics.areEqual(this.onChangePartyCtaClicked, createdOffer.onChangePartyCtaClicked) && this.useAdmissionTypeIcons == createdOffer.useAdmissionTypeIcons;
            }

            public final boolean getCanChangeParty() {
                return this.canChangeParty;
            }

            @NotNull
            public final Set<OrionGuestModel> getEligiblePartyMembers() {
                return this.eligiblePartyMembers;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getGetContainerState() {
                return this.getContainerState;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligiblePartyMembers() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final OrionOffer.OrionSinglePurchaseOffer getOffer() {
                return this.offer;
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
            public final Function1<Boolean, Unit> getOnPartyContainerState() {
                return this.onPartyContainerState;
            }

            @NotNull
            public final Function0<Unit> getOnSeeImportantDetailsClicked() {
                return this.onSeeImportantDetailsClicked;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public final boolean getUseAdmissionTypeIcons() {
                return this.useAdmissionTypeIcons;
            }

            @NotNull
            public final LocalDate getValidOn() {
                return this.validOn;
            }

            public int hashCode() {
                return (((((((((((((((((((((((this.screenContent.hashCode() * 31) + this.offer.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.eligiblePartyMembers.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + Boolean.hashCode(this.canChangeParty)) * 31) + this.facilityInfo.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode()) * 31) + this.onPartyContainerState.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode()) * 31) + this.onChangePartyCtaClicked.hashCode()) * 31) + Boolean.hashCode(this.useAdmissionTypeIcons);
            }

            @NotNull
            public String toString() {
                return "CreatedOffer(screenContent=" + this.screenContent + ", offer=" + this.offer + ", validOn=" + this.validOn + ", eligiblePartyMembers=" + this.eligiblePartyMembers + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", canChangeParty=" + this.canChangeParty + ", facilityInfo=" + this.facilityInfo + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ", onPartyContainerState=" + this.onPartyContainerState + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ", onChangePartyCtaClicked=" + this.onChangePartyCtaClicked + ", useAdmissionTypeIcons=" + this.useAdmissionTypeIcons + ")";
            }
        }

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlanServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "onRetry", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "getOnRetry", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            private final OrionReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFoundWithPlanServiceFailure(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(function2, "onRetry");
                this.screenContent = orionReviewOrderScreenContent;
                this.existingViewTypes = list;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
                this.onRetry = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFoundWithPlanServiceFailure copy$default(OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure, OrionReviewOrderScreenContent orionReviewOrderScreenContent, List list, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = offerFoundWithPlanServiceFailure.screenContent;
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
                return offerFoundWithPlanServiceFailure.copy(orionReviewOrderScreenContent, list, function4, function1, function3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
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
            public final OfferFoundWithPlanServiceFailure copy(@NotNull OrionReviewOrderScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function0<Unit> onRetry) {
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

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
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

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferFoundWithPlansLoading extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final OrionReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFoundWithPlansLoading(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                this.screenContent = orionReviewOrderScreenContent;
                this.existingViewTypes = list;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFoundWithPlansLoading copy$default(OfferFoundWithPlansLoading offerFoundWithPlansLoading, OrionReviewOrderScreenContent orionReviewOrderScreenContent, List list, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = offerFoundWithPlansLoading.screenContent;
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
                return offerFoundWithPlansLoading.copy(orionReviewOrderScreenContent, list, function0, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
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
            public final OfferFoundWithPlansLoading copy(@NotNull OrionReviewOrderScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange) {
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

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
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

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferFoundWithPlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "plans", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getPlans", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            private final OrionReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferFoundWithPlansRetrieved(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull List<OrionPlan> list2, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function1) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(list2, "plans");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function1, "onContainerStateChange");
                this.screenContent = orionReviewOrderScreenContent;
                this.existingViewTypes = list;
                this.plans = list2;
                this.getContainerState = function0;
                this.onContainerStateChange = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferFoundWithPlansRetrieved copy$default(OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved, OrionReviewOrderScreenContent orionReviewOrderScreenContent, List list, List list2, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = offerFoundWithPlansRetrieved.screenContent;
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
                return offerFoundWithPlansRetrieved.copy(orionReviewOrderScreenContent, list, list3, function0, function2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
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
            public final OfferFoundWithPlansRetrieved copy(@NotNull OrionReviewOrderScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull List<OrionPlan> plans, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange) {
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

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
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

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$OfferNotFound;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferNotFound extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @NotNull
            private final OrionReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OfferNotFound(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent, @NotNull OrionFacilityInfo orionFacilityInfo) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.screenContent = orionReviewOrderScreenContent;
                this.facilityInfo = orionFacilityInfo;
            }

            public static /* synthetic */ OfferNotFound copy$default(OfferNotFound offerNotFound, OrionReviewOrderScreenContent orionReviewOrderScreenContent, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = offerNotFound.screenContent;
                }
                if ((i & 2) != 0) {
                    orionFacilityInfo = offerNotFound.facilityInfo;
                }
                return offerNotFound.copy(orionReviewOrderScreenContent, orionFacilityInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final OfferNotFound copy(@NotNull OrionReviewOrderScreenContent screenContent, @NotNull OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new OfferNotFound(screenContent, facilityInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferNotFound)) {
                    return false;
                }
                OfferNotFound offerNotFound = (OfferNotFound) other;
                return Intrinsics.areEqual(this.screenContent, offerNotFound.screenContent) && Intrinsics.areEqual(this.facilityInfo, offerNotFound.facilityInfo);
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.facilityInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferNotFound(screenContent=" + this.screenContent + ", facilityInfo=" + this.facilityInfo + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/adapter/OrionReviewSelectionViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToDisplay extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionReviewOrderScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToDisplay(@NotNull OrionReviewOrderScreenContent orionReviewOrderScreenContent) {
                super(orionReviewOrderScreenContent, null);
                Intrinsics.checkNotNullParameter(orionReviewOrderScreenContent, "screenContent");
                this.screenContent = orionReviewOrderScreenContent;
            }

            public static /* synthetic */ UnableToDisplay copy$default(UnableToDisplay unableToDisplay, OrionReviewOrderScreenContent orionReviewOrderScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionReviewOrderScreenContent = unableToDisplay.screenContent;
                }
                return unableToDisplay.copy(orionReviewOrderScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionReviewOrderScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final UnableToDisplay copy(@NotNull OrionReviewOrderScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new UnableToDisplay(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnableToDisplay) && Intrinsics.areEqual(this.screenContent, ((UnableToDisplay) other).screenContent);
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory.ScreenState
            @NotNull
            public OrionReviewOrderScreenContent getScreenContent() {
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

        public /* synthetic */ ScreenState(OrionReviewOrderScreenContent orionReviewOrderScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionReviewOrderScreenContent);
        }

        @NotNull
        public OrionReviewOrderScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionReviewOrderScreenContent orionReviewOrderScreenContent) {
            this.screenContent = orionReviewOrderScreenContent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferChangeStatusDTO.values().length];
            try {
                iArr[OfferChangeStatusDTO.PARK_HOPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferChangeStatusDTO.CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory$getPartyViewTypes$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<o, String, String, TextWithAccessibility> {
        AnonymousClass1(Object obj) {
            super(3, obj, OrionReviewOrderScreenContent.class, "getIneligibleMessage", "getIneligibleMessage(Lcom/disney/wdpro/analytics/CrashHelper;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", 0);
        }

        public final TextWithAccessibility invoke(o oVar, String str, String str2) {
            Intrinsics.checkNotNullParameter(oVar, "p0");
            return ((OrionReviewOrderScreenContent) ((CallableReference) this).receiver).getIneligibleMessage(oVar, str, str2);
        }
    }

    @Inject
    public OrionReviewSelectionViewTypeFactory(@NotNull l lVar, @NotNull x xVar, @NotNull OrionPlanMapper orionPlanMapper, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, @NotNull OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionPlanMapper, "orionPlanMapper");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(orionYourPartyViewTypeProvider, "yourPartyViewTypeProvider");
        Intrinsics.checkNotNullParameter(orionGuestModelToMAPartyGuestModelMapper, "guestsMapper");
        this.facilityRepository = lVar;
        this.time = xVar;
        this.orionPlanMapper = orionPlanMapper;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.yourPartyViewTypeProvider = orionYourPartyViewTypeProvider;
        this.guestsMapper = orionGuestModelToMAPartyGuestModelMapper;
    }

    private final MAReviewExperienceDetailsPriceDelegateAdapter.Model getExpDetailsDiffUtilItem(ScreenState.AllGuestsIneligible allGuestsIneligible) {
        Facility facilityFindWithId = this.facilityRepository.findWithId(allGuestsIneligible.getFacilityInfo().getDbId());
        String name = facilityFindWithId.getName();
        String ancestorThemePark = facilityFindWithId.getAncestorThemePark();
        Intrinsics.checkNotNull(facilityFindWithId);
        TextWithAccessibility facilityHeightText = getFacilityHeightText(facilityFindWithId, allGuestsIneligible.getScreenContent());
        Intrinsics.checkNotNull(name);
        Intrinsics.checkNotNull(ancestorThemePark);
        return new MAReviewExperienceDetailsPriceDelegateAdapter.Model(new MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState.NotAvailable(name, ancestorThemePark, facilityHeightText, allGuestsIneligible.getScreenContent().getIndividualLightningLaneProductTitle(), MAAccessibleViewType.Header.INSTANCE));
    }

    private final MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType getExpandablePartyViewType(OrionReviewOrderScreenContent screenContent, Set<OrionGuestModel> eligiblePartyMembers, Function1<? super Boolean, Unit> onPartyContainerState) {
        String strReplace$default = StringsKt.replace$default(screenContent.getPartySectionTitle().getText(), "{partyCount}", String.valueOf(eligiblePartyMembers.size()), false, 4, (Object) null);
        String strReplace$default2 = StringsKt.replace$default(screenContent.getPartySectionTitle().getAccessibilityText(), "{partyCount}", String.valueOf(eligiblePartyMembers.size()), false, 4, (Object) null);
        int size = eligiblePartyMembers.size();
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(strReplace$default, strReplace$default2);
        Set<OrionGuestModel> set = eligiblePartyMembers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
            arrayList.add(new MAReviewSelectionGuestModel(orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), orionGuestModel.getDisplayedText() + ", " + i2 + " of " + size));
            i = i2;
        }
        return new MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType(textWithAccessibility, arrayList, false, onPartyContainerState);
    }

    private final TextWithAccessibility getFacilityHeightText(Facility facility, OrionReviewOrderScreenContent screenContent) {
        String heightInInches = FacilityExtensionsKt.getHeightInInches(facility);
        return TextWithAccessibility.Companion.toAccessibilityText(heightInInches, screenContent.getHeightRequirementText(heightInInches));
    }

    private final List<MADiffUtilAdapterItem> getPartyViewTypes(OrionReviewOrderScreenContent screenContent, Set<OrionGuestModel> eligiblePartyMembers, Set<OrionGuestModel> ineligibleGuests, Function0<Unit> onChangePartyCtaClicked, boolean usesAdmissionTypeIcons) {
        OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider = this.yourPartyViewTypeProvider;
        OrionYourPartySection yourPartySection = screenContent.getYourPartySection();
        Set<MAPartyMemberAdapter.MAPartyGuestModel> setInvoke = this.guestsMapper.invoke(eligiblePartyMembers);
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) screenContent.getYourPartySection().getState().get("EMPTY_ELIGIBLE_PARTY");
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon2 = orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon3 = (OrionTextWithIcon) screenContent.getYourPartySection().getState().get("INELIGIBLE_TO_BOOK");
        if (orionTextWithIcon3 == null) {
            orionTextWithIcon3 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        return orionYourPartyViewTypeProvider.getYourPartyViewTypes(yourPartySection, setInvoke, ineligibleGuests, orionTextWithIcon2, orionTextWithIcon3, onChangePartyCtaClicked, new AnonymousClass1(screenContent), usesAdmissionTypeIcons, (256 & 256) != 0 ? "{party}" : null);
    }

    private final TextWithAccessibility getTitleTextWithAccessibility(OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, String str) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String title = orionOtherPlansSection.getTitle();
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) orionOtherPlansSection.getState().get(str);
        return companion.toAccessibilityText(title, otherPlanState != null ? otherPlanState.getSectionTitleAccessibility() : null);
    }

    private final TextWithAccessibility getTotalPriceText(String totalPrice, String totalPriceAccessibility) {
        String strValueOf = String.valueOf(totalPrice);
        return TextWithAccessibility.Companion.toAccessibilityText(strValueOf, StringsKt.replace$default(totalPriceAccessibility, "{price}", strValueOf, false, 4, (Object) null));
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.CreatedOffer createdOffer) {
        OrionTextWithIcon orionTextWithIcon;
        MAWarningDelegateAdapter.Model model;
        int i;
        List<MADiffUtilAdapterItem> listListOf;
        ArrayList arrayList = new ArrayList();
        MAReviewExperienceDetailsPriceDelegateAdapter.Model expDetailsDiffUtilItem = getExpDetailsDiffUtilItem(createdOffer, createdOffer.getScreenContent());
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = createdOffer.getOffer().getStartTime().format(hourMinsAMPMPattern);
        String str2 = createdOffer.getOffer().getEndTime().format(hourMinsAMPMPattern);
        OfferChangeStatusDTO changeStatus = createdOffer.getOffer().getChangeStatus();
        String strReplace$default = StringsKt.replace$default(createdOffer.getScreenContent().getOfferTime().getLabel().getText(), "{time}", str + " - " + str2, false, 4, (Object) null);
        Float fValueOf = Float.valueOf(16.0f);
        int i2 = R.style.TWDCFont_Heavy_B1_Black;
        int i3 = R.dimen.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(strReplace$default, fValueOf, i2, 2, new ViewMargins(i3, i3, i3, changeStatus == OfferChangeStatusDTO.NONE ? R.dimen.margin_normal : R.dimen.margin_10), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        int i4 = WhenMappings.$EnumSwitchMapping$0[changeStatus.ordinal()];
        if ((i4 == 1 || i4 == 2) && (orionTextWithIcon = (OrionTextWithIcon) createdOffer.getScreenContent().getOfferTime().getState().get(changeStatus.getValue())) != null) {
            MAAssetType assetType = orionTextWithIcon.getAssetType();
            TextWithAccessibility text = orionTextWithIcon.getText();
            int i5 = R.color.hyperion_violet_900;
            int i6 = R.color.hyperion_violet_200;
            int i7 = R.dimen.margin_normal;
            int i8 = R.dimen.zero_dimen;
            model = new MAWarningDelegateAdapter.Model(assetType, text, i5, i6, new ViewMargins(i7, i8, i8, i7), true);
        } else {
            model = null;
        }
        if (createdOffer.getCanChangeParty()) {
            i = R.dimen.margin_normal;
            listListOf = getPartyViewTypes(createdOffer.getScreenContent(), createdOffer.getEligiblePartyMembers(), createdOffer.getIneligiblePartyMembers(), createdOffer.getOnChangePartyCtaClicked(), createdOffer.getUseAdmissionTypeIcons());
        } else {
            i = R.dimen.zero_dimen;
            listListOf = CollectionsKt.listOf(getExpandablePartyViewType(createdOffer.getScreenContent(), createdOffer.getEligiblePartyMembers(), createdOffer.getOnPartyContainerState()));
        }
        String strReplace$default2 = StringsKt.replace$default(createdOffer.getScreenContent().getLegalDisclaimer().getText(), "\n", OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE, false, 4, (Object) null);
        Float fValueOf2 = Float.valueOf(12.0f);
        int i9 = R.style.TWDCFont_Light_B3_Slate900;
        int i11 = R.dimen.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType2 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(strReplace$default2, fValueOf2, i9, 2, new ViewMargins(i11, i11, i11, i11), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null);
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i12 = R.dimen.margin_normal;
        int i13 = R.dimen.zero_dimen;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i12, i13, i12, i13), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        arrayList.add(expDetailsDiffUtilItem);
        arrayList.add(mAHorzLineViewType);
        arrayList.add(displayMessageViewType);
        if (model != null) {
            arrayList.add(model);
        }
        arrayList.add(mAHorzLineViewType);
        arrayList.add(new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Loading(getTitleTextWithAccessibility(createdOffer.getScreenContent().getOtherOffersSection(), "LOADING")), createdOffer.getOnContainerStateChange(), createdOffer.getGetContainerState())));
        arrayList.add(mAHorzLineViewType);
        arrayList.addAll(listListOf);
        int i14 = R.dimen.margin_normal;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i14, i, i14, R.dimen.zero_dimen), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null));
        arrayList.add(displayMessageViewType2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$2(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$3(OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory, ScreenState.OfferFoundWithPlansLoading offerFoundWithPlansLoading, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Loading(orionReviewSelectionViewTypeFactory.getTitleTextWithAccessibility(offerFoundWithPlansLoading.getScreenContent().getOtherOffersSection(), "LOADING")), offerFoundWithPlansLoading.getOnContainerStateChange(), offerFoundWithPlansLoading.getGetContainerState()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$4(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final MADiffUtilAdapterItem transformToItems$lambda$5(OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory, ScreenState.OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved, MADiffUtilAdapterItem mADiffUtilAdapterItem) throws Exception {
        String sectionTitleAccessibility;
        String strReplace$default;
        TextWithAccessibility textWithAccessibilityEmpty;
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        Result.Success successInvoke = orionReviewSelectionViewTypeFactory.orionPlanMapper.invoke(offerFoundWithPlansRetrieved.getPlans());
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
            TextWithAccessibility titleTextWithAccessibility = orionReviewSelectionViewTypeFactory.getTitleTextWithAccessibility(offerFoundWithPlansRetrieved.getScreenContent().getOtherOffersSection(), "NO_PLANS");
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
    public static final boolean transformToItems$lambda$6(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$7(ScreenState.OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure, OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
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
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = orionReviewSelectionViewTypeFactory.rendererFactory;
        int i3 = R.dimen.zero_dimen;
        ViewMargins viewMargins = new ViewMargins(i3, i3, i3, R.dimen.margin_normal);
        if (otherPlanState == null || (textWithAccessibilityEmpty2 = otherPlanState.getLink()) == null) {
            textWithAccessibilityEmpty2 = companion.empty();
        }
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Failure(accessibilityText, new MAWarningView.Config(mAAssetType, i, i2, textWithAccessibility, mAAssetTypeRendererFactory, viewMargins, false, 0, true, new MAWarningView.RetryAction(textWithAccessibilityEmpty2, offerFoundWithPlanServiceFailure.getOnRetry()), 192, (DefaultConstructorMarker) null), offerFoundWithPlanServiceFailure.getOnRetry()), offerFoundWithPlanServiceFailure.getOnContainerStateChange(), offerFoundWithPlanServiceFailure.getGetContainerState()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<MADiffUtilAdapterItem>> invoke(@NotNull ScreenState screenState) throws NoWhenBranchMatchedException {
        List<MADiffUtilAdapterItem> listTransformToItems;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof ScreenState.CreatedOffer) {
                listTransformToItems = transformToItems((ScreenState.CreatedOffer) screenState);
            } else if (screenState instanceof ScreenState.AllGuestsIneligible) {
                listTransformToItems = transformToItems((ScreenState.AllGuestsIneligible) screenState);
            } else if (screenState instanceof ScreenState.OfferFoundWithPlansLoading) {
                listTransformToItems = transformToItems((ScreenState.OfferFoundWithPlansLoading) screenState);
            } else if (screenState instanceof ScreenState.OfferFoundWithPlansRetrieved) {
                listTransformToItems = transformToItems((ScreenState.OfferFoundWithPlansRetrieved) screenState);
            } else if (screenState instanceof ScreenState.OfferFoundWithPlanServiceFailure) {
                listTransformToItems = transformToItems((ScreenState.OfferFoundWithPlanServiceFailure) screenState);
            } else if (screenState instanceof ScreenState.OfferNotFound) {
                listTransformToItems = transformToItems((ScreenState.OfferNotFound) screenState);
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

    private final MAReviewExperienceDetailsPriceDelegateAdapter.Model getExpDetailsDiffUtilItem(ScreenState.CreatedOffer createdOffer, OrionReviewOrderScreenContent orionReviewOrderScreenContent) {
        Facility facilityFindWithId = this.facilityRepository.findWithId(createdOffer.getFacilityInfo().getDbId());
        String name = facilityFindWithId.getName();
        String ancestorThemePark = facilityFindWithId.getAncestorThemePark();
        Intrinsics.checkNotNull(facilityFindWithId);
        TextWithAccessibility facilityHeightText = getFacilityHeightText(facilityFindWithId, orionReviewOrderScreenContent);
        createdOffer.getValidOn().format(DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern());
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(orionReviewOrderScreenContent.getPricePerGuestText(), "{guestCount}", String.valueOf(createdOffer.getEligiblePartyMembers().size()), false, 4, (Object) null), "{plural}", createdOffer.getEligiblePartyMembers().size() > 1 ? "s" : "", false, 4, (Object) null), "{price}", String.valueOf(createdOffer.getOffer().getDisplayPricePer()), false, 4, (Object) null);
        Intrinsics.checkNotNull(name);
        Intrinsics.checkNotNull(ancestorThemePark);
        return new MAReviewExperienceDetailsPriceDelegateAdapter.Model(new MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState.Available(name, ancestorThemePark, facilityHeightText, orionReviewOrderScreenContent.getIndividualLightningLaneProductTitle(), orionReviewOrderScreenContent.getValidDateWithTodayText(createdOffer.getValidOn(), this.time), strReplace$default, getTotalPriceText(createdOffer.getOffer().getDisplayTotalPrice(), orionReviewOrderScreenContent.getTotalPriceAccessibility()), orionReviewOrderScreenContent.getImportantDetailsLink().getText(), createdOffer.getOnSeeImportantDetailsClicked(), MAAccessibleViewType.Header.INSTANCE));
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.AllGuestsIneligible allGuestsIneligible) {
        ArrayList arrayList = new ArrayList();
        MAReviewExperienceDetailsPriceDelegateAdapter.Model expDetailsDiffUtilItem = getExpDetailsDiffUtilItem(allGuestsIneligible);
        List<MADiffUtilAdapterItem> partyViewTypes = getPartyViewTypes(allGuestsIneligible.getScreenContent(), SetsKt.emptySet(), allGuestsIneligible.getIneligiblePartyMembers(), allGuestsIneligible.getOnChangePartyCtaClicked(), allGuestsIneligible.getUsesAdmissionTypeIcons());
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i = R.dimen.margin_normal;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, i, i, R.dimen.zero_dimen), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        arrayList.add(expDetailsDiffUtilItem);
        arrayList.add(mAHorzLineViewType);
        arrayList.addAll(partyViewTypes);
        return arrayList;
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.OfferFoundWithPlansLoading offerFoundWithPlansLoading) {
        return CollectionsExtensionsKt.update(offerFoundWithPlansLoading.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionReviewSelectionViewTypeFactory.transformToItems$lambda$2((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.f
            public final Object invoke(Object obj) {
                return OrionReviewSelectionViewTypeFactory.transformToItems$lambda$3(this.a, offerFoundWithPlansLoading, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.OfferFoundWithPlansRetrieved offerFoundWithPlansRetrieved) throws Exception {
        return CollectionsExtensionsKt.update(offerFoundWithPlansRetrieved.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionReviewSelectionViewTypeFactory.transformToItems$lambda$4((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.d
            public final Object invoke(Object obj) {
                return OrionReviewSelectionViewTypeFactory.transformToItems$lambda$5(this.a, offerFoundWithPlansRetrieved, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.OfferFoundWithPlanServiceFailure offerFoundWithPlanServiceFailure) {
        return CollectionsExtensionsKt.update(offerFoundWithPlanServiceFailure.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionReviewSelectionViewTypeFactory.transformToItems$lambda$6((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.b
            public final Object invoke(Object obj) {
                return OrionReviewSelectionViewTypeFactory.transformToItems$lambda$7(offerFoundWithPlanServiceFailure, this, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.OfferNotFound offerNotFound) {
        Facility facilityFindWithId = this.facilityRepository.findWithId(offerNotFound.getFacilityInfo().getDbId());
        String name = facilityFindWithId.getName();
        Intrinsics.checkNotNull(facilityFindWithId);
        TextWithAccessibility facilityHeightText = getFacilityHeightText(facilityFindWithId, offerNotFound.getScreenContent());
        String ancestorThemePark = facilityFindWithId.getAncestorThemePark();
        MAAssetType assetType = offerNotFound.getScreenContent().getSoldOutError().getExperienceUnavailableRow().getAssetType();
        TextWithAccessibility text = offerNotFound.getScreenContent().getSoldOutError().getExperienceUnavailableRow().getText();
        int i = R.color.hyperion_color_orange_700;
        int i2 = R.color.hyperion_color_orange_100;
        int i3 = R.dimen.margin_normal;
        int i4 = R.dimen.margin_10;
        int i5 = R.dimen.zero_dimen;
        MADiffUtilAdapterItem model = new MAWarningDelegateAdapter.Model(assetType, text, i, i2, new ViewMargins(i3, i4, i5, i5), true);
        Intrinsics.checkNotNull(name);
        Intrinsics.checkNotNull(ancestorThemePark);
        return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{model, new MAReviewExperienceDetailsPriceDelegateAdapter.Model(new MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState.NotAvailable(name, ancestorThemePark, facilityHeightText, offerNotFound.getScreenContent().getIndividualLightningLaneProductTitle(), (MAAccessibleViewType) null, 16, (DefaultConstructorMarker) null))});
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.UnableToDisplay unableToDisplay) {
        return CollectionsKt.listOf(new MAUnableToDisplayDelegateAdapter.Model(unableToDisplay.getScreenContent().getFailedToLoadAnythingError().getAssetType(), unableToDisplay.getScreenContent().getFailedToLoadAnythingError().getText()));
    }
}
