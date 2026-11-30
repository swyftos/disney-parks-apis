package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PtrDisneyContainer extends PtrBaseContainer {
    private PtrDefaultHeader ptrClassicHeader;

    public PtrDisneyContainer(Context context) {
        super(context);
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

    public PtrDisneyContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initViews();
    }

    public PtrDisneyContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initViews();
    }
}
