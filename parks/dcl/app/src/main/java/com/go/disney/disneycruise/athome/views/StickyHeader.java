package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.go.disney.disneycruise.R$color;

/* JADX INFO: loaded from: classes5.dex */
public class StickyHeader extends SnowballHeader {
    public StickyHeader(Context context) {
        super(context);
    }

    public StickyHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public StickyHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void fadeInOutHeader(float opacity, float fromPosition) {
        if (opacity <= fromPosition) {
            setAlpha(1.0f - (opacity / fromPosition));
        } else {
            setAlpha(0.0f);
        }
    }

    public void fadeInOutHeaderTitle(float opacity, float fromPosition) {
        if (opacity <= fromPosition) {
            getHeaderViewTitle().setAlpha(1.0f - (opacity / fromPosition));
        } else {
            getHeaderViewTitle().setAlpha(0.0f);
        }
    }

    public void showDividerView() {
        View dividerView = getDividerView();
        dividerView.setVisibility(0);
        dividerView.setMinimumHeight(10);
        dividerView.setBackgroundResource(R$color.snowball_grey_chrome);
    }
}
