package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PtrDisneyContainer extends PtrBaseContainer {
    private PtrDefaultHeader ptrClassicHeader;

    public PtrDisneyContainer(Context context) {
        super(context);
        initViews();
    }

    public PtrDisneyContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        initViews();
    }

    public PtrDisneyContainer(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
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

    public void setLastUpdateTimeKey(String key) {
        PtrDefaultHeader ptrDefaultHeader = this.ptrClassicHeader;
        if (ptrDefaultHeader != null) {
            ptrDefaultHeader.setLastUpdateTimeKey(key);
        }
    }

    public void setLastUpdateTimeRelateObject(Object object) {
        PtrDefaultHeader ptrDefaultHeader = this.ptrClassicHeader;
        if (ptrDefaultHeader != null) {
            ptrDefaultHeader.setLastUpdateTimeRelateObject(object);
        }
    }
}
