package com.disney.wdpro.recommender.ui.park_time;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.di.Slider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.SelectTimeRvItemBinding;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00152\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004\u0016\u0017\u0018\u0015B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "holder", "", "setToggleAccessibility", "(Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "ParkSelectTimeToggleActions", "ParkSelectTimeToggleViewType", "ParkSelectTimeToggleViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkSelectTimeToggleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkSelectTimeToggleAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,96:1\n257#2,2:97\n*S KotlinDebug\n*F\n+ 1 ParkSelectTimeToggleAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter\n*L\n68#1:97,2\n*E\n"})
public final class ParkSelectTimeToggleAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<ParkSelectTimeToggleViewHolder, ParkSelectTimeToggleViewType> {
    public static final int VIEW_TYPE = 10051;

    @NotNull
    private final RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleActions;", "", "onTimePeriodBound", "", "holder", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ParkSelectTimeToggleActions {
        void onTimePeriodBound(@NotNull ParkSelectTimeToggleViewHolder holder, @NotNull ParkSelectTimeToggleViewType item);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/SelectTimeRvItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/SelectTimeRvItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/SelectTimeRvItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ParkSelectTimeToggleViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final SelectTimeRvItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public ParkSelectTimeToggleViewHolder(@NotNull SelectTimeRvItemBinding selectTimeRvItemBinding) {
            Intrinsics.checkNotNullParameter(selectTimeRvItemBinding, "binding");
            CardView root = selectTimeRvItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = selectTimeRvItemBinding;
        }

        @NotNull
        public final SelectTimeRvItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "listener", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleActions;", "sliderListener", "Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "<init>", "(Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleActions;Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;)V", "getListener", "()Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleActions;", "getSliderListener", "()Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "selected", "", "getSelected", "()Z", "setSelected", "(Z)V", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ParkSelectTimeToggleViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private final ParkSelectTimeToggleActions listener;
        private boolean selected;

        @NotNull
        private final Slider.SliderUpdateInterface sliderListener;

        public ParkSelectTimeToggleViewType(@NotNull ParkSelectTimeToggleActions parkSelectTimeToggleActions, @NotNull Slider.SliderUpdateInterface sliderUpdateInterface) {
            Intrinsics.checkNotNullParameter(parkSelectTimeToggleActions, "listener");
            Intrinsics.checkNotNullParameter(sliderUpdateInterface, "sliderListener");
            this.listener = parkSelectTimeToggleActions;
            this.sliderListener = sliderUpdateInterface;
        }

        @NotNull
        public final ParkSelectTimeToggleActions getListener() {
            return this.listener;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @NotNull
        public final Slider.SliderUpdateInterface getSliderListener() {
            return this.sliderListener;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return ParkSelectTimeToggleAdapter.VIEW_TYPE;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }
    }

    public ParkSelectTimeToggleAdapter(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        this.themer = recommenderThemer;
    }

    private final void setToggleAccessibility(ParkSelectTimeToggleViewHolder holder) {
        String string = this.themer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", "ON")));
        com.disney.wdpro.support.util.b.z(holder.getBinding().parkSelectTimeAccessibilityContainer, new String[]{holder.getBinding().parkSelectTimeTitle.getText().toString(), holder.getBinding().parkSelectTimeDescription.getText().toString(), "..." + string + ", , "});
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ParkSelectTimeToggleViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SelectTimeRvItemBinding selectTimeRvItemBindingInflate = SelectTimeRvItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(selectTimeRvItemBindingInflate, "inflate(...)");
        return new ParkSelectTimeToggleViewHolder(selectTimeRvItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull ParkSelectTimeToggleViewHolder holder, @NotNull ParkSelectTimeToggleViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        SelectTimeRvItemBinding binding = holder.getBinding();
        binding.parkSelectTimeTitle.setText(this.themer.getString(MerlinStringType.ParkTimeSelectTimeTitle));
        binding.parkSelectTimeDescription.setText(this.themer.getString(MerlinStringType.ParkTimeSelectTimeDescription));
        binding.timeSliderComponentDisclaimer.setText(this.themer.getString(MerlinStringType.DateParkTimeSliderDisclaimer));
        binding.disclaimerIcon.setText(this.themer.getPeptasiaIcon(MerlinIconType.DateParkTimeSliderDisclaimerIcon));
        String string = this.themer.getString(MerlinStringType.DateParkTimeSliderIconColor);
        if (!StringsKt.isBlank(string)) {
            binding.disclaimerIcon.setTextColor(Color.parseColor(string));
        }
        String string2 = this.themer.getString(MerlinStringType.DateParkTimeSliderBackgroundColor);
        if (!StringsKt.isBlank(string2)) {
            binding.disclaimerIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(string2)));
        }
        ConstraintLayout constraintLayout = binding.timePeriodContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "timePeriodContainer");
        constraintLayout.setVisibility(0);
        setToggleAccessibility(holder);
        binding.sliderView.setSliderInterface(item.getSliderListener());
        item.getListener().onTimePeriodBound(holder, item);
    }
}
