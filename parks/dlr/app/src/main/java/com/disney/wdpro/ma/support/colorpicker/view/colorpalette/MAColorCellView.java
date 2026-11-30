package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorCellView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", OppStringUtils.EMPTY_STRING, "paletteColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "cellIndex", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;I)V", "getPaletteColor", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "getCellIndex", "()I", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAColorCellView extends View {
    private final int cellIndex;

    @NotNull
    private final MAPaletteColor paletteColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorCellView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MAPaletteColor mAPaletteColor, int i) {
        this(context, attributeSet, 0, mAPaletteColor, i, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAPaletteColor, "paletteColor");
    }

    public final int getCellIndex() {
        return this.cellIndex;
    }

    @NotNull
    public final MAPaletteColor getPaletteColor() {
        return this.paletteColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorCellView(@NotNull Context context, @NotNull MAPaletteColor mAPaletteColor, int i) {
        this(context, null, 0, mAPaletteColor, i, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAPaletteColor, "paletteColor");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAColorCellView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, @NotNull MAPaletteColor mAPaletteColor, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAPaletteColor, "paletteColor");
        this.paletteColor = mAPaletteColor;
        this.cellIndex = i2;
        setBackgroundColor(Color.parseColor(mAPaletteColor.getHexColorCode()));
    }

    public /* synthetic */ MAColorCellView(Context context, AttributeSet attributeSet, int i, MAPaletteColor mAPaletteColor, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, mAPaletteColor, i2);
    }
}
