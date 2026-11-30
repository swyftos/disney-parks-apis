package com.disney.hkdluilib.view.optionpickerrevamp;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.optionpickerrevamp.ComposableSingletons$OptionPickerItemKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import i0.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import s1.v;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOptionPickerItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerItem.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/ComposableSingletons$OptionPickerItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,449:1\n113#2:450\n1282#3,6:451\n1282#3,6:457\n1282#3,6:463\n1282#3,6:469\n*S KotlinDebug\n*F\n+ 1 OptionPickerItem.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/ComposableSingletons$OptionPickerItemKt\n*L\n356#1:450\n364#1:451,6\n367#1:457,6\n400#1:463,6\n403#1:469,6\n*E\n"})
public final class ComposableSingletons$OptionPickerItemKt {
    public static final ComposableSingletons$OptionPickerItemKt INSTANCE = new ComposableSingletons$OptionPickerItemKt();

    /* JADX INFO: renamed from: lambda$-1595815133, reason: not valid java name */
    private static Function4<d0, Integer, Composer, Integer, Unit> f0lambda$1595815133 = v.c(-1595815133, false, new Function4() { // from class: dm.e
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ComposableSingletons$OptionPickerItemKt.lambda__1595815133$lambda$0((i0.d0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2124734172, reason: not valid java name */
    private static Function4<d0, Integer, Composer, Integer, Unit> f1lambda$2124734172 = v.c(-2124734172, false, new Function4() { // from class: dm.f
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ComposableSingletons$OptionPickerItemKt.lambda__2124734172$lambda$0((i0.d0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1595815133$lambda$0(d0 d0Var, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(d0Var, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 145) != 144, i3 & 1)) {
            if (d.P()) {
                d.Y(-1595815133, i3, -1, "com.disney.hkdluilib.view.optionpickerrevamp.ComposableSingletons$OptionPickerItemKt.lambda$-1595815133.<anonymous> (OptionPickerItem.kt:347)");
            }
            Modifier modifierC = g3.c(Modifier.a, 1.0f);
            OptionPickerItemDisplayModel optionPickerItemDisplayModel = new OptionPickerItemDisplayModel("item_" + i, i == 0, "Option 1", j.b.f(), h.h(4), i == 0 ? "Long text long text long text long text long text long text long text item item item item item item item item 123456789" : "2", 0, 42, 2, null, null, null, null, 0, 0, null, null, null, 0, 0, false, 2092608, null);
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: dm.a
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$OptionPickerItemKt.lambda__1595815133$lambda$0$0$0((String) obj);
                    }
                };
                composer.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: dm.b
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$OptionPickerItemKt.lambda__1595815133$lambda$0$1$0((String) obj);
                    }
                };
                composer.I(objO2);
            }
            OptionPickerItemKt.OptionPickerItem(modifierC, optionPickerItemDisplayModel, function1, (Function1) objO2, composer, 3462, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1595815133$lambda$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionPickerItem", "PreviewPicker: clicked id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1595815133$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionPickerItem", "PreviewPicker: clicked custom id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2124734172$lambda$0(d0 d0Var, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(d0Var, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 145) != 144, i3 & 1)) {
            if (d.P()) {
                d.Y(-2124734172, i3, -1, "com.disney.hkdluilib.view.optionpickerrevamp.ComposableSingletons$OptionPickerItemKt.lambda$-2124734172.<anonymous> (OptionPickerItem.kt:384)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            boolean z = i != 1;
            OptionPickerItemDisplayModel optionPickerItemDisplayModel = new OptionPickerItemDisplayModel("123", z, "Option 1", j.b.f(), 0.0f, null, 0, null, null, "Customized", null, Integer.valueOf(R.drawable.cokedemo), null, 0, 0, Integer.valueOf(R.drawable.featured), "Featured", Integer.valueOf(R.array.featured_colors), 0, 0, true, 812528, null);
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: dm.c
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$OptionPickerItemKt.lambda__2124734172$lambda$0$0$0((String) obj);
                    }
                };
                composer.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: dm.d
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$OptionPickerItemKt.lambda__2124734172$lambda$0$1$0((String) obj);
                    }
                };
                composer.I(objO2);
            }
            OptionPickerItemKt.OptionPickerItem(modifierH, optionPickerItemDisplayModel, function1, (Function1) objO2, composer, 3462, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2124734172$lambda$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionPickerItem", "PreviewPicker: clicked id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2124734172$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionPickerItem", "PreviewPicker: clicked custom id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getLambda$-1595815133$hkdl_ui_lib_release, reason: not valid java name */
    public final Function4<d0, Integer, Composer, Integer, Unit> m100getLambda$1595815133$hkdl_ui_lib_release() {
        return f0lambda$1595815133;
    }

    /* JADX INFO: renamed from: getLambda$-2124734172$hkdl_ui_lib_release, reason: not valid java name */
    public final Function4<d0, Integer, Composer, Integer, Unit> m101getLambda$2124734172$hkdl_ui_lib_release() {
        return f1lambda$2124734172;
    }
}
