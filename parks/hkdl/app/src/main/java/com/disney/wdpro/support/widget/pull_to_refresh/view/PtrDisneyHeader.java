package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j70.g;
import j70.i;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class PtrDisneyHeader extends FrameLayout implements a90.c {
    protected TextView messageTextView;

    protected PtrDisneyHeader(Context context) {
        super(context);
        initView();
    }

    private void initView() {
        View viewInflate = View.inflate(getContext(), i.pull_to_refresh_disney_header, null);
        this.messageTextView = (TextView) viewInflate.findViewById(g.textview_ptr_message);
        addView(viewInflate);
        initCustomAttributes();
    }

    protected abstract int getPrepareRefreshMessage();

    protected abstract String getRefreshBeginMessage();

    protected abstract void initCustomAttributes();

    protected abstract void onRefreshComplete();

    @Override // a90.c
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, b90.a aVar) {
    }

    @Override // a90.c
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        this.messageTextView.setText(getRefreshBeginMessage());
    }

    @Override // a90.c
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        onRefreshComplete();
    }

    @Override // a90.c
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        this.messageTextView.setText(getPrepareRefreshMessage());
    }

    @Override // a90.c
    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
    }

    protected PtrDisneyHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    protected PtrDisneyHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }
}
