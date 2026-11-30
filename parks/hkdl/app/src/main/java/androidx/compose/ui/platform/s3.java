package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010\"&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\",\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0003\"\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0000*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001e\u0010!\u001a\u00020\u000e*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Landroid/view/View;", "Lk1/t;", "d", "(Landroid/view/View;)Lk1/t;", "Landroid/content/Context;", "applicationContext", "Lkotlinx/coroutines/flow/StateFlow;", "", "e", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/lifecycle/u;", "lifecycle", "Lk1/s2;", "b", "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/u;)Lk1/s2;", "", "a", "Ljava/util/Map;", "animationScale", "value", "f", "i", "(Landroid/view/View;Lk1/t;)V", "compositionContext", "g", "(Landroid/view/View;)Landroid/view/View;", "contentChild", "h", "(Landroid/view/View;)Lk1/s2;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "windowRecomposer", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n32#2:437\n381#3,7:438\n57#4,4:445\n78#4,5:450\n1#5:449\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n*L\n97#1:437\n98#1:438,7\n292#1:445,4\n348#1:450,5\n*E\n"})
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Context, StateFlow<Float>> f5911a = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/s3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p008k1.s2 f5913b;

        a(View view, p008k1.s2 s2Var) {
            this.f5912a = view;
            this.f5913b = s2Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v6) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v6) {
            this.f5912a.removeOnAttachStateChangeListener(this);
            this.f5913b.i0();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/s3$b", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements androidx.p001lifecycle.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p0 f5914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p008k1.w1 f5915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p008k1.s2 f5916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<e2> f5917d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f5918e;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f5919a;

            static {
                int[] iArr = new int[androidx.lifecycle.u.a.values().length];
                try {
                    iArr[androidx.lifecycle.u.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.lifecycle.u.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[androidx.lifecycle.u.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[androidx.lifecycle.u.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[androidx.lifecycle.u.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[androidx.lifecycle.u.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[androidx.lifecycle.u.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f5919a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.s3$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", i = {0}, l = {388}, m = "invokeSuspend", n = {"durationScaleJob"}, s = {"L$0"})
        static final class C0071b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f5920j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f5921k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<e2> f5922l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p008k1.s2 f5923m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ androidx.p001lifecycle.e0 f5924n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ b f5925o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ View f5926p;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.s3$b$b$a */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", f = "WindowRecomposer.android.kt", i = {}, l = {383}, m = "invokeSuspend", n = {}, s = {})
            static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f5927j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ StateFlow<Float> f5928k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ e2 f5929l;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.s3$b$b$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "scaleFactor", "", "a", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
                static final class C0072a<T> implements ln0.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ e2 f5930a;

                    C0072a(e2 e2Var) {
                        this.f5930a = e2Var;
                    }

                    public final Object a(float f6, Continuation<? super Unit> continuation) {
                        this.f5930a.c(f6);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return a(((Number) obj).floatValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(StateFlow<Float> stateFlow, e2 e2Var, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f5928k = stateFlow;
                    this.f5929l = e2Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f5928k, this.f5929l, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f5927j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Float> stateFlow = this.f5928k;
                        C0072a c0072a = new C0072a(this.f5929l);
                        this.f5927j = 1;
                        if (stateFlow.collect(c0072a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0071b(Ref.ObjectRef<e2> objectRef, p008k1.s2 s2Var, androidx.p001lifecycle.e0 e0Var, b bVar, View view, Continuation<? super C0071b> continuation) {
                super(2, continuation);
                this.f5922l = objectRef;
                this.f5923m = s2Var;
                this.f5924n = e0Var;
                this.f5925o = bVar;
                this.f5926p = view;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0071b c0071b = new C0071b(this.f5922l, this.f5923m, this.f5924n, this.f5925o, this.f5926p, continuation);
                c0071b.f5921k = obj;
                return c0071b;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v11, types: [kotlinx.coroutines.f2] */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v15 */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th;
                kotlinx.coroutines.f2 f2Var;
                kotlinx.coroutines.f2 f2VarD;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ?? r6 = this.f5920j;
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f5921k;
                        try {
                            e2 e2Var = (e2) this.f5922l.element;
                            if (e2Var != null) {
                                StateFlow stateFlowE = s3.e(this.f5926p.getContext().getApplicationContext());
                                e2Var.c(((Number) stateFlowE.getValue()).floatValue());
                                f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(stateFlowE, e2Var, null), 3, (Object) null);
                            } else {
                                f2VarD = null;
                            }
                            p008k1.s2 s2Var = this.f5923m;
                            this.f5921k = f2VarD;
                            this.f5920j = 1;
                            r6 = f2VarD;
                            if (s2Var.Q0(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            f2Var = 0;
                            if (f2Var != 0) {
                                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                            }
                            this.f5924n.getLifecycle().d(this.f5925o);
                            throw th;
                        }
                    } else {
                        if (r6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.f2 f2Var2 = (kotlinx.coroutines.f2) this.f5921k;
                        ResultKt.throwOnFailure(obj);
                        r6 = f2Var2;
                    }
                    if (r6 != 0) {
                        kotlinx.coroutines.f2.a.b((kotlinx.coroutines.f2) r6, (CancellationException) null, 1, (Object) null);
                    }
                    this.f5924n.getLifecycle().d(this.f5925o);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    f2Var = r6;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(kotlinx.coroutines.p0 p0Var, p008k1.w1 w1Var, p008k1.s2 s2Var, Ref.ObjectRef<e2> objectRef, View view) {
            this.f5914a = p0Var;
            this.f5915b = w1Var;
            this.f5916c = s2Var;
            this.f5917d = objectRef;
            this.f5918e = view;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // androidx.p001lifecycle.b0
        public void onStateChanged(androidx.p001lifecycle.e0 source, androidx.lifecycle.u.a event) throws NoWhenBranchMatchedException {
            switch (a.f5919a[event.ordinal()]) {
                case 1:
                    kotlinx.coroutines.i.d(this.f5914a, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new C0071b(this.f5917d, this.f5916c, source, this, this.f5918e, null), 1, (Object) null);
                    return;
                case 2:
                    p008k1.w1 w1Var = this.f5915b;
                    if (w1Var != null) {
                        w1Var.d();
                    }
                    this.f5916c.P0();
                    return;
                case 3:
                    this.f5916c.z0();
                    return;
                case 4:
                    this.f5916c.i0();
                    return;
                case 5:
                case 6:
                case 7:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lln0/j;", "", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", i = {0, 1}, l = {114, 121}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class c extends SuspendLambda implements Function2<ln0.j<? super Float>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f5931j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5932k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f5933l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ ContentResolver f5934m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Uri f5935n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ d f5936o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ kn0.g<Unit> f5937p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f5938q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, kn0.g<Unit> gVar, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f5934m = contentResolver;
            this.f5935n = uri;
            this.f5936o = dVar;
            this.f5937p = gVar;
            this.f5938q = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f5934m, this.f5935n, this.f5936o, this.f5937p, this.f5938q, continuation);
            cVar.f5933l = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0054  */
        /* JADX WARN: Code duplicated, block: B:21:0x0055  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0082  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.emit(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ln0.j jVar;
            kn0.i it;
            ln0.j jVar2;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f5932k;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    jVar = (ln0.j) this.f5933l;
                    this.f5934m.registerContentObserver(this.f5935n, false, this.f5936o);
                    it = this.f5937p.iterator();
                    this.f5933l = jVar;
                    this.f5931j = it;
                    this.f5932k = 1;
                    objA = it.a(this);
                    if (objA == coroutine_suspended) {
                        jVar2 = jVar;
                        obj = objA;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f5934m.unregisterContentObserver(this.f5936o);
                            return Unit.INSTANCE;
                        }
                        it.next();
                        Float fBoxFloat = Boxing.boxFloat(Settings.Global.getFloat(this.f5938q.getContentResolver(), "animator_duration_scale", 1.0f));
                        this.f5933l = jVar2;
                        this.f5931j = it;
                        this.f5932k = 2;
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    it = (kn0.i) this.f5931j;
                    jVar2 = (ln0.j) this.f5933l;
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        this.f5934m.unregisterContentObserver(this.f5936o);
                        return Unit.INSTANCE;
                    }
                    it.next();
                    Float fBoxFloat2 = Boxing.boxFloat(Settings.Global.getFloat(this.f5938q.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f5933l = jVar2;
                    this.f5931j = it;
                    this.f5932k = 2;
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (kn0.i) this.f5931j;
                    jVar2 = (ln0.j) this.f5933l;
                    ResultKt.throwOnFailure(obj);
                }
                jVar = jVar2;
                this.f5933l = jVar;
                this.f5931j = it;
                this.f5932k = 1;
                objA = it.a(this);
                if (objA == coroutine_suspended) {
                    jVar2 = jVar;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        this.f5934m.unregisterContentObserver(this.f5936o);
                        return Unit.INSTANCE;
                    }
                    it.next();
                    Float fBoxFloat3 = Boxing.boxFloat(Settings.Global.getFloat(this.f5938q.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f5933l = jVar2;
                    this.f5931j = it;
                    this.f5932k = 2;
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                this.f5934m.unregisterContentObserver(this.f5936o);
                throw th;
            }
        }

        public final Object invoke(ln0.j<? super Float> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/s3$d", "Landroid/database/ContentObserver;", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kn0.g<Unit> f5939a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(kn0.g<Unit> gVar, Handler handler) {
            super(handler);
            this.f5939a = gVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            this.f5939a.d(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final p008k1.s2 b(View view, CoroutineContext coroutineContext, androidx.p001lifecycle.u uVar) throws KotlinNothingValueException {
        p008k1.w1 w1Var;
        if (coroutineContext.get(ContinuationInterceptor.Key) == null || coroutineContext.get(p008k1.e1.INSTANCE) == null) {
            coroutineContext = j0.INSTANCE.a().plus(coroutineContext);
        }
        p008k1.e1 e1Var = (p008k1.e1) coroutineContext.get(p008k1.e1.INSTANCE);
        if (e1Var != null) {
            p008k1.w1 w1Var2 = new p008k1.w1(e1Var);
            w1Var2.c();
            w1Var = w1Var2;
        } else {
            w1Var = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CoroutineContext e2Var = (y1.k) coroutineContext.get(y1.k.INSTANCE);
        if (e2Var == null) {
            e2Var = new e2();
            objectRef.element = e2Var;
        }
        CoroutineContext coroutineContextPlus = coroutineContext.plus(w1Var != null ? w1Var : EmptyCoroutineContext.INSTANCE).plus(e2Var);
        p008k1.s2 s2Var = new p008k1.s2(coroutineContextPlus);
        s2Var.z0();
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(coroutineContextPlus);
        if (uVar == null) {
            androidx.p001lifecycle.e0 e0VarA = androidx.p001lifecycle.View.a(view);
            uVar = e0VarA != null ? e0VarA.getLifecycle() : null;
        }
        if (uVar != null) {
            view.addOnAttachStateChangeListener(new a(view, s2Var));
            uVar.a(new b(p0VarA, w1Var, s2Var, objectRef, view));
            return s2Var;
        }
        t2.a.c("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ p008k1.s2 c(View view, CoroutineContext coroutineContext, androidx.p001lifecycle.u uVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i6 & 2) != 0) {
            uVar = null;
        }
        return b(view, coroutineContext, uVar);
    }

    public static final p008k1.t d(View view) {
        p008k1.t tVarF = f(view);
        if (tVarF != null) {
            return tVarF;
        }
        Object parent = view.getParent();
        while (tVarF == null && (parent instanceof View)) {
            View view2 = (View) parent;
            tVarF = f(view2);
            parent = view2.getParent();
        }
        return tVarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow<Float> e(Context context) {
        StateFlow<Float> stateFlow;
        Map<Context, StateFlow<Float>> map = f5911a;
        synchronized (map) {
            try {
                StateFlow<Float> stateFlowC0 = map.get(context);
                if (stateFlowC0 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    kn0.g gVarB = kn0.j.b(-1, (kn0.a) null, (Function1) null, 6, (Object) null);
                    stateFlowC0 = ln0.k.c0(ln0.k.J(new c(contentResolver, uriFor, new d(gVarB, p4.i.a(Looper.getMainLooper())), gVarB, context, null)), kotlinx.coroutines.q0.b(), ln0.n0.a.b(ln0.n0.a, 0L, 0L, 3, (Object) null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, stateFlowC0);
                }
                stateFlow = stateFlowC0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return stateFlow;
    }

    public static final p008k1.t f(View view) {
        Object tag = view.getTag(y1.l.G);
        if (tag instanceof p008k1.t) {
            return (p008k1.t) tag;
        }
        return null;
    }

    private static final View g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    public static final p008k1.s2 h(View view) {
        if (!view.isAttachedToWindow()) {
            t2.a.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewG = g(view);
        p008k1.t tVarF = f(viewG);
        if (tVarF == null) {
            return r3.f5901a.a(viewG);
        }
        if (tVarF instanceof p008k1.s2) {
            return (p008k1.s2) tVarF;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final void i(View view, p008k1.t tVar) {
        view.setTag(y1.l.G, tVar);
    }
}
