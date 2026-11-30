package com.disney.wdpro.dine.util;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.dine.ui.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/util/FadeTransitionAnimation;", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FadeTransitionAnimation extends NavigationEntry.b {
    /* JADX WARN: Illegal instructions before constructor call */
    public FadeTransitionAnimation() {
        int i = R.anim.dine_fade_in;
        int i2 = R.anim.dine_fade_out;
        super(i, i2, i, i2);
    }
}
