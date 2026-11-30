package androidx.coroutines;

import com.baidu.mapsdkplatform.comapi.d;
import f9.c;
import j9.b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/room/k0;", "T", "Landroidx/room/s0;", "Landroidx/room/f0;", "database", "Landroidx/room/n;", "container", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lj9/b;", "lambdaFunction", "<init>", "(Landroidx/room/f0;Landroidx/room/n;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", d.a, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lkotlin/jvm/functions/Function1;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k0<T> extends s0<T> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Function1<b, T> lambdaFunction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k0(f0 f0Var, n nVar, boolean z, String[] strArr, Function1<? super b, ? extends T> function1) {
        super(f0Var, nVar, z, strArr, null);
        Intrinsics.checkNotNullParameter(f0Var, "database");
        Intrinsics.checkNotNullParameter(nVar, "container");
        Intrinsics.checkNotNullParameter(strArr, "tableNames");
        Intrinsics.checkNotNullParameter(function1, "lambdaFunction");
        this.lambdaFunction = function1;
    }

    @Override // androidx.coroutines.s0
    public Object d(Continuation<? super T> continuation) {
        return c.f(getDatabase(), true, getInTransaction(), this.lambdaFunction, continuation);
    }
}
