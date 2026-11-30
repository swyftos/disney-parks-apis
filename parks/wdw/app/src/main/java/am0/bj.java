package am0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes31.dex */
public final class bj extends Lambda implements Function0 {
    public final /* synthetic */ zn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(zn znVar) {
        super(0);
        this.l = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Audio recording is stopped, totalBytesSent: " + this.l.j;
    }
}
