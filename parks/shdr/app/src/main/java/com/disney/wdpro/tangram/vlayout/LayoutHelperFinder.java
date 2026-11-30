package com.disney.wdpro.tangram.vlayout;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class LayoutHelperFinder {
    public abstract LayoutHelper getLayoutHelper(int i);

    protected abstract List<LayoutHelper> getLayoutHelpers();

    protected abstract List<LayoutHelper> reverse();

    abstract void setLayouts(List<LayoutHelper> list);
}
