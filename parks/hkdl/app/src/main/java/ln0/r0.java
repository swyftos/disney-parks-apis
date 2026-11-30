package ln0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import c0.w0;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import e2.e;
import h0.h;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import u2.d0;
import u3.n;
import u3.y;
import z.c;
import z.e0;
import z.l;
import z.o;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001af\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "isRefreshing", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onRefresh", "Lkotlin/Function0;", "loadingUi", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "content", "e", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPullToRefreshContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefreshContainer.kt\ncom/disney/hkdlfulfillment/view/compose/PullToRefreshContainerKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,106:1\n607#2:107\n604#2,6:108\n1282#3,3:114\n1285#3,3:118\n1282#3,6:121\n1282#3,6:127\n1282#3,6:170\n1282#3,6:176\n605#4:117\n70#5:133\n67#5,9:134\n77#5:185\n80#6,6:143\n87#6,3:158\n90#6,2:167\n94#6:184\n391#7,9:149\n400#7:169\n401#7,2:182\n4360#8,6:161\n32#9:186\n80#10:187\n*S KotlinDebug\n*F\n+ 1 PullToRefreshContainer.kt\ncom/disney/hkdlfulfillment/view/compose/PullToRefreshContainerKt\n*L\n36#1:107\n36#1:108,6\n36#1:114,3\n36#1:118,3\n38#1:121,6\n44#1:127,6\n97#1:170,6\n99#1:176,6\n36#1:117\n90#1:133\n90#1:134,9\n90#1:185\n90#1:143,6\n90#1:158,3\n90#1:167,2\n90#1:184\n90#1:149,9\n90#1:169\n90#1:182,2\n90#1:161,6\n97#1:186\n97#1:187\n*E\n"})
public final class r0 {

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ol/r0$a", "Lp2/a;", "Le2/e;", "available", "Lp2/e;", "source", "Q1", "(JI)J", "Lu3/y;", "consumed", "K", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nPullToRefreshContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefreshContainer.kt\ncom/disney/hkdlfulfillment/view/compose/PullToRefreshContainerKt$PullToRefreshContainer$nestedScrollConnection$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,106:1\n69#2:107\n69#2:114\n70#3:108\n53#3,3:111\n70#3:115\n22#4:109\n22#4:116\n30#5:110\n*S KotlinDebug\n*F\n+ 1 PullToRefreshContainer.kt\ncom/disney/hkdlfulfillment/view/compose/PullToRefreshContainerKt$PullToRefreshContainer$nestedScrollConnection$1$1\n*L\n50#1:107\n59#1:114\n50#1:108\n56#1:111,3\n59#1:115\n50#1:109\n59#1:116\n56#1:110\n*E\n"})
    public static final class a implements p2.a {
        final /* synthetic */ LazyListState a;
        final /* synthetic */ boolean b;
        final /* synthetic */ float c;
        final /* synthetic */ p0 d;
        final /* synthetic */ z.b<Float, o> e;
        final /* synthetic */ float f;
        final /* synthetic */ float g;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> h;

        /* JADX INFO: renamed from: ol.r0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.PullToRefreshContainerKt$PullToRefreshContainer$nestedScrollConnection$1$1", f = "PullToRefreshContainer.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {75, 80, 85}, m = "onPostFling-RZ2iAVY", n = {"$v$c$androidx-compose-ui-unit-Velocity$-consumed$0", "$v$c$androidx-compose-ui-unit-Velocity$-available$0", "isAtTop", "$v$c$androidx-compose-ui-unit-Velocity$-consumed$0", "$v$c$androidx-compose-ui-unit-Velocity$-available$0", "isAtTop", "$v$c$androidx-compose-ui-unit-Velocity$-consumed$0", "$v$c$androidx-compose-ui-unit-Velocity$-available$0", "isAtTop"}, s = {"J$0", "J$1", "I$0", "J$0", "J$1", "I$0", "J$0", "J$1", "I$0"}, v = 1)
        static final class C0141a extends ContinuationImpl {
            long j;
            long k;
            int l;
            /* synthetic */ Object m;
            int o;

            C0141a(Continuation<? super C0141a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.o |= Integer.MIN_VALUE;
                return a.this.K(0L, 0L, this);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.PullToRefreshContainerKt$PullToRefreshContainer$nestedScrollConnection$1$1$onPreScroll$1", f = "PullToRefreshContainer.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"newOffset"}, s = {"F$0"}, v = 1)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            float j;
            int k;
            final /* synthetic */ z.b<Float, o> l;
            final /* synthetic */ float m;
            final /* synthetic */ float n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(z.b<Float, o> bVar, float f, float f2, Continuation<? super b> continuation) {
                super(2, continuation);
                this.l = bVar;
                this.m = f;
                this.n = f2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.l, this.m, this.n, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.k;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    float fCoerceIn = RangesKt.coerceIn(((Number) this.l.m()).floatValue() + this.m, BitmapDescriptorFactory.HUE_RED, this.n);
                    z.b<Float, o> bVar = this.l;
                    Float fBoxFloat = Boxing.boxFloat(fCoerceIn);
                    this.j = fCoerceIn;
                    this.k = 1;
                    if (bVar.t(fBoxFloat, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.PullToRefreshContainerKt$PullToRefreshContainer$nestedScrollConnection$1$1$onPreScroll$2", f = "PullToRefreshContainer.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ z.b<Float, o> k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(z.b<Float, o> bVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.k = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    z.b<Float, o> bVar = this.k;
                    Float fBoxFloat = Boxing.boxFloat(BitmapDescriptorFactory.HUE_RED);
                    u2 u2VarL = l.l(300, 0, (e0) null, 6, (Object) null);
                    this.j = 1;
                    if (z.b.f(bVar, fBoxFloat, u2VarL, (Object) null, (Function1) null, this, 12, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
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

        a(LazyListState lazyListState, boolean z, float f, p0 p0Var, z.b<Float, o> bVar, float f2, float f3, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
            this.a = lazyListState;
            this.b = z;
            this.c = f;
            this.d = p0Var;
            this.e = bVar;
            this.f = f2;
            this.g = f3;
            this.h = function1;
        }

        public /* bridge */ Object F0(long j, Continuation<? super y> continuation) {
            return super.F0(j, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:8:0x0018  */
        public Object K(long j, long j2, Continuation<? super y> continuation) {
            C0141a c0141a;
            int i;
            long j3;
            long j4;
            int i2;
            long j5;
            C0141a c0141a2;
            long j6;
            long j7;
            int i3;
            Object objK;
            if (continuation instanceof C0141a) {
                c0141a = (C0141a) continuation;
                int i4 = c0141a.o;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c0141a.o = i4 - Integer.MIN_VALUE;
                } else {
                    c0141a = new C0141a(continuation);
                }
            } else {
                c0141a = new C0141a(continuation);
            }
            C0141a c0141a3 = c0141a;
            Object obj = c0141a3.m;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = c0141a3.o;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = c0141a3.l;
                    long j8 = c0141a3.k;
                    long j9 = c0141a3.j;
                    ResultKt.throwOnFailure(obj);
                    j4 = j8;
                    j3 = j9;
                } else {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    i3 = c0141a3.l;
                    j6 = c0141a3.k;
                    j7 = c0141a3.j;
                    ResultKt.throwOnFailure(obj);
                    c0141a2 = c0141a3;
                }
                i2 = i3;
                j5 = j7;
                c0141a2.j = j5;
                c0141a2.k = j6;
                c0141a2.l = i2;
                c0141a2.o = 3;
                objK = super.K(j5, j6, c0141a2);
                if (objK == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objK;
            }
            ResultKt.throwOnFailure(obj);
            i = (this.a.getFirstVisibleItemIndex() == 0 && this.a.getFirstVisibleItemScrollOffset() == 0) ? 1 : 0;
            if (((Number) this.e.m()).floatValue() >= this.g && i != 0 && !this.b) {
                Function1<Continuation<? super Unit>, Object> function1 = this.h;
                j3 = j;
                c0141a3.j = j3;
                j4 = j2;
                c0141a3.k = j4;
                c0141a3.l = i;
                c0141a3.o = 1;
                if (function1.invoke(c0141a3) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            j3 = j;
            j4 = j2;
            i2 = i;
            j5 = j3;
            long j10 = j4;
            if (((Number) this.e.m()).floatValue() <= BitmapDescriptorFactory.HUE_RED || this.b) {
                c0141a2 = c0141a3;
                j6 = j10;
                c0141a2.j = j5;
                c0141a2.k = j6;
                c0141a2.l = i2;
                c0141a2.o = 3;
                objK = super.K(j5, j6, c0141a2);
                if (objK == coroutine_suspended) {
                    return objK;
                }
            } else {
                z.b<Float, o> bVar = this.e;
                Float fBoxFloat = Boxing.boxFloat(BitmapDescriptorFactory.HUE_RED);
                u2 u2VarL = l.l(C4Constants.HttpError.STATUS_MAX, 0, (e0) null, 6, (Object) null);
                c0141a3.j = j5;
                c0141a3.k = j10;
                c0141a3.l = i2;
                c0141a3.o = 2;
                c0141a2 = c0141a3;
                if (z.b.f(bVar, fBoxFloat, u2VarL, (Object) null, (Function1) null, c0141a2, 12, (Object) null) != coroutine_suspended) {
                    j7 = j5;
                    j6 = j10;
                    i3 = i2;
                    i2 = i3;
                    j5 = j7;
                    c0141a2.j = j5;
                    c0141a2.k = j6;
                    c0141a2.l = i2;
                    c0141a2.o = 3;
                    objK = super.K(j5, j6, c0141a2);
                    if (objK == coroutine_suspended) {
                        return objK;
                    }
                }
            }
            return coroutine_suspended;
        }

        public long Q1(long available, int source) {
            if (this.a.getFirstVisibleItemIndex() == 0 && this.a.getFirstVisibleItemScrollOffset() == 0 && !this.b) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (available & 4294967295L)) * this.c;
                i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(this.e, fIntBitsToFloat, this.f, null), 3, (Object) null);
                return e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED) << 32));
            }
            if (Float.intBitsToFloat((int) (available & 4294967295L)) >= BitmapDescriptorFactory.HUE_RED || ((Number) this.e.m()).floatValue() <= BitmapDescriptorFactory.HUE_RED || this.b) {
                return e.b.c();
            }
            i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(this.e, null), 3, (Object) null);
            return e.b.c();
        }

        public /* bridge */ long g0(long j, long j2, int i) {
            return super.g0(j, j2, i);
        }
    }

    public static final void e(Modifier modifier, final boolean z, final Function1<? super Continuation<? super Unit>, ? extends Object> function1, final Function2<? super Composer, ? super Integer, Unit> function2, final Function1<? super LazyListScope, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        Modifier modifier4;
        int i4;
        LazyListState lazyListState;
        Intrinsics.checkNotNullParameter(function1, "onRefresh");
        Intrinsics.checkNotNullParameter(function2, "loadingUi");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerD = composer.D(1065609070);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i3 |= composerD.w(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function3) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            Modifier modifier5 = i5 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(1065609070, i3, -1, "com.disney.hkdlfulfillment.view.compose.PullToRefreshContainer (PullToRefreshContainer.kt:33)");
            }
            LazyListState lazyListStateC = b.c(0, 0, composerD, 0, 3);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            p0 p0Var = (p0) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = c.b(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                composerD.I(objO2);
            }
            final z.b bVar = (z.b) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                Modifier modifier6 = modifier5;
                lazyListState = lazyListStateC;
                i4 = i3;
                modifier4 = modifier6;
                a aVar2 = new a(lazyListState, z2, 0.25f, p0Var, bVar, 150.0f, 120.0f, function1);
                composerD.I(aVar2);
                objO3 = aVar2;
            } else {
                modifier4 = modifier5;
                i4 = i3;
                lazyListState = lazyListStateC;
            }
            Modifier modifierB = androidx.compose.ui.input.nestedscroll.a.b(modifier4, (a) objO3, (p2.b) null, 2, (Object) null);
            d0 d0VarI = p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierB);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            v vVar = v.a;
            Modifier modifierD = g3.d(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            boolean zR = composerD.R(bVar);
            Object objO4 = composerD.O();
            if (zR || objO4 == aVar.a()) {
                objO4 = new Function1() { // from class: ol.n0
                    public final Object invoke(Object obj) {
                        return r0.f(bVar, (u3.d) obj);
                    }
                };
                composerD.I(objO4);
            }
            Modifier modifierC = e2.c(modifierD, (Function1) objO4);
            int i6 = i4;
            boolean z3 = ((i6 & 7168) == 2048) | ((57344 & i6) == 16384);
            Object objO5 = composerD.O();
            if (z3 || objO5 == aVar.a()) {
                objO5 = new Function1() { // from class: ol.o0
                    public final Object invoke(Object obj) {
                        return r0.g(function3, function2, (LazyListScope) obj);
                    }
                };
                composerD.I(objO5);
            }
            Modifier modifier7 = modifier4;
            composer2 = composerD;
            LazyDslKt.LazyColumn(modifierC, lazyListState, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO5, composer2, 0, 508);
            composer2.l();
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier7;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.p0
                public final Object invoke(Object obj, Object obj2) {
                    return r0.i(modifier3, z, function1, function2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n f(z.b bVar, u3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$offset");
        return n.c(n.d((((long) MathKt.roundToInt(((Number) bVar.m()).floatValue())) & 4294967295L) | (((long) 0) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function1 function1, final Function2 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, "loading_ui", (Object) null, s1.v.c(-1751013069, true, new Function3() { // from class: ol.q0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return r0.h(function2, (h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        function1.invoke(lazyListScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-1751013069, i, -1, "com.disney.hkdlfulfillment.view.compose.PullToRefreshContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PullToRefreshContainer.kt:100)");
            }
            function2.invoke(composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, boolean z, Function1 function1, Function2 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        e(modifier, z, function1, function2, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
