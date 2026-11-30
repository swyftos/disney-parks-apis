package androidx.compose.foundation.lazy.layout;

import a0.h0;
import a0.o1;
import a0.q3;
import androidx.compose.ui.graphics.v0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 F2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00109\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00101\"\u0004\b7\u00108R+\u0010=\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00101\"\u0004\b<\u00108R+\u0010A\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00105\u001a\u0004\b?\u00101\"\u0004\b@\u00108R+\u0010D\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\bB\u00101\"\u0004\bC\u00108R\"\u0010I\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010E\u001a\u0004\bF\u0010G\"\u0004\bE\u0010HR\"\u0010L\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010HR(\u0010Q\u001a\u0004\u0018\u00010M2\b\u0010-\u001a\u0004\u0018\u00010M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010N\u001a\u0004\bO\u0010PR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010TR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020V0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010TR+\u0010[\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u00105\u001a\u0004\bY\u0010G\"\u0004\bZ\u0010HR\"\u0010]\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010E\u001a\u0004\bX\u0010G\"\u0004\b\\\u0010H¨\u0006^"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e;", "", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lkotlin/Function0;", "", "onLayerPropertyChanged", "<init>", "(Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lkotlin/jvm/functions/Function0;)V", "n", "()V", "Lx3/n;", "delta", "", "isMovingAway", "m", "(JZ)V", "k", "l", "y", "a", "Lkotlinx/coroutines/p0;", "b", "Landroidx/compose/ui/graphics/v0;", "c", "Lkotlin/jvm/functions/Function0;", "La0/h0;", "", "d", "La0/h0;", "getFadeInSpec", "()La0/h0;", "C", "(La0/h0;)V", "fadeInSpec", "e", "getPlacementSpec", "I", "placementSpec", "f", "getFadeOutSpec", "D", "fadeOutSpec", "value", "g", "Z", "x", "()Z", "isRunningMovingAwayAnimation", "<set-?>", "h", "Ln1/b2;", "w", "G", "(Z)V", "isPlacementAnimationInProgress", "i", "t", "z", "isAppearanceAnimationInProgress", "j", "v", "B", "isDisappearanceAnimationInProgress", "u", "A", "isDisappearanceAnimationFinished", "J", "s", "()J", "(J)V", "rawOffset", "o", "E", "finalOffset", "Lk2/c;", "Lk2/c;", "p", "()Lk2/c;", "layer", "La0/b;", "La0/p;", "La0/b;", "placementDeltaAnimation", "La0/o;", "visibilityAnimation", "q", "r", "H", "placementDelta", "F", "lookaheadOffset", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n85#2:285\n117#2,2:286\n85#2:288\n117#2,2:289\n85#2:291\n117#2,2:292\n85#2:294\n117#2,2:295\n1#3:297\n32#4:298\n80#5:299\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n57#1:282\n57#1:283,2\n61#1:285\n61#1:286,2\n65#1:288\n65#1:289,2\n69#1:291\n69#1:292,2\n99#1:294\n99#1:295,2\n239#1:298\n239#1:299\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f4071t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f4072u;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v0 graphicsContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> onLayerPropertyChanged;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0<Float> fadeInSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0<x3.n> placementSpec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0<Float> fadeOutSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isRunningMovingAwayAnimation;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isPlacementAnimationInProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isAppearanceAnimationInProgress;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isDisappearanceAnimationInProgress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isDisappearanceAnimationFinished;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long rawOffset;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long finalOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k2.c layer;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0.b<x3.n, a0.p> placementDeltaAnimation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0.b<Float, a0.o> visibilityAnimation;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 placementDelta;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long lookaheadOffset;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e$a;", "", "<init>", "()V", "Lx3/n;", "NotInitialized", "J", "a", "()J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return e.f4072u;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4091o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4091o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.visibilityAnimation;
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                this.f4091o = 1;
                if (bVar.u(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {183, 185}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4093o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f4094p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f4095q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h0<Float> f4096r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k2.c f4097s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z5, e eVar, h0<Float> h0Var, k2.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4094p = z5;
            this.f4095q = eVar;
            this.f4096r = h0Var;
            this.f4097s = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(k2.c cVar, e eVar, a0.b bVar) {
            cVar.K(((Number) bVar.n()).floatValue());
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f4094p, this.f4095q, this.f4096r, this.f4097s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
        
            if (r13 == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            c cVar;
            a0.b bVar;
            Float fBoxFloat;
            h0<Float> h0Var;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4093o;
            try {
                try {
                    if (i6 != 0) {
                        if (i6 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i6 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            cVar = this;
                        }
                        cVar.f4095q.z(false);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    try {
                        if (this.f4094p) {
                            a0.b bVar2 = this.f4095q.visibilityAnimation;
                            Float fBoxFloat2 = Boxing.boxFloat(0.0f);
                            this.f4093o = 1;
                            if (bVar2.u(fBoxFloat2, this) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = this;
                        th = th;
                        cVar.f4095q.z(false);
                        throw th;
                    }
                    obj = a0.b.g(bVar, fBoxFloat, h0Var, null, function1, cVar, 4, null);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    cVar.f4095q.z(false);
                    throw th;
                }
                bVar = this.f4095q.visibilityAnimation;
                fBoxFloat = Boxing.boxFloat(1.0f);
                h0Var = this.f4096r;
                final k2.c cVar2 = this.f4097s;
                final e eVar = this.f4095q;
                function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.f
                    public final Object invoke(Object obj2) {
                        return e.c.c(cVar2, eVar, (a0.b) obj2);
                    }
                };
                this.f4093o = 2;
                cVar = this;
            } catch (Throwable th4) {
                th = th4;
                cVar = this;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4098o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h0<Float> f4100q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k2.c f4101r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h0<Float> h0Var, k2.c cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f4100q = h0Var;
            this.f4101r = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(k2.c cVar, e eVar, a0.b bVar) {
            cVar.K(((Number) bVar.n()).floatValue());
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.f4100q, this.f4101r, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4098o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    a0.b bVar = e.this.visibilityAnimation;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    h0<Float> h0Var = this.f4100q;
                    final k2.c cVar = this.f4101r;
                    final e eVar = e.this;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.g
                        public final Object invoke(Object obj2) {
                            return e.d.c(cVar, eVar, (a0.b) obj2);
                        }
                    };
                    this.f4098o = 1;
                    dVar = this;
                    try {
                        if (a0.b.g(bVar, fBoxFloat, h0Var, null, function1, dVar, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        e.this.B(false);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dVar = this;
                    th = th;
                    e.this.B(false);
                    throw th;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    dVar = this;
                } catch (Throwable th4) {
                    th = th4;
                    dVar = this;
                    e.this.B(false);
                    throw th;
                }
            }
            e.this.A(true);
            e.this.B(false);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", i = {0}, l = {141, 148}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
    static final class C0037e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4102o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f4103p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h0<x3.n> f4105r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f4106s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0037e(h0<x3.n> h0Var, long j6, Continuation<? super C0037e> continuation) {
            super(2, continuation);
            this.f4105r = h0Var;
            this.f4106s = j6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(e eVar, long j6, a0.b bVar) {
            eVar.H(x3.n.l(((x3.n) bVar.n()).getPackedValue(), j6));
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0037e(this.f4105r, this.f4106s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
        
            if (a0.b.g(r12, r4, r5, null, r7, r8, 4, null) == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            h0 h0Var2;
            C0037e c0037e;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4103p;
            try {
                if (i6 != 0) {
                    if (i6 == 1) {
                        h0Var2 = (h0) this.f4102o;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        c0037e = this;
                    }
                    e.this.G(false);
                    e.this.isRunningMovingAwayAnimation = false;
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                if (e.this.placementDeltaAnimation.q()) {
                    h0<x3.n> h0Var3 = this.f4105r;
                    h0Var = h0Var3 instanceof o1 ? (o1) h0Var3 : p005k0.r.f17374a;
                } else {
                    h0Var = this.f4105r;
                }
                h0Var2 = h0Var;
                if (e.this.placementDeltaAnimation.q()) {
                    h0 h0Var4 = h0Var2;
                    final long jL = x3.n.l(((x3.n) e.this.placementDeltaAnimation.n()).getPackedValue(), this.f4106s);
                    a0.b bVar = e.this.placementDeltaAnimation;
                    x3.n nVarC = x3.n.c(jL);
                    final e eVar = e.this;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.h
                        public final Object invoke(Object obj2) {
                            return e.C0037e.c(eVar, jL, (a0.b) obj2);
                        }
                    };
                    this.f4102o = null;
                    this.f4103p = 2;
                    c0037e = this;
                } else {
                    a0.b bVar2 = e.this.placementDeltaAnimation;
                    x3.n nVarC2 = x3.n.c(this.f4106s);
                    this.f4102o = h0Var2;
                    this.f4103p = 1;
                    if (bVar2.u(nVarC2, this) == coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
                e.this.onLayerPropertyChanged.invoke();
                h0 h0Var5 = h0Var2;
                final long jL2 = x3.n.l(((x3.n) e.this.placementDeltaAnimation.n()).getPackedValue(), this.f4106s);
                a0.b bVar3 = e.this.placementDeltaAnimation;
                x3.n nVarC3 = x3.n.c(jL2);
                final e eVar2 = e.this;
                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.h
                    public final Object invoke(Object obj2) {
                        return e.C0037e.c(eVar2, jL2, (a0.b) obj2);
                    }
                };
                this.f4102o = null;
                this.f4103p = 2;
                c0037e = this;
            } catch (CancellationException unused) {
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4107o;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4107o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.placementDeltaAnimation;
                x3.n nVarC = x3.n.c(x3.n.INSTANCE.b());
                this.f4107o = 1;
                if (bVar.u(nVarC, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            e.this.H(x3.n.INSTANCE.b());
            e.this.G(false);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4109o;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4109o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.placementDeltaAnimation;
                this.f4109o = 1;
                if (bVar.v(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4111o;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new h(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4111o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.visibilityAnimation;
                this.f4111o = 1;
                if (bVar.v(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", f = "LazyLayoutItemAnimation.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4113o;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4113o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.visibilityAnimation;
                this.f4113o = 1;
                if (bVar.v(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        long j6 = Integer.MAX_VALUE;
        f4072u = x3.n.d((j6 & 4294967295L) | (j6 << 32));
    }

    public e(@NotNull p0 p0Var, @Nullable v0 v0Var, @NotNull Function0<Unit> function0) {
        this.coroutineScope = p0Var;
        this.graphicsContext = v0Var;
        this.onLayerPropertyChanged = function0;
        Boolean bool = Boolean.FALSE;
        this.isPlacementAnimationInProgress = q4.d(bool, null, 2, null);
        this.isAppearanceAnimationInProgress = q4.d(bool, null, 2, null);
        this.isDisappearanceAnimationInProgress = q4.d(bool, null, 2, null);
        this.isDisappearanceAnimationFinished = q4.d(bool, null, 2, null);
        long j6 = f4072u;
        this.rawOffset = j6;
        x3.n.Companion companion = x3.n.INSTANCE;
        this.finalOffset = companion.b();
        this.layer = v0Var != null ? v0Var.b() : null;
        String str = null;
        this.placementDeltaAnimation = new a0.b<>(x3.n.c(companion.b()), q3.S(companion), null, str, 12, null);
        this.visibilityAnimation = new a0.b<>(Float.valueOf(1.0f), q3.O(FloatCompanionObject.INSTANCE), str, null, 12, null);
        this.placementDelta = q4.d(x3.n.c(companion.b()), null, 2, null);
        this.lookaheadOffset = j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(boolean z5) {
        this.isDisappearanceAnimationFinished.setValue(Boolean.valueOf(z5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(boolean z5) {
        this.isDisappearanceAnimationInProgress.setValue(Boolean.valueOf(z5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(boolean z5) {
        this.isPlacementAnimationInProgress.setValue(Boolean.valueOf(z5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(long j6) {
        this.placementDelta.setValue(x3.n.c(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(boolean z5) {
        this.isAppearanceAnimationInProgress.setValue(Boolean.valueOf(z5));
    }

    public final void C(@Nullable h0<Float> h0Var) {
        this.fadeInSpec = h0Var;
    }

    public final void D(@Nullable h0<Float> h0Var) {
        this.fadeOutSpec = h0Var;
    }

    public final void E(long j6) {
        this.finalOffset = j6;
    }

    public final void F(long j6) {
        this.lookaheadOffset = j6;
    }

    public final void I(@Nullable h0<x3.n> h0Var) {
        this.placementSpec = h0Var;
    }

    public final void J(long j6) {
        this.rawOffset = j6;
    }

    public final void k() {
        k2.c cVar = this.layer;
        h0<Float> h0Var = this.fadeInSpec;
        if (t() || h0Var == null || cVar == null) {
            if (v()) {
                if (cVar != null) {
                    cVar.K(1.0f);
                }
                kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
                return;
            }
            return;
        }
        z(true);
        boolean zV = v();
        boolean z5 = !zV;
        if (!zV) {
            cVar.K(0.0f);
        }
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new c(z5, this, h0Var, cVar, null), 3, (Object) null);
    }

    public final void l() {
        k2.c cVar = this.layer;
        h0<Float> h0Var = this.fadeOutSpec;
        if (cVar == null || v() || h0Var == null) {
            return;
        }
        B(true);
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new d(h0Var, cVar, null), 3, (Object) null);
    }

    public final void m(long delta, boolean isMovingAway) {
        h0<x3.n> h0Var = this.placementSpec;
        if (h0Var == null) {
            return;
        }
        long jL = x3.n.l(r(), delta);
        H(jL);
        G(true);
        this.isRunningMovingAwayAnimation = isMovingAway;
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C0037e(h0Var, jL, null), 3, (Object) null);
    }

    public final void n() {
        if (w()) {
            kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new f(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getFinalOffset() {
        return this.finalOffset;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final k2.c getLayer() {
        return this.layer;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getLookaheadOffset() {
        return this.lookaheadOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long r() {
        return ((x3.n) this.placementDelta.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getRawOffset() {
        return this.rawOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t() {
        return ((Boolean) this.isAppearanceAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean u() {
        return ((Boolean) this.isDisappearanceAnimationFinished.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v() {
        return ((Boolean) this.isDisappearanceAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        return ((Boolean) this.isPlacementAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsRunningMovingAwayAnimation() {
        return this.isRunningMovingAwayAnimation;
    }

    public final void y() {
        v0 v0Var;
        if (w()) {
            G(false);
            kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new g(null), 3, (Object) null);
        }
        if (t()) {
            z(false);
            kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new h(null), 3, (Object) null);
        }
        if (v()) {
            B(false);
            kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new i(null), 3, (Object) null);
        }
        this.isRunningMovingAwayAnimation = false;
        H(x3.n.INSTANCE.b());
        this.rawOffset = f4072u;
        k2.c cVar = this.layer;
        if (cVar != null && (v0Var = this.graphicsContext) != null) {
            v0Var.a(cVar);
        }
        this.layer = null;
        this.fadeInSpec = null;
        this.fadeOutSpec = null;
        this.placementSpec = null;
    }
}
