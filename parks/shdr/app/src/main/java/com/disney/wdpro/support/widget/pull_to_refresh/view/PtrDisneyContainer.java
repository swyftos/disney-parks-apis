package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PtrDisneyContainer extends PtrBaseContainer {
    private PtrDefaultHeader ptrClassicHeader;

    public PtrDisneyContainer(Context context) {
        super(context);
        initViews();
    }

    public PtrDisneyContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initViews();
    }

    public PtrDisneyContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initViews();
    }

    private void initViews() {
        PtrDefaultHeader ptrDefaultHeader = new PtrDefaultHeader(getContext());
        this.ptrClassicHeader = ptrDefaultHeader;
        setHeaderView(ptrDefaultHeader);
        addPtrUIHandler(this.ptrClassicHeader);
    }

    public PtrDefaultHeader getHeader() {
        return this.ptrClassicHeader;
    }

    public void setLastUpdateTimeKey(String str) {
        PtrDefaultHeader ptrDefaultHeader = this.ptrClassicHeader;
        if (ptrDefaultHeader != null) {
            ptrDefaultHeader.setLastUpdateTimeKey(str);
        }
    }

    public void setLastUpdateTimeRelateObject(Object obj) {
        PtrDefaultHeader ptrDefaultHeader = this.ptrClassicHeader;
        if (ptrDefaultHeader != null) {
            ptrDefaultHeader.setLastUpdateTimeRelateObject(obj);
        }
    }
}
