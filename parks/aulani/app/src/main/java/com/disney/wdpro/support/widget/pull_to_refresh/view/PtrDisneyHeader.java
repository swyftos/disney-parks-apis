package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class PtrDisneyHeader extends FrameLayout implements PtrUIHandler {
    protected TextView messageTextView;

    protected abstract int getPrepareRefreshMessage();

    protected abstract String getRefreshBeginMessage();

    protected abstract void initCustomAttributes();

    protected abstract void onRefreshComplete();

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, PtrIndicator ptrIndicator) {
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIReset(PtrBaseContainer container) {
    }

    protected PtrDisneyHeader(Context context) {
        super(context);
        initView();
    }

    protected PtrDisneyHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    protected PtrDisneyHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView();
    }

    private void initView() {
        View viewInflate = inflate(getContext(), R.layout.pull_to_refresh_disney_header, null);
        this.messageTextView = (TextView) viewInflate.findViewById(R.id.textview_ptr_message);
        addView(viewInflate);
        initCustomAttributes();
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshPrepare(PtrBaseContainer container) {
        this.messageTextView.setText(getPrepareRefreshMessage());
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshBegin(PtrBaseContainer ptrFrameLayout) {
        this.messageTextView.setText(getRefreshBeginMessage());
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshComplete(PtrBaseContainer ptrFrameLayout) {
        onRefreshComplete();
    }
}
