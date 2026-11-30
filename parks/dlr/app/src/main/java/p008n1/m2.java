package p008n1;

import a0.d1;
import androidx.collection.h1;
import androidx.collection.i1;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v1.d0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010\u0012\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\fH\u0000¢\u0006\u0004\b \u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010\u0014\u001a\u00060\u0012j\u0002`\u00138\u0006¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R&\u0010>\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010=R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010H\u001a\u00020D8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b/\u0010GR\"\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b+\u0010LR\u0014\u0010N\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00102R\u0014\u0010O\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u00102¨\u0006P"}, d2 = {"Ln1/m2;", "Ln1/l2;", "Ln1/b0;", "composition", "Ln1/y;", "context", "Ln1/s;", "composer", "", "Ln1/q3;", "abandonSet", "Lkotlin/Function0;", "", "content", "", "reusable", "Ln1/d;", "applier", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "lock", "<init>", "(Ln1/b0;Ln1/y;Ln1/s;Ljava/util/Set;Lkotlin/jvm/functions/Function2;ZLn1/d;Ljava/lang/Object;)V", "g", "()V", "c", "Ln1/x3;", "shouldPause", "b", "(Ln1/x3;)Z", "apply", "cancel", "h", "a", "Ln1/b0;", "getComposition", "()Ln1/b0;", "Ln1/y;", "getContext", "()Ln1/y;", "Ln1/s;", "getComposer", "()Ln1/s;", "d", "Lkotlin/jvm/functions/Function2;", "getContent", "()Lkotlin/jvm/functions/Function2;", "e", "Z", "getReusable", "()Z", "f", "Ln1/d;", "getApplier", "()Ln1/d;", "Ljava/lang/Object;", "getLock", "()Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ln1/n2;", "Landroidx/compose/runtime/internal/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "Landroidx/collection/h1;", "Ln1/a3;", "i", "Landroidx/collection/h1;", "invalidScopes", "Lv1/d0;", "j", "Lv1/d0;", "()Lv1/d0;", "rememberManager", "Ln1/m3;", "k", "Ln1/m3;", "()Ln1/m3;", "pausableApplier", "isRecomposing", "isComplete", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,567:1\n338#1:569\n339#1:572\n341#1:574\n338#1:575\n339#1:578\n341#1:580\n338#1:581\n339#1:584\n341#1:586\n338#1:587\n339#1:590\n341#1:592\n338#1:593\n339#1:596\n341#1:598\n338#1:599\n339#1:602\n341#1:604\n338#1:605\n339#1:608\n341#1:610\n1#2:568\n49#3,2:570\n52#3:573\n49#3,2:576\n52#3:579\n49#3,2:582\n52#3:585\n49#3,2:588\n52#3:591\n49#3,2:594\n52#3:597\n49#3,2:600\n52#3:603\n49#3,2:606\n52#3:609\n49#3,4:612\n33#4:611\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n*L\n240#1:569\n240#1:572\n240#1:574\n247#1:575\n247#1:578\n247#1:580\n255#1:581\n255#1:584\n255#1:586\n255#1:587\n255#1:590\n255#1:592\n289#1:593\n289#1:596\n289#1:598\n315#1:599\n315#1:602\n315#1:604\n319#1:605\n319#1:608\n319#1:610\n240#1:570,2\n240#1:573\n247#1:576,2\n247#1:579\n255#1:582,2\n255#1:585\n255#1:588,2\n255#1:591\n289#1:594,2\n289#1:597\n315#1:600,2\n315#1:603\n319#1:606,2\n319#1:609\n338#1:612,4\n323#1:611\n*E\n"})
public final class m2 implements l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b0 composition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s composer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<m, Integer, Unit> content;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean reusable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d<?> applier;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object lock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private AtomicReference<n2> state = new AtomicReference<>(n2.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h1<a3> invalidScopes = i1.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d0 rememberManager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m3<Object> pausableApplier;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19689a;

        static {
            int[] iArr = new int[n2.values().length];
            try {
                iArr[n2.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n2.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n2.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n2.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n2.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n2.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n2.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f19689a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m2(@NotNull b0 b0Var, @NotNull y yVar, @NotNull s sVar, @NotNull Set<q3> set, @NotNull Function2<? super m, ? super Integer, Unit> function2, boolean z5, @NotNull d<?> dVar, @NotNull Object obj) {
        this.composition = b0Var;
        this.context = yVar;
        this.composer = sVar;
        this.content = function2;
        this.reusable = z5;
        this.applier = dVar;
        this.lock = obj;
        d0 d0Var = new d0();
        d0Var.r(set, sVar.M0());
        this.rememberManager = d0Var;
        this.pausableApplier = new m3<>(dVar.a());
    }

    private final void c() {
        synchronized (this.lock) {
            try {
                m3<Object> m3Var = this.pausableApplier;
                d<?> dVar = this.applier;
                Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                m3Var.l(dVar, this.rememberManager);
                this.rememberManager.m();
                this.rememberManager.n();
                this.rememberManager.j();
                this.composition.T(null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                this.rememberManager.j();
                this.composition.T(null);
                throw th;
            }
        }
    }

    private final void g() {
        n2 n2Var = n2.RecomposePending;
        n2 n2Var2 = n2.ApplyPending;
        if (d1.a(this.state, n2Var, n2Var2)) {
            return;
        }
        q2.b("Unexpected state change from: " + n2Var + " to: " + n2Var2 + '.');
    }

    @Override // p008n1.l2
    public boolean a() {
        return this.state.get().compareTo(n2.ApplyPending) >= 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // p008n1.l2
    public void apply() throws Exception {
        try {
            switch (a.f19689a[this.state.get().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    c();
                    n2 n2Var = n2.ApplyPending;
                    n2 n2Var2 = n2.Applied;
                    if (d1.a(this.state, n2Var, n2Var2)) {
                        return;
                    }
                    q2.b("Unexpected state change from: " + n2Var + " to: " + n2Var2 + '.');
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e6) {
            this.state.set(n2.Invalid);
            throw e6;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // p008n1.l2
    public boolean b(@NotNull x3 shouldPause) throws Exception {
        try {
            switch (a.f19689a[this.state.get().ordinal()]) {
                case 1:
                    if (this.reusable) {
                        this.composer.E1();
                    }
                    try {
                        this.invalidScopes = this.context.b(this.composition, shouldPause, this.content);
                        if (this.reusable) {
                            this.composer.z0();
                        }
                        n2 n2Var = n2.InitialPending;
                        n2 n2Var2 = n2.RecomposePending;
                        if (!d1.a(this.state, n2Var, n2Var2)) {
                            q2.b("Unexpected state change from: " + n2Var + " to: " + n2Var2 + '.');
                        }
                        if (this.invalidScopes.d()) {
                            g();
                        }
                        return a();
                    } catch (Throwable th) {
                        if (this.reusable) {
                            this.composer.z0();
                        }
                        throw th;
                    }
                case 2:
                    n2 n2Var3 = n2.RecomposePending;
                    n2 n2Var4 = n2.Recomposing;
                    if (!d1.a(this.state, n2Var3, n2Var4)) {
                        q2.b("Unexpected state change from: " + n2Var3 + " to: " + n2Var4 + '.');
                    }
                    try {
                        this.invalidScopes = this.context.q(this.composition, shouldPause, this.invalidScopes);
                        if (!d1.a(this.state, n2Var4, n2Var3)) {
                            q2.b("Unexpected state change from: " + n2Var4 + " to: " + n2Var3 + '.');
                        }
                        if (this.invalidScopes.d()) {
                            g();
                        }
                        return a();
                    } catch (Throwable th2) {
                        n2 n2Var5 = n2.Recomposing;
                        n2 n2Var6 = n2.RecomposePending;
                        if (!d1.a(this.state, n2Var5, n2Var6)) {
                            q2.b("Unexpected state change from: " + n2Var5 + " to: " + n2Var6 + '.');
                        }
                        throw th2;
                    }
                case 3:
                    w.w("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e6) {
            this.state.set(n2.Invalid);
            throw e6;
        }
    }

    @Override // p008n1.l2
    public void cancel() {
        this.state.set(n2.Cancelled);
        h1<r3> h1VarO = this.rememberManager.o();
        this.rememberManager.j();
        this.composition.T(h1VarO);
    }

    @NotNull
    public final m3<Object> d() {
        return this.pausableApplier;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final d0 getRememberManager() {
        return this.rememberManager;
    }

    public final boolean f() {
        return this.state.get() == n2.Recomposing;
    }

    public final void h() {
        n2 n2Var = this.state.get();
        n2 n2Var2 = n2.RecomposePending;
        if (n2Var == n2Var2) {
            return;
        }
        n2 n2Var3 = n2.ApplyPending;
        if (d1.a(this.state, n2Var3, n2Var2)) {
            return;
        }
        q2.b("Unexpected state change from: " + n2Var3 + " to: " + n2Var2 + '.');
    }
}
