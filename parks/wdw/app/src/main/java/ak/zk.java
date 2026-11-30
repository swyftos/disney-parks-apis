package ak;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class zk extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ View l;
    public final /* synthetic */ sl p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(View view, sl slVar) {
        super(1);
        this.l = view;
        this.p = slVar;
    }

    public final Object invoke(Object obj) {
        this.l.removeOnLayoutChangeListener(this.p);
        return Unit.INSTANCE;
    }
}
