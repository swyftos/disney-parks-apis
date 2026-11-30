package ak;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class bk extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ View l;
    public final /* synthetic */ lk p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(View view, lk lkVar) {
        super(1);
        this.l = view;
        this.p = lkVar;
    }

    public final Object invoke(Object obj) {
        this.l.removeCallbacks(this.p);
        return Unit.INSTANCE;
    }
}
