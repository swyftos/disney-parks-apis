package com.disney.wdpro.facilityui.fragments.finders;

import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderListViewHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderSubListViewHolder extends FinderListViewHolder {
    public ImageView diamond;

    public FinderSubListViewHolder(View view) {
        super(view);
        this.diamond = (ImageView) view.findViewById(R.id.diamond);
    }

    public void handleOnExpandedChanged(boolean z, boolean z2) {
        RotateAnimation rotateAnimation = z ? new RotateAnimation(0.0f, 90.0f, 1, 0.5f, 1, 0.5f) : new RotateAnimation(90.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        if (z2) {
            rotateAnimation.setDuration(500L);
        } else {
            rotateAnimation.setDuration(0L);
        }
        rotateAnimation.setFillAfter(true);
        this.diamond.startAnimation(rotateAnimation);
    }
}
