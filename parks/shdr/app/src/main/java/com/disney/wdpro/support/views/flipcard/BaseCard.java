package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.support.views.flipcard.interfaces.Flippable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class BaseCard extends CardView implements Flippable {
    public BaseCard(Context context, int i) {
        super(context);
        View.inflate(context, i, this);
    }

    public BaseCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.disney.wdpro.support.views.flipcard.interfaces.Flippable
    public View getRotationView() {
        return this;
    }

    @Override // com.disney.wdpro.support.views.flipcard.interfaces.Flippable
    public View getView() {
        return this;
    }
}
