package com.disney.wdpro.tangram.structure.card;

import com.disney.wdpro.tangram.dataparser.concrete.Style;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/LinearCardStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginBottom", "", "getDefaultMarginBottom", "()D", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginTop", "getDefaultMarginTop", "defaultMarginLeft", "getDefaultMarginLeft", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinearCardStyle extends Style {
    private final double defaultMarginTop;
    private final double defaultMarginBottom = 14.0d;
    private final double defaultMarginRight = 14.0d;
    private final double defaultMarginLeft = 14.0d;

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
    public double getDefaultMarginBottom() {
        return this.defaultMarginBottom;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
    public double getDefaultMarginLeft() {
        return this.defaultMarginLeft;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
    public double getDefaultMarginRight() {
        return this.defaultMarginRight;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
    public double getDefaultMarginTop() {
        return this.defaultMarginTop;
    }
}
