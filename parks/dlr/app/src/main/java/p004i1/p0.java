package p004i1;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Li1/id;", "initialValue", "Lkotlin/Function1;", "", "confirmValueChange", "skipHiddenState", "Li1/gd;", "d", "(Li1/id;Lkotlin/jvm/functions/Function1;ZLn1/m;II)Li1/gd;", "Landroidx/compose/ui/e;", "state", "h", "(Landroidx/compose/ui/e;Li1/gd;)Landroidx/compose/ui/e;", "f", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,495:1\n113#2:496\n70#3:497\n67#3,9:498\n77#3:537\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n165#4:596\n163#4,7:597\n79#4,6:610\n86#4,3:625\n89#4,2:634\n93#4:639\n171#4:640\n347#5,9:513\n356#5,3:533\n347#5,9:616\n356#5,3:636\n4206#6,6:525\n4206#6,6:628\n1282#7,6:538\n1282#7,6:544\n1282#7,6:550\n1282#7,6:556\n1282#7,3:569\n1285#7,3:573\n1282#7,6:578\n1282#7,6:584\n1282#7,6:590\n1247#7,6:604\n607#8:562\n604#8,6:563\n605#9:572\n75#10:576\n1#11:577\n59#12:641\n90#13:642\n70#13:644\n70#13:647\n61#14:643\n61#14:646\n22#15:645\n22#15:648\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n*L\n127#1:496\n137#1:497\n137#1:498,9\n137#1:537\n137#1:507,6\n137#1:522,3\n137#1:531,2\n137#1:536\n415#1:596\n415#1:597,7\n415#1:610,6\n415#1:625,3\n415#1:634,2\n415#1:639\n415#1:640\n137#1:513,9\n137#1:533,3\n415#1:616,9\n415#1:636,3\n137#1:525,6\n415#1:628,6\n191#1:538,6\n193#1:544,6\n213#1:550,6\n243#1:556,6\n249#1:569,3\n249#1:573,3\n255#1:578,6\n272#1:584,6\n417#1:590,6\n415#1:604,6\n249#1:562\n249#1:563,6\n249#1:572\n251#1:576\n276#1:641\n276#1:642\n474#1:644\n492#1:647\n474#1:643\n492#1:646\n474#1:645\n492#1:648\n*E\n"})
public final class p0 {
    @NotNull
    public static final gd d(@Nullable id idVar, @Nullable Function1<? super id, Boolean> function1, boolean z5, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            idVar = id.PartiallyExpanded;
        }
        id idVar2 = idVar;
        if ((i7 & 2) != 0) {
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.m0
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p0.e((id) obj));
                    }
                };
                mVar.G(objN);
            }
            function1 = (Function1) objN;
        }
        Function1<? super id, Boolean> function2 = function1;
        if ((i7 & 4) != 0) {
            z5 = true;
        }
        boolean z6 = z5;
        if (w.P()) {
            w.Y(678511581, i6, -1, "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:215)");
        }
        gd gdVarK = bd.k(false, function2, idVar2, z6, 0.0f, 0.0f, mVar, (i6 & 112) | ((i6 << 6) & 896) | ((i6 << 3) & 7168), 49);
        if (w.P()) {
            w.X();
        }
        return gdVarK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(id idVar) {
        return true;
    }

    @NotNull
    public static final e f(@NotNull e eVar, @NotNull final gd gdVar) {
        return w0.a(eVar, new Function1() { // from class: i1.o0
            public final Object invoke(Object obj) {
                return p0.g(gdVar, (x0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(gd gdVar, x0 x0Var) {
        float fX = gdVar.h().x();
        float fE = gdVar.h().p().e();
        float f6 = fX < fE ? fE - fX : 0.0f;
        x0Var.D(f6 > 0.0f ? 1 / ((Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L)) + f6) / Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L))) : 1.0f);
        x0Var.e0(g2.a(0.5f, 0.0f));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final e h(@NotNull e eVar, @NotNull final gd gdVar) {
        return w0.a(eVar, new Function1() { // from class: i1.n0
            public final Object invoke(Object obj) {
                return p0.i(gdVar, (x0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(gd gdVar, x0 x0Var) {
        float fX = gdVar.h().x();
        float fE = gdVar.h().p().e();
        float f6 = fX < fE ? fE - fX : 0.0f;
        x0Var.D(f6 > 0.0f ? (Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L)) + f6) / Float.intBitsToFloat((int) (4294967295L & x0Var.getSize())) : 1.0f);
        x0Var.e0(g2.a(0.5f, 0.0f));
        return Unit.INSTANCE;
    }
}
