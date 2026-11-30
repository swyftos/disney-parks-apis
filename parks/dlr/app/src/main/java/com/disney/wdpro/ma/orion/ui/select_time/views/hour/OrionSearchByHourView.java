package com.disney.wdpro.ma.orion.ui.select_time.views.hour;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionSearchByHourViewBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.view_commons.decorators.MARecyclerViewOffsetDecoration;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ<\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J*\u0010\u001c\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u0016H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionSearchByHourView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionSearchByHourViewBinding;", "rvOffsetDecoration", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration;", "setUpView", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hourFilters", "", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterModel;", "hourSelectedListener", "Lkotlin/Function1;", "", "warningConfig", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "setUpTitleView", "setUpWarningView", "initializeHourFiltersView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSearchByHourView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSearchByHourView.kt\ncom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionSearchByHourView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n360#2,7:86\n*S KotlinDebug\n*F\n+ 1 OrionSearchByHourView.kt\ncom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionSearchByHourView\n*L\n80#1:86,7\n*E\n"})
public final class OrionSearchByHourView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OrionSearchByHourViewBinding binding;

    @Nullable
    private MARecyclerViewOffsetDecoration rvOffsetDecoration;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionSearchByHourView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void initializeHourFiltersView(List<OrionHourFilterAdapter.HourFilterModel> hourFilters, Function1<? super String, Unit> hourSelectedListener) {
        OrionHourFilterAdapter orionHourFilterAdapter = new OrionHourFilterAdapter(hourFilters, hourSelectedListener);
        RecyclerView recyclerView = this.binding.hoursListRecyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(orionHourFilterAdapter);
        int i = 0;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        if (this.rvOffsetDecoration == null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MARecyclerViewOffsetDecoration mARecyclerViewOffsetDecoration = new MARecyclerViewOffsetDecoration(new MARecyclerViewOffsetDecoration.MADefaultOffsetMeasuringStrategy(context, new ViewMargins(0, 0, R.dimen.margin_large, 0), new MARecyclerViewOffsetDecoration.MADefaultOffsetMeasuringStrategy.ListPositionMarginOverride.FrontOfList(new ViewMargins(0, 0, R.dimen.margin_large, 0))));
            recyclerView.addItemDecoration(mARecyclerViewOffsetDecoration);
            this.rvOffsetDecoration = mARecyclerViewOffsetDecoration;
        }
        orionHourFilterAdapter.notifyDataSetChanged();
        Iterator<OrionHourFilterAdapter.HourFilterModel> it = hourFilters.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().isSelected()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.binding.hoursListRecyclerView.smoothScrollToPosition(i);
        }
    }

    private final void setUpTitleView(TextWithAccessibility title) {
        this.binding.searchByHourTitleTextView.setText(title.getText());
        this.binding.searchByHourTitleTextView.setContentDescription(title.getAccessibilityText());
        r0.o0(this.binding.searchByHourTitleTextView, true);
    }

    public static /* synthetic */ void setUpView$default(OrionSearchByHourView orionSearchByHourView, TextWithAccessibility textWithAccessibility, List list, Function1 function1, MAWarningView.Config config, int i, Object obj) {
        if ((i & 8) != 0) {
            config = null;
        }
        orionSearchByHourView.setUpView(textWithAccessibility, list, function1, config);
    }

    private final void setUpWarningView(MAWarningView.Config warningConfig) {
        if (warningConfig == null) {
            this.binding.timeOptionsWarningViewContainer.setVisibility(8);
            return;
        }
        this.binding.timeOptionsWarningViewContainer.setVisibility(0);
        this.binding.timeOptionsWarningViewContainer.setContentDescription(warningConfig.getMessage().getAccessibilityText());
        this.binding.timeOptionsWarningView.setConfig(warningConfig);
    }

    public final void setUpView(@NotNull TextWithAccessibility title, @NotNull List<OrionHourFilterAdapter.HourFilterModel> hourFilters, @NotNull Function1<? super String, Unit> hourSelectedListener, @Nullable MAWarningView.Config warningConfig) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(hourFilters, "hourFilters");
        Intrinsics.checkNotNullParameter(hourSelectedListener, "hourSelectedListener");
        setUpTitleView(title);
        setUpWarningView(warningConfig);
        initializeHourFiltersView(hourFilters, hourSelectedListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionSearchByHourView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionSearchByHourView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrionSearchByHourViewBinding orionSearchByHourViewBindingInflate = OrionSearchByHourViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(orionSearchByHourViewBindingInflate, "inflate(...)");
        this.binding = orionSearchByHourViewBindingInflate;
    }

    public /* synthetic */ OrionSearchByHourView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
