package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d2 extends Lambda implements Function0 {
    public final /* synthetic */ j4 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(j4 j4Var) {
        super(0);
        this.l = j4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Start audio encoder only, isAudioEncoderStarted: " + this.l.j;
    }
}
