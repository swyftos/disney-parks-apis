package Xa;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "LXa/x;", "Lza/r;", "result", "", "c", "(LXa/x;Ljava/lang/Object;)Z", "LXa/y0;", "parent", "a", "(LXa/y0;)LXa/x;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2086z {
    public static final <T> InterfaceC2082x<T> a(InterfaceC2085y0 interfaceC2085y0) {
        return new C2084y(interfaceC2085y0);
    }

    public static /* synthetic */ InterfaceC2082x b(InterfaceC2085y0 interfaceC2085y0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC2085y0 = null;
        }
        return a(interfaceC2085y0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean c(InterfaceC2082x<T> interfaceC2082x, Object obj) {
        Throwable thE = p337za.r.e(obj);
        return thE == null ? interfaceC2082x.X(obj) : interfaceC2082x.W(thE);
    }
}
