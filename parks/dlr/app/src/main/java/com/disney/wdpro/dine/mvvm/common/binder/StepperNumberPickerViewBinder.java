package com.disney.wdpro.dine.mvvm.common.binder;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.DineSearchStepperNumberPicker;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\f\u0010\f\u001a\u00020\b*\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$Model;", "listener", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$ClickListener;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$ClickListener;)V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "setupUI", "Lcom/disney/wdpro/dine/view/DineSearchStepperNumberPicker;", "Model", "ClickListener", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepperNumberPickerViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 600;

    @NotNull
    private final ClickListener listener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$ClickListener;", "", "onStepperMinusClicked", "", "value", "", "onStepperPlusClicked", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ClickListener {
        void onStepperMinusClicked(int value);

        void onStepperPlusClicked(int value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public StepperNumberPickerViewBinder(@NotNull ClickListener clickListener) {
        super(R.layout.dine_ui_binder_stepper_picker_view);
        Intrinsics.checkNotNullParameter(clickListener, "listener");
        this.listener = clickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0(Model model, DineSearchStepperNumberPicker dineSearchStepperNumberPicker, StepperNumberPickerViewBinder stepperNumberPickerViewBinder) {
        model.setSelectedValue$dine_ui_release(dineSearchStepperNumberPicker.getValue());
        stepperNumberPickerViewBinder.listener.onStepperPlusClicked(dineSearchStepperNumberPicker.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1(Model model, DineSearchStepperNumberPicker dineSearchStepperNumberPicker, StepperNumberPickerViewBinder stepperNumberPickerViewBinder) {
        model.setSelectedValue$dine_ui_release(dineSearchStepperNumberPicker.getValue());
        stepperNumberPickerViewBinder.listener.onStepperMinusClicked(dineSearchStepperNumberPicker.getValue());
    }

    private final void setupUI(DineSearchStepperNumberPicker dineSearchStepperNumberPicker) {
        dineSearchStepperNumberPicker.getDisplayText().setTextAlignment(2);
        dineSearchStepperNumberPicker.changeMinusButtonBackground(R.drawable.ic_dine_selector_party_minus);
        dineSearchStepperNumberPicker.changePlusButtonBackground(R.drawable.ic_dine_selector_party_plus);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull final Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        Object obj = ((RecyclerView.g0) viewHolder).itemView;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.dine.view.DineSearchStepperNumberPicker");
        final DineSearchStepperNumberPicker dineSearchStepperNumberPicker = (DineSearchStepperNumberPicker) obj;
        setupUI(dineSearchStepperNumberPicker);
        dineSearchStepperNumberPicker.setMinValueSupported(recyclerModel.getMinValue());
        dineSearchStepperNumberPicker.setMaxValueSupported(recyclerModel.getMaxValue());
        dineSearchStepperNumberPicker.setValue(recyclerModel.getSelectedValue$dine_ui_release());
        dineSearchStepperNumberPicker.setDisplayText(recyclerModel.getText());
        dineSearchStepperNumberPicker.setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: com.disney.wdpro.dine.mvvm.common.binder.b
            public final void onPlusButtonClicked() {
                StepperNumberPickerViewBinder.bind$lambda$0$0(recyclerModel, dineSearchStepperNumberPicker, this);
            }
        });
        dineSearchStepperNumberPicker.setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: com.disney.wdpro.dine.mvvm.common.binder.c
            public final void onMinusButtonClicked() {
                StepperNumberPickerViewBinder.bind$lambda$0$1(recyclerModel, dineSearchStepperNumberPicker, this);
            }
        });
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0012\u0010\fJB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\"\u0010\fR\"\u0010\b\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "", "defaultValue", "minValue", "maxValue", "selectedValue", "<init>", "(Ljava/lang/String;IIII)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5$dine_ui_release", "component5", "copy", "(Ljava/lang/String;IIII)Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "I", "getDefaultValue", "getMinValue", "getMaxValue", "getSelectedValue$dine_ui_release", "setSelectedValue$dine_ui_release", "(I)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        private final int defaultValue;
        private final int maxValue;
        private final int minValue;
        private int selectedValue;

        @NotNull
        private final String text;

        public Model(@NotNull String str, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
            this.defaultValue = i;
            this.minValue = i2;
            this.maxValue = i3;
            this.selectedValue = i4;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = model.text;
            }
            if ((i5 & 2) != 0) {
                i = model.defaultValue;
            }
            if ((i5 & 4) != 0) {
                i2 = model.minValue;
            }
            if ((i5 & 8) != 0) {
                i3 = model.maxValue;
            }
            if ((i5 & 16) != 0) {
                i4 = model.selectedValue;
            }
            int i6 = i4;
            int i7 = i2;
            return model.copy(str, i, i7, i3, i6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMinValue() {
            return this.minValue;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getMaxValue() {
            return this.maxValue;
        }

        /* JADX INFO: renamed from: component5$dine_ui_release, reason: from getter */
        public final int getSelectedValue() {
            return this.selectedValue;
        }

        @NotNull
        public final Model copy(@NotNull String text, int defaultValue, int minValue, int maxValue, int selectedValue) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Model(text, defaultValue, minValue, maxValue, selectedValue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.text, model.text) && this.defaultValue == model.defaultValue && this.minValue == model.minValue && this.maxValue == model.maxValue && this.selectedValue == model.selectedValue;
        }

        public final int getDefaultValue() {
            return this.defaultValue;
        }

        public final int getMaxValue() {
            return this.maxValue;
        }

        public final int getMinValue() {
            return this.minValue;
        }

        public final int getSelectedValue$dine_ui_release() {
            return this.selectedValue;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 600;
        }

        public int hashCode() {
            return (((((((this.text.hashCode() * 31) + Integer.hashCode(this.defaultValue)) * 31) + Integer.hashCode(this.minValue)) * 31) + Integer.hashCode(this.maxValue)) * 31) + Integer.hashCode(this.selectedValue);
        }

        public final void setSelectedValue$dine_ui_release(int i) {
            this.selectedValue = i;
        }

        @NotNull
        public String toString() {
            return "Model(text=" + this.text + ", defaultValue=" + this.defaultValue + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", selectedValue=" + this.selectedValue + ")";
        }

        public /* synthetic */ Model(String str, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, (i5 & 16) != 0 ? i : i4);
        }
    }
}
