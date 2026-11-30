package tb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0015\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R$\u0010%\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010#\"\u0004\b\u001b\u0010\u0017R\u0014\u0010&\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010#¨\u0006'"}, d2 = {"Ltb/f;", "Ltb/d;", "Ltb/i;", "strongMemoryCache", "Ltb/j;", "weakMemoryCache", "<init>", "(Ltb/i;Ltb/j;)V", "Ltb/d$b;", "key", "Ltb/d$c;", "a", "(Ltb/d$b;)Ltb/d$c;", "value", "", "f", "(Ltb/d$b;Ltb/d$c;)V", "", "g", "(Ltb/d$b;)Z", "", "size", "e", "(J)V", "clear", "()V", "Ltb/i;", "b", "Ltb/j;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "getSize", "()J", "d", "maxSize", "initialMaxSize", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nRealMemoryCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealMemoryCache.kt\ncoil3/memory/RealMemoryCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final i strongMemoryCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final j weakMemoryCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Object lock = new Object();

    public f(@NotNull i iVar, @NotNull j jVar) {
        this.strongMemoryCache = iVar;
        this.weakMemoryCache = jVar;
    }

    @Override // tb.d
    @Nullable
    public d.Value a(@NotNull d.Key key) {
        d.Value valueA;
        synchronized (this.lock) {
            try {
                valueA = this.strongMemoryCache.a(key);
                if (valueA == null) {
                    valueA = this.weakMemoryCache.a(key);
                }
                if (valueA != null && !valueA.getImage().getShareable()) {
                    g(key);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueA;
    }

    @Override // tb.d
    public void b(long j) {
        synchronized (this.lock) {
            this.strongMemoryCache.b(j);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // tb.d
    public long c() {
        long jC;
        synchronized (this.lock) {
            jC = this.strongMemoryCache.getInitialMaxSize();
        }
        return jC;
    }

    @Override // tb.d
    public void clear() {
        synchronized (this.lock) {
            this.strongMemoryCache.clear();
            this.weakMemoryCache.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // tb.d
    public long d() {
        long maxSize;
        synchronized (this.lock) {
            maxSize = this.strongMemoryCache.getMaxSize();
        }
        return maxSize;
    }

    @Override // tb.d
    public void e(long size) {
        synchronized (this.lock) {
            this.strongMemoryCache.e(size);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // tb.d
    public void f(@NotNull d.Key key, @NotNull d.Value value) {
        synchronized (this.lock) {
            long size = value.getImage().getSize();
            if (size < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + size).toString());
            }
            this.strongMemoryCache.g(key, value.getImage(), value.a(), size);
            Unit unit = Unit.INSTANCE;
        }
    }

    public boolean g(@NotNull d.Key key) {
        boolean z;
        synchronized (this.lock) {
            z = this.strongMemoryCache.f(key) || this.weakMemoryCache.f(key);
        }
        return z;
    }

    @Override // tb.d
    public long getSize() {
        long size;
        synchronized (this.lock) {
            size = this.strongMemoryCache.getSize();
        }
        return size;
    }
}
