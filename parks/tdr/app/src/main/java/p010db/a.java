package p010db;

import Ca.e;
import Da.b;
import Ka.p;
import kotlinx.coroutines.DispatchException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0656h;
import p032kotlin.Metadata;
import p079za.G;
import p079za.r;
import p079za.s;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"R", "T", "Lkotlin/Function2;", "LCa/e;", "", "receiver", "completion", "Lza/G;", "c", "(LKa/p;Ljava/lang/Object;LCa/e;)V", "fatalCompletion", "b", "(LCa/e;LCa/e;)V", "", "e", "a", "(LCa/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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
            C0656h.b(eVarC, r.b(G.a));
        } catch (Throwable th) {
            a(eVar2, th);
        }
    }

    public static final <R, T> void c(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r, e<? super T> eVar) {
        try {
            e eVarC = b.c(b.a(pVar, r, eVar));
            r.Companion companion = r.INSTANCE;
            C0656h.b(eVarC, r.b(G.a));
        } catch (Throwable th) {
            a(eVar, th);
        }
    }
}
