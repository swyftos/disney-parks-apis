package com.disney.wdpro.support.views.flipcard;

import android.content.Context;
import android.view.View;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class BaseCard extends CardView implements d80.a {
    /* JADX WARN: Multi-variable type inference failed */
    public BaseCard(Context context, int i) {
        super(context);
        View.inflate(context, i, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d80.a
    public View getRotationView() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d80.a
    public View getView() {
        return this;
    }
}
