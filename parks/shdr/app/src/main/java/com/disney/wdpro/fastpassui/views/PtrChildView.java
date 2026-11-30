package com.disney.wdpro.fastpassui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.disney.wdpro.fastpassui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PtrChildView extends RelativeLayout {
    public PtrChildView(Context context) {
        super(context);
    }

    public PtrChildView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PtrChildView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return findViewById(R.id.scrollable_child).canScrollVertically(i);
    }
}
