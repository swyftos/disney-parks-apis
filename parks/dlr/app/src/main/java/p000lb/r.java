package p000lb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.a0;
import okio.e0;
import okio.g0;
import okio.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010-\u001a\u00060)j\u0002`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Llb/r;", "Llb/s;", "Lokio/g0;", "file", "Lokio/k;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Llb/s$a;", "metadata", "<init>", "(Lokio/g0;Lokio/k;Ljava/lang/String;Ljava/lang/AutoCloseable;Llb/s$a;)V", "", "b", "()V", "Lokio/BufferedSource;", "source", "()Lokio/BufferedSource;", "n", "()Lokio/g0;", "s0", "close", "a", "Lokio/g0;", "getFile$coil_core_release", "Lokio/k;", "getFileSystem", "()Lokio/k;", "c", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "d", "Ljava/lang/AutoCloseable;", "e", "Llb/s$a;", "getMetadata", "()Llb/s$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "f", "Ljava/lang/Object;", "lock", "", "g", "Z", "isClosed", "h", "Lokio/BufferedSource;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSource.kt\ncoil3/decode/FileImageSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
public final class r implements s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g0 file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final k fileSystem;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String diskCacheKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final AutoCloseable closeable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final s.a metadata;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Object lock = new Object();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private BufferedSource source;

    public r(@NotNull g0 g0Var, @NotNull k kVar, @Nullable String str, @Nullable AutoCloseable autoCloseable, @Nullable s.a aVar) {
        this.file = g0Var;
        this.fileSystem = kVar;
        this.diskCacheKey = str;
        this.closeable = autoCloseable;
        this.metadata = aVar;
    }

    private final void b() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                this.isClosed = true;
                BufferedSource bufferedSource = this.source;
                if (bufferedSource != null) {
                    e0.h(bufferedSource);
                }
                AutoCloseable autoCloseable = this.closeable;
                if (autoCloseable != null) {
                    e0.i(autoCloseable);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000lb.s
    @NotNull
    public k getFileSystem() {
        return this.fileSystem;
    }

    @Override // p000lb.s
    @Nullable
    public s.a getMetadata() {
        return this.metadata;
    }

    @NotNull
    public g0 n() {
        g0 g0Var;
        synchronized (this.lock) {
            b();
            g0Var = this.file;
        }
        return g0Var;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @Override // p000lb.s
    @NotNull
    public g0 s0() {
        return n();
    }

    @Override // p000lb.s
    @NotNull
    public BufferedSource source() {
        synchronized (this.lock) {
            b();
            BufferedSource bufferedSource = this.source;
            if (bufferedSource != null) {
                return bufferedSource;
            }
            BufferedSource bufferedSourceC = a0.c(getFileSystem().source(this.file));
            this.source = bufferedSourceC;
            return bufferedSourceC;
        }
    }
}
