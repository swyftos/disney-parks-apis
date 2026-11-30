package mb;

import apptentive.com.android.feedback.Apptentive;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import okio.BufferedSource;
import okio.a0;
import okio.e0;
import okio.g0;
import okio.k;
import okio.m;
import okio.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\b\u0005*\u0001b\b\u0000\u0018\u0000 e2\u00060\u0001j\u0002`\u0002:\u0004<8:6B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J#\u0010 \u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001cR\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001e2\n\u0010%\u001a\u00060$R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\u001e\u00101\u001a\b\u0018\u000100R\u00020\u00002\u0006\u0010-\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0018\u00010\u001cR\u00020\u00002\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010>\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107R\u0014\u0010@\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00107R\u0014\u0010B\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00107R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060$R\u00020\u00000C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010O\u001a\u00060Kj\u0002`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00109R\u0016\u0010S\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010;R\u0018\u0010V\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010]\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010XR\u0016\u0010_\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010XR\u0016\u0010a\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010XR\u0014\u0010\u0004\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lmb/c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lokio/k;", "fileSystem", "Lokio/g0;", "directory", "Lkotlin/coroutines/CoroutineContext;", "cleanupCoroutineContext", "", "maxSize", "", "appVersion", "valueCount", "<init>", "(Lokio/k;Lokio/g0;Lkotlin/coroutines/CoroutineContext;JII)V", "", "v0", "()V", "Lokio/f;", "o0", "()Lokio/f;", "", "line", "z0", "(Ljava/lang/String;)V", "r0", "P0", "Lmb/c$b;", "editor", "", "success", "Y", "(Lmb/c$b;Z)V", "k0", "()Z", "Lmb/c$c;", "entry", "A0", "(Lmb/c$c;)Z", "W", "K0", "J0", "b0", "n0", "key", "N0", "j0", "Lmb/c$d;", "d0", "(Ljava/lang/String;)Lmb/c$d;", "c0", "(Ljava/lang/String;)Lmb/c$b;", "close", "a", "Lokio/g0;", "b", "J", "c", "I", "d", "e", "journalFile", "f", "journalFileTmp", "g", "journalFileBackup", "", "h", "Ljava/util/Map;", "lruEntries", "Lkotlinx/coroutines/p0;", "i", "Lkotlinx/coroutines/p0;", "cleanupScope", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "j", "Ljava/lang/Object;", "lock", "k", "size", "l", "operationsSinceRewrite", "m", "Lokio/f;", "journalWriter", "n", "Z", "hasJournalErrors", "o", "initialized", "p", "closed", "q", "mostRecentTrimFailed", "r", "mostRecentRebuildFailed", "mb/c$e", "s", "Lmb/c$e;", "t", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 FileSystem.kt\nokio/FileSystem\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,869:1\n1#2:870\n72#3:871\n58#3,4:873\n66#3,10:878\n62#3,3:888\n77#3,3:891\n58#3,4:904\n66#3,10:909\n62#3,18:919\n73#4:872\n74#4:877\n84#4:901\n191#4:902\n95#4:903\n96#4:908\n382#5,7:894\n37#6:937\n36#6,3:938\n37#6:941\n36#6,3:942\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache\n*L\n212#1:871\n212#1:873,4\n212#1:878,10\n212#1:888,3\n212#1:891,3\n324#1:904,4\n324#1:909,10\n324#1:919,18\n212#1:872\n212#1:877\n324#1:901\n324#1:902\n324#1:903\n324#1:908\n275#1:894,7\n587#1:937\n587#1:938,3\n641#1:941\n641#1:942,3\n*E\n"})
public final class c implements AutoCloseable {

