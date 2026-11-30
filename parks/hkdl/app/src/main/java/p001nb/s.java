package p001nb;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.a0;
import okio.f;
import okio.g0;
import okio.k;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006 "}, d2 = {"Lnb/s;", "Lnb/r;", "Lokio/BufferedSource;", "source", "f", "(Lokio/BufferedSource;)Lokio/BufferedSource;", "Lokio/f;", "sink", "", "s", "(Lokio/BufferedSource;Lokio/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/k;", "fileSystem", "Lokio/g0;", "path", "y", "(Lokio/BufferedSource;Lokio/k;Lokio/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lokio/BufferedSource;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lokio/BufferedSource;", "coil-network-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nNetworkClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkClient.kt\ncoil3/network/SourceResponseBody\n+ 2 FileSystem.kt\nokio/FileSystem\n+ 3 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,163:1\n84#2:164\n191#2:165\n95#2:166\n96#2:171\n58#3,4:167\n66#3,10:172\n62#3,18:182\n*S KotlinDebug\n*F\n+ 1 NetworkClient.kt\ncoil3/network/SourceResponseBody\n*L\n154#1:164\n154#1:165\n154#1:166\n154#1:171\n154#1:167,4\n154#1:172,10\n154#1:182,18\n*E\n"})
final class s implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BufferedSource source;

    private /* synthetic */ s(BufferedSource bufferedSource) {
        this.source = bufferedSource;
    }

    public static final /* synthetic */ s a(BufferedSource bufferedSource) {
        return new s(bufferedSource);
    }

    public static void b(BufferedSource bufferedSource) {
        bufferedSource.close();
    }

    public static BufferedSource f(BufferedSource bufferedSource) {
        return bufferedSource;
    }

    public static boolean i(BufferedSource bufferedSource, Object obj) {
        return (obj instanceof s) && Intrinsics.areEqual(bufferedSource, ((s) obj).getSource());
    }

    public static int k(BufferedSource bufferedSource) {
        return bufferedSource.hashCode();
    }

    public static String l(BufferedSource bufferedSource) {
        return "SourceResponseBody(source=" + bufferedSource + ')';
    }

    public static Object s(BufferedSource bufferedSource, f fVar, Continuation<? super Unit> continuation) {
        bufferedSource.v0(fVar);
        return Unit.INSTANCE;
    }

    public static Object y(BufferedSource bufferedSource, k kVar, g0 g0Var, Continuation<? super Unit> continuation) throws Throwable {
        f fVarB = a0.b(kVar.sink(g0Var, false));
        try {
            Boxing.boxLong(bufferedSource.v0(fVarB));
            if (fVarB != null) {
                try {
                    fVarB.close();
                } catch (Throwable th) {
                    th = th;
                }
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
            if (fVarB != null) {
                try {
                    fVarB.close();
                } catch (Throwable th3) {
                    ExceptionsKt.addSuppressed(th, th3);
                }
            }
        }
        if (th == null) {
            return Unit.INSTANCE;
        }
        throw th;
    }

    @Override // p001nb.r
    public Object K1(k kVar, g0 g0Var, Continuation<? super Unit> continuation) {
        return y(this.source, kVar, g0Var, continuation);
    }

    @Override // p001nb.r
    public Object c(f fVar, Continuation<? super Unit> continuation) {
        return s(this.source, fVar, continuation);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        b(this.source);
    }

    public boolean equals(Object other) {
        return i(this.source, other);
    }

    public int hashCode() {
        return k(this.source);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final /* synthetic */ BufferedSource getSource() {
        return this.source;
    }

    public String toString() {
        return l(this.source);
    }
}
