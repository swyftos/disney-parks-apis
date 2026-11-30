package yj;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nGestureTargetResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/actioneventfactory/GestureTargetResolverChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class gm implements vl {
    public final List<vl> a;

    public gm(vl... vlVarArr) {
        Intrinsics.checkNotNullParameter(vlVarArr, "resolvers");
        this.a = ArraysKt.toList(vlVarArr);
    }

    @Override // yj.vl
    public final dl a(vl.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "request");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            dl dlVarA = ((vl) it.next()).a(aVar);
            if (dlVarA != null) {
                return dlVarA;
            }
        }
        return null;
    }
}