    @NotNull
    private static final Regex u = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g0 directory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int appVersion;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int valueCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final g0 journalFile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final g0 journalFileTmp;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final g0 journalFileBackup;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C0061c> lruEntries;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final p0 cleanupScope;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Object lock;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int operationsSinceRewrite;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private okio.f journalWriter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean hasJournalErrors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final e fileSystem;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\b\u0018\u00010\u0014R\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lmb/c$b;", "", "Lmb/c$c;", "Lmb/c;", "entry", "<init>", "(Lmb/c;Lmb/c$c;)V", "", "success", "", "d", "(Z)V", "", "index", "Lokio/g0;", "f", "(I)Lokio/g0;", "e", "()V", "b", "Lmb/c$d;", "c", "()Lmb/c$d;", "a", "Lmb/c$c;", "g", "()Lmb/c$c;", "Z", "closed", "", "[Z", "h", "()[Z", "written", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Editor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n1#2:870\n*E\n"})
    public final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final C0061c entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean closed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final boolean[] written;

        public b(C0061c c0061c) {
            this.entry = c0061c;
            this.written = new boolean[c.this.valueCount];
        }

        private final void d(boolean success) {
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.areEqual(this.entry.getCurrentEditor(), this)) {
                        cVar.Y(this, success);
                    }
                    this.closed = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void a() {
            d(false);
        }

        public final void b() {
            d(true);
        }

