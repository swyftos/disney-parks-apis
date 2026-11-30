package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.core.app.NotificationCompat;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010\"&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\",\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0003\"\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0000*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001e\u0010!\u001a\u00020\u000e*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Landroid/view/View;", "Ln1/y;", "d", "(Landroid/view/View;)Ln1/y;", "Landroid/content/Context;", "applicationContext", "Lkotlinx/coroutines/flow/StateFlow;", "", "e", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/lifecycle/u;", "lifecycle", "Ln1/j3;", "b", "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/u;)Ln1/j3;", "", "a", "Ljava/util/Map;", "animationScale", "value", "f", "i", "(Landroid/view/View;Ln1/y;)V", "compositionContext", "g", "(Landroid/view/View;)Landroid/view/View;", "contentChild", "h", "(Landroid/view/View;)Ln1/j3;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "windowRecomposer", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n32#2:437\n381#3,7:438\n57#4,4:445\n78#4,5:450\n1#5:449\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n*L\n97#1:437\n98#1:438,7\n292#1:445,4\n348#1:450,5\n*E\n"})
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Map<Context, StateFlow<Float>> f5978a = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/u3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p008n1.j3 f5980b;

        a(View view, p008n1.j3 j3Var) {
            this.f5979a = view;
            this.f5980b = j3Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v5) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v5) {
            this.f5979a.removeOnAttachStateChangeListener(this);
            this.f5980b.i0();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/u3$b", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", NotificationCompat.CATEGORY_EVENT, "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements androidx.lifecycle.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p0 f5981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p008n1.k2 f5982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p008n1.j3 f5983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<f2> f5984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f5985e;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f5986a;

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
                f5986a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", i = {0}, l = {388}, m = "invokeSuspend", n = {"durationScaleJob"}, s = {"L$0"})
        static final class C0068b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f5987o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f5988p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f5989q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p008n1.j3 f5990r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ androidx.lifecycle.e0 f5991s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ b f5992t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ View f5993u;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$b$b$a */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", f = "WindowRecomposer.android.kt", i = {}, l = {383}, m = "invokeSuspend", n = {}, s = {})
            static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f5994o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ StateFlow<Float> f5995p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ f2 f5996q;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$b$b$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "scaleFactor", "", "a", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
                static final class C0069a<T> implements po0.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ f2 f5997a;

                    C0069a(f2 f2Var) {
                        this.f5997a = f2Var;
                    }

                    public final Object a(float f6, Continuation<? super Unit> continuation) {
                        this.f5997a.d(f6);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return a(((Number) obj).floatValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(StateFlow<Float> stateFlow, f2 f2Var, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f5995p = stateFlow;
                    this.f5996q = f2Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f5995p, this.f5996q, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f5994o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Float> stateFlow = this.f5995p;
                        C0069a c0069a = new C0069a(this.f5996q);
                        this.f5994o = 1;
                        if (stateFlow.collect(c0069a, this) == coroutine_suspended) {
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
            C0068b(Ref.ObjectRef<f2> objectRef, p008n1.j3 j3Var, androidx.lifecycle.e0 e0Var, b bVar, View view, Continuation<? super C0068b> continuation) {
                super(2, continuation);
                this.f5989q = objectRef;
                this.f5990r = j3Var;
                this.f5991s = e0Var;
                this.f5992t = bVar;
                this.f5993u = view;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0068b c0068b = new C0068b(this.f5989q, this.f5990r, this.f5991s, this.f5992t, this.f5993u, continuation);
                c0068b.f5988p = obj;
                return c0068b;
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
                ?? r6 = this.f5987o;
                try {
                    if (r6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f5988p;
                        try {
                            f2 f2Var2 = (f2) this.f5989q.element;
                            if (f2Var2 != null) {
                                StateFlow stateFlowE = u3.e(this.f5993u.getContext().getApplicationContext());
                                f2Var2.d(((Number) stateFlowE.getValue()).floatValue());
                                f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(stateFlowE, f2Var2, null), 3, (Object) null);
                            } else {
                                f2VarD = null;
                            }
                            p008n1.j3 j3Var = this.f5990r;
                            this.f5988p = f2VarD;
                            this.f5987o = 1;
                            r6 = f2VarD;
                            if (j3Var.Q0(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            f2Var = 0;
                            if (f2Var != 0) {
                                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                            }
                            this.f5991s.getLifecycle().d(this.f5992t);
                            throw th;
                        }
                    } else {
                        if (r6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.f2 f2Var3 = (kotlinx.coroutines.f2) this.f5988p;
                        ResultKt.throwOnFailure(obj);
                        r6 = f2Var3;
                    }
                    if (r6 != 0) {
                        kotlinx.coroutines.f2.a.b((kotlinx.coroutines.f2) r6, (CancellationException) null, 1, (Object) null);
                    }
                    this.f5991s.getLifecycle().d(this.f5992t);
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

        b(kotlinx.coroutines.p0 p0Var, p008n1.k2 k2Var, p008n1.j3 j3Var, Ref.ObjectRef<f2> objectRef, View view) {
            this.f5981a = p0Var;
            this.f5982b = k2Var;
            this.f5983c = j3Var;
            this.f5984d = objectRef;
            this.f5985e = view;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public void onStateChanged(androidx.lifecycle.e0 source, androidx.lifecycle.u.a event) throws NoWhenBranchMatchedException {
            switch (a.f5986a[event.ordinal()]) {
                case 1:
                    kotlinx.coroutines.i.d(this.f5981a, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new C0068b(this.f5984d, this.f5983c, source, this, this.f5985e, null), 1, (Object) null);
                    return;
                case 2:
                    p008n1.k2 k2Var = this.f5982b;
                    if (k2Var != null) {
                        k2Var.e();
                    }
                    this.f5983c.P0();
                    return;
                case 3:
                    this.f5983c.z0();
                    return;
                case 4:
                    this.f5983c.i0();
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

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpo0/j;", "", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", i = {0, 1}, l = {114, 121}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class c extends SuspendLambda implements Function2<po0.j<? super Float>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f5998o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f5999p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f6000q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ContentResolver f6001r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Uri f6002s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ d f6003t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ oo0.g<Unit> f6004u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f6005v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, oo0.g<Unit> gVar, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f6001r = contentResolver;
            this.f6002s = uri;
            this.f6003t = dVar;
            this.f6004u = gVar;
            this.f6005v = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f6001r, this.f6002s, this.f6003t, this.f6004u, this.f6005v, continuation);
            cVar.f6000q = obj;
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
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.f5999p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.f5998o
                oo0.i r1 = (oo0.i) r1
                java.lang.Object r4 = r8.f6000q
                po0.j r4 = (po0.j) r4
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L25:
                java.lang.Object r1 = r8.f5998o
                oo0.i r1 = (oo0.i) r1
                java.lang.Object r4 = r8.f6000q
                po0.j r4 = (po0.j) r4
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.f6000q
                po0.j r9 = (po0.j) r9
                android.content.ContentResolver r1 = r8.f6001r
                android.net.Uri r4 = r8.f6002s
                r5 = 0
                androidx.compose.ui.platform.u3$d r6 = r8.f6003t
                r1.registerContentObserver(r4, r5, r6)
                oo0.g<kotlin.Unit> r1 = r8.f6004u     // Catch: java.lang.Throwable -> L1b
                oo0.i r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.f6000q = r9     // Catch: java.lang.Throwable -> L1b
                r8.f5998o = r1     // Catch: java.lang.Throwable -> L1b
                r8.f5999p = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.b(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                goto L81
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.f6005v     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)     // Catch: java.lang.Throwable -> L1b
                r8.f6000q = r4     // Catch: java.lang.Throwable -> L1b
                r8.f5998o = r1     // Catch: java.lang.Throwable -> L1b
                r8.f5999p = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.emit(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
            L81:
                return r0
            L82:
                android.content.ContentResolver r9 = r8.f6001r
                androidx.compose.ui.platform.u3$d r8 = r8.f6003t
                r9.unregisterContentObserver(r8)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L8c:
                android.content.ContentResolver r0 = r8.f6001r
                androidx.compose.ui.platform.u3$d r8 = r8.f6003t
                r0.unregisterContentObserver(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u3.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(po0.j<? super Float> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/u3$d", "Landroid/database/ContentObserver;", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oo0.g<Unit> f6006a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(oo0.g<Unit> gVar, Handler handler) {
            super(handler);
            this.f6006a = gVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            this.f6006a.e(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final p008n1.j3 b(@NotNull View view, @NotNull CoroutineContext coroutineContext, @Nullable androidx.lifecycle.u uVar) throws KotlinNothingValueException {
        p008n1.k2 k2Var;
        if (coroutineContext.get(ContinuationInterceptor.Key) == null || coroutineContext.get(p008n1.r1.INSTANCE) == null) {
            coroutineContext = j0.INSTANCE.a().plus(coroutineContext);
        }
        p008n1.r1 r1Var = (p008n1.r1) coroutineContext.get(p008n1.r1.INSTANCE);
        if (r1Var != null) {
            p008n1.k2 k2Var2 = new p008n1.k2(r1Var);
            k2Var2.d();
            k2Var = k2Var2;
        } else {
            k2Var = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CoroutineContext f2Var = (b2.k) coroutineContext.get(b2.k.INSTANCE);
        if (f2Var == null) {
            f2Var = new f2();
            objectRef.element = f2Var;
        }
        CoroutineContext coroutineContextPlus = coroutineContext.plus(k2Var != null ? k2Var : EmptyCoroutineContext.INSTANCE).plus(f2Var);
        p008n1.j3 j3Var = new p008n1.j3(coroutineContextPlus);
        j3Var.z0();
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(coroutineContextPlus);
        if (uVar == null) {
            androidx.lifecycle.e0 e0VarA = androidx.lifecycle.y1.a(view);
            uVar = e0VarA != null ? e0VarA.getLifecycle() : null;
        }
        if (uVar != null) {
            view.addOnAttachStateChangeListener(new a(view, j3Var));
            uVar.a(new b(p0VarA, k2Var, j3Var, objectRef, view));
            return j3Var;
        }
        w2.a.c("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ p008n1.j3 c(View view, CoroutineContext coroutineContext, androidx.lifecycle.u uVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i6 & 2) != 0) {
            uVar = null;
        }
        return b(view, coroutineContext, uVar);
    }

    @Nullable
    public static final p008n1.y d(@NotNull View view) {
        p008n1.y yVarF = f(view);
        if (yVarF != null) {
            return yVarF;
        }
        Object parent = view.getParent();
        while (yVarF == null && (parent instanceof View)) {
            View view2 = (View) parent;
            yVarF = f(view2);
            parent = view2.getParent();
        }
        return yVarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow<Float> e(Context context) {
        StateFlow<Float> stateFlow;
        Map<Context, StateFlow<Float>> map = f5978a;
        synchronized (map) {
            try {
                StateFlow<Float> stateFlowE0 = map.get(context);
                if (stateFlowE0 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    oo0.g gVarB = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
                    stateFlowE0 = po0.k.e0(po0.k.K(new c(contentResolver, uriFor, new d(gVarB, t4.i.a(Looper.getMainLooper())), gVarB, context, null)), kotlinx.coroutines.q0.b(), po0.n0.a.b(po0.n0.a, 0L, 0L, 3, (Object) null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, stateFlowE0);
                }
                stateFlow = stateFlowE0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return stateFlow;
    }

    @Nullable
    public static final p008n1.y f(@NotNull View view) {
        Object tag = view.getTag(b2.l.androidx_compose_ui_view_composition_context);
        if (tag instanceof p008n1.y) {
            return (p008n1.y) tag;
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

    @NotNull
    public static final p008n1.j3 h(@NotNull View view) {
        if (!view.isAttachedToWindow()) {
            w2.a.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewG = g(view);
        p008n1.y yVarF = f(viewG);
        if (yVarF == null) {
            return t3.f5962a.a(viewG);
        }
        if (yVarF instanceof p008n1.j3) {
            return (p008n1.j3) yVarF;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final void i(@NotNull View view, @Nullable p008n1.y yVar) {
        view.setTag(b2.l.androidx_compose_ui_view_composition_context, yVar);
    }
}
