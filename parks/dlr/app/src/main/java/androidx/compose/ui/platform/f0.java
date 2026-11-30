package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\t\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\".\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/e1;", "other", "", "h", "([F[F)V", "", "x", "y", "tmpMatrix", "i", "([FFF[F)V", "m1", "", "row", "m2", "column", "e", "([FI[FI)F", "Landroid/view/View;", "", "d", "(Landroid/view/View;Landroid/view/View;)Z", "Lc3/b;", "f", "(Landroid/view/View;)Lc3/b;", "Lkotlin/Function1;", "Lo3/m0;", "a", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "setPlatformTextInputServiceInterceptor", "(Lkotlin/jvm/functions/Function1;)V", "platformTextInputServiceInterceptor", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView_androidKt\n+ 2 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,3317:1\n52#2,2:3318\n52#2,2:3320\n52#2,2:3322\n52#2,2:3324\n52#2,2:3326\n52#2,2:3328\n52#2,2:3330\n52#2,2:3332\n52#2,2:3334\n52#2,2:3336\n52#2,2:3338\n52#2,2:3340\n52#2,2:3342\n52#2,2:3344\n52#2,2:3346\n52#2,2:3348\n49#2:3350\n49#2:3351\n49#2:3352\n49#2:3353\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView_androidKt\n*L\n3126#1:3318,2\n3127#1:3320,2\n3128#1:3322,2\n3129#1:3324,2\n3130#1:3326,2\n3131#1:3328,2\n3132#1:3330,2\n3133#1:3332,2\n3134#1:3334,2\n3135#1:3336,2\n3136#1:3338,2\n3137#1:3340,2\n3138#1:3342,2\n3139#1:3344,2\n3140#1:3346,2\n3141#1:3348,2\n3153#1:3350\n3154#1:3351\n3155#1:3352\n3156#1:3353\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static Function1<? super o3.m0, ? extends o3.m0> f5729a = a.f5730l;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo3/m0;", "it", "a", "(Lo3/m0;)Lo3/m0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<o3.m0, o3.m0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5730l = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o3.m0 invoke(o3.m0 m0Var) {
            return m0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(View view, View view2) {
        if (Intrinsics.areEqual(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    private static final float e(float[] fArr, int i6, float[] fArr2, int i7) {
        int i8 = i6 * 4;
        return (fArr[i8] * fArr2[i7]) + (fArr[i8 + 1] * fArr2[4 + i7]) + (fArr[i8 + 2] * fArr2[8 + i7]) + (fArr[i8 + 3] * fArr2[12 + i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c3.b f(View view) {
        c3.c.c(view, 1);
        return c3.c.b(view);
    }

    @NotNull
    public static final Function1<o3.m0, o3.m0> g() {
        return f5729a;
    }

    private static final void h(float[] fArr, float[] fArr2) {
        float fE = e(fArr2, 0, fArr, 0);
        float fE2 = e(fArr2, 0, fArr, 1);
        float fE3 = e(fArr2, 0, fArr, 2);
        float fE4 = e(fArr2, 0, fArr, 3);
        float fE5 = e(fArr2, 1, fArr, 0);
        float fE6 = e(fArr2, 1, fArr, 1);
        float fE7 = e(fArr2, 1, fArr, 2);
        float fE8 = e(fArr2, 1, fArr, 3);
        float fE9 = e(fArr2, 2, fArr, 0);
        float fE10 = e(fArr2, 2, fArr, 1);
        float fE11 = e(fArr2, 2, fArr, 2);
        float fE12 = e(fArr2, 2, fArr, 3);
        float fE13 = e(fArr2, 3, fArr, 0);
        float fE14 = e(fArr2, 3, fArr, 1);
        float fE15 = e(fArr2, 3, fArr, 2);
        float fE16 = e(fArr2, 3, fArr, 3);
        fArr[0] = fE;
        fArr[1] = fE2;
        fArr[2] = fE3;
        fArr[3] = fE4;
        fArr[4] = fE5;
        fArr[5] = fE6;
        fArr[6] = fE7;
        fArr[7] = fE8;
        fArr[8] = fE9;
        fArr[9] = fE10;
        fArr[10] = fE11;
        fArr[11] = fE12;
        fArr[12] = fE13;
        fArr[13] = fE14;
        fArr[14] = fE15;
        fArr[15] = fE16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(float[] fArr, float f6, float f7, float[] fArr2) {
        androidx.compose.ui.graphics.e1.i(fArr2);
        androidx.compose.ui.graphics.e1.q(fArr2, f6, f7, 0.0f, 4, null);
        h(fArr, fArr2);
    }
}
