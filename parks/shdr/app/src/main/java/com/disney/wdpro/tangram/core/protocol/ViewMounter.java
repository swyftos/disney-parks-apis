package com.disney.wdpro.tangram.core.protocol;

import android.view.View;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u00032\u00020\u0004J\u001d\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\tJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram/core/protocol/ViewMounter;", NBSSpanMetricUnit.Byte, "V", "Landroid/view/View;", "", "mountView", "", "data", "view", "(Ljava/lang/Object;Landroid/view/View;)V", "unmountView", "viewAttachedFromWindow", "viewDetachedFromWindow", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ViewMounter<B, V extends View> {
    void mountView(B data, V view);

    void unmountView(B data, V view);

    void viewAttachedFromWindow(B data, V view);

    void viewDetachedFromWindow(B data, V view);
}
