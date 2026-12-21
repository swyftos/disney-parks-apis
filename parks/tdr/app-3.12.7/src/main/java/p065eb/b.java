package p065eb;

import Ca.i;
import Ca.j;
import Pa.f;
import Xa.AbstractC2068p0;
import Xa.K;
import java.util.concurrent.Executor;
import p039cb.C;
import p039cb.E;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Leb/b;", "LXa/p0;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "command", "Lza/G;", "execute", "(Ljava/lang/Runnable;)V", "", "parallelism", "", "name", "LXa/K;", "X0", "(ILjava/lang/String;)LXa/K;", "LCa/i;", "context", "Lkotlinx/coroutines/Runnable;", "block", "V0", "(LCa/i;Ljava/lang/Runnable;)V", "close", "toString", "()Ljava/lang/String;", "d", "LXa/K;", "default", "Z0", "()Ljava/util/concurrent/Executor;", "executor", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends AbstractC2068p0 implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f33190c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final K default = K.Y0(k.f33208b, E.e("kotlinx.coroutines.io.parallelism", f.c(64, C.a()), 0, 0, 12, null), null, 2, null);

    private b() {
    }

    @Override // Xa.K
    public void V0(i context, Runnable block) {
        default.V0(context, block);
    }

    @Override // Xa.K
    public K X0(int parallelism, String name) {
        return k.f33208b.X0(parallelism, name);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        V0(j.f1408a, command);
    }

    @Override // Xa.K
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "Dispatchers.IO";
    }

    @Override // Xa.AbstractC2068p0
    /* JADX INFO: renamed from: Z0 */
    public Executor getExecutor() {
        return this;
    }
}
