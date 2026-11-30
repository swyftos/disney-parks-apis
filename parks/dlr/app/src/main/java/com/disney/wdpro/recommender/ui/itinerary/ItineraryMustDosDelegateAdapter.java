package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.model.FacilityFacetId;
import com.disney.wdpro.recommender.core.model.FacilityFacetIdKt;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderIndicatorType;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ItineraryMustDoItemBinding;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001/\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00012B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$ItineraryMustDoItemViewHolder;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "decorateStatusDescription", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$ItineraryMustDoItemViewHolder;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "decorateTips", "decorateAccessibilityInfo", "decorateHeightInfo", "showNotAvailable", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$ItineraryMustDoItemViewHolder;)Lkotlin/Unit;", "setupAccessibility", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$ItineraryMustDoItemViewHolder;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Lkotlin/Unit;", "Lcom/disney/wdpro/support/dashboard/CTA;", "generatePrimaryCTA", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Lcom/disney/wdpro/support/dashboard/CTA;", "generateSecondaryCTA", "decorateCTAActions", "", "canCheckAvailabilityTSR", "()Z", "canCheckAvailabilityEEC", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$ItineraryMustDoItemViewHolder;", "onBindViewHolder", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "com/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$actionHandler$1", "actionHandler", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$actionHandler$1;", "ItineraryMustDoItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryMustDosDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryMustDosDelegateAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n295#2:234\n296#2:236\n295#2,2:237\n295#2,2:239\n1#3:235\n*S KotlinDebug\n*F\n+ 1 ItineraryMustDosDelegateAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter\n*L\n80#1:234\n80#1:236\n96#1:237,2\n115#1:239,2\n*E\n"})
public final class ItineraryMustDosDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryMustDoItemViewHolder, UIRecommenderItem> {
    public static final int $stable = 8;

    @NotNull
    private final ItineraryMustDosDelegateAdapter$actionHandler$1 actionHandler;

    @NotNull
    private final ItineraryActions itineraryActions;

    @Inject
    public RecommenderThemer themer;

    @NotNull
    private final OldOnboardingViewModel viewModel;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter$ItineraryMustDoItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryMustDoItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryMustDoItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryMustDoItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryMustDoItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItineraryMustDoItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryMustDoItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryMustDoItemViewHolder(@NotNull ItineraryMustDoItemBinding itineraryMustDoItemBinding) {
            super(itineraryMustDoItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryMustDoItemBinding, "binding");
            this.binding = itineraryMustDoItemBinding;
        }

