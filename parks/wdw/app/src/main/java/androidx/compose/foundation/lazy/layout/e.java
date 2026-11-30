package androidx.compose.foundation.lazy.layout;

import a0.h0;
import a0.q3;
import androidx.compose.ui.graphics.v0;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 F2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00109\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00101\"\u0004\b7\u00108R+\u0010=\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00101\"\u0004\b<\u00108R+\u0010A\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00105\u001a\u0004\b?\u00101\"\u0004\b@\u00108R+\u0010D\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\bB\u00101\"\u0004\bC\u00108R\"\u0010I\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010E\u001a\u0004\bF\u0010G\"\u0004\bE\u0010HR\"\u0010L\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010HR(\u0010Q\u001a\u0004\u0018\u00010M2\b\u0010-\u001a\u0004\u0018\u00010M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010N\u001a\u0004\bO\u0010PR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010TR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020V0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010TR+\u0010[\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u00105\u001a\u0004\bY\u0010G\"\u0004\bZ\u0010HR\"\u0010]\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010E\u001a\u0004\bX\u0010G\"\u0004\b\\\u0010H¨\u0006^"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e;", "", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lkotlin/Function0;", "", "onLayerPropertyChanged", "<init>", "(Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lkotlin/jvm/functions/Function0;)V", "n", "()V", "Lx3/n;", "delta", "", "isMovingAway", "m", "(JZ)V", "k", "l", "y", "a", "Lkotlinx/coroutines/p0;", "b", "Landroidx/compose/ui/graphics/v0;", "c", "Lkotlin/jvm/functions/Function0;", "La0/h0;", "", "d", "La0/h0;", "getFadeInSpec", "()La0/h0;", "C", "(La0/h0;)V", "fadeInSpec", "e", "getPlacementSpec", "I", "placementSpec", "f", "getFadeOutSpec", "D", "fadeOutSpec", "value", "g", "Z", "x", "()Z", "isRunningMovingAwayAnimation", "<set-?>", "h", "Ln1/b2;", "w", "G", "(Z)V", "isPlacementAnimationInProgress", "i", "t", "z", "isAppearanceAnimationInProgress", "j", "v", "B", "isDisappearanceAnimationInProgress", "u", "A", "isDisappearanceAnimationFinished", "J", "s", "()J", "(J)V", "rawOffset", "o", "E", "finalOffset", "Lk2/c;", "Lk2/c;", "p", "()Lk2/c;", "layer", "La0/b;", "La0/p;", "La0/b;", "placementDeltaAnimation", "La0/o;", "visibilityAnimation", "q", "r", "H", "placementDelta", "F", "lookaheadOffset", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n85#2:285\n117#2,2:286\n85#2:288\n117#2,2:289\n85#2:291\n117#2,2:292\n85#2:294\n117#2,2:295\n1#3:297\n32#4:298\n80#5:299\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n57#1:282\n57#1:283,2\n61#1:285\n61#1:286,2\n65#1:288\n65#1:289,2\n69#1:291\n69#1:292,2\n99#1:294\n99#1:295,2\n239#1:298\n239#1:299\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f4065t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f4066u;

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
            return e.f4066u;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4085o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4085o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.visibilityAnimation;
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                this.f4085o = 1;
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
        int f4087o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f4088p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f4089q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h0<Float> f4090r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k2.c f4091s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z5, e eVar, h0<Float> h0Var, k2.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4088p = z5;
            this.f4089q = eVar;
            this.f4090r = h0Var;
            this.f4091s = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(k2.c cVar, e eVar, a0.b bVar) {
            cVar.K(((Number) bVar.n()).floatValue());
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f4088p, this.f4089q, this.f4090r, this.f4091s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
        
            if (r13 == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.f4087o
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
                r9 = r12
                goto L63
            L14:
                r0 = move-exception
                r13 = r0
                r9 = r12
                goto L73
            L18:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L20:
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
                goto L3f
            L24:
                kotlin.ResultKt.throwOnFailure(r13)
                boolean r13 = r12.f4088p     // Catch: java.lang.Throwable -> L70
                if (r13 == 0) goto L3f
                androidx.compose.foundation.lazy.layout.e r13 = r12.f4089q     // Catch: java.lang.Throwable -> L14
                a0.b r13 = androidx.compose.foundation.lazy.layout.e.d(r13)     // Catch: java.lang.Throwable -> L14
                r1 = 0
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)     // Catch: java.lang.Throwable -> L14
                r12.f4087o = r4     // Catch: java.lang.Throwable -> L14
                java.lang.Object r13 = r13.u(r1, r12)     // Catch: java.lang.Throwable -> L14
                if (r13 != r0) goto L3f
                goto L62
            L3f:
                androidx.compose.foundation.lazy.layout.e r13 = r12.f4089q     // Catch: java.lang.Throwable -> L70
                a0.b r4 = androidx.compose.foundation.lazy.layout.e.d(r13)     // Catch: java.lang.Throwable -> L70
                r13 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)     // Catch: java.lang.Throwable -> L70
                a0.h0<java.lang.Float> r6 = r12.f4090r     // Catch: java.lang.Throwable -> L70
                k2.c r13 = r12.f4091s     // Catch: java.lang.Throwable -> L70
                androidx.compose.foundation.lazy.layout.e r1 = r12.f4089q     // Catch: java.lang.Throwable -> L70
                androidx.compose.foundation.lazy.layout.f r8 = new androidx.compose.foundation.lazy.layout.f     // Catch: java.lang.Throwable -> L70
                r8.<init>()     // Catch: java.lang.Throwable -> L70
                r12.f4087o = r3     // Catch: java.lang.Throwable -> L70
                r7 = 0
                r10 = 4
                r11 = 0
                r9 = r12
                java.lang.Object r13 = a0.b.g(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6d
                if (r13 != r0) goto L63
            L62:
                return r0
            L63:
                a0.i r13 = (a0.AnimationResult) r13     // Catch: java.lang.Throwable -> L6d
                androidx.compose.foundation.lazy.layout.e r12 = r9.f4089q
                androidx.compose.foundation.lazy.layout.e.e(r12, r2)
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            L6d:
                r0 = move-exception
            L6e:
                r13 = r0
                goto L73
            L70:
                r0 = move-exception
                r9 = r12
                goto L6e
            L73:
                androidx.compose.foundation.lazy.layout.e r12 = r9.f4089q
                androidx.compose.foundation.lazy.layout.e.e(r12, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.e.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4092o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h0<Float> f4094q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k2.c f4095r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h0<Float> h0Var, k2.c cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f4094q = h0Var;
            this.f4095r = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(k2.c cVar, e eVar, a0.b bVar) {
            cVar.K(((Number) bVar.n()).floatValue());
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.f4094q, this.f4095r, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4092o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    a0.b bVar = e.this.visibilityAnimation;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    h0<Float> h0Var = this.f4094q;
                    final k2.c cVar = this.f4095r;
                    final e eVar = e.this;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.g
                        public final Object invoke(Object obj2) {
                            return e.d.b(cVar, eVar, (a0.b) obj2);
                        }
                    };
                    this.f4092o = 1;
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
        Object f4096o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f4097p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h0<x3.n> f4099r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f4100s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0037e(h0<x3.n> h0Var, long j6, Continuation<? super C0037e> continuation) {
            super(2, continuation);
            this.f4099r = h0Var;
            this.f4100s = j6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(e eVar, long j6, a0.b bVar) {
            eVar.H(x3.n.l(((x3.n) bVar.n()).getPackedValue(), j6));
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0037e(this.f4099r, this.f4100s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
        
            if (a0.b.g(r12, r4, r5, null, r7, r8, 4, null) == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.f4097p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r8 = r11
                goto Lac
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1c:
                java.lang.Object r1 = r11.f4096o
                a0.h0 r1 = (a0.h0) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                goto L68
            L24:
                kotlin.ResultKt.throwOnFailure(r12)
                androidx.compose.foundation.lazy.layout.e r12 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                a0.b r12 = androidx.compose.foundation.lazy.layout.e.c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                boolean r12 = r12.q()     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r12 == 0) goto L42
                a0.h0<x3.n> r12 = r11.f4099r     // Catch: java.util.concurrent.CancellationException -> Lb7
                boolean r1 = r12 instanceof a0.o1     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r1 == 0) goto L3c
                a0.o1 r12 = (a0.o1) r12     // Catch: java.util.concurrent.CancellationException -> Lb7
                goto L40
            L3c:
                a0.o1 r12 = p005k0.r.a()     // Catch: java.util.concurrent.CancellationException -> Lb7
            L40:
                r1 = r12
                goto L45
            L42:
                a0.h0<x3.n> r12 = r11.f4099r     // Catch: java.util.concurrent.CancellationException -> Lb7
                goto L40
            L45:
                androidx.compose.foundation.lazy.layout.e r12 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                a0.b r12 = androidx.compose.foundation.lazy.layout.e.c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                boolean r12 = r12.q()     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r12 != 0) goto L71
                androidx.compose.foundation.lazy.layout.e r12 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                a0.b r12 = androidx.compose.foundation.lazy.layout.e.c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r4 = r11.f4100s     // Catch: java.util.concurrent.CancellationException -> Lb7
                x3.n r4 = x3.n.c(r4)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r11.f4096o = r1     // Catch: java.util.concurrent.CancellationException -> Lb7
                r11.f4097p = r3     // Catch: java.util.concurrent.CancellationException -> Lb7
                java.lang.Object r12 = r12.u(r4, r11)     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r12 != r0) goto L68
                goto Lab
            L68:
                androidx.compose.foundation.lazy.layout.e r12 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                kotlin.jvm.functions.Function0 r12 = androidx.compose.foundation.lazy.layout.e.b(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r12.invoke()     // Catch: java.util.concurrent.CancellationException -> Lb7
            L71:
                r5 = r1
                androidx.compose.foundation.lazy.layout.e r12 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                a0.b r12 = androidx.compose.foundation.lazy.layout.e.c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                java.lang.Object r12 = r12.n()     // Catch: java.util.concurrent.CancellationException -> Lb7
                x3.n r12 = (x3.n) r12     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r3 = r12.getPackedValue()     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r6 = r11.f4100s     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r3 = x3.n.l(r3, r6)     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.e r12 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                a0.b r12 = androidx.compose.foundation.lazy.layout.e.c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r6 = r3
                x3.n r4 = x3.n.c(r6)     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.e r1 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                r8 = r6
                androidx.compose.foundation.lazy.layout.h r7 = new androidx.compose.foundation.lazy.layout.h     // Catch: java.util.concurrent.CancellationException -> Lb7
                r7.<init>()     // Catch: java.util.concurrent.CancellationException -> Lb7
                r1 = 0
                r11.f4096o = r1     // Catch: java.util.concurrent.CancellationException -> Lb7
                r11.f4097p = r2     // Catch: java.util.concurrent.CancellationException -> Lb7
                r6 = 0
                r9 = 4
                r10 = 0
                r8 = r11
                r3 = r12
                java.lang.Object r11 = a0.b.g(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r11 != r0) goto Lac
            Lab:
                return r0
            Lac:
                androidx.compose.foundation.lazy.layout.e r11 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                r12 = 0
                androidx.compose.foundation.lazy.layout.e.h(r11, r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.e r11 = androidx.compose.foundation.lazy.layout.e.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.e.j(r11, r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
            Lb7:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.e.C0037e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4101o;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4101o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.placementDeltaAnimation;
                x3.n nVarC = x3.n.c(x3.n.INSTANCE.b());
                this.f4101o = 1;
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
        int f4103o;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4103o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.placementDeltaAnimation;
                this.f4103o = 1;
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
        int f4105o;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new h(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4105o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.visibilityAnimation;
                this.f4105o = 1;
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
        int f4107o;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4107o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = e.this.visibilityAnimation;
                this.f4107o = 1;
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
        f4066u = x3.n.d((j6 & 4294967295L) | (j6 << 32));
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
        long j6 = f4066u;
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
        this.rawOffset = f4066u;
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
