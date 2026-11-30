package yj;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class zk extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ View a;
    public final /* synthetic */ sl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(View view, sl slVar) {
        super(1);
        this.a = view;
        this.b = slVar;
    }

    public final Object invoke(Object obj) {
        this.a.removeOnLayoutChangeListener(this.b);
        return Unit.INSTANCE;
    }
}
