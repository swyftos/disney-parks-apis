package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aL\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0092\u0001\u0010\u001c\u001a\u00020\u0005*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042K\u0010\u0018\u001aG\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u00102!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00050\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState;", "state", "Lkotlin/Function0;", "", "onTap", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v;", "Lkotlin/ExtensionFunctionType;", "content", "ZoomableImage", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lt2/j0;", "", "isZoomed", "Lkotlin/Function3;", "Lh2/e;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "", "zoom", "onGesture", "Lx3/y;", "velocity", "onGestureEnd", "detectZoomPanGestures", "(Lt2/j0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ZoomableImagePreview", "(Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZoomableImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZoomableImage.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,137:1\n1282#2,6:138\n1282#2,3:151\n1285#2,3:155\n1282#2,6:158\n1282#2,6:164\n1282#2,6:170\n1282#2,6:213\n607#3:144\n604#3,6:145\n605#4:154\n70#5:176\n67#5,9:177\n70#5:219\n67#5,9:220\n77#5:259\n77#5:263\n80#6,6:186\n87#6,3:201\n90#6,2:210\n80#6,6:229\n87#6,3:244\n90#6,2:253\n94#6:258\n94#6:262\n391#7,9:192\n400#7:212\n391#7,9:235\n400#7,3:255\n401#7,2:260\n4360#8,6:204\n4360#8,6:247\n113#9:264\n*S KotlinDebug\n*F\n+ 1 ZoomableImage.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageKt\n*L\n46#1:138,6\n49#1:151,3\n49#1:155,3\n53#1:158,6\n54#1:164,6\n62#1:170,6\n73#1:213,6\n49#1:144\n49#1:145,6\n49#1:154\n50#1:176\n50#1:177,9\n70#1:219\n70#1:220,9\n70#1:259\n50#1:263\n50#1:186,6\n50#1:201,3\n50#1:210,2\n70#1:229,6\n70#1:244,3\n70#1:253,2\n70#1:258\n50#1:262\n50#1:192,9\n50#1:212\n70#1:235,9\n70#1:255,3\n50#1:260,2\n50#1:204,6\n70#1:247,6\n129#1:264\n*E\n"})
public final class ZoomableImageKt {

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageKt$detectZoomPanGestures$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageKt$detectZoomPanGestures$2", f = "ZoomableImage.kt", i = {0, 0, 1, 1, 1, 1}, l = {96, 100}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "velocityTracker", "$this$awaitEachGesture", "velocityTracker", "event", "canceled"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nZoomableImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZoomableImage.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageKt$detectZoomPanGestures$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1761#2,3:138\n1869#2,2:141\n1761#2,3:143\n*S KotlinDebug\n*F\n+ 1 ZoomableImage.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageKt$detectZoomPanGestures$2\n*L\n101#1:138,3\n109#1:141,2\n121#1:143,3\n*E\n"})
    static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Boolean> $isZoomed;
        final /* synthetic */ Function3<h2.e, h2.e, Float, Unit> $onGesture;
        final /* synthetic */ Function1<x3.y, Unit> $onGestureEnd;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function3<? super h2.e, ? super h2.e, ? super Float, Unit> function3, Function1<? super x3.y, Unit> function1, Function0<Boolean> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onGesture = function3;
            this.$onGestureEnd = function1;
            this.$isZoomed = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onGesture, this.$onGestureEnd, this.$isZoomed, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0086  */
        /* JADX WARN: Code duplicated, block: B:71:0x007a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:72:0x0092 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:2: B:24:0x0080->B:73:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0062 -> B:18:0x0065). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 334
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void ZoomableImage(@Nullable androidx.compose.ui.e eVar, @Nullable ZoomableImageState zoomableImageState, @Nullable Function0<Unit> function0, @NotNull final Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final ZoomableImageState zoomableImageStateRememberZoomableImageState;
        Function0<Unit> function1;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(function3, "content");
        n1.m mVarA = mVar.A(347031637);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                zoomableImageStateRememberZoomableImageState = zoomableImageState;
                int i5 = mVarA.P(zoomableImageStateRememberZoomableImageState) ? 32 : 16;
                i3 |= i5;
            } else {
                zoomableImageStateRememberZoomableImageState = zoomableImageState;
            }
            i3 |= i5;
        } else {
            zoomableImageStateRememberZoomableImageState = zoomableImageState;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i & 384) == 0) {
                i3 |= mVarA.P(function1) ? 256 : 128;
            }
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function3) ? 2048 : 1024;
        }
        boolean z = true;
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
                if ((i2 & 2) != 0) {
                    zoomableImageStateRememberZoomableImageState = ZoomableImageStateKt.rememberZoomableImageState(0.0f, 0.0f, null, mVarA, 0, 7);
                    i3 &= -113;
                }
                if (i6 != 0) {
                    Object objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.u0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
            } else {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                eVar3 = eVar2;
                z = true;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(347031637, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImage (ZoomableImage.kt:47)");
            }
            Object objN2 = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN2);
            }
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN2;
            androidx.compose.ui.e eVarA = x2.a(eVar3, WidgetTestTags.ZOOMABLE_IMAGE);
            boolean zP = mVarA.P(zoomableImageStateRememberZoomableImageState);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.v0
                    public final Object invoke(Object obj) {
                        return ZoomableImageKt.ZoomableImage$lambda$1$0(zoomableImageStateRememberZoomableImageState, (x3.r) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarA2 = androidx.compose.ui.layout.s.a(eVarA, (Function1) objN3);
            boolean zP2 = mVarA.P(p0Var) | mVarA.P(zoomableImageStateRememberZoomableImageState) | ((i3 & 896) == 256 ? z : false);
            Object objN4 = mVarA.N();
            if (zP2 || objN4 == aVar.a()) {
                objN4 = new ZoomableImageKt$ZoomableImage$3$1(p0Var, zoomableImageStateRememberZoomableImageState, function1);
                mVarA.G(objN4);
            }
            androidx.compose.ui.e eVarD = t2.t0.d(eVarA2, zoomableImageStateRememberZoomableImageState, function1, (PointerInputEventHandler) objN4);
            boolean zP3 = mVarA.P(zoomableImageStateRememberZoomableImageState) | mVarA.P(p0Var);
            Object objN5 = mVarA.N();
            if (zP3 || objN5 == aVar.a()) {
                objN5 = new ZoomableImageKt$ZoomableImage$4$1(zoomableImageStateRememberZoomableImageState, p0Var);
                mVarA.G(objN5);
            }
            androidx.compose.ui.e eVarC = t2.t0.c(eVarD, zoomableImageStateRememberZoomableImageState, (PointerInputEventHandler) objN5);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarC);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            boolean zP4 = mVarA.P(zoomableImageStateRememberZoomableImageState);
            Object objN6 = mVarA.N();
            if (zP4 || objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.w0
                    public final Object invoke(Object obj) {
                        return ZoomableImageKt.ZoomableImage$lambda$4$0$0(zoomableImageStateRememberZoomableImageState, (androidx.compose.ui.graphics.x0) obj);
                    }
                };
                mVarA.G(objN6);
            }
            androidx.compose.ui.e eVarA3 = androidx.compose.ui.graphics.w0.a(eVarF, (Function1) objN6);
            int i7 = i3 & 7168;
            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarA3);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI2, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            function3.invoke(wVar, mVarA, Integer.valueOf(((i7 >> 6) & 112) | 6));
            mVarA.i();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        final ZoomableImageState zoomableImageState2 = zoomableImageStateRememberZoomableImageState;
        final Function0<Unit> function2 = function1;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.x0
                public final Object invoke(Object obj, Object obj2) {
                    return ZoomableImageKt.ZoomableImage$lambda$5(eVar3, zoomableImageState2, function2, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableImage$lambda$1$0(ZoomableImageState zoomableImageState, x3.r rVar) {
        zoomableImageState.m426onSizeChangedozmzZPI$photopass_release(rVar.j());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableImage$lambda$4$0$0(ZoomableImageState zoomableImageState, androidx.compose.ui.graphics.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "$this$graphicsLayer");
        x0Var.z(zoomableImageState.getScale());
        x0Var.D(zoomableImageState.getScale());
        x0Var.G(zoomableImageState.getOffsetX());
        x0Var.f(zoomableImageState.getOffsetY());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableImage$lambda$5(androidx.compose.ui.e eVar, ZoomableImageState zoomableImageState, Function0 function0, Function3 function3, int i, int i2, n1.m mVar, int i3) {
        ZoomableImage(eVar, zoomableImageState, function0, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void ZoomableImagePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1113057585);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1113057585, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImagePreview (ZoomableImage.kt:127)");
            }
            ZoomableImage(i3.r(androidx.compose.ui.e.a, x3.h.h(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT)), null, null, ComposableSingletons$ZoomableImageKt.INSTANCE.m411getLambda$331935896$photopass_release(), mVarA, 3078, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.t0
                public final Object invoke(Object obj, Object obj2) {
                    return ZoomableImageKt.ZoomableImagePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableImagePreview$lambda$0(int i, n1.m mVar, int i2) {
        ZoomableImagePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object detectZoomPanGestures(t2.j0 j0Var, Function0<Boolean> function0, Function3<? super h2.e, ? super h2.e, ? super Float, Unit> function3, Function1<? super x3.y, Unit> function1, Continuation<? super Unit> continuation) {
        Object objD = d0.y0.d(j0Var, new AnonymousClass2(function3, function1, function0, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }
}
