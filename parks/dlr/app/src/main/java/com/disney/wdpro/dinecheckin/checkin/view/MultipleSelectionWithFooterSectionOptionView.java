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
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "root", "Landroid/view/View;", "expandableFlowLayout", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "initialize", "", "options", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "sectionId", "", "listener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipleSelectionWithFooterSectionOptionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleSelectionWithFooterSectionOptionView.kt\ncom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewExtKt\n*L\n1#1,59:1\n1056#2:60\n1878#2,2:61\n1880#2:74\n128#3,11:63\n*S KotlinDebug\n*F\n+ 1 MultipleSelectionWithFooterSectionOptionView.kt\ncom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView\n*L\n36#1:60\n37#1:61,2\n37#1:74\n53#1:63,11\n*E\n"})
public final class MultipleSelectionWithFooterSectionOptionView extends FrameLayout {
    public static final int $stable = 8;

    @NotNull
    private final ExpandableFlowLayout expandableFlowLayout;

    @NotNull
    private final View root;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionWithFooterSectionOptionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0$1$0(SelectableOptionWrapper selectableOptionWrapper, SectionUpdatesListener sectionUpdatesListener, String str, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        selectableOptionWrapper.setSelected(z);
        sectionUpdatesListener.onMultiSelectionOptionClicked(str);
    }

    public final void initialize(@NotNull List<SelectableOptionWrapper> options, @NotNull final String sectionId, @NotNull final SectionUpdatesListener listener) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewGroup viewGroup = this.expandableFlowLayout;
        int i = 0;
        for (Object obj : CollectionsKt.sortedWith(options, new Comparator() { // from class: com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionWithFooterSectionOptionView$initialize$lambda$0$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((SelectableOptionWrapper) t).getOption().getOrder(), ((SelectableOptionWrapper) t2).getOption().getOrder());
            }
        })) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final SelectableOptionWrapper selectableOptionWrapper = (SelectableOptionWrapper) obj;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dine_check_in_dietary_request_list_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.CompoundButton");
            final CompoundButton compoundButton = (CompoundButton) viewInflate;
            compoundButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            compoundButton.setText(selectableOptionWrapper.getOption().getSingularText());
            compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.k
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                    MultipleSelectionWithFooterSectionOptionView.initialize$lambda$0$1$0(selectableOptionWrapper, listener, sectionId, compoundButton2, z);
                }
            });
            compoundButton.setContentDescription(new com.disney.wdpro.support.accessibility.d(compoundButton.getContext()).f(selectableOptionWrapper.getOption().getSingularText()).m(String.valueOf(i2)).a(R.string.cb_accessibility_of_suffix).f(String.valueOf(options.size())).p());
            compoundButton.setClickable(true);
            compoundButton.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionWithFooterSectionOptionView$initialize$lambda$0$1$$inlined$afterMeasured$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (compoundButton.getMeasuredWidth() > 0 && compoundButton.getMeasuredHeight() > 0) {
                        compoundButton.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        ((CompoundButton) compoundButton).setChecked(selectableOptionWrapper.getIsSelected());
                    } else {
                        if (ViewExtKt.isVisible(compoundButton)) {
                            return;
                        }
                        compoundButton.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
            viewGroup.addView(compoundButton);
            i = i2;
        }
        viewGroup.setExpanded(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionWithFooterSectionOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionWithFooterSectionOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = ViewExtKt.inflate(this, R.layout.dine_check_in_dietary_request_options_view, true);
        this.root = viewInflate;
        ExpandableFlowLayout expandableFlowLayoutFindViewById = viewInflate.findViewById(R.id.checkInDietaryExpandableFlowLayout);
        Intrinsics.checkNotNullExpressionValue(expandableFlowLayoutFindViewById, "findViewById(...)");
        this.expandableFlowLayout = expandableFlowLayoutFindViewById;
    }

    public /* synthetic */ MultipleSelectionWithFooterSectionOptionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
