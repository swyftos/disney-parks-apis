package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class BaseCard extends CardView {
    public BaseCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View getRotationView() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View getView() {
        return this;
    }
}
