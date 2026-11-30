package hk0;

import android.media.AudioRecord;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z1 extends Lambda implements Function0 {
    public final /* synthetic */ int l = 5;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(int i, int i2, int i3, int i4) {
        super(0);
        this.p = i;
        this.q = i2;
        this.r = i3;
        this.s = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new AudioRecord(this.l, this.p, this.q, this.r, this.s);
    }
}
