package vi0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.c3;
import androidx.compose.ui.platform.g1;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.s;
import n1.b3;
import n1.h0;
import n1.m;
import n1.w;
import n1.w2;
import n1.w3;
import n1.x2;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/ui/a;", "uiClient", "Lkotlin/Function0;", "", "onExit", "Lvi0/l;", "globalState", "f", "(Lcom/salesforce/android/smi/ui/a;Lkotlin/jvm/functions/Function0;Lvi0/l;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalMessagingInAppUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMessagingInAppUI.kt\ncom/salesforce/android/smi/ui/internal/InternalMessagingInAppUIKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,52:1\n75#2:53\n75#2:54\n75#2:61\n75#2:62\n1282#3,6:55\n1282#3,6:63\n*S KotlinDebug\n*F\n+ 1 InternalMessagingInAppUI.kt\ncom/salesforce/android/smi/ui/internal/InternalMessagingInAppUIKt\n*L\n26#1:53\n49#1:54\n30#1:61\n31#1:62\n50#1:55,6\n35#1:63,6\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends AdaptedFunctionReference implements Function1<URL, Unit> {
        a(Object obj) {
            super(1, obj, s.class, "openCustomTab", "openCustomTab(Landroid/content/Context;Ljava/net/URL;)Lkotlin/Unit;", 9);
        }

        public final void a(URL url) {
            Intrinsics.checkNotNullParameter(url, "p0");
            s.b((Context) ((AdaptedFunctionReference) this).receiver, url);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((URL) obj);
            return Unit.INSTANCE;
        }
    }

    public static final void f(@NotNull final com.salesforce.android.smi.ui.a aVar, @NotNull final Function0<Unit> function0, @Nullable l lVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final l lVarB;
        Intrinsics.checkNotNullParameter(aVar, "uiClient");
        Intrinsics.checkNotNullParameter(function0, "onExit");
        m mVarA = mVar.A(394336803);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                lVarB = lVar;
                int i4 = mVarA.P(lVarB) ? 256 : 128;
                i3 |= i4;
            } else {
                lVarB = lVar;
            }
            i3 |= i4;
        } else {
            lVarB = lVar;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 147) != 146, i5 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                int i6 = i5 << 3;
                i5 &= -897;
                lVarB = l.INSTANCE.b((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()), aVar, function0, mVarA, (i6 & 112) | 3072 | (i6 & 896));
            }
            mVarA.H();
            if (w.P()) {
                w.Y(394336803, i5, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI (InternalMessagingInAppUI.kt:28)");
            }
            zj0.k.e(lVarB.getColorsOverride(), lVarB.getIconsOverride(), false, v.e(175547949, true, new Function2() { // from class: vi0.b
                public final Object invoke(Object obj, Object obj2) {
                    return g.g(lVarB, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 3072, 4);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final l lVar2 = lVarB;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vi0.c
                public final Object invoke(Object obj, Object obj2) {
                    return g.k(aVar, function0, lVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final l lVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(175547949, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous> (InternalMessagingInAppUI.kt:29)");
            }
            Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
            c3 c3Var = (c3) mVar.l(g1.r());
            w2 w2VarR = g1.r();
            ui0.k urlDisplayMode = lVar.getUiConfiguration().getUrlDisplayMode();
            boolean zP = mVar.P(context);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new a(context);
                mVar.G(objN);
            }
            h0.c(w2VarR.d(new kotlin.f(urlDisplayMode, c3Var, (Function1) objN)), v.e(1973525229, true, new Function2() { // from class: vi0.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.h(lVar, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(final l lVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1973525229, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous>.<anonymous> (InternalMessagingInAppUI.kt:36)");
            }
            h0.c(n1.w2.c().d(lVar), v.e(-2016600147, true, new Function2() { // from class: vi0.e
                public final Object invoke(Object obj, Object obj2) {
                    return g.i(lVar, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(final l lVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-2016600147, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous>.<anonymous>.<anonymous> (InternalMessagingInAppUI.kt:37)");
            }
            h0.c(p004xi0.w2.c().d(lVar.getViewComponents()), v.e(-1004194707, true, new Function2() { // from class: vi0.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.j(lVar, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(l lVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1004194707, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InternalMessagingInAppUI.kt:38)");
            }
            a0.u(lVar, null, mVar, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(com.salesforce.android.smi.ui.a aVar, Function0 function0, l lVar, int i, int i2, m mVar, int i3) {
        f(aVar, function0, lVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
