package com.disney.wdpro.tangram.dataparser.concrete;

import com.disney.wdpro.tangram.core.protocol.LayoutBinder;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class BaseLayoutBinder implements LayoutBinder<Card> {
    @Override // com.disney.wdpro.tangram.core.protocol.LayoutBinder
    public LayoutHelper getHelper(String str, Card card) {
        if (card == null) {
            return null;
        }
        return card.getLayoutHelper();
    }
}
