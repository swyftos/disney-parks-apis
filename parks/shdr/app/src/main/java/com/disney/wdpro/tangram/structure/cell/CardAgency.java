package com.disney.wdpro.tangram.structure.cell;

import com.disney.wdpro.tangram.dataparser.concrete.Style;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/CardAgency;", "", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CardAgency {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Style getCardStyle(CardAgency cardAgency) {
            return new Style();
        }
    }

    Style getCardStyle();
}
