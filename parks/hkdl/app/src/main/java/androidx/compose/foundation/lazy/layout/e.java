package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.k0;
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
import p008k1.o1;
import z.h0;
import z.n1;
import z.p3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 F2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00109\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00101\"\u0004\b7\u00108R+\u0010=\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00101\"\u0004\b<\u00108R+\u0010A\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00105\u001a\u0004\b?\u00101\"\u0004\b@\u00108R+\u0010D\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\bB\u00101\"\u0004\bC\u00108R\"\u0010I\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010E\u001a\u0004\bF\u0010G\"\u0004\bE\u0010HR\"\u0010L\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010HR(\u0010Q\u001a\u0004\u0018\u00010M2\b\u0010-\u001a\u0004\u0018\u00010M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010N\u001a\u0004\bO\u0010PR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010TR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020V0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010TR+\u0010[\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u00105\u001a\u0004\bY\u0010G\"\u0004\bZ\u0010HR\"\u0010]\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010E\u001a\u0004\bX\u0010G\"\u0004\b\\\u0010H¨\u0006^"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e;", "", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Lkotlin/Function0;", "", "onLayerPropertyChanged", "<init>", "(Lkotlinx/coroutines/p0;Landroidx/compose/ui/graphics/v0;Lkotlin/jvm/functions/Function0;)V", "n", "()V", "Lu3/n;", "delta", "", "isMovingAway", "m", "(JZ)V", "k", "l", "y", "a", "Lkotlinx/coroutines/p0;", "b", "Landroidx/compose/ui/graphics/v0;", "c", "Lkotlin/jvm/functions/Function0;", "Lz/h0;", "", "d", "Lz/h0;", "getFadeInSpec", "()Lz/h0;", "C", "(Lz/h0;)V", "fadeInSpec", "e", "getPlacementSpec", "I", "placementSpec", "f", "getFadeOutSpec", "D", "fadeOutSpec", "value", "g", "Z", "x", "()Z", "isRunningMovingAwayAnimation", "<set-?>", "h", "Lk1/o1;", "w", "G", "(Z)V", "isPlacementAnimationInProgress", "i", "t", "z", "isAppearanceAnimationInProgress", "j", "v", "B", "isDisappearanceAnimationInProgress", "u", "A", "isDisappearanceAnimationFinished", "J", "s", "()J", "(J)V", "rawOffset", "o", "E", "finalOffset", "Lh2/c;", "Lh2/c;", "p", "()Lh2/c;", "layer", "Lz/b;", "Lz/p;", "Lz/b;", "placementDeltaAnimation", "Lz/o;", "visibilityAnimation", "q", "r", "H", "placementDelta", "F", "lookaheadOffset", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n85#2:285\n117#2,2:286\n85#2:288\n117#2,2:289\n85#2:291\n117#2,2:292\n85#2:294\n117#2,2:295\n1#3:297\n32#4:298\n80#5:299\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n57#1:282\n57#1:283,2\n61#1:285\n61#1:286,2\n65#1:288\n65#1:289,2\n69#1:291\n69#1:292,2\n99#1:294\n99#1:295,2\n239#1:298\n239#1:299\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f3884t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f3885u;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v0 graphicsContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Function0<Unit> onLayerPropertyChanged;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private h0<Float> fadeInSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private h0<u3.n> placementSpec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h0<Float> fadeOutSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isRunningMovingAwayAnimation;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final o1 isPlacementAnimationInProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final o1 isAppearanceAnimationInProgress;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final o1 isDisappearanceAnimationInProgress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final o1 isDisappearanceAnimationFinished;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long rawOffset;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long finalOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private h2.c layer;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final z.b<u3.n, z.p> placementDeltaAnimation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final z.b<Float, z.o> visibilityAnimation;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final o1 placementDelta;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long lookaheadOffset;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e$a;", "", "<init>", "()V", "Lu3/n;", "NotInitialized", "J", "a", "()J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return e.f3885u;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3904j;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3904j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = e.this.visibilityAnimation;
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                this.f3904j = 1;
                if (bVar.t(fBoxFloat, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3906j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f3907k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e f3908l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ h0<Float> f3909m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ h2.c f3910n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z6, e eVar, h0<Float> h0Var, h2.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f3907k = z6;
            this.f3908l = eVar;
            this.f3909m = h0Var;
            this.f3910n = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(h2.c cVar, e eVar, z.b bVar) {
            cVar.K(((Number) bVar.m()).floatValue());
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f3907k, this.f3908l, this.f3909m, this.f3910n, continuation);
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
            z.b bVar;
            Float fBoxFloat;
            h0<Float> h0Var;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3906j;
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
                        cVar.f3908l.z(false);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    try {
                        if (this.f3907k) {
                            z.b bVar2 = this.f3908l.visibilityAnimation;
                            Float fBoxFloat2 = Boxing.boxFloat(0.0f);
                            this.f3906j = 1;
                            if (bVar2.t(fBoxFloat2, this) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = this;
                        th = th;
                        cVar.f3908l.z(false);
                        throw th;
                    }
                    obj = z.b.f(bVar, fBoxFloat, h0Var, null, function1, cVar, 4, null);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    cVar.f3908l.z(false);
                    throw th;
                }
                bVar = this.f3908l.visibilityAnimation;
                fBoxFloat = Boxing.boxFloat(1.0f);
                h0Var = this.f3909m;
                final h2.c cVar2 = this.f3910n;
                final e eVar = this.f3908l;
                function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.f
                    public final Object invoke(Object obj2) {
                        return e.c.c(cVar2, eVar, (z.b) obj2);
                    }
                };
                this.f3906j = 2;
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3911j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ h0<Float> f3913l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ h2.c f3914m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h0<Float> h0Var, h2.c cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f3913l = h0Var;
            this.f3914m = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(h2.c cVar, e eVar, z.b bVar) {
            cVar.K(((Number) bVar.m()).floatValue());
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.f3913l, this.f3914m, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3911j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    z.b bVar = e.this.visibilityAnimation;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    h0<Float> h0Var = this.f3913l;
                    final h2.c cVar = this.f3914m;
                    final e eVar = e.this;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.g
                        public final Object invoke(Object obj2) {
                            return e.d.c(cVar, eVar, (z.b) obj2);
                        }
                    };
                    this.f3911j = 1;
                    dVar = this;
                    try {
                        if (z.b.f(bVar, fBoxFloat, h0Var, null, function1, dVar, 4, null) == coroutine_suspended) {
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
    static final class C0040e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3915j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f3916k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ h0<u3.n> f3918m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ long f3919n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0040e(h0<u3.n> h0Var, long j6, Continuation<? super C0040e> continuation) {
            super(2, continuation);
            this.f3918m = h0Var;
            this.f3919n = j6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(e eVar, long j6, z.b bVar) {
            eVar.H(u3.n.l(((u3.n) bVar.m()).getPackedValue(), j6));
            eVar.onLayerPropertyChanged.invoke();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0040e(this.f3918m, this.f3919n, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
        
            if (z.b.f(r12, r4, r5, null, r7, r8, 4, null) == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            h0 h0Var2;
            C0040e c0040e;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3916k;
            try {
                if (i6 != 0) {
                    if (i6 == 1) {
                        h0Var2 = (h0) this.f3915j;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        c0040e = this;
                    }
                    e.this.G(false);
                    e.this.isRunningMovingAwayAnimation = false;
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                if (e.this.placementDeltaAnimation.p()) {
                    h0<u3.n> h0Var3 = this.f3918m;
                    h0Var = h0Var3 instanceof n1 ? (n1) h0Var3 : p006j0.r.f17500a;
                } else {
                    h0Var = this.f3918m;
                }
                h0Var2 = h0Var;
                if (e.this.placementDeltaAnimation.p()) {
                    h0 h0Var4 = h0Var2;
                    final long jL = u3.n.l(((u3.n) e.this.placementDeltaAnimation.m()).getPackedValue(), this.f3919n);
                    z.b bVar = e.this.placementDeltaAnimation;
                    u3.n nVarC = u3.n.c(jL);
                    final e eVar = e.this;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.h
                        public final Object invoke(Object obj2) {
                            return e.C0040e.c(eVar, jL, (z.b) obj2);
                        }
                    };
                    this.f3915j = null;
                    this.f3916k = 2;
                    c0040e = this;
                } else {
                    z.b bVar2 = e.this.placementDeltaAnimation;
                    u3.n nVarC2 = u3.n.c(this.f3919n);
                    this.f3915j = h0Var2;
                    this.f3916k = 1;
                    if (bVar2.t(nVarC2, this) == coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
                e.this.onLayerPropertyChanged.invoke();
                h0 h0Var5 = h0Var2;
                final long jL2 = u3.n.l(((u3.n) e.this.placementDeltaAnimation.m()).getPackedValue(), this.f3919n);
                z.b bVar3 = e.this.placementDeltaAnimation;
                u3.n nVarC3 = u3.n.c(jL2);
                final e eVar2 = e.this;
                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.h
                    public final Object invoke(Object obj2) {
                        return e.C0040e.c(eVar2, jL2, (z.b) obj2);
                    }
                };
                this.f3915j = null;
                this.f3916k = 2;
                c0040e = this;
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3920j;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3920j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = e.this.placementDeltaAnimation;
                u3.n nVarC = u3.n.c(u3.n.INSTANCE.b());
                this.f3920j = 1;
                if (bVar.t(nVarC, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            e.this.H(u3.n.INSTANCE.b());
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3922j;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3922j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = e.this.placementDeltaAnimation;
                this.f3922j = 1;
                if (bVar.u(this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3924j;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new h(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3924j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = e.this.visibilityAnimation;
                this.f3924j = 1;
                if (bVar.u(this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3926j;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3926j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = e.this.visibilityAnimation;
                this.f3926j = 1;
                if (bVar.u(this) == coroutine_suspended) {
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
        f3885u = u3.n.d((j6 & 4294967295L) | (j6 << 32));
    }

    public e(p0 p0Var, v0 v0Var, Function0<Unit> function0) {
        this.coroutineScope = p0Var;
        this.graphicsContext = v0Var;
        this.onLayerPropertyChanged = function0;
        Boolean bool = Boolean.FALSE;
        this.isPlacementAnimationInProgress = k0.d(bool, null, 2, null);
        this.isAppearanceAnimationInProgress = k0.d(bool, null, 2, null);
        this.isDisappearanceAnimationInProgress = k0.d(bool, null, 2, null);
        this.isDisappearanceAnimationFinished = k0.d(bool, null, 2, null);
        long j6 = f3885u;
        this.rawOffset = j6;
        u3.n.Companion companion = u3.n.INSTANCE;
        this.finalOffset = companion.b();
        this.layer = v0Var != null ? v0Var.a() : null;
        String str = null;
        this.placementDeltaAnimation = new z.b<>(u3.n.c(companion.b()), p3.S(companion), null, str, 12, null);
        this.visibilityAnimation = new z.b<>(Float.valueOf(1.0f), p3.O(FloatCompanionObject.INSTANCE), str, null, 12, null);
        this.placementDelta = k0.d(u3.n.c(companion.b()), null, 2, null);
        this.lookaheadOffset = j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(boolean z6) {
        this.isDisappearanceAnimationFinished.setValue(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(boolean z6) {
        this.isDisappearanceAnimationInProgress.setValue(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(boolean z6) {
        this.isPlacementAnimationInProgress.setValue(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(long j6) {
        this.placementDelta.setValue(u3.n.c(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(boolean z6) {
        this.isAppearanceAnimationInProgress.setValue(Boolean.valueOf(z6));
    }

    public final void C(h0<Float> h0Var) {
        this.fadeInSpec = h0Var;
    }

    public final void D(h0<Float> h0Var) {
        this.fadeOutSpec = h0Var;
    }

    public final void E(long j6) {
        this.finalOffset = j6;
    }

    public final void F(long j6) {
        this.lookaheadOffset = j6;
    }

    public final void I(h0<u3.n> h0Var) {
        this.placementSpec = h0Var;
    }

    public final void J(long j6) {
        this.rawOffset = j6;
    }

    public final void k() {
        h2.c cVar = this.layer;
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
        boolean z6 = !zV;
        if (!zV) {
            cVar.K(0.0f);
        }
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new c(z6, this, h0Var, cVar, null), 3, (Object) null);
    }

    public final void l() {
        h2.c cVar = this.layer;
        h0<Float> h0Var = this.fadeOutSpec;
        if (cVar == null || v() || h0Var == null) {
            return;
        }
        B(true);
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new d(h0Var, cVar, null), 3, (Object) null);
    }

    public final void m(long delta, boolean isMovingAway) {
        h0<u3.n> h0Var = this.placementSpec;
        if (h0Var == null) {
            return;
        }
        long jL = u3.n.l(r(), delta);
        H(jL);
        G(true);
        this.isRunningMovingAwayAnimation = isMovingAway;
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C0040e(h0Var, jL, null), 3, (Object) null);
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

    /* JADX INFO: renamed from: p, reason: from getter */
    public final h2.c getLayer() {
        return this.layer;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getLookaheadOffset() {
        return this.lookaheadOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long r() {
        return ((u3.n) this.placementDelta.getValue()).getPackedValue();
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
        H(u3.n.INSTANCE.b());
        this.rawOffset = f3885u;
        h2.c cVar = this.layer;
        if (cVar != null && (v0Var = this.graphicsContext) != null) {
            v0Var.b(cVar);
        }
        this.layer = null;
        this.fadeInSpec = null;
        this.fadeOutSpec = null;
        this.placementSpec = null;
    }
}