        @NotNull
        public final ItineraryMustDoItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MustDosGroupTypeData.GroupTypeID.values().length];
            try {
                iArr[MustDosGroupTypeData.GroupTypeID.TSR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MustDosGroupTypeData.GroupTypeID.EEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosDelegateAdapter$actionHandler$1] */
    public ItineraryMustDosDelegateAdapter(@NotNull Context context, @NotNull ItineraryActions itineraryActions, @NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        this.itineraryActions = itineraryActions;
        this.viewModel = oldOnboardingViewModel;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.actionHandler = new ActionHandler() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosDelegateAdapter$actionHandler$1
            public /* bridge */ void handleAction(Action action, Map<String, String> map, Set<String> set) {
                super.handleAction(action, map, set);
            }

            public void handleAction(Action action, Map<String, String> analytics) {
                Function0 method;
                String url;
                Intrinsics.checkNotNullParameter(action, "action");
                Action.DeepLink deepLink = action instanceof Action.DeepLink ? (Action.DeepLink) action : null;
                if (deepLink != null && (url = deepLink.getUrl()) != null) {
                    this.this$0.itineraryActions.navigateTo(new DeepLinkNavigationEntry.b(url).k());
                }
                Action.MethodCall methodCall = action instanceof Action.MethodCall ? (Action.MethodCall) action : null;
                if (methodCall == null || (method = methodCall.getMethod()) == null) {
                    return;
                }
                method.invoke();
            }
        };
    }

    private final boolean canCheckAvailabilityEEC() {
        Integer eecDaysUntilBookingEligible = this.viewModel.getEecDaysUntilBookingEligible();
        return (eecDaysUntilBookingEligible != null ? eecDaysUntilBookingEligible.intValue() : 0) <= 0;
    }

    private final boolean canCheckAvailabilityTSR() {
        Integer dineDaysUntilBookingEligible = this.viewModel.getDineDaysUntilBookingEligible();
        return (dineDaysUntilBookingEligible != null ? dineDaysUntilBookingEligible.intValue() : 0) <= 0;
    }

    private final void decorateAccessibilityInfo(ItineraryMustDoItemViewHolder holder, UIRecommenderItem item) {
        String icon;
        ItineraryMustDoItemBinding binding = holder.getBinding();
        List footers = item.getFooters();
        UIRecommenderItem.StatusInfo statusInfo = null;
        Object obj = null;
        if (footers != null) {
            for (Object obj2 : footers) {
                String icon2 = ((UIRecommenderItem.StatusInfo) obj2).getIcon();
                ItineraryIndicatorData itineraryIndicator = getThemer().getItineraryIndicator(RecommenderIndicatorType.ACCESSIBILITY);
                if (Intrinsics.areEqual(icon2, (itineraryIndicator == null || (icon = itineraryIndicator.getIcon()) == null) ? null : getThemer().getSpannedTextForHtmlChar(icon).toString())) {
                    obj = obj2;
                    break;
                }
            }
            statusInfo = (UIRecommenderItem.StatusInfo) obj;
        }
        if (statusInfo == null || !item.getShowAccessibilitySelected()) {
            binding.itineraryMustDoAccessibilityContainer.setVisibility(8);
            return;
        }
        binding.itineraryMustDoAccessibilityContainer.setVisibility(0);
        binding.itineraryMustDoAccessibilityText.setText(statusInfo.getDescription());
        binding.itineraryMustDoAccessibilityIcon.setText(statusInfo.getIcon());
        binding.itineraryMustDoAccessibilityIcon.setTextColor(Color.parseColor(statusInfo.getIconColor()));
        binding.itineraryMustDoAccessibilityIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(statusInfo.getIconBackgroundColor())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        if (r7 != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void decorateCTAActions(ItineraryMustDoItemViewHolder holder, UIRecommenderItem item) {
        ItineraryMustDoItemBinding binding = holder.getBinding();
        binding.itineraryMustDoActions.setSecondaryButtonColor(R.color.hyperion_blue_700);
        ActionsView actionsView = binding.itineraryMustDoActions;
        Intrinsics.checkNotNullExpressionValue(actionsView, "itineraryMustDoActions");
        ActionsView.setPrimaryButtonColor$default(actionsView, R.color.hyperion_color_blue_700, 0, 2, (Object) null);
        MustDosGroupTypeData mustDosGroupTypeData = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData(item, getThemer());
        MustDosGroupTypeData.GroupTypeID id = mustDosGroupTypeData != null ? mustDosGroupTypeData.getId() : null;
        int i = id == null ? -1 : WhenMappings.$EnumSwitchMapping$0[id.ordinal()];
        boolean z = true;
        if (i == 1) {
            if (canCheckAvailabilityTSR()) {
                ItineraryItem itineraryItem = item.getItineraryItem();
                if (!(itineraryItem != null ? Intrinsics.areEqual(itineraryItem.getHasAvailability(), Boolean.TRUE) : false)) {
                    showNotAvailable(holder);
                    return;
                }
                binding.itineraryMustDoActions.setVisibility(0);
                ActionsView actionsView2 = binding.itineraryMustDoActions;
                Intrinsics.checkNotNullExpressionValue(actionsView2, "itineraryMustDoActions");
                ActionsView.setActions$default(actionsView2, generatePrimaryCTA(item), generateSecondaryCTA(item), this.actionHandler, false, false, 24, (Object) null);
                return;
            }
            return;
        }
        if (i == 2) {
            if (canCheckAvailabilityEEC()) {
                ItineraryItem itineraryItem2 = item.getItineraryItem();
                if (!(itineraryItem2 != null ? Intrinsics.areEqual(itineraryItem2.getHasAvailability(), Boolean.TRUE) : false)) {
                    showNotAvailable(holder);
                    return;
                }
                binding.itineraryMustDoActions.setVisibility(0);
                ActionsView actionsView3 = binding.itineraryMustDoActions;
                Intrinsics.checkNotNullExpressionValue(actionsView3, "itineraryMustDoActions");
                ActionsView.setActions$default(actionsView3, generatePrimaryCTA(item), generateSecondaryCTA(item), this.actionHandler, false, false, 24, (Object) null);
                return;
            }
            return;
        }
        if ((mustDosGroupTypeData != null ? mustDosGroupTypeData.getId() : null) != MustDosGroupTypeData.GroupTypeID.ATTR_ENT) {
            String primaryCTALabel = item.getPrimaryCTALabel();
            if (primaryCTALabel == null || StringsKt.isBlank(primaryCTALabel)) {
                String secondaryCTALabel = item.getSecondaryCTALabel();
                if (secondaryCTALabel != null && !StringsKt.isBlank(secondaryCTALabel)) {
                    z = false;
                }
            }
            binding.itineraryMustDoActions.setVisibility(0);
            ActionsView actionsView4 = binding.itineraryMustDoActions;
            Intrinsics.checkNotNullExpressionValue(actionsView4, "itineraryMustDoActions");
            ActionsView.setActions$default(actionsView4, generatePrimaryCTA(item), generateSecondaryCTA(item), this.actionHandler, false, false, 24, (Object) null);
            return;
        }
        binding.itineraryMustDoActions.setVisibility(8);
    }

    private final void decorateHeightInfo(ItineraryMustDoItemViewHolder holder, UIRecommenderItem item) {
        List facets;
        ItineraryMustDoItemBinding binding = holder.getBinding();
        List listListOf = CollectionsKt.listOf(new FacilityFacetId[]{FacilityFacetId.Height, FacilityFacetId.AnyHeight});
        Facility facility = item.getFacility();
        FacilityFacet facilityFacet = null;
        Object obj = null;
        facilityFacet = null;
        if (facility != null && (facets = facility.getFacets()) != null) {
            for (Object obj2 : facets) {
                FacilityFacet facilityFacet2 = (FacilityFacet) obj2;
                List list = listListOf;
                if (CollectionsKt.contains(list, FacilityFacetIdKt.toFacetType(facilityFacet2.getUrlFriendlyId())) || CollectionsKt.contains(list, FacilityFacetIdKt.toFacetType(facilityFacet2.getCategory()))) {
                    obj = obj2;
                    break;
                }
            }
            facilityFacet = (FacilityFacet) obj;
        }
        if (facilityFacet == null || !item.getHeightConsiderationsSelected()) {
            binding.itineraryMustDoHeight.setVisibility(8);
        } else {
            binding.itineraryMustDoHeight.setVisibility(0);
            binding.itineraryMustDoHeight.setText(facilityFacet.getValue());
        }
    }

    private final void decorateStatusDescription(ItineraryMustDoItemViewHolder holder, UIRecommenderItem item) {
        ItineraryMustDoItemBinding binding = holder.getBinding();
        String statusDescription = item.getStatusDescription();
        if (statusDescription == null || StringsKt.isBlank(statusDescription)) {
            return;
        }
        binding.itineraryMustDoStatusDescriptionContainer.setVisibility(0);
        binding.itineraryMustDoStatusDescriptionIcon.setText(item.getStatusTextIcon());
        binding.itineraryMustDoStatusDescriptionText.setText(item.getStatusDescription());
        Spanned statusTextIcon = item.getStatusTextIcon();
        if (statusTextIcon == null || StringsKt.isBlank(statusTextIcon)) {
            binding.itineraryMustDoStatusDescriptionIcon.setVisibility(8);
        }
    }

    private final void decorateTips(ItineraryMustDoItemViewHolder holder, UIRecommenderItem item) {
        String icon;
        ItineraryMustDoItemBinding binding = holder.getBinding();
        List footers = item.getFooters();
        UIRecommenderItem.StatusInfo statusInfo = null;
        Object obj = null;
        if (footers != null) {
            for (Object obj2 : footers) {
                String icon2 = ((UIRecommenderItem.StatusInfo) obj2).getIcon();
                ItineraryIndicatorData itineraryIndicator = getThemer().getItineraryIndicator(RecommenderIndicatorType.TIPS);
                if (Intrinsics.areEqual(icon2, (itineraryIndicator == null || (icon = itineraryIndicator.getIcon()) == null) ? null : getThemer().getSpannedTextForHtmlChar(icon).toString())) {
                    obj = obj2;
                    break;
                }
            }
            statusInfo = (UIRecommenderItem.StatusInfo) obj;
        }
        if (statusInfo == null) {
            binding.itineraryMustDoTipsContainer.setVisibility(8);
            return;
        }
        binding.itineraryMustDoTipsContainer.setVisibility(0);
        binding.itineraryMustDoTipsText.setText(statusInfo.getDescription());
        binding.itineraryMustDoTipsIcon.setText(statusInfo.getIcon());
        binding.itineraryMustDoTipsIcon.setTextColor(Color.parseColor(statusInfo.getIconColor()));
        binding.itineraryMustDoTipsIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(statusInfo.getIconBackgroundColor())));
    }

    private final CTA generatePrimaryCTA(UIRecommenderItem item) {
        Action.DeepLink deepLink;
        String primaryCTALabel = item.getPrimaryCTALabel();
        if (primaryCTALabel == null || Intrinsics.areEqual(primaryCTALabel, getThemer().getString(MerlinStringType.ItineraryWhyThisCta))) {
            return null;
        }
        Action.DeepLink primaryCTAAction = item.getPrimaryCTAAction();
        if (primaryCTAAction == null) {
            DeepLinkNavigationEntry primaryDeepLink = item.getPrimaryDeepLink();
            deepLink = new Action.DeepLink(String.valueOf(primaryDeepLink != null ? (Uri) primaryDeepLink.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        } else {
            deepLink = primaryCTAAction;
        }
        return new CTA(new Text(primaryCTALabel, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), deepLink, (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA generateSecondaryCTA(UIRecommenderItem item) {
        String secondaryCTALabel = item.getSecondaryCTALabel();
        if (secondaryCTALabel == null || Intrinsics.areEqual(secondaryCTALabel, getThemer().getString(MerlinStringType.ItineraryWhyThisCta))) {
            return null;
        }
        DeepLinkNavigationEntry secondaryDeepLink = item.getSecondaryDeepLink();
        return new CTA(new Text(secondaryCTALabel, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(String.valueOf(secondaryDeepLink != null ? (Uri) secondaryDeepLink.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final Unit setupAccessibility(ItineraryMustDoItemViewHolder holder, UIRecommenderItem item) {
        ItineraryMustDoItemBinding binding = holder.getBinding();
        String str = ((Object) binding.itineraryMustDoTitle.getText()) + ", " + ((Object) binding.itineraryMustDoHeight.getText()) + ", " + ((Object) binding.itineraryMustDoStatusDescriptionText.getText()) + ", " + ((Object) binding.itineraryMustDoTipsText.getText()) + ", " + ((Object) binding.itineraryMustDoAccessibilityText.getText()) + ", " + ((Object) binding.itineraryNotAvailableText.getText());
        String cardAccessibilityLabel = item.getCardAccessibilityLabel();
        if (cardAccessibilityLabel == null) {
            return null;
        }
        binding.cardDetailsContainer.setContentDescription(getThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", getThemer().getThemedString(cardAccessibilityLabel, MapsKt.mapOf(TuplesKt.to("text", str)))))));
        return Unit.INSTANCE;
    }

    private final Unit showNotAvailable(ItineraryMustDoItemViewHolder holder) {
        ItineraryMustDoItemBinding binding = holder.getBinding();
        ItineraryIndicatorData itineraryIndicator = getThemer().getItineraryIndicator(RecommenderIndicatorType.NOT_AVAILABLE);
        if (itineraryIndicator == null) {
            return null;
        }
        binding.itineraryNotAvailableContainer.setVisibility(0);
        binding.itineraryNotAvailableText.setText(itineraryIndicator.getDescription());
        binding.itineraryNotAvailableIcon.setText(getThemer().getSpannedTextForHtmlChar(itineraryIndicator.getIcon()).toString());
        binding.itineraryNotAvailableIcon.setTextColor(Color.parseColor(itineraryIndicator.getIconColor()));
        binding.itineraryNotAvailableIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(itineraryIndicator.getIconBackgroundColor())));
        return Unit.INSTANCE;
    }

    @NotNull
    public final RecommenderThemer getThemer() {
        RecommenderThemer recommenderThemer = this.themer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    @NotNull
    public ItineraryMustDoItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryMustDoItemBinding itineraryMustDoItemBindingInflate = ItineraryMustDoItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryMustDoItemBindingInflate, "inflate(...)");
        return new ItineraryMustDoItemViewHolder(itineraryMustDoItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull ItineraryMustDoItemViewHolder holder, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryMustDoItemBinding binding = holder.getBinding();
        binding.itineraryMustDoTitle.setText(Html.fromHtml(item.getName(), 63));
        binding.itineraryMustDoImage.setImage(item.getAvatarURL());
        decorateStatusDescription(holder, item);
        decorateTips(holder, item);
        decorateAccessibilityInfo(holder, item);
        decorateHeightInfo(holder, item);
        decorateCTAActions(holder, item);
        setupAccessibility(holder, item);
    }
}
