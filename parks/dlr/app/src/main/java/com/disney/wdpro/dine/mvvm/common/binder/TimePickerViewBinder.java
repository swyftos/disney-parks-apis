package com.disney.wdpro.dine.mvvm.common.binder;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.TimeSliderItem;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.view.SimpleDividerItemDecoration;
import com.disney.wdpro.dine.view.TimeSliderAdapter;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\u001dB!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder$Model;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;", "listener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerModel", "", "setupAdapter", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder$Model;)V", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "viewHolder", "bind", "(Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder$Model;)V", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;", "getListener", "()Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;", "Lcom/disney/wdpro/dine/view/SimpleDividerItemDecoration;", "dividerItemDecoration", "Lcom/disney/wdpro/dine/view/SimpleDividerItemDecoration;", "Companion", "Model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimePickerViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 602;

    @NotNull
    private final SimpleDividerItemDecoration dividerItemDecoration;

    @NotNull
    private final TimeSliderAdapter.OnTimeClickedListener listener;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public TimePickerViewBinder(@NotNull Context context, @NotNull x xVar, @NotNull TimeSliderAdapter.OnTimeClickedListener onTimeClickedListener) {
        super(R.layout.dine_ui_binder_time_picker_view);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(onTimeClickedListener, "listener");
        this.time = xVar;
        this.listener = onTimeClickedListener;
        this.dividerItemDecoration = new SimpleDividerItemDecoration(context.getResources().getDimensionPixelSize(R.dimen.dine_modify_reservation_time_separator));
    }

    private final void setupAdapter(RecyclerView recyclerView, Model model) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        TimeSliderAdapter timeSliderAdapter = adapter instanceof TimeSliderAdapter ? (TimeSliderAdapter) adapter : null;
        if (timeSliderAdapter == null) {
            timeSliderAdapter = new TimeSliderAdapter(recyclerView.getContext(), recyclerView, this.time);
            recyclerView.setAdapter(timeSliderAdapter);
        }
        timeSliderAdapter.setTimeClickedListener(this.listener);
        timeSliderAdapter.setItems(model.getTimes());
        TimeSliderItem selectedTime = model.getSelectedTime();
        if (selectedTime != null) {
            timeSliderAdapter.scrollToSelectedDineTime(selectedTime.getDineTime());
        }
    }

    @NotNull
    public final TimeSliderAdapter.OnTimeClickedListener getListener() {
        return this.listener;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        View view = ((RecyclerView.g0) viewHolder).itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.addItemDecoration(this.dividerItemDecoration);
        }
        setupAdapter(recyclerView, recyclerModel);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/dine/model/TimeSliderItem;", "times", "selectedTime", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/dine/model/TimeSliderItem;)V", "", "getViewType", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/disney/wdpro/dine/model/TimeSliderItem;", "copy", "(Ljava/util/List;Lcom/disney/wdpro/dine/model/TimeSliderItem;)Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder$Model;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getTimes", "Lcom/disney/wdpro/dine/model/TimeSliderItem;", "getSelectedTime", "setSelectedTime", "(Lcom/disney/wdpro/dine/model/TimeSliderItem;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {

        @Nullable
        private TimeSliderItem selectedTime;

        @NotNull
        private final List<TimeSliderItem> times;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull List<? extends TimeSliderItem> list, @Nullable TimeSliderItem timeSliderItem) {
            Intrinsics.checkNotNullParameter(list, "times");
            this.times = list;
            this.selectedTime = timeSliderItem;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, List list, TimeSliderItem timeSliderItem, int i, Object obj) {
            if ((i & 1) != 0) {
                list = model.times;
            }
            if ((i & 2) != 0) {
                timeSliderItem = model.selectedTime;
            }
            return model.copy(list, timeSliderItem);
        }

        @NotNull
        public final List<TimeSliderItem> component1() {
            return this.times;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TimeSliderItem getSelectedTime() {
            return this.selectedTime;
        }

        @NotNull
        public final Model copy(@NotNull List<? extends TimeSliderItem> times, @Nullable TimeSliderItem selectedTime) {
            Intrinsics.checkNotNullParameter(times, "times");
            return new Model(times, selectedTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.times, model.times) && Intrinsics.areEqual(this.selectedTime, model.selectedTime);
        }

        @Nullable
        public final TimeSliderItem getSelectedTime() {
            return this.selectedTime;
        }

        @NotNull
        public final List<TimeSliderItem> getTimes() {
            return this.times;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 602;
        }

        public int hashCode() {
            int iHashCode = this.times.hashCode() * 31;
            TimeSliderItem timeSliderItem = this.selectedTime;
            return iHashCode + (timeSliderItem == null ? 0 : timeSliderItem.hashCode());
        }

        public final void setSelectedTime(@Nullable TimeSliderItem timeSliderItem) {
            this.selectedTime = timeSliderItem;
        }

        @NotNull
        public String toString() {
            return "Model(times=" + this.times + ", selectedTime=" + this.selectedTime + ")";
        }

        public /* synthetic */ Model(List list, TimeSliderItem timeSliderItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? null : timeSliderItem);
        }
    }
}
