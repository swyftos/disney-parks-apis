package p000lb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.a0;
import okio.e0;
import okio.g0;
import okio.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u00060\u0019j\u0002`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Llb/v;", "Llb/s;", "Lokio/BufferedSource;", "source", "Lokio/k;", "fileSystem", "Llb/s$a;", "metadata", "<init>", "(Lokio/BufferedSource;Lokio/k;Llb/s$a;)V", "", "b", "()V", "()Lokio/BufferedSource;", "Lokio/g0;", "s0", "()Lokio/g0;", "close", "a", "Lokio/k;", "getFileSystem", "()Lokio/k;", "Llb/s$a;", "getMetadata", "()Llb/s$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "", "d", "Z", "isClosed", "e", "Lokio/BufferedSource;", "f", "Lokio/g0;", "file", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSource.kt\ncoil3/decode/SourceImageSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FileSystem.kt\nokio/FileSystem\n+ 4 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,188:1\n1#2:189\n84#3:190\n191#3:191\n95#3:192\n96#3:197\n58#4,4:193\n66#4,10:198\n62#4,18:208\n*S KotlinDebug\n*F\n+ 1 ImageSource.kt\ncoil3/decode/SourceImageSource\n*L\n166#1:190\n166#1:191\n166#1:192\n166#1:197\n166#1:193,4\n166#1:198,10\n166#1:208,18\n*E\n"})
public final class v implements s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final k fileSystem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final s.a metadata;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private BufferedSource source;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private g0 file;

    public v(@NotNull BufferedSource bufferedSource, @NotNull k kVar, @Nullable s.a aVar) {
        this.fileSystem = kVar;
        this.metadata = aVar;
        this.source = bufferedSource;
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
                g0 g0Var = this.file;
                if (g0Var != null) {
                    getFileSystem().delete(g0Var);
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

    @Override // p000lb.s
    @Nullable
    public g0 s0() {
        g0 g0Var;
        synchronized (this.lock) {
            b();
            g0Var = this.file;
        }
        return g0Var;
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
            k fileSystem = getFileSystem();
            g0 g0Var = this.file;
            Intrinsics.checkNotNull(g0Var);
            BufferedSource bufferedSourceC = a0.c(fileSystem.source(g0Var));
            this.source = bufferedSourceC;
            return bufferedSourceC;
        }
    }
}
