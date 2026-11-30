package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.r2;
import n1.y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aH\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\r\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"", "minScale", "maxScale", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isZoomed", "", "onZoomChanged", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState;", "rememberZoomableImageState", "(FFLkotlin/jvm/functions/Function1;Ln1/m;II)Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState;", "ZOOMABLE_IMAGE_MIN_SCALE", "F", "ZOOMABLE_IMAGE_MAX_SCALE", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZoomableImageState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZoomableImageState.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,192:1\n1282#2,6:193\n1282#2,6:199\n1282#2,6:205\n1282#2,6:211\n1282#2,6:217\n*S KotlinDebug\n*F\n+ 1 ZoomableImageState.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageStateKt\n*L\n176#1:193,6\n178#1:199,6\n179#1:205,6\n180#1:211,6\n181#1:217,6\n*E\n"})
public final class ZoomableImageStateKt {
    public static final float ZOOMABLE_IMAGE_MAX_SCALE = 3.0f;
    public static final float ZOOMABLE_IMAGE_MIN_SCALE = 1.0f;

    @NotNull
    public static final ZoomableImageState rememberZoomableImageState(float f, float f2, @Nullable Function1<? super Boolean, Unit> function1, @Nullable n1.m mVar, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = 1.0f;
        }
        final float f3 = f;
        if ((i2 & 2) != 0) {
            f2 = 3.0f;
        }
        float f4 = f2;
        if ((i2 & 4) != 0) {
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.g1
                    public final Object invoke(Object obj) {
                        return ZoomableImageStateKt.rememberZoomableImageState$lambda$0$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN);
            }
            function1 = (Function1) objN;
        }
        Function1<? super Boolean, Unit> function2 = function1;
        if (n1.w.P()) {
            n1.w.Y(1862391484, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.rememberZoomableImageState (ZoomableImageState.kt:176)");
        }
        Object[] objArr = new Object[0];
        int i3 = (i & 14) ^ 6;
        boolean z = (i3 > 4 && mVar.u(f3)) || (i & 6) == 4;
        Object objN2 = mVar.N();
        if (z || objN2 == n1.m.a.a()) {
            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.h1
                public final Object invoke() {
                    return r2.a(f3);
                }
            };
            mVar.G(objN2);
        }
        y1 y1Var = (y1) x1.h.g(objArr, (Function0) objN2, mVar, 0);
        Object[] objArr2 = new Object[0];
        Object objN3 = mVar.N();
        n1.m.a aVar = n1.m.a;
        if (objN3 == aVar.a()) {
            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.i1
                public final Object invoke() {
                    return ZoomableImageStateKt.rememberZoomableImageState$lambda$2$0();
                }
            };
            mVar.G(objN3);
        }
        y1 y1Var2 = (y1) x1.h.g(objArr2, (Function0) objN3, mVar, 48);
        Object[] objArr3 = new Object[0];
        Object objN4 = mVar.N();
        if (objN4 == aVar.a()) {
            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.j1
                public final Object invoke() {
                    return ZoomableImageStateKt.rememberZoomableImageState$lambda$3$0();
                }
            };
            mVar.G(objN4);
        }
        y1 y1Var3 = (y1) x1.h.g(objArr3, (Function0) objN4, mVar, 48);
        boolean zChanged = ((i3 > 4 && mVar.u(f3)) || (i & 6) == 4) | mVar.changed(y1Var) | mVar.changed(y1Var2) | mVar.changed(y1Var3) | ((((i & 112) ^ 48) > 32 && mVar.u(f4)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && mVar.changed(function2)) || (i & 384) == 256);
        Object objN5 = mVar.N();
        if (zChanged || objN5 == aVar.a()) {
            ZoomableImageState zoomableImageState = new ZoomableImageState(y1Var, y1Var2, y1Var3, f3, f4, function2);
            mVar.G(zoomableImageState);
            objN5 = zoomableImageState;
        }
        ZoomableImageState zoomableImageState2 = (ZoomableImageState) objN5;
        if (n1.w.P()) {
            n1.w.X();
        }
        return zoomableImageState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberZoomableImageState$lambda$0$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y1 rememberZoomableImageState$lambda$2$0() {
        return r2.a(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y1 rememberZoomableImageState$lambda$3$0() {
        return r2.a(0.0f);
    }
}
