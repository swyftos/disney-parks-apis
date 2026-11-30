package h1;

import androidx.compose.runtime.Composer;
import androidx.p000activity.BackEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p008k1.d3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aV\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002;\u0010\u0004\u001a7\b\u0001\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060\tj\u0002`\n0\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007H\u0001¢\u0006\u0004\b\u0010\u0010\u0011*\f\b\u0000\u0010\u0012\"\u00020\t2\u00020\t¨\u0006\u0013"}, d2 = {"", "enabled", "Lkotlin/Function0;", "", "onBack", "c", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function2;", "Lln0/i;", "Landroidx/activity/e;", "Landroidx/compose/material3/internal/BackEventCompat;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "e", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "BackEventCompat", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d0 {
    public static final void c(final boolean z6, final Function0<Unit> function0, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(-1339183247);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                z6 = true;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1339183247, i8, -1, "androidx.compose.material3.internal.BackHandler (BackHandler.android.kt:24)");
            }
            p003d.m.g(z6, function0, composerD, i8 & 126, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.b0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.d(z6, function0, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(boolean z6, Function0 function0, int i6, int i7, Composer composer, int i8) {
        c(z6, function0, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void e(final boolean z6, final Function2<? super ln0.i<BackEventCompat>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(-1437916225);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                z6 = true;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1437916225, i8, -1, "androidx.compose.material3.internal.PredictiveBackHandler (BackHandler.android.kt:32)");
            }
            p003d.f0.g(z6, function2, composerD, i8 & 126, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.c0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.f(z6, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(boolean z6, Function2 function2, int i6, int i7, Composer composer, int i8) {
        e(z6, function2, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
