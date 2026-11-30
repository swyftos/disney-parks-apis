package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PtrMulanHeader extends FrameLayout implements PtrUIHandler {
    protected LottieAnimationView refreshHeaderLottieImageView;
    protected TextView refreshHeaderTextView;

    public PtrMulanHeader(Context context) {
        super(context);
        initView();
    }

    public PtrMulanHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    public PtrMulanHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        View viewInflate = View.inflate(getContext(), R.layout.pull_to_refresh_mulan_header, null);
        this.refreshHeaderTextView = (TextView) viewInflate.findViewById(R.id.refreshHeaderTextView);
        this.refreshHeaderLottieImageView = (LottieAnimationView) viewInflate.findViewById(R.id.refreshHeaderLottieImageView);
        addView(viewInflate);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, PtrIndicator ptrIndicator) {
        int currentPosY = ptrIndicator.getCurrentPosY();
        if (z && b == 2) {
            if (currentPosY < 400) {
                this.refreshHeaderTextView.setText(R.string.ptr_pull_down_to_refresh);
            } else if (currentPosY > 400) {
                this.refreshHeaderTextView.setText(R.string.ptr_release_to_refresh);
            }
        }
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        this.refreshHeaderTextView.setText(R.string.ptr_refreshing);
        this.refreshHeaderLottieImageView.playAnimation();
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        this.refreshHeaderLottieImageView.cancelAnimation();
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        this.refreshHeaderTextView.setText(R.string.ptr_pull_down_to_refresh);
        this.refreshHeaderLottieImageView.setAnimation(R.raw.lottie_refresh);
        this.refreshHeaderLottieImageView.setRepeatCount(-1);
        this.refreshHeaderLottieImageView.setProgress(0.0f);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
    }
}
