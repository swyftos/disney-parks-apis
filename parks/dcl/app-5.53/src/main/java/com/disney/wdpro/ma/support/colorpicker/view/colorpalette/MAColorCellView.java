package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: MAColorCellView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorCellView;", "Landroid/view/View;", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "paletteColor", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "getPaletteColor", "()Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "", "cellIndex", "I", "getCellIndex", "()I", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAColorCellView extends View {
    private final int cellIndex;
    private final MAPaletteColor paletteColor;

    public final MAPaletteColor getPaletteColor() {
        return this.paletteColor;
    }

    public final int getCellIndex() {
        return this.cellIndex;
    }
}
