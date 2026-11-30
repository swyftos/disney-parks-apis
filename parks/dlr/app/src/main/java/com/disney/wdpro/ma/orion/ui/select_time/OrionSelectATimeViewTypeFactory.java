package com.disney.wdpro.ma.orion.ui.select_time;

import android.text.SpannableString;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTimeScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlan;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.orion.ui.select_time.adapter.delegates.OrionReserveTimeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.select_time.adapter.delegates.OrionSearchByHourDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.orion.ui.select_time.views.hour.OrionHourFilterAdapter;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionPlansListDelegateAdapter;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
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
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001'B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010`\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u001aH\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u001bH\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u001cH\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u001dH\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u001eH\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u001fH\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020 H\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020!H\u0002J\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\"H\u0002J\u0014\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "yourPartyViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;", "orionPlanMapper", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/plans/OrionPlanMapper;Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;)V", "divider", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "screenState", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "getAttractionViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "attractionName", "", "transformToItems", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$GuestsAndTimesInfoAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$ScreenStateResumed;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$TimesNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$NewHourFilterSelected;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansServiceFailure;", "getTitleTextWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "stateKey", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectATimeViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,408:1\n1563#2:409\n1634#2,3:410\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory\n*L\n250#1:409\n250#1:410,3\n*E\n"})
public final class OrionSelectATimeViewTypeFactory implements MACoreCollectionExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAHorzLineDelegateAdapter.MAHorzLineViewType divider;

    @NotNull
    private final OrionPlanMapper orionPlanMapper;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final OrionSelectTimeScreenConfig screenConfig;

    @NotNull
    private final OrionYourPartyViewTypeProvider yourPartyViewTypeProvider;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "GuestsAndTimesInfoAvailable", "ScreenStateResumed", "NewHourFilterSelected", "PlansLoading", "PlansRetrieved", "PlansServiceFailure", "AllGuestsIneligible", "TimesNotAvailable", "UnableToDisplay", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$GuestsAndTimesInfoAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$NewHourFilterSelected;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$ScreenStateResumed;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$TimesNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionSelectTimeScreenContent screenContent;

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$AllGuestsIneligible;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "attractionName", "", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onChangePartyCtaClicked", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/lang/String;Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getAttractionName", "()Ljava/lang/String;", "getIneligibleGuests", "()Ljava/util/Set;", "getOnChangePartyCtaClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsIneligible extends ScreenState {
            public static final int $stable = 8;

            @Nullable
            private final String attractionName;

            @NotNull
            private final Set<OrionGuestModel> ineligibleGuests;

            @NotNull
            private final Function0<Unit> onChangePartyCtaClicked;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsIneligible(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @Nullable String str, @NotNull Set<OrionGuestModel> set, @NotNull Function0<Unit> function0) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(set, "ineligibleGuests");
                Intrinsics.checkNotNullParameter(function0, "onChangePartyCtaClicked");
                this.screenContent = orionSelectTimeScreenContent;
                this.attractionName = str;
                this.ineligibleGuests = set;
                this.onChangePartyCtaClicked = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsIneligible copy$default(AllGuestsIneligible allGuestsIneligible, OrionSelectTimeScreenContent orionSelectTimeScreenContent, String str, Set set, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = allGuestsIneligible.screenContent;
                }
                if ((i & 2) != 0) {
                    str = allGuestsIneligible.attractionName;
                }
                if ((i & 4) != 0) {
                    set = allGuestsIneligible.ineligibleGuests;
                }
                if ((i & 8) != 0) {
                    function0 = allGuestsIneligible.onChangePartyCtaClicked;
                }
                return allGuestsIneligible.copy(orionSelectTimeScreenContent, str, set, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final Set<OrionGuestModel> component3() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.onChangePartyCtaClicked;
            }

            @NotNull
            public final AllGuestsIneligible copy(@NotNull OrionSelectTimeScreenContent screenContent, @Nullable String attractionName, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull Function0<Unit> onChangePartyCtaClicked) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
                return new AllGuestsIneligible(screenContent, attractionName, ineligibleGuests, onChangePartyCtaClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsIneligible)) {
                    return false;
                }
                AllGuestsIneligible allGuestsIneligible = (AllGuestsIneligible) other;
                return Intrinsics.areEqual(this.screenContent, allGuestsIneligible.screenContent) && Intrinsics.areEqual(this.attractionName, allGuestsIneligible.attractionName) && Intrinsics.areEqual(this.ineligibleGuests, allGuestsIneligible.ineligibleGuests) && Intrinsics.areEqual(this.onChangePartyCtaClicked, allGuestsIneligible.onChangePartyCtaClicked);
            }

            @Nullable
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligibleGuests() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final Function0<Unit> getOnChangePartyCtaClicked() {
                return this.onChangePartyCtaClicked;
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                int iHashCode = this.screenContent.hashCode() * 31;
                String str = this.attractionName;
                return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.onChangePartyCtaClicked.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllGuestsIneligible(screenContent=" + this.screenContent + ", attractionName=" + this.attractionName + ", ineligibleGuests=" + this.ineligibleGuests + ", onChangePartyCtaClicked=" + this.onChangePartyCtaClicked + ")";
            }
        }

        @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0019\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u0015\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0019HÆ\u0003J\u0015\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u0019HÆ\u0003JÃ\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u0019HÆ\u0001J\u0013\u0010=\u001a\u00020\f2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010%R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$GuestsAndTimesInfoAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "attractionName", "", "hourFilters", "", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterModel;", "availableTimes", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTime;", "isTimeOptionsLimited", "", "eligiblePartyMembers", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "ineligiblePartyMembers", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onChangePartyCtaClicked", "Lkotlin/Function0;", "", "getContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "hourSelectionListener", "Lkotlin/Function1;", "timeSelectionListener", "Ljava/time/LocalTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/util/Set;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getAttractionName", "()Ljava/lang/String;", "getHourFilters", "()Ljava/util/List;", "getAvailableTimes", "()Z", "getEligiblePartyMembers", "()Ljava/util/Set;", "getIneligiblePartyMembers", "getOnChangePartyCtaClicked", "()Lkotlin/jvm/functions/Function0;", "getGetContainerState", "getOnContainerStateChange", "getHourSelectionListener", "()Lkotlin/jvm/functions/Function1;", "getTimeSelectionListener", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestsAndTimesInfoAvailable extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final String attractionName;

            @NotNull
            private final List<OrionAvailableTime> availableTimes;

            @NotNull
            private final Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final List<OrionHourFilterAdapter.HourFilterModel> hourFilters;

            @NotNull
            private final Function1<String, Unit> hourSelectionListener;

            @NotNull
            private final Set<OrionGuestModel> ineligiblePartyMembers;
            private final boolean isTimeOptionsLimited;

            @NotNull
            private final Function0<Unit> onChangePartyCtaClicked;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            @NotNull
            private final Function1<LocalTime, Unit> timeSelectionListener;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public GuestsAndTimesInfoAvailable(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull String str, @NotNull List<OrionHourFilterAdapter.HourFilterModel> list, @NotNull List<OrionAvailableTime> list2, boolean z, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull Function0<Unit> function0, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function1, @NotNull Function0<Unit> function2, @NotNull Function1<? super String, Unit> function3, @NotNull Function1<? super LocalTime, Unit> function4) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(str, "attractionName");
                Intrinsics.checkNotNullParameter(list, "hourFilters");
                Intrinsics.checkNotNullParameter(list2, "availableTimes");
                Intrinsics.checkNotNullParameter(set, "eligiblePartyMembers");
                Intrinsics.checkNotNullParameter(set2, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(function0, "onChangePartyCtaClicked");
                Intrinsics.checkNotNullParameter(function1, "getContainerState");
                Intrinsics.checkNotNullParameter(function2, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(function3, "hourSelectionListener");
                Intrinsics.checkNotNullParameter(function4, "timeSelectionListener");
                this.screenContent = orionSelectTimeScreenContent;
                this.attractionName = str;
                this.hourFilters = list;
                this.availableTimes = list2;
                this.isTimeOptionsLimited = z;
                this.eligiblePartyMembers = set;
                this.ineligiblePartyMembers = set2;
                this.onChangePartyCtaClicked = function0;
                this.getContainerState = function1;
                this.onContainerStateChange = function2;
                this.hourSelectionListener = function3;
                this.timeSelectionListener = function4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestsAndTimesInfoAvailable copy$default(GuestsAndTimesInfoAvailable guestsAndTimesInfoAvailable, OrionSelectTimeScreenContent orionSelectTimeScreenContent, String str, List list, List list2, boolean z, Set set, Set set2, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = guestsAndTimesInfoAvailable.screenContent;
                }
                if ((i & 2) != 0) {
                    str = guestsAndTimesInfoAvailable.attractionName;
                }
                if ((i & 4) != 0) {
                    list = guestsAndTimesInfoAvailable.hourFilters;
                }
                if ((i & 8) != 0) {
                    list2 = guestsAndTimesInfoAvailable.availableTimes;
                }
                if ((i & 16) != 0) {
                    z = guestsAndTimesInfoAvailable.isTimeOptionsLimited;
                }
                if ((i & 32) != 0) {
                    set = guestsAndTimesInfoAvailable.eligiblePartyMembers;
                }
                if ((i & 64) != 0) {
                    set2 = guestsAndTimesInfoAvailable.ineligiblePartyMembers;
                }
                if ((i & 128) != 0) {
                    function0 = guestsAndTimesInfoAvailable.onChangePartyCtaClicked;
                }
                if ((i & 256) != 0) {
                    function1 = guestsAndTimesInfoAvailable.getContainerState;
                }
                if ((i & 512) != 0) {
                    function2 = guestsAndTimesInfoAvailable.onContainerStateChange;
                }
                if ((i & 1024) != 0) {
                    function3 = guestsAndTimesInfoAvailable.hourSelectionListener;
                }
                if ((i & 2048) != 0) {
                    function4 = guestsAndTimesInfoAvailable.timeSelectionListener;
                }
                Function1 function5 = function3;
                Function1 function6 = function4;
                Function0 function7 = function1;
                Function0 function8 = function2;
                Set set3 = set2;
                Function0 function9 = function0;
                boolean z2 = z;
                Set set4 = set;
                return guestsAndTimesInfoAvailable.copy(orionSelectTimeScreenContent, str, list, list2, z2, set4, set3, function9, function7, function8, function5, function6);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component10() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final Function1<String, Unit> component11() {
                return this.hourSelectionListener;
            }

            @NotNull
            public final Function1<LocalTime, Unit> component12() {
                return this.timeSelectionListener;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final List<OrionHourFilterAdapter.HourFilterModel> component3() {
                return this.hourFilters;
            }

            @NotNull
            public final List<OrionAvailableTime> component4() {
                return this.availableTimes;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getIsTimeOptionsLimited() {
                return this.isTimeOptionsLimited;
            }

            @NotNull
            public final Set<MAPartyMemberAdapter.MAPartyGuestModel> component6() {
                return this.eligiblePartyMembers;
            }

            @NotNull
            public final Set<OrionGuestModel> component7() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final Function0<Unit> component8() {
                return this.onChangePartyCtaClicked;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component9() {
                return this.getContainerState;
            }

            @NotNull
            public final GuestsAndTimesInfoAvailable copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull String attractionName, @NotNull List<OrionHourFilterAdapter.HourFilterModel> hourFilters, @NotNull List<OrionAvailableTime> availableTimes, boolean isTimeOptionsLimited, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers, @NotNull Set<OrionGuestModel> ineligiblePartyMembers, @NotNull Function0<Unit> onChangePartyCtaClicked, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function1<? super String, Unit> hourSelectionListener, @NotNull Function1<? super LocalTime, Unit> timeSelectionListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(attractionName, "attractionName");
                Intrinsics.checkNotNullParameter(hourFilters, "hourFilters");
                Intrinsics.checkNotNullParameter(availableTimes, "availableTimes");
                Intrinsics.checkNotNullParameter(eligiblePartyMembers, "eligiblePartyMembers");
                Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
                Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                Intrinsics.checkNotNullParameter(hourSelectionListener, "hourSelectionListener");
                Intrinsics.checkNotNullParameter(timeSelectionListener, "timeSelectionListener");
                return new GuestsAndTimesInfoAvailable(screenContent, attractionName, hourFilters, availableTimes, isTimeOptionsLimited, eligiblePartyMembers, ineligiblePartyMembers, onChangePartyCtaClicked, getContainerState, onContainerStateChange, hourSelectionListener, timeSelectionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestsAndTimesInfoAvailable)) {
                    return false;
                }
                GuestsAndTimesInfoAvailable guestsAndTimesInfoAvailable = (GuestsAndTimesInfoAvailable) other;
                return Intrinsics.areEqual(this.screenContent, guestsAndTimesInfoAvailable.screenContent) && Intrinsics.areEqual(this.attractionName, guestsAndTimesInfoAvailable.attractionName) && Intrinsics.areEqual(this.hourFilters, guestsAndTimesInfoAvailable.hourFilters) && Intrinsics.areEqual(this.availableTimes, guestsAndTimesInfoAvailable.availableTimes) && this.isTimeOptionsLimited == guestsAndTimesInfoAvailable.isTimeOptionsLimited && Intrinsics.areEqual(this.eligiblePartyMembers, guestsAndTimesInfoAvailable.eligiblePartyMembers) && Intrinsics.areEqual(this.ineligiblePartyMembers, guestsAndTimesInfoAvailable.ineligiblePartyMembers) && Intrinsics.areEqual(this.onChangePartyCtaClicked, guestsAndTimesInfoAvailable.onChangePartyCtaClicked) && Intrinsics.areEqual(this.getContainerState, guestsAndTimesInfoAvailable.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, guestsAndTimesInfoAvailable.onContainerStateChange) && Intrinsics.areEqual(this.hourSelectionListener, guestsAndTimesInfoAvailable.hourSelectionListener) && Intrinsics.areEqual(this.timeSelectionListener, guestsAndTimesInfoAvailable.timeSelectionListener);
            }

            @NotNull
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final List<OrionAvailableTime> getAvailableTimes() {
                return this.availableTimes;
            }

            @NotNull
            public final Set<MAPartyMemberAdapter.MAPartyGuestModel> getEligiblePartyMembers() {
                return this.eligiblePartyMembers;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getGetContainerState() {
                return this.getContainerState;
            }

            @NotNull
            public final List<OrionHourFilterAdapter.HourFilterModel> getHourFilters() {
                return this.hourFilters;
            }

            @NotNull
            public final Function1<String, Unit> getHourSelectionListener() {
                return this.hourSelectionListener;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligiblePartyMembers() {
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

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function1<LocalTime, Unit> getTimeSelectionListener() {
                return this.timeSelectionListener;
            }

            public int hashCode() {
                return (((((((((((((((((((((this.screenContent.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.hourFilters.hashCode()) * 31) + this.availableTimes.hashCode()) * 31) + Boolean.hashCode(this.isTimeOptionsLimited)) * 31) + this.eligiblePartyMembers.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + this.onChangePartyCtaClicked.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode()) * 31) + this.hourSelectionListener.hashCode()) * 31) + this.timeSelectionListener.hashCode();
            }

            public final boolean isTimeOptionsLimited() {
                return this.isTimeOptionsLimited;
            }

            @NotNull
            public String toString() {
                return "GuestsAndTimesInfoAvailable(screenContent=" + this.screenContent + ", attractionName=" + this.attractionName + ", hourFilters=" + this.hourFilters + ", availableTimes=" + this.availableTimes + ", isTimeOptionsLimited=" + this.isTimeOptionsLimited + ", eligiblePartyMembers=" + this.eligiblePartyMembers + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", onChangePartyCtaClicked=" + this.onChangePartyCtaClicked + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ", hourSelectionListener=" + this.hourSelectionListener + ", timeSelectionListener=" + this.timeSelectionListener + ")";
            }
        }

        @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$NewHourFilterSelected;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "availableTimes", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTime;", "timeSelectionListener", "Lkotlin/Function1;", "Ljava/time/LocalTime;", "", "getContainerState", "Lkotlin/Function0;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "onContainerStateChange", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getAvailableTimes", "getTimeSelectionListener", "()Lkotlin/jvm/functions/Function1;", "getGetContainerState", "()Lkotlin/jvm/functions/Function0;", "getOnContainerStateChange", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NewHourFilterSelected extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<OrionAvailableTime> availableTimes;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState;

            @NotNull
            private final Function0<Unit> onContainerStateChange;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            @NotNull
            private final Function1<LocalTime, Unit> timeSelectionListener;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public NewHourFilterSelected(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull List<OrionAvailableTime> list2, @NotNull Function1<? super LocalTime, Unit> function1, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> function0, @NotNull Function0<Unit> function2) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(list2, "availableTimes");
                Intrinsics.checkNotNullParameter(function1, "timeSelectionListener");
                Intrinsics.checkNotNullParameter(function0, "getContainerState");
                Intrinsics.checkNotNullParameter(function2, "onContainerStateChange");
                this.screenContent = orionSelectTimeScreenContent;
                this.existingViewTypes = list;
                this.availableTimes = list2;
                this.timeSelectionListener = function1;
                this.getContainerState = function0;
                this.onContainerStateChange = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NewHourFilterSelected copy$default(NewHourFilterSelected newHourFilterSelected, OrionSelectTimeScreenContent orionSelectTimeScreenContent, List list, List list2, Function1 function1, Function0 function0, Function0 function2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = newHourFilterSelected.screenContent;
                }
                if ((i & 2) != 0) {
                    list = newHourFilterSelected.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    list2 = newHourFilterSelected.availableTimes;
                }
                if ((i & 8) != 0) {
                    function1 = newHourFilterSelected.timeSelectionListener;
                }
                if ((i & 16) != 0) {
                    function0 = newHourFilterSelected.getContainerState;
                }
                if ((i & 32) != 0) {
                    function2 = newHourFilterSelected.onContainerStateChange;
                }
                Function0 function3 = function0;
                Function0 function4 = function2;
                return newHourFilterSelected.copy(orionSelectTimeScreenContent, list, list2, function1, function3, function4);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @NotNull
            public final List<OrionAvailableTime> component3() {
                return this.availableTimes;
            }

            @NotNull
            public final Function1<LocalTime, Unit> component4() {
                return this.timeSelectionListener;
            }

            @NotNull
            public final Function0<MAReviewSelectionExpandedPlansListView.ContainerState> component5() {
                return this.getContainerState;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.onContainerStateChange;
            }

            @NotNull
            public final NewHourFilterSelected copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull List<OrionAvailableTime> availableTimes, @NotNull Function1<? super LocalTime, Unit> timeSelectionListener, @NotNull Function0<? extends MAReviewSelectionExpandedPlansListView.ContainerState> getContainerState, @NotNull Function0<Unit> onContainerStateChange) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                Intrinsics.checkNotNullParameter(availableTimes, "availableTimes");
                Intrinsics.checkNotNullParameter(timeSelectionListener, "timeSelectionListener");
                Intrinsics.checkNotNullParameter(getContainerState, "getContainerState");
                Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
                return new NewHourFilterSelected(screenContent, existingViewTypes, availableTimes, timeSelectionListener, getContainerState, onContainerStateChange);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NewHourFilterSelected)) {
                    return false;
                }
                NewHourFilterSelected newHourFilterSelected = (NewHourFilterSelected) other;
                return Intrinsics.areEqual(this.screenContent, newHourFilterSelected.screenContent) && Intrinsics.areEqual(this.existingViewTypes, newHourFilterSelected.existingViewTypes) && Intrinsics.areEqual(this.availableTimes, newHourFilterSelected.availableTimes) && Intrinsics.areEqual(this.timeSelectionListener, newHourFilterSelected.timeSelectionListener) && Intrinsics.areEqual(this.getContainerState, newHourFilterSelected.getContainerState) && Intrinsics.areEqual(this.onContainerStateChange, newHourFilterSelected.onContainerStateChange);
            }

            @NotNull
            public final List<OrionAvailableTime> getAvailableTimes() {
                return this.availableTimes;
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

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function1<LocalTime, Unit> getTimeSelectionListener() {
                return this.timeSelectionListener;
            }

            public int hashCode() {
                return (((((((((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.availableTimes.hashCode()) * 31) + this.timeSelectionListener.hashCode()) * 31) + this.getContainerState.hashCode()) * 31) + this.onContainerStateChange.hashCode();
            }

            @NotNull
            public String toString() {
                return "NewHourFilterSelected(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", availableTimes=" + this.availableTimes + ", timeSelectionListener=" + this.timeSelectionListener + ", getContainerState=" + this.getContainerState + ", onContainerStateChange=" + this.onContainerStateChange + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansLoading;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/util/List;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PlansLoading extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PlansLoading(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                this.screenContent = orionSelectTimeScreenContent;
                this.existingViewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PlansLoading copy$default(PlansLoading plansLoading, OrionSelectTimeScreenContent orionSelectTimeScreenContent, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = plansLoading.screenContent;
                }
                if ((i & 2) != 0) {
                    list = plansLoading.existingViewTypes;
                }
                return plansLoading.copy(orionSelectTimeScreenContent, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @NotNull
            public final PlansLoading copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                return new PlansLoading(screenContent, existingViewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlansLoading)) {
                    return false;
                }
                PlansLoading plansLoading = (PlansLoading) other;
                return Intrinsics.areEqual(this.screenContent, plansLoading.screenContent) && Intrinsics.areEqual(this.existingViewTypes, plansLoading.existingViewTypes);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlansLoading(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ")";
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "plans", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/util/List;Ljava/util/List;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getPlans", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PlansRetrieved extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final List<OrionPlan> plans;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PlansRetrieved(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull List<OrionPlan> list2) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(list2, "plans");
                this.screenContent = orionSelectTimeScreenContent;
                this.existingViewTypes = list;
                this.plans = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PlansRetrieved copy$default(PlansRetrieved plansRetrieved, OrionSelectTimeScreenContent orionSelectTimeScreenContent, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = plansRetrieved.screenContent;
                }
                if ((i & 2) != 0) {
                    list = plansRetrieved.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    list2 = plansRetrieved.plans;
                }
                return plansRetrieved.copy(orionSelectTimeScreenContent, list, list2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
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
            public final PlansRetrieved copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull List<OrionPlan> plans) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                Intrinsics.checkNotNullParameter(plans, "plans");
                return new PlansRetrieved(screenContent, existingViewTypes, plans);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlansRetrieved)) {
                    return false;
                }
                PlansRetrieved plansRetrieved = (PlansRetrieved) other;
                return Intrinsics.areEqual(this.screenContent, plansRetrieved.screenContent) && Intrinsics.areEqual(this.existingViewTypes, plansRetrieved.existingViewTypes) && Intrinsics.areEqual(this.plans, plansRetrieved.plans);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @NotNull
            public final List<OrionPlan> getPlans() {
                return this.plans;
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.plans.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlansRetrieved(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", plans=" + this.plans + ")";
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$PlansServiceFailure;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "onRetry", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PlansServiceFailure extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final Function0<Unit> onRetry;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PlansServiceFailure(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull Function0<Unit> function0) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(function0, "onRetry");
                this.screenContent = orionSelectTimeScreenContent;
                this.existingViewTypes = list;
                this.onRetry = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PlansServiceFailure copy$default(PlansServiceFailure plansServiceFailure, OrionSelectTimeScreenContent orionSelectTimeScreenContent, List list, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = plansServiceFailure.screenContent;
                }
                if ((i & 2) != 0) {
                    list = plansServiceFailure.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    function0 = plansServiceFailure.onRetry;
                }
                return plansServiceFailure.copy(orionSelectTimeScreenContent, list, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.onRetry;
            }

            @NotNull
            public final PlansServiceFailure copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull Function0<Unit> onRetry) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                Intrinsics.checkNotNullParameter(onRetry, "onRetry");
                return new PlansServiceFailure(screenContent, existingViewTypes, onRetry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlansServiceFailure)) {
                    return false;
                }
                PlansServiceFailure plansServiceFailure = (PlansServiceFailure) other;
                return Intrinsics.areEqual(this.screenContent, plansServiceFailure.screenContent) && Intrinsics.areEqual(this.existingViewTypes, plansServiceFailure.existingViewTypes) && Intrinsics.areEqual(this.onRetry, plansServiceFailure.onRetry);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @NotNull
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.onRetry.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlansServiceFailure(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", onRetry=" + this.onRetry + ")";
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$ScreenStateResumed;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "existingViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "selectedTime", "Ljava/time/LocalTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/util/List;Ljava/time/LocalTime;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getExistingViewTypes", "()Ljava/util/List;", "getSelectedTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenStateResumed extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            @Nullable
            private final LocalTime selectedTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenStateResumed(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull List<? extends MADiffUtilAdapterItem> list, @Nullable LocalTime localTime) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                this.screenContent = orionSelectTimeScreenContent;
                this.existingViewTypes = list;
                this.selectedTime = localTime;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenStateResumed copy$default(ScreenStateResumed screenStateResumed, OrionSelectTimeScreenContent orionSelectTimeScreenContent, List list, LocalTime localTime, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = screenStateResumed.screenContent;
                }
                if ((i & 2) != 0) {
                    list = screenStateResumed.existingViewTypes;
                }
                if ((i & 4) != 0) {
                    localTime = screenStateResumed.selectedTime;
                }
                return screenStateResumed.copy(orionSelectTimeScreenContent, list, localTime);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.existingViewTypes;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LocalTime getSelectedTime() {
                return this.selectedTime;
            }

            @NotNull
            public final ScreenStateResumed copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @Nullable LocalTime selectedTime) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
                return new ScreenStateResumed(screenContent, existingViewTypes, selectedTime);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenStateResumed)) {
                    return false;
                }
                ScreenStateResumed screenStateResumed = (ScreenStateResumed) other;
                return Intrinsics.areEqual(this.screenContent, screenStateResumed.screenContent) && Intrinsics.areEqual(this.existingViewTypes, screenStateResumed.existingViewTypes) && Intrinsics.areEqual(this.selectedTime, screenStateResumed.selectedTime);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getExistingViewTypes() {
                return this.existingViewTypes;
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @Nullable
            public final LocalTime getSelectedTime() {
                return this.selectedTime;
            }

            public int hashCode() {
                int iHashCode = ((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31;
                LocalTime localTime = this.selectedTime;
                return iHashCode + (localTime == null ? 0 : localTime.hashCode());
            }

            @NotNull
            public String toString() {
                return "ScreenStateResumed(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", selectedTime=" + this.selectedTime + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$TimesNotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "attractionName", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;Ljava/lang/String;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "getAttractionName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TimesNotAvailable extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final String attractionName;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TimesNotAvailable(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent, @NotNull String str) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(str, "attractionName");
                this.screenContent = orionSelectTimeScreenContent;
                this.attractionName = str;
            }

            public static /* synthetic */ TimesNotAvailable copy$default(TimesNotAvailable timesNotAvailable, OrionSelectTimeScreenContent orionSelectTimeScreenContent, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = timesNotAvailable.screenContent;
                }
                if ((i & 2) != 0) {
                    str = timesNotAvailable.attractionName;
                }
                return timesNotAvailable.copy(orionSelectTimeScreenContent, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAttractionName() {
                return this.attractionName;
            }

            @NotNull
            public final TimesNotAvailable copy(@NotNull OrionSelectTimeScreenContent screenContent, @NotNull String attractionName) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(attractionName, "attractionName");
                return new TimesNotAvailable(screenContent, attractionName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TimesNotAvailable)) {
                    return false;
                }
                TimesNotAvailable timesNotAvailable = (TimesNotAvailable) other;
                return Intrinsics.areEqual(this.screenContent, timesNotAvailable.screenContent) && Intrinsics.areEqual(this.attractionName, timesNotAvailable.attractionName);
            }

            @NotNull
            public final String getAttractionName() {
                return this.attractionName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.attractionName.hashCode();
            }

            @NotNull
            public String toString() {
                return "TimesNotAvailable(screenContent=" + this.screenContent + ", attractionName=" + this.attractionName + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToDisplay extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionSelectTimeScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToDisplay(@NotNull OrionSelectTimeScreenContent orionSelectTimeScreenContent) {
                super(orionSelectTimeScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectTimeScreenContent, "screenContent");
                this.screenContent = orionSelectTimeScreenContent;
            }

            public static /* synthetic */ UnableToDisplay copy$default(UnableToDisplay unableToDisplay, OrionSelectTimeScreenContent orionSelectTimeScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectTimeScreenContent = unableToDisplay.screenContent;
                }
                return unableToDisplay.copy(orionSelectTimeScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectTimeScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final UnableToDisplay copy(@NotNull OrionSelectTimeScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new UnableToDisplay(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnableToDisplay) && Intrinsics.areEqual(this.screenContent, ((UnableToDisplay) other).screenContent);
            }

            @Override // com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectTimeScreenContent getScreenContent() {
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

        public /* synthetic */ ScreenState(OrionSelectTimeScreenContent orionSelectTimeScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionSelectTimeScreenContent);
        }

        @NotNull
        public OrionSelectTimeScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionSelectTimeScreenContent orionSelectTimeScreenContent) {
            this.screenContent = orionSelectTimeScreenContent;
        }
    }

    @Inject
    public OrionSelectATimeViewTypeFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, @NotNull OrionPlanMapper orionPlanMapper, @NotNull OrionSelectTimeScreenConfig orionSelectTimeScreenConfig) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(orionYourPartyViewTypeProvider, "yourPartyViewTypeProvider");
        Intrinsics.checkNotNullParameter(orionPlanMapper, "orionPlanMapper");
        Intrinsics.checkNotNullParameter(orionSelectTimeScreenConfig, "screenConfig");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.yourPartyViewTypeProvider = orionYourPartyViewTypeProvider;
        this.orionPlanMapper = orionPlanMapper;
        this.screenConfig = orionSelectTimeScreenConfig;
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i = R.dimen.margin_normal;
        this.divider = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, R.dimen.margin_xlarge, i, R.dimen.margin_large), Integer.valueOf(R.color.orion_select_a_time_line_color), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getAttractionViewType(String attractionName) {
        Float fValueOf = Float.valueOf(16.0f);
        int i = R.style.TWDCFont_Heavy_B1_Hyperion900;
        int i2 = R.dimen.margin_normal;
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(attractionName, fValueOf, i, 2, new ViewMargins(i2, R.dimen.margin_large, i2, R.dimen.orion_margin_none), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null);
    }

    private final TextWithAccessibility getTitleTextWithAccessibility(OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, String str) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String title = orionOtherPlansSection.getTitle();
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) orionOtherPlansSection.getState().get(str);
        return companion.toAccessibilityText(title, otherPlanState != null ? otherPlanState.getSectionTitleAccessibility() : null);
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.GuestsAndTimesInfoAvailable guestsAndTimesInfoAvailable) {
        MAWarningView.Config config;
        ArrayList arrayList = new ArrayList();
        MADisplayMessageDelegateAdapter.DisplayMessageViewType attractionViewType = getAttractionViewType(guestsAndTimesInfoAvailable.getAttractionName());
        if (guestsAndTimesInfoAvailable.isTimeOptionsLimited()) {
            MAAssetType assetType = guestsAndTimesInfoAvailable.getScreenContent().getTimeOptionsLimitedError().getAssetType();
            int i = R.color.hyperion_violet_900;
            int i2 = R.color.hyperion_violet_200;
            TextWithAccessibility text = guestsAndTimesInfoAvailable.getScreenContent().getTimeOptionsLimitedError().getText();
            MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
            int i3 = R.dimen.zero_dimen;
            config = new MAWarningView.Config(assetType, i, i2, text, mAAssetTypeRendererFactory, new ViewMargins(i3, i3, i3, i3), false, 0, true, (MAWarningView.RetryAction) null, 704, (DefaultConstructorMarker) null);
        } else {
            config = null;
        }
        OrionSearchByHourDelegateAdapter.OrionSearchByHourViewType orionSearchByHourViewType = new OrionSearchByHourDelegateAdapter.OrionSearchByHourViewType(guestsAndTimesInfoAvailable.getScreenContent().getSearchByHourTitle(), guestsAndTimesInfoAvailable.getHourFilters(), guestsAndTimesInfoAvailable.getHourSelectionListener(), config);
        OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType orionReserveTimeViewType = new OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType(guestsAndTimesInfoAvailable.getScreenContent().getReserveATimeTitle(), guestsAndTimesInfoAvailable.getAvailableTimes(), guestsAndTimesInfoAvailable.getTimeSelectionListener());
        MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType mAReviewSelectionPlansViewType = new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Loading(getTitleTextWithAccessibility(guestsAndTimesInfoAvailable.getScreenContent().getOtherPlansSection(), "LOADING")), guestsAndTimesInfoAvailable.getOnContainerStateChange(), guestsAndTimesInfoAvailable.getGetContainerState()));
        OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider = this.yourPartyViewTypeProvider;
        OrionYourPartySection yourPartySection = guestsAndTimesInfoAvailable.getScreenContent().getYourPartySection();
        Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers = guestsAndTimesInfoAvailable.getEligiblePartyMembers();
        Set<OrionGuestModel> ineligiblePartyMembers = guestsAndTimesInfoAvailable.getIneligiblePartyMembers();
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) guestsAndTimesInfoAvailable.getScreenContent().getYourPartySection().getState().get("EMPTY_ELIGIBLE_PARTY");
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon2 = orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon3 = (OrionTextWithIcon) guestsAndTimesInfoAvailable.getScreenContent().getYourPartySection().getState().get("INELIGIBLE_TO_PURCHASE_DESCRIPTION");
        if (orionTextWithIcon3 == null) {
            orionTextWithIcon3 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        List yourPartyViewTypes = orionYourPartyViewTypeProvider.getYourPartyViewTypes(yourPartySection, eligiblePartyMembers, ineligiblePartyMembers, orionTextWithIcon2, orionTextWithIcon3, guestsAndTimesInfoAvailable.getOnChangePartyCtaClicked(), new OrionSelectATimeViewTypeFactory$transformToItems$yourPartyViewTypes$1(guestsAndTimesInfoAvailable.getScreenContent()), this.screenConfig.getUsesAdmissionTypeIcons(), (256 & 256) != 0 ? "{party}" : null);
        arrayList.add(attractionViewType);
        arrayList.add(this.divider);
        arrayList.add(orionSearchByHourViewType);
        arrayList.add(this.divider);
        arrayList.add(orionReserveTimeViewType);
        arrayList.add(this.divider);
        arrayList.add(mAReviewSelectionPlansViewType);
        arrayList.add(this.divider);
        arrayList.addAll(yourPartyViewTypes);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$0$0(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == OrionReserveTimeDelegateAdapter.INSTANCE.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$0$1(ScreenState.ScreenStateResumed screenStateResumed, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType orionReserveTimeViewType = (OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType) mADiffUtilAdapterItem;
        List<OrionAvailableTime> timesInfo = orionReserveTimeViewType.getTimesInfo();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(timesInfo, 10));
        for (OrionAvailableTime orionAvailableTime : timesInfo) {
            arrayList.add(OrionAvailableTime.copy$default(orionAvailableTime, (LocalTime) null, (String) null, Intrinsics.areEqual(orionAvailableTime.getTime(), screenStateResumed.getSelectedTime()), 3, (Object) null));
        }
        return OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType.copy$default(orionReserveTimeViewType, null, arrayList, null, 5, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$10(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$11(ScreenState.PlansServiceFailure plansServiceFailure, OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        MAAssetType violetInformationIcon;
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityEmpty2;
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(plansServiceFailure.getScreenContent().getOtherPlansSection().getTitle(), (String) null);
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) plansServiceFailure.getScreenContent().getOtherPlansSection().getState().get("FAILED_TO_RETRIEVE");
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
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = orionSelectATimeViewTypeFactory.rendererFactory;
        int i3 = R.dimen.zero_dimen;
        ViewMargins viewMargins = new ViewMargins(i3, i3, i3, R.dimen.margin_normal);
        if (otherPlanState == null || (textWithAccessibilityEmpty2 = otherPlanState.getLink()) == null) {
            textWithAccessibilityEmpty2 = companion.empty();
        }
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(MAReviewSelectionExpandedPlansListView.Config.copy$default(((MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType) mADiffUtilAdapterItem).getPlansConfig(), new MAReviewSelectionExpandedPlansListView.PlansState.Failure(accessibilityText, new MAWarningView.Config(mAAssetType, i, i2, textWithAccessibility, mAAssetTypeRendererFactory, viewMargins, false, 0, true, new MAWarningView.RetryAction(textWithAccessibilityEmpty2, plansServiceFailure.getOnRetry()), 192, (DefaultConstructorMarker) null), plansServiceFailure.getOnRetry()), (Function0) null, (Function0) null, 6, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$2(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == OrionReserveTimeDelegateAdapter.INSTANCE.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$3(ScreenState.NewHourFilterSelected newHourFilterSelected, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return new OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType(newHourFilterSelected.getScreenContent().getReserveATimeTitle(), newHourFilterSelected.getAvailableTimes(), newHourFilterSelected.getTimeSelectionListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$4(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$5(OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory, ScreenState.NewHourFilterSelected newHourFilterSelected, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(new MAReviewSelectionExpandedPlansListView.Config(new MAReviewSelectionExpandedPlansListView.PlansState.Loading(orionSelectATimeViewTypeFactory.getTitleTextWithAccessibility(newHourFilterSelected.getScreenContent().getOtherPlansSection(), "LOADING")), newHourFilterSelected.getOnContainerStateChange(), newHourFilterSelected.getGetContainerState()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$6(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem transformToItems$lambda$7(OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory, ScreenState.PlansLoading plansLoading, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(MAReviewSelectionExpandedPlansListView.Config.copy$default(((MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType) mADiffUtilAdapterItem).getPlansConfig(), new MAReviewSelectionExpandedPlansListView.PlansState.Loading(orionSelectATimeViewTypeFactory.getTitleTextWithAccessibility(plansLoading.getScreenContent().getOtherPlansSection(), "LOADING")), (Function0) null, (Function0) null, 6, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean transformToItems$lambda$8(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final MADiffUtilAdapterItem transformToItems$lambda$9(OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory, ScreenState.PlansRetrieved plansRetrieved, MADiffUtilAdapterItem mADiffUtilAdapterItem) throws Exception {
        String sectionTitleAccessibility;
        String strReplace$default;
        TextWithAccessibility textWithAccessibilityEmpty;
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        Result.Success successInvoke = orionSelectATimeViewTypeFactory.orionPlanMapper.invoke(plansRetrieved.getPlans());
        if (!(successInvoke instanceof Result.Success)) {
            if (successInvoke instanceof Result.Failure) {
                throw ((Result.Failure) successInvoke).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        List list = (List) successInvoke.getData();
        String strReplace$default2 = null;
        if (!list.isEmpty()) {
            OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) plansRetrieved.getScreenContent().getOtherPlansSection().getState().get("WITH_PLANS");
            if (otherPlanState != null && (sectionTitleAccessibility = otherPlanState.getSectionTitleAccessibility()) != null && (strReplace$default = StringsKt.replace$default(sectionTitleAccessibility, "{planCount}", String.valueOf(plansRetrieved.getPlans().size()), false, 4, (Object) null)) != null) {
                strReplace$default2 = StringsKt.replace$default(strReplace$default, "{plural}", plansRetrieved.getPlans().size() > 1 ? "s" : "", false, 4, (Object) null);
            }
            return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(MAReviewSelectionExpandedPlansListView.Config.copy$default(((MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType) mADiffUtilAdapterItem).getPlansConfig(), new MAReviewSelectionExpandedPlansListView.PlansState.PlansRetrieved(TextWithAccessibility.Companion.toAccessibilityText(plansRetrieved.getScreenContent().getOtherPlansSection().getTitle() + " (" + plansRetrieved.getPlans().size() + ")", strReplace$default2), list), (Function0) null, (Function0) null, 6, (Object) null));
        }
        OrionCommonContent.OrionOtherPlansSection.OtherPlanState otherPlanState2 = (OrionCommonContent.OrionOtherPlansSection.OtherPlanState) plansRetrieved.getScreenContent().getOtherPlansSection().getState().get("NO_PLANS");
        TextWithAccessibility titleTextWithAccessibility = orionSelectATimeViewTypeFactory.getTitleTextWithAccessibility(plansRetrieved.getScreenContent().getOtherPlansSection(), "NO_PLANS");
        MAReviewSelectionExpandedPlansListView.Config plansConfig = ((MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType) mADiffUtilAdapterItem).getPlansConfig();
        TextWithAccessibility textWithAccessibilityCopy$default = TextWithAccessibility.copy$default(titleTextWithAccessibility, titleTextWithAccessibility.getText() + " (" + plansRetrieved.getPlans().size() + ")", (String) null, 2, (Object) null);
        if (otherPlanState2 == null || (textWithAccessibilityEmpty = otherPlanState2.getDescription()) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType(MAReviewSelectionExpandedPlansListView.Config.copy$default(plansConfig, new MAReviewSelectionExpandedPlansListView.PlansState.NoPlansFound(textWithAccessibilityCopy$default, textWithAccessibilityEmpty), (Function0) null, (Function0) null, 6, (Object) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<MADiffUtilAdapterItem>> invoke(@NotNull ScreenState screenState) throws NoWhenBranchMatchedException {
        List<MADiffUtilAdapterItem> listTransformToItems;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof ScreenState.GuestsAndTimesInfoAvailable) {
                listTransformToItems = transformToItems((ScreenState.GuestsAndTimesInfoAvailable) screenState);
            } else if (screenState instanceof ScreenState.NewHourFilterSelected) {
                listTransformToItems = transformToItems((ScreenState.NewHourFilterSelected) screenState);
            } else if (screenState instanceof ScreenState.PlansLoading) {
                listTransformToItems = transformToItems((ScreenState.PlansLoading) screenState);
            } else if (screenState instanceof ScreenState.PlansRetrieved) {
                listTransformToItems = transformToItems((ScreenState.PlansRetrieved) screenState);
            } else if (screenState instanceof ScreenState.PlansServiceFailure) {
                listTransformToItems = transformToItems((ScreenState.PlansServiceFailure) screenState);
            } else if (screenState instanceof ScreenState.AllGuestsIneligible) {
                listTransformToItems = transformToItems((ScreenState.AllGuestsIneligible) screenState);
            } else if (screenState instanceof ScreenState.TimesNotAvailable) {
                listTransformToItems = transformToItems((ScreenState.TimesNotAvailable) screenState);
            } else if (screenState instanceof ScreenState.UnableToDisplay) {
                listTransformToItems = transformToItems((ScreenState.UnableToDisplay) screenState);
            } else {
                if (!(screenState instanceof ScreenState.ScreenStateResumed)) {
                    throw new NoWhenBranchMatchedException();
                }
                listTransformToItems = transformToItems((ScreenState.ScreenStateResumed) screenState);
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

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.ScreenStateResumed screenStateResumed) {
        List<MADiffUtilAdapterItem> listUpdate;
        return (screenStateResumed.getSelectedTime() == null || (listUpdate = update(screenStateResumed.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionSelectATimeViewTypeFactory.transformToItems$lambda$0$0((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.q
            public final Object invoke(Object obj) {
                return OrionSelectATimeViewTypeFactory.transformToItems$lambda$0$1(screenStateResumed, (MADiffUtilAdapterItem) obj);
            }
        })) == null) ? screenStateResumed.getExistingViewTypes() : listUpdate;
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.TimesNotAvailable timesNotAvailable) {
        MAAssetType assetType = timesNotAvailable.getScreenContent().getNoTimesAvailableError().getAssetType();
        TextWithAccessibility text = timesNotAvailable.getScreenContent().getNoTimesAvailableError().getText();
        int i = R.color.hyperion_color_orange_700;
        int i2 = R.color.hyperion_color_orange_100;
        int i3 = R.dimen.margin_normal;
        int i4 = R.dimen.zero_dimen;
        return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{new MAWarningDelegateAdapter.Model(assetType, text, i, i2, new ViewMargins(i3, i3, i4, i4), true), getAttractionViewType(timesNotAvailable.getAttractionName())});
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.UnableToDisplay unableToDisplay) {
        return CollectionsKt.listOf(new MAUnableToDisplayDelegateAdapter.Model(unableToDisplay.getScreenContent().getFailedToLoadAnythingError().getAssetType(), unableToDisplay.getScreenContent().getFailedToLoadAnythingError().getText()));
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.AllGuestsIneligible allGuestsIneligible) {
        OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider = this.yourPartyViewTypeProvider;
        OrionYourPartySection yourPartySection = allGuestsIneligible.getScreenContent().getYourPartySection();
        Set setEmptySet = SetsKt.emptySet();
        Set<OrionGuestModel> ineligibleGuests = allGuestsIneligible.getIneligibleGuests();
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) allGuestsIneligible.getScreenContent().getYourPartySection().getState().get("EMPTY_ELIGIBLE_PARTY");
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon2 = (OrionTextWithIcon) allGuestsIneligible.getScreenContent().getYourPartySection().getState().get("INELIGIBLE_TO_PURCHASE_DESCRIPTION");
        if (orionTextWithIcon2 == null) {
            orionTextWithIcon2 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        List yourPartyViewTypes = orionYourPartyViewTypeProvider.getYourPartyViewTypes(yourPartySection, setEmptySet, ineligibleGuests, orionTextWithIcon, orionTextWithIcon2, allGuestsIneligible.getOnChangePartyCtaClicked(), new OrionSelectATimeViewTypeFactory$transformToItems$yourPartyViewTypes$2(allGuestsIneligible.getScreenContent()), this.screenConfig.getUsesAdmissionTypeIcons(), (256 & 256) != 0 ? "{party}" : null);
        String attractionName = allGuestsIneligible.getAttractionName();
        if (attractionName == null) {
            attractionName = "";
        }
        List<MADiffUtilAdapterItem> listMutableListOf = CollectionsKt.mutableListOf(new MADiffUtilAdapterItem[]{getAttractionViewType(attractionName), this.divider});
        listMutableListOf.addAll(yourPartyViewTypes);
        listMutableListOf.add(this.divider);
        return listMutableListOf;
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.NewHourFilterSelected newHourFilterSelected) {
        return update(update(newHourFilterSelected.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.u
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionSelectATimeViewTypeFactory.transformToItems$lambda$2((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.v
            public final Object invoke(Object obj) {
                return OrionSelectATimeViewTypeFactory.transformToItems$lambda$3(newHourFilterSelected, (MADiffUtilAdapterItem) obj);
            }
        }), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.w
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionSelectATimeViewTypeFactory.transformToItems$lambda$4((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.x
            public final Object invoke(Object obj) {
                return OrionSelectATimeViewTypeFactory.transformToItems$lambda$5(this.a, newHourFilterSelected, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.PlansLoading plansLoading) {
        return update(plansLoading.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.s
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionSelectATimeViewTypeFactory.transformToItems$lambda$6((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.t
            public final Object invoke(Object obj) {
                return OrionSelectATimeViewTypeFactory.transformToItems$lambda$7(this.a, plansLoading, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.PlansRetrieved plansRetrieved) throws Exception {
        return update(plansRetrieved.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.o
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionSelectATimeViewTypeFactory.transformToItems$lambda$8((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.r
            public final Object invoke(Object obj) {
                return OrionSelectATimeViewTypeFactory.transformToItems$lambda$9(this.a, plansRetrieved, (MADiffUtilAdapterItem) obj);
            }
        });
    }

    private final List<MADiffUtilAdapterItem> transformToItems(final ScreenState.PlansServiceFailure plansServiceFailure) {
        return update(plansServiceFailure.getExistingViewTypes(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.y
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OrionSelectATimeViewTypeFactory.transformToItems$lambda$10((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.z
            public final Object invoke(Object obj) {
                return OrionSelectATimeViewTypeFactory.transformToItems$lambda$11(plansServiceFailure, this, (MADiffUtilAdapterItem) obj);
            }
        });
    }
}
