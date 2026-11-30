package com.disney.wdpro.ma.support.colorpicker.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.databinding.MaColorCustomizeViewBinding;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColor;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAPaletteColorCollection;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.support.util.e0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0003!\"#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorPickerView$OnColorPickerColorChangedListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", OppStringUtils.EMPTY_STRING, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/colorpicker/databinding/MaColorCustomizeViewBinding;", "colorCellSizeInPixel", "itemDecoratorMarginInPixel", "sliderOffsetInPixel", "isExpanded", OppStringUtils.EMPTY_STRING, "listener", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$Listener;", "initView", OppStringUtils.EMPTY_STRING, "state", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "cellSizeInDp", OppStringUtils.EMPTY_STRING, "itemDecoratorMarginInDp", "sliderOffsetInDp", "(Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$Listener;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "setState", "onColorChanged", "paletteColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "Listener", "ColorPickerState", "Companion", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAColorCustomizeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAColorCustomizeView.kt\ncom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class MAColorCustomizeView extends ConstraintLayout implements MAColorPickerView.OnColorPickerColorChangedListener {
    private static final float COLOR_CELL_SIZE_IN_DP = 24.0f;
    private static final float ITEM_DECORATOR_MARGIN_IN_DP = 1.0f;
    private static final float SLIDER_OFFSET_IN_DP = 0.0f;

    @NotNull
    private MaColorCustomizeViewBinding binding;
    private int colorCellSizeInPixel;
    private boolean isExpanded;
    private int itemDecoratorMarginInPixel;
    private Listener listener;
    private int sliderOffsetInPixel;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "Collapsed", "Expanded", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Collapsed;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Expanded;", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ColorPickerState {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Collapsed;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "buttonTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getButtonTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Collapsed extends ColorPickerState {

            @NotNull
            private final TextWithAccessibility buttonTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Collapsed(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "buttonTitle");
                this.buttonTitle = textWithAccessibility;
            }

            public static /* synthetic */ Collapsed copy$default(Collapsed collapsed, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = collapsed.buttonTitle;
                }
                return collapsed.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getButtonTitle() {
                return this.buttonTitle;
            }

            @NotNull
            public final Collapsed copy(@NotNull TextWithAccessibility buttonTitle) {
                Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
                return new Collapsed(buttonTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Collapsed) && Intrinsics.areEqual(this.buttonTitle, ((Collapsed) other).buttonTitle);
            }

            @NotNull
            public final TextWithAccessibility getButtonTitle() {
                return this.buttonTitle;
            }

            public int hashCode() {
                return this.buttonTitle.hashCode();
            }

            @NotNull
            public String toString() {
                return "Collapsed(buttonTitle=" + this.buttonTitle + ")";
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState$Expanded;", "Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$ColorPickerState;", "colors", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "selectedColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "colorTitle", OppStringUtils.EMPTY_STRING, "paletteUsageDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "doneButtonTitle", "<init>", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getColors", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorCollection;", "getSelectedColor", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "getColorTitle", "()Ljava/lang/String;", "getPaletteUsageDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDoneButtonTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "hashCode", OppStringUtils.EMPTY_STRING, "toString", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Expanded extends ColorPickerState {

            @NotNull
            private final String colorTitle;

            @NotNull
            private final MAPaletteColorCollection colors;

            @NotNull
            private final TextWithAccessibility doneButtonTitle;

            @NotNull
            private final TextWithAccessibility paletteUsageDescription;

            @NotNull
            private final MAPaletteColor selectedColor;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Expanded(@NotNull MAPaletteColorCollection mAPaletteColorCollection, @NotNull MAPaletteColor mAPaletteColor, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(mAPaletteColorCollection, "colors");
                Intrinsics.checkNotNullParameter(mAPaletteColor, "selectedColor");
                Intrinsics.checkNotNullParameter(str, "colorTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "paletteUsageDescription");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "doneButtonTitle");
                this.colors = mAPaletteColorCollection;
                this.selectedColor = mAPaletteColor;
                this.colorTitle = str;
                this.paletteUsageDescription = textWithAccessibility;
                this.doneButtonTitle = textWithAccessibility2;
            }

            public static /* synthetic */ Expanded copy$default(Expanded expanded, MAPaletteColorCollection mAPaletteColorCollection, MAPaletteColor mAPaletteColor, String str, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAPaletteColorCollection = expanded.colors;
                }
                if ((i & 2) != 0) {
                    mAPaletteColor = expanded.selectedColor;
                }
                if ((i & 4) != 0) {
                    str = expanded.colorTitle;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility = expanded.paletteUsageDescription;
                }
                if ((i & 16) != 0) {
                    textWithAccessibility2 = expanded.doneButtonTitle;
                }
                TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
                String str2 = str;
                return expanded.copy(mAPaletteColorCollection, mAPaletteColor, str2, textWithAccessibility, textWithAccessibility3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAPaletteColorCollection getColors() {
                return this.colors;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAPaletteColor getSelectedColor() {
                return this.selectedColor;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getColorTitle() {
                return this.colorTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getPaletteUsageDescription() {
                return this.paletteUsageDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final TextWithAccessibility getDoneButtonTitle() {
                return this.doneButtonTitle;
            }

            @NotNull
            public final Expanded copy(@NotNull MAPaletteColorCollection colors, @NotNull MAPaletteColor selectedColor, @NotNull String colorTitle, @NotNull TextWithAccessibility paletteUsageDescription, @NotNull TextWithAccessibility doneButtonTitle) {
                Intrinsics.checkNotNullParameter(colors, "colors");
                Intrinsics.checkNotNullParameter(selectedColor, "selectedColor");
                Intrinsics.checkNotNullParameter(colorTitle, "colorTitle");
                Intrinsics.checkNotNullParameter(paletteUsageDescription, "paletteUsageDescription");
                Intrinsics.checkNotNullParameter(doneButtonTitle, "doneButtonTitle");
                return new Expanded(colors, selectedColor, colorTitle, paletteUsageDescription, doneButtonTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Expanded)) {
                    return false;
                }
                Expanded expanded = (Expanded) other;
                return Intrinsics.areEqual(this.colors, expanded.colors) && Intrinsics.areEqual(this.selectedColor, expanded.selectedColor) && Intrinsics.areEqual(this.colorTitle, expanded.colorTitle) && Intrinsics.areEqual(this.paletteUsageDescription, expanded.paletteUsageDescription) && Intrinsics.areEqual(this.doneButtonTitle, expanded.doneButtonTitle);
            }

            @NotNull
            public final String getColorTitle() {
                return this.colorTitle;
            }

            @NotNull
            public final MAPaletteColorCollection getColors() {
                return this.colors;
            }

            @NotNull
            public final TextWithAccessibility getDoneButtonTitle() {
                return this.doneButtonTitle;
            }

            @NotNull
            public final TextWithAccessibility getPaletteUsageDescription() {
                return this.paletteUsageDescription;
            }

            @NotNull
            public final MAPaletteColor getSelectedColor() {
                return this.selectedColor;
            }

            public int hashCode() {
                return (((((((this.colors.hashCode() * 31) + this.selectedColor.hashCode()) * 31) + this.colorTitle.hashCode()) * 31) + this.paletteUsageDescription.hashCode()) * 31) + this.doneButtonTitle.hashCode();
            }

            @NotNull
            public String toString() {
                return "Expanded(colors=" + this.colors + ", selectedColor=" + this.selectedColor + ", colorTitle=" + this.colorTitle + ", paletteUsageDescription=" + this.paletteUsageDescription + ", doneButtonTitle=" + this.doneButtonTitle + ")";
            }
        }

        public /* synthetic */ ColorPickerState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ColorPickerState() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/MAColorCustomizeView$Listener;", OppStringUtils.EMPTY_STRING, "onColorSelected", OppStringUtils.EMPTY_STRING, "color", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "onButtonClicked", "isExpanded", OppStringUtils.EMPTY_STRING, "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onButtonClicked(boolean isExpanded);

        void onColorSelected(@NotNull MAPaletteColor color);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorCustomizeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void initView$default(MAColorCustomizeView mAColorCustomizeView, ColorPickerState colorPickerState, Listener listener, Float f, Float f2, Float f3, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            f = null;
        }
        if ((i & 8) != 0) {
            f2 = null;
        }
        if ((i & 16) != 0) {
            f3 = null;
        }
        mAColorCustomizeView.initView(colorPickerState, listener, f, f2, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(Listener listener, MAColorCustomizeView mAColorCustomizeView, View view) {
        listener.onButtonClicked(mAColorCustomizeView.isExpanded);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setState(ColorPickerState state) throws NoWhenBranchMatchedException {
        if (state instanceof ColorPickerState.Collapsed) {
            this.isExpanded = false;
            this.binding.expandedViewsGroup.setVisibility(8);
            ColorPickerState.Collapsed collapsed = (ColorPickerState.Collapsed) state;
            this.binding.customizeDoneButton.setText(collapsed.getButtonTitle().getText());
            this.binding.customizeDoneButton.setContentDescription(collapsed.getButtonTitle().getAccessibilityText());
            return;
        }
        if (!(state instanceof ColorPickerState.Expanded)) {
            throw new NoWhenBranchMatchedException();
        }
        this.isExpanded = true;
        this.binding.expandedViewsGroup.setVisibility(0);
        ColorPickerState.Expanded expanded = (ColorPickerState.Expanded) state;
        this.binding.colorPickerView.setUpView(expanded.getColors(), expanded.getSelectedColor(), Integer.valueOf(this.colorCellSizeInPixel), Integer.valueOf(this.itemDecoratorMarginInPixel), Integer.valueOf(this.sliderOffsetInPixel), this);
        this.binding.colorTitle.setText(expanded.getColorTitle());
        this.binding.colorValue.setText(expanded.getSelectedColor().getColorName());
        this.binding.colorPickerUsageDescriptionView.setText(expanded.getPaletteUsageDescription().getText());
        this.binding.colorPickerUsageDescriptionView.setContentDescription(expanded.getPaletteUsageDescription().getAccessibilityText());
        this.binding.customizeDoneButton.setText(expanded.getDoneButtonTitle().getText());
        this.binding.customizeDoneButton.setContentDescription(expanded.getDoneButtonTitle().getAccessibilityText());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initView(@NotNull ColorPickerState state, @NotNull final Listener listener, @Nullable Float cellSizeInDp, @Nullable Float itemDecoratorMarginInDp, @Nullable Float sliderOffsetInDp) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        if (cellSizeInDp != null) {
            this.colorCellSizeInPixel = e0.d(cellSizeInDp.floatValue(), getContext());
        }
        if (itemDecoratorMarginInDp != null) {
            this.itemDecoratorMarginInPixel = e0.d(itemDecoratorMarginInDp.floatValue(), getContext());
        }
        if (sliderOffsetInDp != null) {
            this.sliderOffsetInPixel = e0.d(sliderOffsetInDp.floatValue(), getContext());
        }
        setState(state);
        this.binding.customizeDoneButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.support.colorpicker.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MAColorCustomizeView.initView$lambda$3(listener, this, view);
            }
        });
    }

    @Override // com.disney.wdpro.ma.support.colorpicker.view.MAColorPickerView.OnColorPickerColorChangedListener
    public void onColorChanged(@NotNull MAPaletteColor paletteColor) {
        Intrinsics.checkNotNullParameter(paletteColor, "paletteColor");
        this.binding.colorValue.setText(paletteColor.getColorName());
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.onColorSelected(paletteColor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorCustomizeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAColorCustomizeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorCellSizeInPixel = e0.d(COLOR_CELL_SIZE_IN_DP, context);
        this.itemDecoratorMarginInPixel = e0.d(1.0f, context);
        this.sliderOffsetInPixel = e0.d(AnimUtils.SCALE_DOWN, context);
        MaColorCustomizeViewBinding maColorCustomizeViewBindingInflate = MaColorCustomizeViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maColorCustomizeViewBindingInflate, "inflate(...)");
        this.binding = maColorCustomizeViewBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MAColorCustomizeView, i, i);
        try {
            this.sliderOffsetInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAColorCustomizeView_colorSliderOffsetInDp, this.sliderOffsetInPixel);
            this.itemDecoratorMarginInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAColorCustomizeView_colorPickerColorCellMarginInDp, this.itemDecoratorMarginInPixel);
            this.colorCellSizeInPixel = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAColorCustomizeView_colorPickerCellSizeInDp, this.colorCellSizeInPixel);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ MAColorCustomizeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
