package kotlin;

import Ca.e;
import java.util.Arrays;
import kotlin.c;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.r;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lbb/a;", "Lbb/c;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "g", "()Lbb/c;", "", "size", "", "h", "(I)[Lbb/c;", "f", "slot", "Lza/G;", "i", "(Lbb/c;)V", "value", "a", "[Lbb/c;", "k", "()[Lbb/c;", "slots", "b", "I", "j", "()I", "nCollectors", "c", "nextIndex", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class a<S extends c<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private S[] slots;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int nCollectors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int nextIndex;

    protected final S f() {
        S s;
        synchronized (this) {
            try {
                S[] sArr = this.slots;
                if (sArr == null) {
                    sArr = (S[]) h(2);
                    this.slots = sArr;
                } else if (this.nCollectors >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    C1346t.e(objArrCopyOf, "copyOf(...)");
                    this.slots = (S[]) ((c[]) objArrCopyOf);
                    sArr = (S[]) ((c[]) objArrCopyOf);
                }
                int i = this.nextIndex;
                do {
                    s = sArr[i];
                    if (s == null) {
                        s = (S) g();
                        sArr[i] = s;
                    }
                    i++;
                    if (i >= sArr.length) {
                        i = 0;
                    }
                    C1346t.d(s, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s.a(this));
                this.nextIndex = i;
                this.nCollectors++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s;
    }

    protected abstract S g();

    protected abstract S[] h(int size);

    protected final void i(S slot) {
        int i;
        e<G>[] eVarArrB;
        synchronized (this) {
            try {
                int i2 = this.nCollectors - 1;
                this.nCollectors = i2;
                if (i2 == 0) {
                    this.nextIndex = 0;
                }
                C1346t.d(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = slot.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (e<G> eVar : eVarArrB) {
            if (eVar != null) {
                r.Companion companion = r.INSTANCE;
                eVar.resumeWith(r.b(G.a));
            }
        }
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    protected final int getNCollectors() {
        return this.nCollectors;
    }

    protected final S[] k() {
        return this.slots;
    }
}
