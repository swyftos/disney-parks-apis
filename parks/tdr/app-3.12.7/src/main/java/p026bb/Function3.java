package p026bb;

import Ka.q;
import p012ab.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.V;
import p337za.G;

/* JADX INFO: renamed from: bb.o, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/Function3;", "Lab/e;", "", "LCa/e;", "Lza/G;", "a", "LKa/q;", "getEmitFun$annotations", "()V", "emitFun", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<e<Object>, Object, Ca.e<? super G>, Object> f22893a;

    /* JADX INFO: renamed from: bb.o$a */
    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class a extends C4446q implements q<e<? super Object>, Object, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22894a = new a();

        a() {
            super(3, e.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // Ka.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e<Object> eVar, Object obj, Ca.e<? super G> eVar2) {
            return eVar.emit(obj, eVar2);
        }
    }

    static {
        a aVar = a.f22894a;
        C4448t.d(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f22893a = (q) V.f(aVar, 3);
    }
}
