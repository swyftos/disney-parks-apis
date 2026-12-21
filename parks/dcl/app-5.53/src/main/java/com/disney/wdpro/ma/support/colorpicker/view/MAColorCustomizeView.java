package com.disney.wdpro.ma.support.colorpicker.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.colorpicker.R$styleable;
import com.disney.wdpro.ma.support.colorpicker.databinding.MaColorCustomizeViewBinding;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColor;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorCollection;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAColorCustomizeView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001f\u001eB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "state", "", "setState", "(Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;)V", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "paletteColor", "onColorChanged", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;)V", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaColorCustomizeViewBinding;", "binding", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaColorCustomizeViewBinding;", "colorCellSizeInPixel", "I", "itemDecoratorMarginInPixel", "sliderOffsetInPixel", "", "isExpanded", "Z", "Companion", "ColorPickerState", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAColorCustomizeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAColorCustomizeView.kt\ncom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class MAColorCustomizeView extends ConstraintLayout implements MAColorPickerView.OnColorPickerColorChangedListener {
    private MaColorCustomizeViewBinding binding;
    private int colorCellSizeInPixel;
    private boolean isExpanded;
    private int itemDecoratorMarginInPixel;
    private int sliderOffsetInPixel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorCustomizeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAColorCustomizeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAColorCustomizeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorCellSizeInPixel = ViewUtil.convertDpToPixel(24.0f, context);
        this.itemDecoratorMarginInPixel = ViewUtil.convertDpToPixel(1.0f, context);
        this.sliderOffsetInPixel = ViewUtil.convertDpToPixel(0.0f, context);
        MaColorCustomizeViewBinding maColorCustomizeViewBindingInflate = MaColorCustomizeViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maColorCustomizeViewBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maColorCustomizeViewBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.MAColorCustomizeView, i, i);
        try {
            this.sliderOffsetInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MAColorCustomizeView_colorSliderOffsetInDp, this.sliderOffsetInPixel);
            this.itemDecoratorMarginInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MAColorCustomizeView_colorPickerColorCellMarginInDp, this.itemDecoratorMarginInPixel);
            this.colorCellSizeInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MAColorCustomizeView_colorPickerCellSizeInDp, this.colorCellSizeInPixel);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MAColorCustomizeView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "", "()V", "Collapsed", "Expanded", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Collapsed;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Expanded;", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class ColorPickerState {

        /* JADX INFO: compiled from: MAColorCustomizeView.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Collapsed;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "buttonTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getButtonTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Collapsed extends ColorPickerState {
            private final TextWithAccessibility buttonTitle;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Collapsed) && Intrinsics.areEqual(this.buttonTitle, ((Collapsed) other).buttonTitle);
            }

            public int hashCode() {
                return this.buttonTitle.hashCode();
            }

            public String toString() {
                return "Collapsed(buttonTitle=" + this.buttonTitle + ")";
            }

            public final TextWithAccessibility getButtonTitle() {
                return this.buttonTitle;
            }
        }

        private ColorPickerState() {
        }

        /* JADX INFO: compiled from: MAColorCustomizeView.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Expanded;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "selectedColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "getSelectedColor", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "colorTitle", "Ljava/lang/String;", "getColorTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paletteUsageDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPaletteUsageDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "doneButtonTitle", "getDoneButtonTitle", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "colors", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "getColors", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Expanded extends ColorPickerState {
            private final String colorTitle;
            private final TextWithAccessibility doneButtonTitle;
            private final TextWithAccessibility paletteUsageDescription;
            private final MAPaletteColor selectedColor;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Expanded)) {
                    return false;
                }
                Expanded expanded = (Expanded) other;
                expanded.getClass();
                return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.selectedColor, expanded.selectedColor) && Intrinsics.areEqual(this.colorTitle, expanded.colorTitle) && Intrinsics.areEqual(this.paletteUsageDescription, expanded.paletteUsageDescription) && Intrinsics.areEqual(this.doneButtonTitle, expanded.doneButtonTitle);
            }

            public final MAPaletteColorCollection getColors() {
                return null;
            }

            public int hashCode() {
                throw null;
            }

            public String toString() {
                return "Expanded(colors=" + ((Object) null) + ", selectedColor=" + this.selectedColor + ", colorTitle=" + this.colorTitle + ", paletteUsageDescription=" + this.paletteUsageDescription + ", doneButtonTitle=" + this.doneButtonTitle + ")";
            }

            public final MAPaletteColor getSelectedColor() {
                return this.selectedColor;
            }

            public final String getColorTitle() {
                return this.colorTitle;
            }

            public final TextWithAccessibility getPaletteUsageDescription() {
                return this.paletteUsageDescription;
            }

            public final TextWithAccessibility getDoneButtonTitle() {
                return this.doneButtonTitle;
            }
        }
    }

    private final void setState(ColorPickerState state) {
        if (state instanceof ColorPickerState.Collapsed) {
            this.isExpanded = false;
            this.binding.expandedViewsGroup.setVisibility(8);
            ColorPickerState.Collapsed collapsed = (ColorPickerState.Collapsed) state;
            this.binding.customizeDoneButton.setText(collapsed.getButtonTitle().getText());
            this.binding.customizeDoneButton.setContentDescription(collapsed.getButtonTitle().getAccessibilityText());
            return;
        }
        if (state instanceof ColorPickerState.Expanded) {
            this.isExpanded = true;
            this.binding.expandedViewsGroup.setVisibility(0);
            MAColorPickerView mAColorPickerView = this.binding.colorPickerView;
            ColorPickerState.Expanded expanded = (ColorPickerState.Expanded) state;
            expanded.getColors();
            mAColorPickerView.setUpView(null, expanded.getSelectedColor(), Integer.valueOf(this.colorCellSizeInPixel), Integer.valueOf(this.itemDecoratorMarginInPixel), Integer.valueOf(this.sliderOffsetInPixel), this);
            this.binding.colorTitle.setText(expanded.getColorTitle());
            this.binding.colorValue.setText(expanded.getSelectedColor().getColorName());
            this.binding.colorPickerUsageDescriptionView.setText(expanded.getPaletteUsageDescription().getText());
            this.binding.colorPickerUsageDescriptionView.setContentDescription(expanded.getPaletteUsageDescription().getAccessibilityText());
            this.binding.customizeDoneButton.setText(expanded.getDoneButtonTitle().getText());
            this.binding.customizeDoneButton.setContentDescription(expanded.getDoneButtonTitle().getAccessibilityText());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView.OnColorPickerColorChangedListener
    public void onColorChanged(MAPaletteColor paletteColor) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(paletteColor, "paletteColor");
        this.binding.colorValue.setText(paletteColor.getColorName());
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }
}
