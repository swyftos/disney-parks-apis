package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.support.views.flipcard.interfaces.Flippable;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BaseCard extends CardView implements Flippable {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.views.flipcard.interfaces.Flippable
    public View getRotationView() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.views.flipcard.interfaces.Flippable
    public View getView() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCard(Context context, int layoutId) {
        super(context);
        inflate(context, layoutId, this);
    }

    public BaseCard(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public BaseCard(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