        @Nullable
        public final d c() {
            d dVarD0;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                b();
                dVarD0 = cVar.d0(this.entry.getKey());
            }
            return dVarD0;
        }

        public final void e() {
            if (Intrinsics.areEqual(this.entry.getCurrentEditor(), this)) {
                this.entry.m(true);
            }
        }

        @NotNull
        public final g0 f(int index) {
            g0 g0Var;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                this.written[index] = true;
                g0 g0Var2 = this.entry.c().get(index);
                k.b(cVar.fileSystem, g0Var2, false, 2, null);
                g0Var = g0Var2;
            }
            return g0Var;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final C0061c getEntry() {
            return this.entry;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }
    }

    /* JADX INFO: renamed from: mb.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lmb/c$c;", "", "", "key", "<init>", "(Lmb/c;Ljava/lang/String;)V", "", "strings", "", "j", "(Ljava/util/List;)V", "Lokio/f;", "writer", "o", "(Lokio/f;)V", "Lmb/c$d;", "Lmb/c;", "n", "()Lmb/c$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Lokio/g0;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "l", "(Z)V", "readable", "f", "h", "m", "zombie", "Lmb/c$b;", "Lmb/c$b;", "()Lmb/c$b;", "i", "(Lmb/c$b;)V", "currentEditor", "", "I", "()I", "k", "(I)V", "lockingSnapshotCount", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Entry\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,869:1\n43#2,4:870\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Entry\n*L\n841#1:870,4\n*E\n"})
    public final class C0061c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final long[] lengths;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final ArrayList<g0> cleanFiles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final ArrayList<g0> dirtyFiles;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean readable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean zombie;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private b currentEditor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int lockingSnapshotCount;

        public C0061c(String str) {
            this.key = str;
            this.lengths = new long[c.this.valueCount];
            this.cleanFiles = new ArrayList<>(c.this.valueCount);
            this.dirtyFiles = new ArrayList<>(c.this.valueCount);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i = c.this.valueCount;
            for (int i2 = 0; i2 < i; i2++) {
                sb2.append(i2);
                this.cleanFiles.add(c.this.directory.k(sb2.toString()));
                sb2.append(".tmp");
                this.dirtyFiles.add(c.this.directory.k(sb2.toString()));
                sb2.setLength(length);
            }
        }

        @NotNull
        public final ArrayList<g0> a() {
            return this.cleanFiles;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        @NotNull
        public final ArrayList<g0> c() {
            return this.dirtyFiles;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final long[] getLengths() {
            return this.lengths;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLockingSnapshotCount() {
            return this.lockingSnapshotCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        public final void i(@Nullable b bVar) {
            this.currentEditor = bVar;
        }

        public final void j(@NotNull List<String> strings) throws IOException {
            if (strings.size() != c.this.valueCount) {
                throw new IOException("unexpected journal line: " + strings);
            }
            try {
                int size = strings.size();
                for (int i = 0; i < size; i++) {
                    this.lengths[i] = Long.parseLong(strings.get(i));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + strings);
            }
        }

        public final void k(int i) {
            this.lockingSnapshotCount = i;
        }

        public final void l(boolean z) {
            this.readable = z;
        }

        public final void m(boolean z) {
            this.zombie = z;
        }

        @Nullable
        public final d n() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList<g0> arrayList = this.cleanFiles;
            c cVar = c.this;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (!cVar.fileSystem.exists(arrayList.get(i))) {
                    try {
                        cVar.A0(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.lockingSnapshotCount++;
            return c.this.new d(this);
        }

        public final void o(@NotNull okio.f writer) {
            for (long j : this.lengths) {
                writer.writeByte(32).J(j);
            }
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, d2 = {"Lmb/c$d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lmb/c$c;", "Lmb/c;", "entry", "<init>", "(Lmb/c;Lmb/c$c;)V", "", "index", "Lokio/g0;", "c", "(I)Lokio/g0;", "", "close", "()V", "Lmb/c$b;", "b", "()Lmb/c$b;", "a", "Lmb/c$c;", "getEntry", "()Lmb/c$c;", "", "Z", "closed", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$Snapshot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n1#2:870\n*E\n"})
    public final class d implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final C0061c entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean closed;

        public d(C0061c c0061c) {
            this.entry = c0061c;
        }

        @Nullable
        public final b b() {
            b bVarC0;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                close();
                bVarC0 = cVar.c0(this.entry.getKey());
            }
            return bVarC0;
        }

        @NotNull
        public final g0 c(int index) {
            if (this.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.entry.a().get(index);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    C0061c c0061c = this.entry;
                    c0061c.k(c0061c.getLockingSnapshotCount() - 1);
                    if (this.entry.getLockingSnapshotCount() == 0 && this.entry.getZombie()) {
                        cVar.A0(this.entry);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"mb/c$e", "Lokio/m;", "Lokio/g0;", "file", "", "mustCreate", "Lokio/o0;", "sink", "(Lokio/g0;Z)Lokio/o0;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$fileSystem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n1#2:870\n*E\n"})
    public static final class e extends m {
        e(okio.k kVar) {
            super(kVar);
        }

        public o0 sink(g0 file, boolean mustCreate) {
            g0 g0VarI = file.i();
            if (g0VarI != null) {
                createDirectories(g0VarI);
            }
            return super.sink(file, mustCreate);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = c.this.lock;
            c cVar = c.this;
            synchronized (obj2) {
                if (!cVar.initialized || cVar.closed) {
                    return Unit.INSTANCE;
                }
                try {
                    cVar.K0();
                } catch (IOException unused) {
                    cVar.mostRecentTrimFailed = true;
                }
                try {
                    if (cVar.k0()) {
                        cVar.P0();
                    }
                } catch (IOException unused2) {
                    cVar.mostRecentRebuildFailed = true;
                    cVar.journalWriter = a0.b(a0.a());
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(@NotNull okio.k kVar, @NotNull g0 g0Var, @NotNull CoroutineContext coroutineContext, long j, int i, int i2) {
        this.directory = g0Var;
        this.maxSize = j;
        this.appVersion = i;
        this.valueCount = i2;
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = g0Var.k("journal");
        this.journalFileTmp = g0Var.k("journal.tmp");
        this.journalFileBackup = g0Var.k("journal.bkp");
        this.lruEntries = okio.c.b(0, 0.0f, 3, null);
        CoroutineContext coroutineContextPlus = coroutineContext.plus(b3.b((f2) null, 1, (Object) null));
        l0 l0VarJ = e0.j(coroutineContext);
        this.cleanupScope = q0.a(coroutineContextPlus.plus(l0.limitedParallelism$default(l0VarJ == null ? okio.e.a() : l0VarJ, 1, (String) null, 2, (Object) null)));
        this.lock = new Object();
        this.fileSystem = new e(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A0(C0061c entry) {
        okio.f fVar;
        if (entry.getLockingSnapshotCount() > 0 && (fVar = this.journalWriter) != null) {
            fVar.e1("DIRTY");
            fVar.writeByte(32);
            fVar.e1(entry.getKey());
            fVar.writeByte(10);
            fVar.flush();
        }
        if (entry.getLockingSnapshotCount() > 0 || entry.getCurrentEditor() != null) {
            entry.m(true);
            return true;
        }
        int i = this.valueCount;
        for (int i2 = 0; i2 < i; i2++) {
            this.fileSystem.delete(entry.a().get(i2));
            this.size -= entry.getLengths()[i2];
            entry.getLengths()[i2] = 0;
        }
        this.operationsSinceRewrite++;
        okio.f fVar2 = this.journalWriter;
        if (fVar2 != null) {
            fVar2.e1("REMOVE");
            fVar2.writeByte(32);
            fVar2.e1(entry.getKey());
            fVar2.writeByte(10);
            fVar2.flush();
        }
        this.lruEntries.remove(entry.getKey());
        if (k0()) {
            n0();
        }
        return true;
    }

    private final boolean J0() {
        for (C0061c c0061c : this.lruEntries.values()) {
            if (!c0061c.getZombie()) {
                A0(c0061c);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0() {
        while (this.size > this.maxSize) {
            if (!J0()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    private final void N0(String key) {
        if (u.matches(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0() {
        Throwable th;
        synchronized (this.lock) {
            try {
                okio.f fVar = this.journalWriter;
                if (fVar != null) {
                    fVar.close();
                }
                okio.f fVarB = a0.b(this.fileSystem.sink(this.journalFileTmp, false));
                try {
                    fVarB.e1("libcore.io.DiskLruCache").writeByte(10);
                    fVarB.e1("1").writeByte(10);
                    fVarB.J(this.appVersion).writeByte(10);
                    fVarB.J(this.valueCount).writeByte(10);
                    fVarB.writeByte(10);
                    for (C0061c c0061c : this.lruEntries.values()) {
                        if (c0061c.getCurrentEditor() != null) {
                            fVarB.e1("DIRTY");
                            fVarB.writeByte(32);
                            fVarB.e1(c0061c.getKey());
                            fVarB.writeByte(10);
                        } else {
                            fVarB.e1("CLEAN");
                            fVarB.writeByte(32);
                            fVarB.e1(c0061c.getKey());
                            c0061c.o(fVarB);
                            fVarB.writeByte(10);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    th = null;
                } catch (Throwable th3) {
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.addSuppressed(th3, th4);
                        }
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.atomicMove(this.journalFile, this.journalFileBackup);
                    this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
                }
                this.journalWriter = o0();
                this.operationsSinceRewrite = 0;
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    private final void W() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(b editor, boolean success) {
        synchronized (this.lock) {
            C0061c entry = editor.getEntry();
            if (!Intrinsics.areEqual(entry.getCurrentEditor(), editor)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!success || entry.getZombie()) {
                int i = this.valueCount;
                for (int i2 = 0; i2 < i; i2++) {
                    this.fileSystem.delete(entry.c().get(i2));
                }
            } else {
                int i3 = this.valueCount;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (editor.getWritten()[i4] && !this.fileSystem.exists(entry.c().get(i4))) {
                        editor.a();
                        return;
                    }
                }
                int i5 = this.valueCount;
                for (int i6 = 0; i6 < i5; i6++) {
                    g0 g0Var = entry.c().get(i6);
                    g0 g0Var2 = entry.a().get(i6);
                    if (this.fileSystem.exists(g0Var)) {
                        this.fileSystem.atomicMove(g0Var, g0Var2);
                    } else {
                        k.b(this.fileSystem, entry.a().get(i6), false, 2, null);
                    }
                    long j = entry.getLengths()[i6];
                    Long lD = this.fileSystem.metadata(g0Var2).d();
                    long jLongValue = lD != null ? lD.longValue() : 0L;
                    entry.getLengths()[i6] = jLongValue;
                    this.size = (this.size - j) + jLongValue;
                }
            }
            entry.i(null);
            if (entry.getZombie()) {
                A0(entry);
                return;
            }
            this.operationsSinceRewrite++;
            okio.f fVar = this.journalWriter;
            Intrinsics.checkNotNull(fVar);
            if (success || entry.getReadable()) {
                entry.l(true);
                fVar.e1("CLEAN");
                fVar.writeByte(32);
                fVar.e1(entry.getKey());
                entry.o(fVar);
                fVar.writeByte(10);
            } else {
                this.lruEntries.remove(entry.getKey());
                fVar.e1("REMOVE");
                fVar.writeByte(32);
                fVar.e1(entry.getKey());
                fVar.writeByte(10);
            }
            fVar.flush();
            if (this.size > this.maxSize || k0()) {
                n0();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void b0() throws IOException {
        close();
        k.c(this.fileSystem, this.directory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k0() {
        return this.operationsSinceRewrite >= 2000;
    }

    private final void n0() {
        i.d(this.cleanupScope, (CoroutineContext) null, (r0) null, new f(null), 3, (Object) null);
    }

    private final okio.f o0() {
        return a0.b(new mb.d(this.fileSystem.appendingSink(this.journalFile), new Function1() { // from class: mb.b
            public final Object invoke(Object obj) {
                return c.p0(this.a, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(c cVar, IOException iOException) {
        cVar.hasJournalErrors = true;
        return Unit.INSTANCE;
    }

    private final void r0() {
        Iterator<C0061c> it = this.lruEntries.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            C0061c next = it.next();
            int i = 0;
            if (next.getCurrentEditor() == null) {
                int i2 = this.valueCount;
                while (i < i2) {
                    j += next.getLengths()[i];
                    i++;
                }
            } else {
                next.i(null);
                int i3 = this.valueCount;
                while (i < i3) {
                    this.fileSystem.delete(next.a().get(i));
                    this.fileSystem.delete(next.c().get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.size = j;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    private final void v0() throws Throwable {
        BufferedSource bufferedSourceC = a0.c(this.fileSystem.source(this.journalFile));
        try {
            String strO1 = bufferedSourceC.o1();
            String strO2 = bufferedSourceC.o1();
            String strO3 = bufferedSourceC.o1();
            String strO4 = bufferedSourceC.o1();
            String strO5 = bufferedSourceC.o1();
            if (!Intrinsics.areEqual("libcore.io.DiskLruCache", strO1) || !Intrinsics.areEqual("1", strO2) || !Intrinsics.areEqual(String.valueOf(this.appVersion), strO3) || !Intrinsics.areEqual(String.valueOf(this.valueCount), strO4) || strO5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strO1 + ", " + strO2 + ", " + strO3 + ", " + strO4 + ", " + strO5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    z0(bufferedSourceC.o1());
                    i++;
                } catch (EOFException unused) {
                    this.operationsSinceRewrite = i - this.lruEntries.size();
                    if (bufferedSourceC.D1()) {
                        this.journalWriter = o0();
                    } else {
                        P0();
                    }
                    Unit unit = Unit.INSTANCE;
                    if (bufferedSourceC != null) {
                        try {
                            bufferedSourceC.close();
                        } catch (Throwable th) {
                            th = th;
                            if (th != null) {
                                throw th;
                            }
                        }
                    }
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (bufferedSourceC != null) {
                try {
                    bufferedSourceC.close();
                } catch (Throwable th3) {
                    ExceptionsKt.addSuppressed(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
        }
    }

    private final void z0(String line) throws IOException {
        String strSubstring;
        int iIndexOf$default = StringsKt.indexOf$default(line, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i = iIndexOf$default + 1;
        int iIndexOf$default2 = StringsKt.indexOf$default(line, ' ', i, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = line.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (iIndexOf$default == 6 && StringsKt.startsWith$default(line, "REMOVE", false, 2, (Object) null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Map<String, C0061c> map = this.lruEntries;
        C0061c c0061c = map.get(strSubstring);
        if (c0061c == null) {
            c0061c = new C0061c(strSubstring);
            map.put(strSubstring, c0061c);
        }
        C0061c c0061c2 = c0061c;
        if (iIndexOf$default2 != -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(line, "CLEAN", false, 2, (Object) null)) {
            String strSubstring2 = line.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            List<String> listSplit$default = StringsKt.split$default(strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
            c0061c2.l(true);
            c0061c2.i(null);
            c0061c2.j(listSplit$default);
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(line, "DIRTY", false, 2, (Object) null)) {
            c0061c2.i(new b(c0061c2));
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 4 && StringsKt.startsWith$default(line, "READ", false, 2, (Object) null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + line);
    }

    @Nullable
    public final b c0(@NotNull String key) {
        synchronized (this.lock) {
            W();
            N0(key);
            j0();
            C0061c c0061c = this.lruEntries.get(key);
            if ((c0061c != null ? c0061c.getCurrentEditor() : null) != null) {
                return null;
            }
            if (c0061c != null && c0061c.getLockingSnapshotCount() != 0) {
                return null;
            }
            if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                okio.f fVar = this.journalWriter;
                Intrinsics.checkNotNull(fVar);
                fVar.e1("DIRTY");
                fVar.writeByte(32);
                fVar.e1(key);
                fVar.writeByte(10);
                fVar.flush();
                if (this.hasJournalErrors) {
                    return null;
                }
                if (c0061c == null) {
                    c0061c = new C0061c(key);
                    this.lruEntries.put(key, c0061c);
                }
                b bVar = new b(c0061c);
                c0061c.i(bVar);
                return bVar;
            }
            n0();
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                if (this.initialized && !this.closed) {
                    for (C0061c c0061c : (C0061c[]) this.lruEntries.values().toArray(new C0061c[0])) {
                        b currentEditor = c0061c.getCurrentEditor();
                        if (currentEditor != null) {
                            currentEditor.e();
                        }
                    }
                    K0();
                    q0.f(this.cleanupScope, (CancellationException) null, 1, (Object) null);
                    okio.f fVar = this.journalWriter;
                    Intrinsics.checkNotNull(fVar);
                    fVar.close();
                    this.journalWriter = null;
                    this.closed = true;
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                this.closed = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final d d0(@NotNull String key) {
        d dVarN;
        synchronized (this.lock) {
            W();
            N0(key);
            j0();
            C0061c c0061c = this.lruEntries.get(key);
            if (c0061c != null && (dVarN = c0061c.n()) != null) {
                this.operationsSinceRewrite++;
                okio.f fVar = this.journalWriter;
                Intrinsics.checkNotNull(fVar);
                fVar.e1("READ");
                fVar.writeByte(32);
                fVar.e1(key);
                fVar.writeByte(10);
                fVar.flush();
                if (k0()) {
                    n0();
                }
                return dVarN;
            }
            return null;
        }
    }

    public final void j0() {
        synchronized (this.lock) {
            try {
                if (this.initialized) {
                    return;
                }
                this.fileSystem.delete(this.journalFileTmp);
                if (this.fileSystem.exists(this.journalFileBackup)) {
                    if (this.fileSystem.exists(this.journalFile)) {
                        this.fileSystem.delete(this.journalFileBackup);
                    } else {
                        this.fileSystem.atomicMove(this.journalFileBackup, this.journalFile);
                    }
                }
                if (this.fileSystem.exists(this.journalFile)) {
                    try {
                        v0();
                        r0();
                        this.initialized = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            b0();
                            this.closed = false;
                            P0();
                            this.initialized = true;
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            this.closed = false;
                            throw th;
                        }
                    }
                }
                P0();
                this.initialized = true;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
