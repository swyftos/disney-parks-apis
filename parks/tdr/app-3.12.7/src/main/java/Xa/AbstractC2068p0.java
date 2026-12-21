package Xa;

import java.io.Closeable;
import java.util.concurrent.Executor;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: renamed from: Xa.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u000b2\u00020\u00012\u00020\u00022\u00060\u0003j\u0002`\u0004:\u0001\fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"LXa/p0;", "LXa/K;", "Ljava/io/Closeable;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "Ljava/util/concurrent/Executor;", "Z0", "()Ljava/util/concurrent/Executor;", "executor", "b", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC2068p0 extends K implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Xa.p0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Executors.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LXa/p0$a;", "LCa/b;", "LXa/K;", "LXa/p0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion extends Ca.b<K, AbstractC2068p0> {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AbstractC2068p0 d(Ca.i.b bVar) {
            if (bVar instanceof AbstractC2068p0) {
                return (AbstractC2068p0) bVar;
            }
            return null;
        }

        private Companion() {
            super(K.INSTANCE, new Ka.l() { // from class: Xa.o0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return AbstractC2068p0.Companion.d((Ca.i.b) obj);
                }
            });
        }
    }

    public abstract Executor Z0();
}
