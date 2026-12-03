package Za;

import Xa.AbstractC0524a;
import Xa.B0;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0096\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"LZa/h;", "E", "LXa/a;", "Lza/G;", "LZa/g;", "LCa/i;", "parentContext", "_channel", "", "initParentJob", "active", "<init>", "(LCa/i;LZa/g;ZZ)V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "c", "(Ljava/util/concurrent/CancellationException;)V", "", "x", "(Ljava/lang/Throwable;)V", "element", "b", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "LZa/k;", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "l", "(Ljava/lang/Throwable;)Z", "i", "(LCa/e;)Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "LZa/i;", "iterator", "()LZa/i;", "d", "LZa/g;", "P0", "()LZa/g;", "n", "()Z", "isClosedForSend", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class h<E> extends AbstractC0524a<G> implements g<E> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final g<E> _channel;

    public h(Ca.i iVar, g<E> gVar, boolean z, boolean z2) {
        super(iVar, z, z2);
        this._channel = gVar;
    }

    protected final g<E> P0() {
        return this._channel;
    }

    @Override // Za.v
    public Object b(E e, Ca.e<? super G> eVar) {
        return this._channel.b(e, eVar);
    }

    @Override // Xa.B0, Xa.InterfaceC0568w0
    public final void c(CancellationException cause) {
        if (d0()) {
            return;
        }
        if (cause == null) {
            cause = new JobCancellationException(A(), null, this);
        }
        x(cause);
    }

    @Override // Za.v
    public Object f(E element) {
        return this._channel.f(element);
    }

    @Override // Za.u
    public Object i(Ca.e<? super E> eVar) {
        return this._channel.i(eVar);
    }

    @Override // Za.u
    public i<E> iterator() {
        return this._channel.iterator();
    }

    @Override // Za.u
    public Object j() {
        return this._channel.j();
    }

    @Override // Za.v
    public boolean l(Throwable cause) {
        return this._channel.l(cause);
    }

    @Override // Za.v
    public boolean n() {
        return this._channel.n();
    }

    @Override // Xa.B0
    public void x(Throwable cause) {
        CancellationException cancellationExceptionZ0 = B0.z0(this, cause, null, 1, null);
        this._channel.c(cancellationExceptionZ0);
        v(cancellationExceptionZ0);
    }
}
