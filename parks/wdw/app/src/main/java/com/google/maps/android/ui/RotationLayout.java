package com.google.maps.android.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;

/* JADX INFO: loaded from: classes36.dex */
public class RotationLayout extends FrameLayout {
    private int a;

    public RotationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i = this.a;
        if (i == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        if (i == 1) {
            canvas.translate(getWidth(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA);
            canvas.rotate(90.0f, getWidth() / 2, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA);
            canvas.translate(getHeight() / 2, getWidth() / 2);
        } else if (i == 2) {
            canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2);
        } else {
            canvas.translate(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, getHeight());
            canvas.rotate(270.0f, getWidth() / 2, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA);
            canvas.translate(getHeight() / 2, (-getWidth()) / 2);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.a;
        if (i3 != 1 && i3 != 3) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, i2);
            setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void setViewRotation(int i) {
        this.a = ((i + 360) % 360) / 90;
    }
}
