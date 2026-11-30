package com.disney.wdpro.eservices_ui.olci.ui.theme;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import e3.a;
import i1.e2;
import i1.e8;
import i1.h2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Li1/e2;", "vistaLightColorScheme", "(Ln1/m;I)Li1/e2;", "Lkotlin/Function0;", "", ActivationAction.CONTENT, "VistaTheme", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ThemeKt {
    public static final void VistaTheme(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        final Function2<? super m, ? super Integer, Unit> function3;
        Intrinsics.checkNotNullParameter(function2, ActivationAction.CONTENT);
        m mVarA = mVar.A(1156267863);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1156267863, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.theme.VistaTheme (Theme.kt:26)");
            }
            function3 = function2;
            e8.g(vistaLightColorScheme(mVarA, 0), ShapeKt.getVistaShapes(), TypeKt.getVistaTypography(), function3, mVarA, ((i2 << 9) & 7168) | 432, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            function3 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qn.a
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.VistaTheme$lambda$0(function3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VistaTheme$lambda$0(Function2 function2, int i, m mVar, int i2) {
        VistaTheme(function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final e2 vistaLightColorScheme(m mVar, int i) {
        if (w.P()) {
            w.Y(-1575518643, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.theme.vistaLightColorScheme (Theme.kt:10)");
        }
        long jA = a.a(R.color.vista_primary, mVar, 0);
        long jA2 = a.a(R.color.vista_on_primary, mVar, 0);
        long jA3 = a.a(R.color.vista_secondary, mVar, 0);
        long jA4 = a.a(R.color.vista_on_secondary, mVar, 0);
        long jA5 = a.a(R.color.vista_outlined, mVar, 0);
        e2 e2VarR = h2.r(jA, jA2, 0L, a.a(R.color.vista_on_primary_container, mVar, 0), 0L, jA3, jA4, 0L, 0L, 0L, 0L, 0L, a.a(R.color.vista_primary, mVar, 0), 0L, 0L, a.a(R.color.vista_secondary, mVar, 0), a.a(R.color.vista_on_surface, mVar, 0), 0L, a.a(R.color.vista_on_surface_variant, mVar, 0), 0L, 0L, 0L, 0L, a.a(R.color.vista_on_error, mVar, 0), a.a(R.color.vista_error_container, mVar, 0), 0L, jA5, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -92639340, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (Object) null);
        if (w.P()) {
            w.X();
        }
        return e2VarR;
    }
}
