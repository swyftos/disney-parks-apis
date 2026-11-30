package ar;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eJ\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lar/d;", "Landroidx/lifecycle/r1;", "Lkotlin/Function0;", "", "block", "H", "(Lkotlin/jvm/functions/Function0;)V", "", "requestCode", "resultCode", "G", "(II)V", "F", "()V", "I", "idleTimeLimit", "K", "(I)V", "Laq/a;", "Lar/b;", "state", "Laq/a;", "", "maxIdleDuration", "J", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends r1 {
    private long maxIdleDuration;
    private final aq.a<b> state;
    public static final int $stable = 8;
    private static final long MAX_IDLE_DURATION_IN_MILLIS = x.B(15);

    private final void H(Function0<Unit> block) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(d dVar) {
        dVar.state.setValue(b.a.INSTANCE);
        return Unit.INSTANCE;
    }

    public final void F() {
        throw null;
    }

    public final void G(int requestCode, int resultCode) {
        if (requestCode == 3000 && resultCode == -1) {
            throw null;
        }
    }

    public final void I() {
        H(new Function0() { // from class: ar.c
            public final Object invoke() {
                return d.J(this.a);
            }
        });
    }

    public final void K(int idleTimeLimit) {
        this.maxIdleDuration = x.B(idleTimeLimit);
    }

    public final m0<b> getStateLiveData() {
        return this.state;
    }
}
