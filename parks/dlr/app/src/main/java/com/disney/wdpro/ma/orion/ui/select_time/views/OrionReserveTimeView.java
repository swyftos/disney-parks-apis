package com.disney.wdpro.ma.orion.ui.select_time.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTime;
import com.disney.wdpro.ma.orion.ui.databinding.OrionReserveTimeSelectViewBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fJ\u0006\u0010\u0018\u001a\u00020\u0011J\b\u0010\u0019\u001a\u00020\u0011H\u0002J*\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/views/OrionReserveTimeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionReserveTimeSelectViewBinding;", "selectedTimeView", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/OrionTimeSelectorView;", "timeSelectionListener", "Lkotlin/Function1;", "Ljava/time/LocalTime;", "", "setUpView", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "timesInfo", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTime;", "setAccessibilityFocusOnHeader", "hideTimeViews", "initializeTimeView", "timeView", "position", "model", "timeViewsCount", "timeClickListener", "setUpTitleView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReserveTimeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReserveTimeView.kt\ncom/disney/wdpro/ma/orion/ui/select_time/views/OrionReserveTimeView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1573#2:82\n1604#2,4:83\n*S KotlinDebug\n*F\n+ 1 OrionReserveTimeView.kt\ncom/disney/wdpro/ma/orion/ui/select_time/views/OrionReserveTimeView\n*L\n33#1:82\n33#1:83,4\n*E\n"})
public final class OrionReserveTimeView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OrionReserveTimeSelectViewBinding binding;

    @Nullable
    private OrionTimeSelectorView selectedTimeView;
    private Function1<? super LocalTime, Unit> timeSelectionListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionReserveTimeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void hideTimeViews() {
        this.binding.startTimeView.setVisibility(4);
        this.binding.centerTimeView.setVisibility(4);
        this.binding.endTimeView.setVisibility(4);
    }

    private final void initializeTimeView(final OrionTimeSelectorView timeView, int position, final OrionAvailableTime model, int timeViewsCount) {
        if (timeView != null) {
            timeView.setVisibility(0);
            timeView.setText(model.getDisplayTime());
            timeView.setChecked(model.isSelected());
            if (model.isSelected()) {
                this.selectedTimeView = timeView;
            }
            timeView.setContentDescription(model.getDisplayTime() + ", " + (position + 1) + " of " + timeViewsCount);
            timeView.setOnClickListener(new View.OnClickListener() { // from class: e20.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.timeClickListener(timeView, model);
                }
            });
        }
    }

    private final void setUpTitleView(TextWithAccessibility title) {
        this.binding.reserveTimeTitleTextView.setText(title.getText());
        this.binding.reserveTimeTitleTextView.setContentDescription(title.getAccessibilityText());
        r0.o0(this.binding.reserveTimeTitleTextView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void timeClickListener(OrionTimeSelectorView timeView, OrionAvailableTime model) {
        OrionTimeSelectorView orionTimeSelectorView = this.selectedTimeView;
        if (orionTimeSelectorView != null) {
            orionTimeSelectorView.setChecked(false);
        }
        timeView.setChecked(true);
        this.selectedTimeView = timeView;
        Function1<? super LocalTime, Unit> function1 = this.timeSelectionListener;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeSelectionListener");
            function1 = null;
        }
        function1.invoke(model.getTime());
    }

    public final void setAccessibilityFocusOnHeader() {
        this.binding.reserveTimeTitleTextView.requestFocus();
        this.binding.reserveTimeTitleTextView.sendAccessibilityEvent(8);
        this.binding.reserveTimeTitleTextView.sendAccessibilityEvent(32768);
    }

    public final void setUpView(@NotNull TextWithAccessibility title, @NotNull List<OrionAvailableTime> timesInfo, @NotNull Function1<? super LocalTime, Unit> timeSelectionListener) {
        OrionTimeSelectorView orionTimeSelectorView;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(timesInfo, "timesInfo");
        Intrinsics.checkNotNullParameter(timeSelectionListener, "timeSelectionListener");
        this.timeSelectionListener = timeSelectionListener;
        setUpTitleView(title);
        hideTimeViews();
        int size = timesInfo.size();
        List<OrionAvailableTime> list = timesInfo;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionAvailableTime orionAvailableTime = (OrionAvailableTime) obj;
            if (i == 0) {
                orionTimeSelectorView = this.binding.startTimeView;
            } else if (i != 1) {
                orionTimeSelectorView = i != 2 ? null : this.binding.endTimeView;
            } else {
                orionTimeSelectorView = this.binding.centerTimeView;
            }
            initializeTimeView(orionTimeSelectorView, i, orionAvailableTime, size);
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionReserveTimeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionReserveTimeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrionReserveTimeSelectViewBinding orionReserveTimeSelectViewBindingInflate = OrionReserveTimeSelectViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(orionReserveTimeSelectViewBindingInflate, "inflate(...)");
        this.binding = orionReserveTimeSelectViewBindingInflate;
    }

    public /* synthetic */ OrionReserveTimeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
