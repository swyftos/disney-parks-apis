package com.disney.wdpro.recommender.ui.interests;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.model.PrePlanningType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ExperiencesRecyclerViewHeaderBinding;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001e\u001f\u001dB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0013\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "holder", "", "setUpInterest", "(Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewHolder;)V", "", "parkDisplayName", "setUpMustDos", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewHolder;)V", "setUpMustDosV2V3", "setUpMustDosPreferences", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewHolder;Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Companion", "InterestsRecyclerViewHeaderViewType", "InterestsRecyclerViewHeaderViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class InterestsRecyclerViewHeaderAdapter implements c<InterestsRecyclerViewHeaderViewHolder, InterestsRecyclerViewHeaderViewType> {
    public static final int INTERESTS_RECYCLER_VIEW_HEADER_VIEW_TYPE = 10091;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final OldOnboardingViewModel viewModel;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/ExperiencesRecyclerViewHeaderBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ExperiencesRecyclerViewHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ExperiencesRecyclerViewHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class InterestsRecyclerViewHeaderViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final ExperiencesRecyclerViewHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public InterestsRecyclerViewHeaderViewHolder(@NotNull ExperiencesRecyclerViewHeaderBinding experiencesRecyclerViewHeaderBinding) {
            Intrinsics.checkNotNullParameter(experiencesRecyclerViewHeaderBinding, "binding");
            ConstraintLayout root = experiencesRecyclerViewHeaderBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = experiencesRecyclerViewHeaderBinding;
        }

        @NotNull
        public final ExperiencesRecyclerViewHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsRecyclerViewHeaderAdapter$InterestsRecyclerViewHeaderViewType;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "preplanningType", "Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/PrePlanningType;)V", "getPreplanningType", "()Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class InterestsRecyclerViewHeaderViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private final PrePlanningType preplanningType;

        public InterestsRecyclerViewHeaderViewType(@NotNull PrePlanningType prePlanningType) {
            Intrinsics.checkNotNullParameter(prePlanningType, "preplanningType");
            this.preplanningType = prePlanningType;
        }

        @NotNull
        public final PrePlanningType getPreplanningType() {
            return this.preplanningType;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return InterestsRecyclerViewHeaderAdapter.INTERESTS_RECYCLER_VIEW_HEADER_VIEW_TYPE;
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PrePlanningType.values().length];
            try {
                iArr[PrePlanningType.INTERESTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrePlanningType.MUST_DOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrePlanningType.MUST_DOS_V3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrePlanningType.MUST_DOS_V2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrePlanningType.MUST_DOS_PREFERENCES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InterestsRecyclerViewHeaderAdapter(@NotNull RecommenderThemer recommenderThemer, @NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        this.recommenderThemer = recommenderThemer;
        this.viewModel = oldOnboardingViewModel;
    }

    private final void setUpInterest(InterestsRecyclerViewHeaderViewHolder holder) {
        ExperiencesRecyclerViewHeaderBinding binding = holder.getBinding();
        binding.recyclerViewTitle.setText(this.recommenderThemer.getString(MerlinStringType.InterestsSelectTitle));
        binding.recyclerViewTitle.setVisibility(0);
        binding.recyclerViewDescription.setText(this.recommenderThemer.getString(MerlinStringType.InterestsSelectDescription));
        binding.recyclerViewDescription.setVisibility(0);
        binding.recyclerViewDivider.setVisibility(8);
    }

    private final void setUpMustDos(String parkDisplayName, InterestsRecyclerViewHeaderViewHolder holder) {
        ExperiencesRecyclerViewHeaderBinding binding = holder.getBinding();
        binding.recyclerViewTitle.setText(parkDisplayName);
        binding.recyclerViewTitle.setVisibility(0);
        binding.recyclerViewDescription.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesSelectDescription));
        binding.recyclerViewDescription.setVisibility(0);
        binding.recyclerViewDivider.setVisibility(8);
    }

    private final void setUpMustDosPreferences(String parkDisplayName, InterestsRecyclerViewHeaderViewHolder holder) {
        ExperiencesRecyclerViewHeaderBinding binding = holder.getBinding();
        binding.recyclerViewTitle.setText(parkDisplayName);
        binding.recyclerViewTitle.setVisibility(0);
        binding.recyclerViewDescription.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesSelectDescriptionFromTipboard));
        binding.recyclerViewDescription.setVisibility(0);
        binding.recyclerViewDivider.setVisibility(8);
    }

    private final void setUpMustDosV2V3(String parkDisplayName, InterestsRecyclerViewHeaderViewHolder holder) {
        ExperiencesRecyclerViewHeaderBinding binding = holder.getBinding();
        binding.recyclerViewTitle.setText(parkDisplayName);
        binding.recyclerViewTitle.setVisibility(0);
        binding.recyclerViewDescription.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesSelectDescriptionV2));
        binding.recyclerViewDescription.setVisibility(0);
        binding.recyclerViewDivider.setVisibility(8);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public InterestsRecyclerViewHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ExperiencesRecyclerViewHeaderBinding experiencesRecyclerViewHeaderBindingInflate = ExperiencesRecyclerViewHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(experiencesRecyclerViewHeaderBindingInflate, "inflate(...)");
        return new InterestsRecyclerViewHeaderViewHolder(experiencesRecyclerViewHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull InterestsRecyclerViewHeaderViewHolder holder, @NotNull InterestsRecyclerViewHeaderViewType item) {
        String strSubstringBefore$default;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String str = (String) this.viewModel.selectedParkId$recommender_lib_release().getValue();
        String name = null;
        if (str == null || (strSubstringBefore$default = StringsKt.substringBefore$default(str, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null)) == null) {
            strSubstringBefore$default = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = this.recommenderThemer.getItineraryParkHeader(strSubstringBefore$default);
        String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
        if (parkName == null || StringsKt.isBlank(parkName)) {
            Facility facility = (Facility) this.viewModel.selectedPark$recommender_lib_release().getValue();
            if (facility != null) {
                name = facility.getName();
            }
        } else {
            name = parkName;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[item.getPreplanningType().ordinal()];
        if (i == 1) {
            setUpInterest(holder);
            return;
        }
        if (i == 2) {
            setUpMustDos(name, holder);
            return;
        }
        if (i == 3 || i == 4) {
            setUpMustDosV2V3(name, holder);
        } else {
            if (i != 5) {
                return;
            }
            setUpMustDosPreferences(name, holder);
        }
    }
}
