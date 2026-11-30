package com.disney.wdpro.dinecheckin.partymix.sections;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0016J0\u0010\u0006\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/disney/wdpro/dinecheckin/partymix/sections/DropDownMenuSectionView$initialize$2$1", "Landroid/widget/AdapterView$OnItemSelectedListener;", "onNothingSelected", "", "parent", "Landroid/widget/AdapterView;", "onItemSelected", "view", "Landroid/view/View;", "position", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DropDownMenuSectionView$initialize$2$1 implements AdapterView.OnItemSelectedListener {
    final /* synthetic */ SectionUpdatesListener $listener;
    final /* synthetic */ DropDownMenuSection $model;
    final /* synthetic */ SingleSelectionWrapper $optionWrapper;
    final /* synthetic */ DropDownMenuSectionView this$0;

    DropDownMenuSectionView$initialize$2$1(SingleSelectionWrapper singleSelectionWrapper, SectionUpdatesListener sectionUpdatesListener, DropDownMenuSection dropDownMenuSection, DropDownMenuSectionView dropDownMenuSectionView) {
        this.$optionWrapper = singleSelectionWrapper;
        this.$listener = sectionUpdatesListener;
        this.$model = dropDownMenuSection;
        this.this$0 = dropDownMenuSectionView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onItemSelected$lambda$0(DropDownMenuSectionView dropDownMenuSectionView) {
        ViewExtKt.sendAccessibilityFocusDelayed$default(dropDownMenuSectionView.spinner, 0L, 1, null);
        return Unit.INSTANCE;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        SingleSelectionWrapper singleSelectionWrapper = this.$optionWrapper;
        singleSelectionWrapper.setSelectedId(singleSelectionWrapper.getOptions().get(position).getValue());
        this.$listener.onDropDownOptionSelected(this.$model.getId());
        Context context = this.this$0.getContext();
        if (context != null) {
            final DropDownMenuSectionView dropDownMenuSectionView = this.this$0;
            ContextExtKt.runIfScreenReaderOn(context, new Function0() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.c
                public final Object invoke() {
                    return DropDownMenuSectionView$initialize$2$1.onItemSelected$lambda$0(dropDownMenuSectionView);
                }
            });
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> parent) {
    }
}
