package ak;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes13.dex */
public final class ce extends Lambda implements Function2<View, q8, Unit> {
    public final /* synthetic */ k7.e l;
    public final /* synthetic */ Ref.ObjectRef<q8> p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(k7.e eVar, Ref.ObjectRef<q8> objectRef) {
        super(2);
        this.l = eVar;
        this.p = objectRef;
    }

    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        q8 q8Var = (q8) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(q8Var, "json");
        if (Intrinsics.areEqual(view.getParent(), this.l.f.a())) {
            this.p.element = q8Var;
        }
        return Unit.INSTANCE;
    }
}
