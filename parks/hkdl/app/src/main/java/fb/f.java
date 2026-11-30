package fb;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.g0;
import okio.k;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0003\u001d\u0011\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#¨\u0006%"}, d2 = {"Lfb/f;", "Lfb/a;", "", "maxSize", "Lokio/g0;", "directory", "Lokio/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "cleanupCoroutineContext", "<init>", "(JLokio/g0;Lokio/k;Lkotlin/coroutines/CoroutineContext;)V", "", "e", "(Ljava/lang/String;)Ljava/lang/String;", "key", "Lfb/a$c;", "b", "(Ljava/lang/String;)Lfb/a$c;", "Lfb/a$b;", "a", "(Ljava/lang/String;)Lfb/a$b;", "", "remove", "(Ljava/lang/String;)Z", "J", "d", "()J", "Lokio/g0;", "c", "()Lokio/g0;", "Lokio/k;", "getFileSystem", "()Lokio/k;", "Lfb/d;", "Lfb/d;", "cache", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final g0 directory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k fileSystem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final d cache;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lfb/f$b;", "Lfb/a$b;", "Lfb/d$b;", "Lfb/d;", "editor", "<init>", "(Lfb/d$b;)V", "Lfb/f$c;", "b", "()Lfb/f$c;", "", "abort", "()V", "a", "Lfb/d$b;", "Lokio/g0;", "getMetadata", "()Lokio/g0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    private static final class b implements a.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final d.b editor;

        public b(d.b bVar) {
            this.editor = bVar;
        }

        @Override // fb.a.b
        public void abort() {
            this.editor.a();
        }

        @Override // fb.a.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            d.C0042d c0042dC = this.editor.c();
            if (c0042dC != null) {
                return new c(c0042dC);
            }
            return null;
        }

        @Override // fb.a.b
        public g0 getData() {
            return this.editor.f(1);
        }

        @Override // fb.a.b
        public g0 getMetadata() {
            return this.editor.f(0);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Lfb/f$c;", "Lfb/a$c;", "Lfb/d$d;", "Lfb/d;", "snapshot", "<init>", "(Lfb/d$d;)V", "", "close", "()V", "Lfb/f$b;", "a", "()Lfb/f$b;", "Lfb/d$d;", "Lokio/g0;", "getMetadata", "()Lokio/g0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealSnapshot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    private static final class c implements a.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final d.C0042d snapshot;

        public c(d.C0042d c0042d) {
            this.snapshot = c0042d;
        }

        @Override // fb.a.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b Q1() {
            d.b bVarA = this.snapshot.a();
            if (bVarA != null) {
                return new b(bVarA);
            }
            return null;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.snapshot.close();
        }

        @Override // fb.a.c
        public g0 getData() {
            return this.snapshot.b(1);
        }

        @Override // fb.a.c
        public g0 getMetadata() {
            return this.snapshot.b(0);
        }
    }

    public f(long j, g0 g0Var, k kVar, CoroutineContext coroutineContext) {
        this.maxSize = j;
        this.directory = g0Var;
        this.fileSystem = kVar;
        this.cache = new d(getFileSystem(), getDirectory(), coroutineContext, getMaxSize(), 3, 2);
    }

    private final String e(String str) {
        return okio.g.d.d(str).E().o();
    }

    @Override // fb.a
    public a.b a(String key) {
        d.b bVarX = this.cache.X(e(key));
        if (bVarX != null) {
            return new b(bVarX);
        }
        return null;
    }

    @Override // fb.a
    public a.c b(String key) {
        d.C0042d c0042dY = this.cache.Y(e(key));
        if (c0042dY != null) {
            return new c(c0042dY);
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public g0 getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // fb.a
    public k getFileSystem() {
        return this.fileSystem;
    }

    @Override // fb.a
    public boolean remove(String key) {
        return this.cache.q0(e(key));
    }
}
