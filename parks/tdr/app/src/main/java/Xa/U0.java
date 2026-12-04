package Xa;

import kotlinx.coroutines.TimeoutCancellationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\r\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\u0000*\u00028\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"T", "", "timeMillis", "Lkotlin/Function2;", "LXa/J;", "LCa/e;", "", "block", "c", "(JLKa/p;LCa/e;)Ljava/lang/Object;", "U", "LXa/T0;", "coroutine", "b", "(LXa/T0;LKa/p;)Ljava/lang/Object;", "time", "LXa/T;", "delay", "LXa/w0;", "Lkotlinx/coroutines/TimeoutCancellationException;", "a", "(JLXa/T;LXa/w0;)Lkotlinx/coroutines/TimeoutCancellationException;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class U0 {
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    public static final TimeoutCancellationException a(long j, T t, InterfaceC0568w0 interfaceC0568w0) {
        String strY;
        V v = t instanceof V ? (V) t : null;
        if (v != null) {
            Va.a.Companion companion = Va.a.INSTANCE;
            strY = v.Y(Va.c.s(j, Va.d.MILLISECONDS));
            if (strY == null) {
                strY = "Timed out waiting for " + j + " ms";
            }
        } else {
            strY = "Timed out waiting for " + j + " ms";
        }
        return new TimeoutCancellationException(strY, interfaceC0568w0);
    }

    private static final <U, T extends U> Object b(T0<U, ? super T> t0, Ka.p<? super J, ? super Ca.e<? super T>, ? extends Object> pVar) {
        C0572y0.f(t0, U.b(t0.uCont.getContext()).j0(t0.time, t0, t0.getContext()));
        return p010db.b.c(t0, t0, pVar);
    }

    public static final <T> Object c(long j, Ka.p<? super J, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        if (j <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objB = b(new T0(j, eVar), pVar);
        if (objB == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objB;
    }
}
