package dc;

import Tb.c;
import Xb.d;
import p144kotlin.Metadata;
import p144kotlin.TypeCastException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: observables.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "T", "LTb/c;", "a", "(LTb/c;)LTb/c;", "rxkotlin-compileKotlin"}, k = 2, mv = {1, 4, 0})
public final class a {

    /* JADX INFO: renamed from: dc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: observables.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00012\b\u0010\u0000\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"it", "", "b", "(Ljava/lang/Object;)Z"}, k = 3, mv = {1, 4, 0})
    static final class C0324a<T, R> implements d<? super T, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0324a f32964a = new C0324a();

        C0324a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Xb.d
        public /* bridge */ /* synthetic */ Boolean a(Object obj) {
            return Boolean.valueOf(b(obj));
        }

        public final boolean b(T t10) {
            return t10 != null;
        }
    }

    public static final <T> c<T> a(c<T> receiver) {
        C4448t.g(receiver, "$receiver");
        c<T> cVarK = receiver.k(C0324a.f32964a);
        if (cVarK != null) {
            return cVarK;
        }
        throw new TypeCastException("null cannot be cast to non-null type rx.Observable<T>");
    }
}
