package j2;

import a0.n0;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
import apptentive.com.android.feedback.Apptentive;
import be.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r2;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\r*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J2\u0010\u0018\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019Jl\u0010$\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b$\u0010%R+\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R+\u0010\u0016\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R+\u0010\u001a\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010(\u001a\u0004\b6\u0010*\"\u0004\b7\u0010,R/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u001c8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010\u001b\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010(\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0015R+\u0010#\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010(\u001a\u0004\bA\u0010*\"\u0004\bB\u0010,R\u001b\u0010F\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010?R/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000e8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010(\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR+\u0010O\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010(\u001a\u0004\bM\u0010?\"\u0004\bN\u0010\u0015R+\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010(\u001a\u0004\bQ\u0010?\"\u0004\bR\u0010\u0015R+\u0010W\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010Y\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010D\u001a\u0004\bX\u0010?R\u001b\u0010[\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010D\u001a\u0004\b[\u0010*R\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010]R\u0014\u0010a\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lfe/c;", "Lfe/b;", "<init>", "()V", "", "iterations", "", "I", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameNanos", "O", "(IJ)Z", "", "Lbe/j;", "composition", "P", "(FLbe/j;)F", "progress", "", "b0", "(F)V", "iteration", "resetLastFrameNanos", "g", "(Lbe/j;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reverseOnRepeat", "speed", "Lfe/j;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lfe/i;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "r", "(Lbe/j;IIZFLfe/j;FZLfe/i;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Ln1/b2;", "isPlaying", "()Z", "V", "(Z)V", "b", "u", "()I", "S", "(I)V", "c", "l", "T", "d", "t", "Y", "e", "w", "()Lfe/j;", "Q", "(Lfe/j;)V", "f", "m", "()F", "Z", "N", "a0", "h", "Ln1/v4;", "K", "frameSpeed", "i", "p", "()Lbe/j;", "R", "(Lbe/j;)V", "j", "M", "X", "progressRaw", "k", "o", "W", "L", "()J", "U", "(J)V", "lastFrameNanos", "J", "endProgress", "n", "isAtEnd", "Landroidx/compose/foundation/t1;", "Landroidx/compose/foundation/t1;", "mutex", "getValue", "()Ljava/lang/Float;", "value", "lottie-compose_release"}, k = 1, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,366:1\n81#2:367\n107#2,2:368\n81#2:370\n107#2,2:371\n81#2:373\n107#2,2:374\n81#2:376\n107#2,2:377\n81#2:379\n107#2,2:380\n81#2:382\n107#2,2:383\n81#2:385\n107#2,2:386\n81#2:388\n81#2:389\n107#2,2:390\n81#2:392\n107#2,2:393\n81#2:395\n107#2,2:396\n81#2:398\n107#2,2:399\n81#2:401\n81#2:402\n*S KotlinDebug\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableImpl\n*L\n157#1:367\n157#1:368,2\n163#1:370\n163#1:371,2\n166#1:373\n166#1:374,2\n169#1:376\n169#1:377,2\n172#1:379\n172#1:380,2\n175#1:382\n175#1:383,2\n178#1:385\n178#1:386,2\n184#1:388\n188#1:389\n188#1:390,2\n191#1:392\n191#1:393,2\n193#1:395\n193#1:396,2\n196#1:398\n196#1:399,2\n199#1:401\n208#1:402\n*E\n"})
final class c implements j2.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b2 isPlaying;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final b2 iteration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b2 iterations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b2 reverseOnRepeat;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final b2 clipSpec;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final b2 speed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final b2 useCompositionFrameRate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final v4 frameSpeed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final b2 composition;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final b2 progressRaw;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final b2 progress;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final b2 lastFrameNanos;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final v4 endProgress;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final v4 isAtEnd;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final t1 mutex;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2", f = "LottieAnimatable.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ int q;
        final /* synthetic */ int r;
        final /* synthetic */ boolean s;
        final /* synthetic */ float t;
        final /* synthetic */ j u;
        final /* synthetic */ j v;
        final /* synthetic */ float w;
        final /* synthetic */ boolean x;
        final /* synthetic */ boolean y;
        final /* synthetic */ i z;

        /* JADX INFO: renamed from: fe.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
        @DebugMetadata(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1", f = "LottieAnimatable.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
        static final class C0041a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ i p;
            final /* synthetic */ f2 q;
            final /* synthetic */ int r;
            final /* synthetic */ int s;
            final /* synthetic */ c t;

            /* JADX INFO: renamed from: fe.c$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
            public /* synthetic */ class C0042a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[i.values().length];
                    try {
                        iArr[i.OnIterationFinish.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0041a(i iVar, f2 f2Var, int i, int i2, c cVar, Continuation<? super C0041a> continuation) {
                super(2, continuation);
                this.p = iVar;
                this.q = f2Var;
                this.r = i;
                this.s = i2;
                this.t = cVar;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C0041a(this.p, this.q, this.r, this.s, this.t, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0026  */
            /* JADX WARN: Code duplicated, block: B:15:0x0034 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:18:0x0040 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:21:0x0049  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003e -> B:19:0x0041). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0049
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r3.o
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r4)
                    goto L41
                Lf:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L17:
                    kotlin.ResultKt.throwOnFailure(r4)
                L1a:
                    fe.i r4 = r3.p
                    int[] r1 = fe.c.a.C0041a.C0042a.a
                    int r4 = r4.ordinal()
                    r4 = r1[r4]
                    if (r4 != r2) goto L34
                    kotlinx.coroutines.f2 r4 = r3.q
                    boolean r4 = r4.isActive()
                    if (r4 == 0) goto L31
                    int r4 = r3.r
                    goto L36
                L31:
                    int r4 = r3.s
                    goto L36
                L34:
                    int r4 = r3.r
                L36:
                    fe.c r1 = r3.t
                    r3.o = r2
                    java.lang.Object r4 = j2.c.k(r1, r4, r3)
                    if (r4 != r0) goto L41
                    return r0
                L41:
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r4 = r4.booleanValue()
                    if (r4 != 0) goto L1a
                    kotlin.Unit r3 = kotlin.Unit.INSTANCE
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: fe.c.a.C0041a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public /* synthetic */ class b {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[i.values().length];
                try {
                    iArr[i.OnIterationFinish.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i.Immediately.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i, int i2, boolean z, float f, j jVar, j jVar2, float f2, boolean z2, boolean z3, i iVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.q = i;
            this.r = i2;
            this.s = z;
            this.t = f;
            this.u = jVar;
            this.v = jVar2;
            this.w = f2;
            this.x = z2;
            this.y = z3;
            this.z = iVar;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return c.this.new a(this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            EmptyCoroutineContext emptyCoroutineContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    c.this.S(this.q);
                    c.this.T(this.r);
                    c.this.Y(this.s);
                    c.this.Z(this.t);
                    c.this.Q(this.u);
                    c.this.R(this.v);
                    c.this.b0(this.w);
                    c.this.a0(this.x);
                    if (!this.y) {
                        c.this.U(Long.MIN_VALUE);
                    }
                    if (this.v == null) {
                        c.this.V(false);
                        return Unit.INSTANCE;
                    }
                    if (Float.isInfinite(this.t)) {
                        c cVar = c.this;
                        cVar.b0(cVar.J());
                        c.this.V(false);
                        c.this.S(this.r);
                        return Unit.INSTANCE;
                    }
                    c.this.V(true);
                    int i2 = b.a[this.z.ordinal()];
                    if (i2 == 1) {
                        emptyCoroutineContext = r2.f;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                    }
                    C0041a c0041a = new C0041a(this.z, i2.m(getContext()), this.r, this.q, c.this, null);
                    this.o = 1;
                    if (i.g(emptyCoroutineContext, c0041a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                i2.k(getContext());
                c.this.V(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                c.this.V(false);
                throw th;
            }
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameNanos", "", "a", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    static final class b extends Lambda implements Function1<Long, Boolean> {
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i) {
            super(1);
            this.p = i;
        }

        @NotNull
        public final Boolean a(long j) {
            return Boolean.valueOf(c.this.O(this.p, j));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).longValue());
        }
    }

    /* JADX INFO: renamed from: fe.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameNanos", "", "a", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    static final class C0043c extends Lambda implements Function1<Long, Boolean> {
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0043c(int i) {
            super(1);
            this.p = i;
        }

        @NotNull
        public final Boolean a(long j) {
            return Boolean.valueOf(c.this.O(this.p, j));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).longValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "f", "()Ljava/lang/Float;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    static final class d extends Lambda implements Function0<Float> {
        d() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            j jVarP = c.this.p();
            float fA = 0.0f;
            if (jVarP != null) {
                if (c.this.m() < 0.0f) {
                    j jVarW = c.this.w();
                    if (jVarW != null) {
                        fA = jVarW.b(jVarP);
                    }
                } else {
                    j jVarW2 = c.this.w();
                    fA = jVarW2 != null ? jVarW2.a(jVarP) : 1.0f;
                }
            }
            return Float.valueOf(fA);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "f", "()Ljava/lang/Float;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    static final class e extends Lambda implements Function0<Float> {
        e() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf((c.this.t() && c.this.u() % 2 == 0) ? -c.this.m() : c.this.m());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class f extends Lambda implements Function0<Boolean> {
        f() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m216invoke() {
            return Boolean.valueOf(c.this.u() == c.this.l() && c.this.o() == c.this.J());
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$snapTo$2", f = "LottieAnimatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ j q;
        final /* synthetic */ float r;
        final /* synthetic */ int s;
        final /* synthetic */ boolean t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(j jVar, float f, int i, boolean z, Continuation<? super g> continuation) {
            super(1, continuation);
            this.q = jVar;
            this.r = f;
            this.s = i;
            this.t = z;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return c.this.new g(this.q, this.r, this.s, this.t, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.R(this.q);
            c.this.b0(this.r);
            c.this.S(this.s);
            c.this.V(false);
            if (this.t) {
                c.this.U(Long.MIN_VALUE);
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c() {
        Boolean bool = Boolean.FALSE;
        this.isPlaying = j4.i(bool, (i4) null, 2, (Object) null);
        this.iteration = j4.i(1, (i4) null, 2, (Object) null);
        this.iterations = j4.i(1, (i4) null, 2, (Object) null);
        this.reverseOnRepeat = j4.i(bool, (i4) null, 2, (Object) null);
        this.clipSpec = j4.i((Object) null, (i4) null, 2, (Object) null);
        this.speed = j4.i(Float.valueOf(1.0f), (i4) null, 2, (Object) null);
        this.useCompositionFrameRate = j4.i(bool, (i4) null, 2, (Object) null);
        this.frameSpeed = j4.d(new e());
        this.composition = j4.i((Object) null, (i4) null, 2, (Object) null);
        Float fValueOf = Float.valueOf(0.0f);
        this.progressRaw = j4.i(fValueOf, (i4) null, 2, (Object) null);
        this.progress = j4.i(fValueOf, (i4) null, 2, (Object) null);
        this.lastFrameNanos = j4.i(Long.MIN_VALUE, (i4) null, 2, (Object) null);
        this.endProgress = j4.d(new d());
        this.isAtEnd = j4.d(new f());
        this.mutex = new t1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object I(int i, Continuation<? super Boolean> continuation) {
        return i == Integer.MAX_VALUE ? n0.a(new b(i), continuation) : n1.t1.c(new C0043c(i), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float J() {
        return ((Number) this.endProgress.getValue()).floatValue();
    }

    private final float K() {
        return ((Number) this.frameSpeed.getValue()).floatValue();
    }

    private final float M() {
        return ((Number) this.progressRaw.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean O(int iterations, long frameNanos) {
        j jVarP = p();
        if (jVarP == null) {
            return true;
        }
        long jL = L() == Long.MIN_VALUE ? 0L : frameNanos - L();
        U(frameNanos);
        j jVarW = w();
        float fB = jVarW != null ? jVarW.b(jVarP) : 0.0f;
        j jVarW2 = w();
        float fA = jVarW2 != null ? jVarW2.a(jVarP) : 1.0f;
        float fD = ((jL / ((long) 1000000)) / jVarP.d()) * K();
        float fM = K() < 0.0f ? fB - (M() + fD) : (M() + fD) - fA;
        if (fB == fA) {
            b0(fB);
            return false;
        }
        if (fM < 0.0f) {
            b0(RangesKt.coerceIn(M(), fB, fA) + fD);
        } else {
            float f2 = fA - fB;
            int i = (int) (fM / f2);
            int i2 = i + 1;
            if (u() + i2 > iterations) {
                b0(J());
                S(iterations);
                return false;
            }
            S(u() + i2);
            float f3 = fM - (i * f2);
            b0(K() < 0.0f ? fA - f3 : fB + f3);
        }
        return true;
    }

    private final float P(float f2, j jVar) {
        if (jVar == null) {
            return f2;
        }
        return f2 - (f2 % (1 / jVar.i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(j jVar) {
        this.clipSpec.setValue(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(j jVar) {
        this.composition.setValue(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(int i) {
        this.iteration.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(int i) {
        this.iterations.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(long j) {
        this.lastFrameNanos.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(boolean z) {
        this.isPlaying.setValue(Boolean.valueOf(z));
    }

    private void W(float f2) {
        this.progress.setValue(Float.valueOf(f2));
    }

    private final void X(float f2) {
        this.progressRaw.setValue(Float.valueOf(f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(boolean z) {
        this.reverseOnRepeat.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(float f2) {
        this.speed.setValue(Float.valueOf(f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(boolean z) {
        this.useCompositionFrameRate.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(float progress) {
        X(progress);
        if (N()) {
            progress = P(progress, p());
        }
        W(progress);
    }

    public long L() {
        return ((Number) this.lastFrameNanos.getValue()).longValue();
    }

    public boolean N() {
        return ((Boolean) this.useCompositionFrameRate.getValue()).booleanValue();
    }

    @Override // j2.b
    @Nullable
    public Object g(@Nullable j jVar, float f2, int i, boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objE = t1.e(this.mutex, (r1) null, new g(jVar, f2, i, z, null), continuation, 1, (Object) null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    @Override // j2.h
    public int l() {
        return ((Number) this.iterations.getValue()).intValue();
    }

    @Override // j2.h
    public float m() {
        return ((Number) this.speed.getValue()).floatValue();
    }

    @Override // j2.h
    public float o() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    @Override // j2.h
    @Nullable
    public j p() {
        return (j) this.composition.getValue();
    }

    @Override // j2.b
    @Nullable
    public Object r(@Nullable j jVar, int i, int i2, boolean z, float f2, @Nullable j jVar2, float f3, boolean z2, @NotNull i iVar, boolean z3, boolean z4, @NotNull Continuation<? super Unit> continuation) {
        Object objE = t1.e(this.mutex, (r1) null, new a(i, i2, z, f2, jVar2, jVar, f3, z4, z2, iVar, null), continuation, 1, (Object) null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    @Override // j2.h
    public boolean t() {
        return ((Boolean) this.reverseOnRepeat.getValue()).booleanValue();
    }

    @Override // j2.h
    public int u() {
        return ((Number) this.iteration.getValue()).intValue();
    }

    @Override // j2.h
    @Nullable
    public j w() {
        return (j) this.clipSpec.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Float m215getValue() {
        return Float.valueOf(o());
    }
}
