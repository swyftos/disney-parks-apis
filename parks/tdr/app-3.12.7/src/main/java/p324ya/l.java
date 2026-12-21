package p324ya;

import Ka.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: StartupOperationLogging.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aw\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"T", "", "operationName", "", "isRetry", "isLoggedIn", "Lkotlin/Function0;", "details", "Lkotlin/Function1;", "resultDetails", "isError", "block", "e", "(Ljava/lang/String;ZZLKa/a;LKa/l;LKa/l;LKa/a;)Ljava/lang/Object;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {
    public static final <T> T e(String operationName, final boolean z10, final boolean z11, final a<String> details, Ka.l<? super T, String> resultDetails, Ka.l<? super T, Boolean> isError, a<? extends T> block) {
        C4448t.f(operationName, "operationName");
        C4448t.f(details, "details");
        C4448t.f(resultDetails, "resultDetails");
        C4448t.f(isError, "isError");
        C4448t.f(block, "block");
        return (T) g.h(g.f60977a, "startupApiCall", operationName, new a() { // from class: ya.h
            @Override // Ka.a
            public final Object invoke() {
                return l.j(z10, z11, details);
            }
        }, resultDetails, isError, null, false, block, 96, null);
    }

    public static /* synthetic */ Object f(String str, boolean z10, boolean z11, a aVar, Ka.l lVar, Ka.l lVar2, a aVar2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            aVar = new a() { // from class: ya.i
                @Override // Ka.a
                public final Object invoke() {
                    return l.g();
                }
            };
        }
        a aVar3 = aVar;
        if ((i10 & 16) != 0) {
            lVar = new Ka.l() { // from class: ya.j
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return l.h(obj2);
                }
            };
        }
        Ka.l lVar3 = lVar;
        if ((i10 & 32) != 0) {
            lVar2 = new Ka.l() { // from class: ya.k
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(l.i(obj2));
                }
            };
        }
        return e(str, z10, z11, aVar3, lVar3, lVar2, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Object obj) {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(Object obj) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(boolean z10, boolean z11, a aVar) {
        return "trigger=" + (z10 ? "retry" : "startup") + " event=bulk_start isLoggedIn=" + z11 + " " + aVar.invoke();
    }
}
