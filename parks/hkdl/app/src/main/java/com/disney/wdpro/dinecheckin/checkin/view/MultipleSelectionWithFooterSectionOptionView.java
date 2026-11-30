package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionWithFooterSectionOptionView;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import gq.m;
import java.util.Comparator;
import java.util.List;
import k70.d;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.e;
import op.g;
import pq.l;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "options", "", "sectionId", "Lpq/l;", "listener", "", "b", "(Ljava/util/List;Ljava/lang/String;Lpq/l;)V", "Landroid/view/View;", "root", "Landroid/view/View;", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "expandableFlowLayout", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipleSelectionWithFooterSectionOptionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleSelectionWithFooterSectionOptionView.kt\ncom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewExtKt\n*L\n1#1,59:1\n1056#2:60\n1878#2,2:61\n1880#2:74\n128#3,11:63\n*S KotlinDebug\n*F\n+ 1 MultipleSelectionWithFooterSectionOptionView.kt\ncom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView\n*L\n36#1:60\n37#1:61,2\n37#1:74\n53#1:63,11\n*E\n"})
public final class MultipleSelectionWithFooterSectionOptionView extends FrameLayout {
    private final ExpandableFlowLayout expandableFlowLayout;
    private final View root;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 MultipleSelectionWithFooterSectionOptionView.kt\ncom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView\n*L\n1#1,328:1\n36#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((SelectableOptionWrapper) t).getOption().getOrder(), ((SelectableOptionWrapper) t2).getOption().getOrder());
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView$b", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewExtKt$afterMeasured$1\n+ 2 MultipleSelectionWithFooterSectionOptionView.kt\ncom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView\n*L\n1#1,146:1\n53#2:147\n*E\n"})
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ SelectableOptionWrapper $optionWrapper$inlined;
        final /* synthetic */ View $this_afterMeasured;

        public b(View view, SelectableOptionWrapper selectableOptionWrapper) {
            this.$this_afterMeasured = view;
            this.$optionWrapper$inlined = selectableOptionWrapper;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.$this_afterMeasured.getMeasuredWidth() > 0 && this.$this_afterMeasured.getMeasuredHeight() > 0) {
                this.$this_afterMeasured.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ((CompoundButton) this.$this_afterMeasured).setChecked(this.$optionWrapper$inlined.getIsSelected());
            } else {
                if (m.j(this.$this_afterMeasured)) {
                    return;
                }
                this.$this_afterMeasured.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionWithFooterSectionOptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(SelectableOptionWrapper selectableOptionWrapper, l lVar, String str, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        selectableOptionWrapper.c(z);
        lVar.B(str);
    }

    public final void b(List<SelectableOptionWrapper> options, final String sectionId, final l listener) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewGroup viewGroup = this.expandableFlowLayout;
        int i = 0;
        for (Object obj : CollectionsKt.sortedWith(options, new a())) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final SelectableOptionWrapper selectableOptionWrapper = (SelectableOptionWrapper) obj;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(e.dine_check_in_dietary_request_list_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.CompoundButton");
            CompoundButton compoundButton = (CompoundButton) viewInflate;
            compoundButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            compoundButton.setText(selectableOptionWrapper.getOption().getSingularText());
            compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: tp.k
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                    MultipleSelectionWithFooterSectionOptionView.c(selectableOptionWrapper, listener, sectionId, compoundButton2, z);
                }
            });
            compoundButton.setContentDescription(new d(compoundButton.getContext()).e(selectableOptionWrapper.getOption().getSingularText()).l(String.valueOf(i2)).a(g.cb_accessibility_of_suffix).e(String.valueOf(options.size())).o());
            compoundButton.setClickable(true);
            compoundButton.getViewTreeObserver().addOnGlobalLayoutListener(new b(compoundButton, selectableOptionWrapper));
            viewGroup.addView(compoundButton);
            i = i2;
        }
        viewGroup.setExpanded(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionWithFooterSectionOptionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        View viewI = m.i(this, e.dine_check_in_dietary_request_options_view, true);
        this.root = viewI;
        ExpandableFlowLayout expandableFlowLayoutFindViewById = viewI.findViewById(op.d.checkInDietaryExpandableFlowLayout);
        Intrinsics.checkNotNullExpressionValue(expandableFlowLayoutFindViewById, "findViewById(...)");
        this.expandableFlowLayout = expandableFlowLayoutFindViewById;
    }

    public /* synthetic */ MultipleSelectionWithFooterSectionOptionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
