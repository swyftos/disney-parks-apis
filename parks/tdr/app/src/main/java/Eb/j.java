package Eb;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ForwardingTimeout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0002\u001a\u00020\u00018\u0007@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0004¨\u0006\u001e"}, d2 = {"LEb/j;", "LEb/B;", "delegate", "<init>", "(LEb/B;)V", "j", "(LEb/B;)LEb/j;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "g", "(JLjava/util/concurrent/TimeUnit;)LEb/B;", "", "e", "()Z", "c", "()J", "deadlineNanoTime", "d", "(J)LEb/B;", "b", "()LEb/B;", "a", "Lza/G;", "f", "()V", "LEb/B;", "i", "setDelegate", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class j extends B {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private B delegate;

    public j(B delegate) {
        C1346t.f(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // Eb.B
    public B a() {
        return this.delegate.a();
    }

    @Override // Eb.B
    public B b() {
        return this.delegate.b();
    }

    @Override // Eb.B
    public long c() {
        return this.delegate.c();
    }

    @Override // Eb.B
    public B d(long deadlineNanoTime) {
        return this.delegate.d(deadlineNanoTime);
    }

    @Override // Eb.B
    /* JADX INFO: renamed from: e */
    public boolean getHasDeadline() {
        return this.delegate.getHasDeadline();
    }

    @Override // Eb.B
    public void f() throws IOException {
        this.delegate.f();
    }

    @Override // Eb.B
    public B g(long timeout, TimeUnit unit) {
        C1346t.f(unit, "unit");
        return this.delegate.g(timeout, unit);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final B getDelegate() {
        return this.delegate;
    }

    public final j j(B delegate) {
        C1346t.f(delegate, "delegate");
        this.delegate = delegate;
        return this;
    }
}
