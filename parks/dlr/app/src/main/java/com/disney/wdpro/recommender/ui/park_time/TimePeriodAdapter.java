package com.disney.wdpro.recommender.ui.park_time;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.di.Slider;
import com.disney.wdpro.recommender.databinding.TimePeriodBinding;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003:\u0004\u0019\u001a\u001b\u0018B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewHolder;", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewType;)V", "position", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "getItemCount", "()I", "Companion", "TimePeriodActions", "TimePeriodAdapterViewType", "TimePeriodAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class TimePeriodAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements com.disney.wdpro.commons.adapter.c<TimePeriodAdapterViewHolder, TimePeriodAdapterViewType> {
    public static final int TIME_PERIOD_VIEW_TYPE = 10055;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodActions;", "", "onTimePeriodBound", "", "holder", "Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewType;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface TimePeriodActions {
        void onTimePeriodBound(@NotNull TimePeriodAdapterViewHolder holder, @NotNull TimePeriodAdapterViewType item);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/TimePeriodBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/TimePeriodBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/TimePeriodBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class TimePeriodAdapterViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final TimePeriodBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public TimePeriodAdapterViewHolder(@NotNull TimePeriodBinding timePeriodBinding) {
            Intrinsics.checkNotNullParameter(timePeriodBinding, "binding");
            LinearLayoutCompat root = timePeriodBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = timePeriodBinding;
        }

        @NotNull
        public final TimePeriodBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodAdapterViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodActions;", "listener", "Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "sliderListener", "<init>", "(Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodActions;Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodActions;", "getListener", "()Lcom/disney/wdpro/recommender/ui/park_time/TimePeriodAdapter$TimePeriodActions;", "Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "getSliderListener", "()Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class TimePeriodAdapterViewType implements g {
        public static final int $stable = 0;

        @NotNull
        private final TimePeriodActions listener;

        @NotNull
        private final Slider.SliderUpdateInterface sliderListener;

        public TimePeriodAdapterViewType(@NotNull TimePeriodActions timePeriodActions, @NotNull Slider.SliderUpdateInterface sliderUpdateInterface) {
            Intrinsics.checkNotNullParameter(timePeriodActions, "listener");
            Intrinsics.checkNotNullParameter(sliderUpdateInterface, "sliderListener");
            this.listener = timePeriodActions;
            this.sliderListener = sliderUpdateInterface;
        }

        @NotNull
        public final TimePeriodActions getListener() {
            return this.listener;
        }

        @NotNull
        public final Slider.SliderUpdateInterface getSliderListener() {
            return this.sliderListener;
        }

        public int getViewType() {
            return TimePeriodAdapter.TIME_PERIOD_VIEW_TYPE;
        }
    }

    public int getItemCount() {
        return 1;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @NotNull
    public TimePeriodAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TimePeriodBinding timePeriodBindingInflate = TimePeriodBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(timePeriodBindingInflate, "inflate(...)");
        return new TimePeriodAdapterViewHolder(timePeriodBindingInflate);
    }

    public void onBindViewHolder(@NotNull TimePeriodAdapterViewHolder holder, @NotNull TimePeriodAdapterViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.getBinding().sliderView.setSliderInterface(item.getSliderListener());
        item.getListener().onTimePeriodBound(holder, item);
    }

    @NotNull
    public TimePeriodAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TimePeriodBinding timePeriodBindingInflate = TimePeriodBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(timePeriodBindingInflate, "inflate(...)");
        return new TimePeriodAdapterViewHolder(timePeriodBindingInflate);
    }
}
