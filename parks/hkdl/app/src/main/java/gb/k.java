package gb;

import ab.h0;
import ab.i0;
import ab.s;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.g0;
import p002wb.e0;
import p002wb.u;
import rb.Options;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lgb/k;", "Lgb/j;", "Lab/h0;", "uri", "Lrb/q;", "options", "<init>", "(Lab/h0;Lrb/q;)V", "Lgb/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lab/h0;", "b", "Lrb/q;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUriFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUriFetcher.kt\ncoil3/fetch/FileUriFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final h0 uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Options options;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lgb/k$a;", "Lgb/j$a;", "Lab/h0;", "<init>", "()V", "data", "Lrb/q;", "options", "Lab/s;", "imageLoader", "Lgb/j;", "b", "(Lab/h0;Lrb/q;Lab/s;)Lgb/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements j.a<h0> {
        @Override // gb.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(h0 data, Options options, s imageLoader) {
            if (e0.n(data)) {
                return new k(data, options);
            }
            return null;
        }
    }

    public k(h0 h0Var, Options options) {
        this.uri = h0Var;
        this.options = options;
    }

    @Override // gb.j
    public Object a(Continuation<? super i> continuation) {
        g0.a aVar = g0.b;
        String strD = i0.d(this.uri);
        if (strD == null) {
            throw new IllegalStateException("filePath == null");
        }
        g0 g0VarE = g0.a.e(aVar, strD, false, 1, (Object) null);
        return new SourceFetchResult(okio.g0.d(g0VarE, this.options.getFileSystem(), null, null, null, 28, null), u.a.a(p002wb.k.d(g0VarE)), okio.f.DISK);
    }
}
