package p004q8;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.k1;
import androidx.view.m2;
import androidx.view.v1;
import com.baidu.mapsdkplatform.comapi.d;
import com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import u1.c0;
import u1.d0;
import u1.h;
import u1.z;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u00020\u00042\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000\"\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Landroidx/navigation/m2;", "Landroidx/navigation/k1;", "navigators", "Landroidx/navigation/v1;", "h", "([Landroidx/navigation/m2;Landroidx/compose/runtime/Composer;I)Landroidx/navigation/v1;", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)Landroidx/navigation/v1;", "Lu1/z;", d.a, "(Landroid/content/Context;)Lu1/z;", "navigation-compose_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/compose/NavHostControllerKt")
@SourceDebugExtension({"SMAP\nNavHostController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n77#2:60\n1225#3,6:61\n1#4:67\n*S KotlinDebug\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n*L\n35#1:60\n36#1:61,6\n*E\n"})
final /* synthetic */ class x {
    private static final z<v1, ?> d(final Context context) {
        return c0.e(new Function2() { // from class: q8.v
            public final Object invoke(Object obj, Object obj2) {
                return x.e((d0) obj, (v1) obj2);
            }
        }, new Function1() { // from class: q8.w
            public final Object invoke(Object obj) {
                return x.f(context, (Bundle) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle e(d0 d0Var, v1 v1Var) {
        return v1Var.b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final v1 f(Context context, Bundle bundle) throws KotlinNothingValueException {
        v1 v1VarG = g(context);
        v1VarG.a0(bundle);
        return v1VarG;
    }

    private static final v1 g(Context context) {
        v1 v1Var = new v1(context);
        v1Var.z().b(new d(v1Var.z()));
        v1Var.z().b(new e());
        v1Var.z().b(new n());
        return v1Var;
    }

    public static final v1 h(m2<? extends k1>[] m2VarArr, Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-342848815, i, -1, "androidx.navigation.compose.rememberNavController (NavHostController.android.kt:33)");
        }
        final Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        Object[] objArrCopyOf = Arrays.copyOf(m2VarArr, m2VarArr.length);
        z<v1, ?> zVarD = d(context);
        boolean zR = composer.R(context);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new Function0() { // from class: q8.u
                public final Object invoke() {
                    return x.i(context);
                }
            };
            composer.I(objO);
        }
        v1 v1Var = (v1) h.h(objArrCopyOf, zVarD, (String) null, (Function0) objO, composer, 0, 4);
        for (m2<? extends k1> m2Var : m2VarArr) {
            v1Var.z().b(m2Var);
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return ComposeNavigationInstrumentationKt.withNewRelicNavigationListener(v1Var, composer, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v1 i(Context context) {
        return g(context);
    }
}
