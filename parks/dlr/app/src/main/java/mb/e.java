package mb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.g0;
import okio.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0003\u001a\u0011\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lmb/e;", "Lmb/a;", "", "maxSize", "Lokio/g0;", "directory", "Lokio/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "cleanupCoroutineContext", "<init>", "(JLokio/g0;Lokio/k;Lkotlin/coroutines/CoroutineContext;)V", "", "e", "(Ljava/lang/String;)Ljava/lang/String;", "key", "Lmb/a$c;", "b", "(Ljava/lang/String;)Lmb/a$c;", "Lmb/a$b;", "a", "(Ljava/lang/String;)Lmb/a$b;", "J", "d", "()J", "Lokio/g0;", "c", "()Lokio/g0;", "Lokio/k;", "getFileSystem", "()Lokio/k;", "Lmb/c;", "Lmb/c;", "cache", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final g0 directory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final k fileSystem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final mb.c cache;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lmb/e$b;", "Lmb/a$b;", "Lmb/c$b;", "Lmb/c;", "editor", "<init>", "(Lmb/c$b;)V", "Lmb/e$c;", "b", "()Lmb/e$c;", "", "abort", "()V", "a", "Lmb/c$b;", "Lokio/g0;", "getMetadata", "()Lokio/g0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    private static final class b implements a.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final mb.c.b editor;

        public b(@NotNull mb.c.b bVar) {
            this.editor = bVar;
        }

        @Override // mb.a.b
        public void abort() {
            this.editor.a();
        }

        @Override // mb.a.b
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            mb.c.d dVarC = this.editor.c();
            if (dVarC != null) {
                return new c(dVarC);
            }
            return null;
        }

        @Override // mb.a.b
        @NotNull
        public g0 getData() {
            return this.editor.f(1);
        }

        @Override // mb.a.b
        @NotNull
        public g0 getMetadata() {
            return this.editor.f(0);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lmb/e$c;", "Lmb/a$c;", "Lmb/c$d;", "Lmb/c;", "snapshot", "<init>", "(Lmb/c$d;)V", "", "close", "()V", "Lmb/e$b;", "b", "()Lmb/e$b;", "a", "Lmb/c$d;", "Lokio/g0;", "getMetadata", "()Lokio/g0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealSnapshot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    private static final class c implements a.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final mb.c.d snapshot;

        public c(@NotNull mb.c.d dVar) {
            this.snapshot = dVar;
        }

        @Override // mb.a.c
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b N1() {
            mb.c.b bVarB = this.snapshot.b();
            if (bVarB != null) {
                return new b(bVarB);
            }
            return null;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.snapshot.close();
        }

        @Override // mb.a.c
        @NotNull
        public g0 getData() {
            return this.snapshot.c(1);
        }

        @Override // mb.a.c
        @NotNull
        public g0 getMetadata() {
            return this.snapshot.c(0);
        }
    }

    public e(long j, @NotNull g0 g0Var, @NotNull k kVar, @NotNull CoroutineContext coroutineContext) {
        this.maxSize = j;
        this.directory = g0Var;
        this.fileSystem = kVar;
        this.cache = new mb.c(getFileSystem(), getDirectory(), coroutineContext, getMaxSize(), 3, 2);
    }

    private final String e(String str) {
        return okio.g.d.d(str).F().o();
    }

    @Override // mb.a
    @Nullable
    public a.b a(@NotNull String key) {
        mb.c.b bVarC0 = this.cache.c0(e(key));
        if (bVarC0 != null) {
            return new b(bVarC0);
        }
        return null;
    }

    @Override // mb.a
    @Nullable
    public a.c b(@NotNull String key) {
        mb.c.d dVarD0 = this.cache.d0(e(key));
        if (dVarD0 != null) {
            return new c(dVarD0);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public g0 getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // mb.a
    @NotNull
    public k getFileSystem() {
        return this.fileSystem;
    }
}
