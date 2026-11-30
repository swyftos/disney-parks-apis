package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wm extends Lambda implements Function0 {
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm(String str) {
        super(0);
        this.l = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.l + " is completed";
    }
}
