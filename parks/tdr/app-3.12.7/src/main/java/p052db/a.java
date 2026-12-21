package p052db;

import Ca.e;
import Da.b;
import Ka.p;
import kotlinx.coroutines.DispatchException;
import p039cb.C2485h;
import p144kotlin.Metadata;
import p337za.G;
import p337za.r;
import p337za.s;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"R", "T", "Lkotlin/Function2;", "LCa/e;", "", "receiver", "completion", "Lza/G;", "c", "(LKa/p;Ljava/lang/Object;LCa/e;)V", "fatalCompletion", "b", "(LCa/e;LCa/e;)V", "", "e", "a", "(LCa/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final void a(e<?> eVar, Throwable th) throws Throwable {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getCause();
        }
        r.Companion companion = r.INSTANCE;
        eVar.resumeWith(r.b(s.a(th)));
        throw th;
    }

    public static final void b(e<? super G> eVar, e<?> eVar2) throws Throwable {
        try {
            e eVarC = b.c(eVar);
            r.Companion companion = r.INSTANCE;
            C2485h.b(eVarC, r.b(G.f62060a));
        } catch (Throwable th) {
            a(eVar2, th);
        }
    }

    public static final <R, T> void c(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> eVar) {
        try {
            e eVarC = b.c(b.a(pVar, r10, eVar));
            r.Companion companion = r.INSTANCE;
            C2485h.b(eVarC, r.b(G.f62060a));
        } catch (Throwable th) {
            a(eVar, th);
        }
    }
}
