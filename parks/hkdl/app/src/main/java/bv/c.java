package bv;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import b1.y5;
import com.google.android.gms.vision.barcode.Barcode;
import g3.u2;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import r3.k;
import r3.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aW\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "text", "Lg3/z2;", "textStyle", "Landroidx/compose/ui/graphics/i0;", "textColor", "", "maxLines", "onOverflowSingleLineTextStyle", "Lkotlin/Function1;", "", "onTextLinesChanged", "c", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lg3/z2;JILg3/z2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "dynamicTextStyle", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoSizeText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoSizeText.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/text/AutoSizeTextKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,42:1\n1282#2,6:43\n1282#2,6:49\n85#3:55\n117#3,2:56\n*S KotlinDebug\n*F\n+ 1 AutoSizeText.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/text/AutoSizeTextKt\n*L\n26#1:43,6\n35#1:49,6\n26#1:55\n26#1:56,2\n*E\n"})
public final class c {
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0161  */
    /* JADX WARN: Code duplicated, block: B:90:0x0167  */
    /* JADX WARN: Code duplicated, block: B:93:0x0173  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void c(final Modifier modifier, final String str, final z2 z2Var, final long j, final int i, final z2 z2Var2, Function1<? super Integer, Unit> function1, Composer composer, final int i2, final int i3) {
        int i4;
        Function1<? super Integer, Unit> function2;
        boolean z;
        Composer composer2;
        final Function1<? super Integer, Unit> function3;
        d3 d3VarF;
        final Function1<? super Integer, Unit> function4;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        boolean z2;
        boolean z3;
        Object objO2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(z2Var, "textStyle");
        Intrinsics.checkNotNullParameter(z2Var2, "onOverflowSingleLineTextStyle");
        Composer composerD = composer.D(-1026335649);
        if ((i2 & 6) == 0) {
            i4 = (composerD.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.changed(z2Var) ? 256 : Barcode.ITF;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerD.A(j) ? Barcode.PDF417 : Barcode.UPC_E;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerD.z(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerD.changed(z2Var2) ? 131072 : 65536;
        }
        int i5 = i3 & 64;
        if (i5 == 0) {
            if ((1572864 & i2) == 0) {
                function2 = function1;
                i4 |= composerD.R(function2) ? 1048576 : 524288;
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i5 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(-1026335649, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.text.AutoSizeText (AutoSizeText.kt:23)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(z2Var, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                int iE = v.a.e();
                z2 z2VarD = d(o1Var);
                if ((458752 & i4) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((3670016 & i4) == 1048576);
                objO2 = composerD.O();
                if (z3 || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: bv.a
                        public final Object invoke(Object obj) {
                            return c.f(z2Var2, function4, o1Var, (u2) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i6 = i4 >> 3;
                composer2 = composerD;
                Function1<? super Integer, Unit> function5 = function4;
                y5.l(str, modifier, j, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, iE, false, i, 0, (Function1) objO2, z2VarD, composer2, (i6 & 14) | ((i4 << 3) & 112) | (i6 & 896), (i6 & 7168) | 48, 22520);
                if (d.P()) {
                    d.X();
                }
                function3 = function5;
            } else {
                composer2 = composerD;
                composer2.r();
                function3 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: bv.b
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(modifier, str, z2Var, j, i, z2Var2, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 1572864;
        function2 = function1;
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i5 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(-1026335649, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.text.AutoSizeText (AutoSizeText.kt:23)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(z2Var, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            int iE2 = v.a.e();
            z2 z2VarD2 = d(o1Var);
            if ((458752 & i4) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((3670016 & i4) == 1048576);
            objO2 = composerD.O();
            if (z3) {
                objO2 = new Function1() { // from class: bv.a
                    public final Object invoke(Object obj) {
                        return c.f(z2Var2, function4, o1Var, (u2) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: bv.a
                    public final Object invoke(Object obj) {
                        return c.f(z2Var2, function4, o1Var, (u2) obj);
                    }
                };
                composerD.I(objO2);
            }
            int i7 = i4 >> 3;
            composer2 = composerD;
            Function1<? super Integer, Unit> function6 = function4;
            y5.l(str, modifier, j, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, iE2, false, i, 0, (Function1) objO2, z2VarD2, composer2, (i7 & 14) | ((i4 << 3) & 112) | (i7 & 896), (i7 & 7168) | 48, 22520);
            if (d.P()) {
                d.X();
            }
            function3 = function6;
        } else {
            composer2 = composerD;
            composer2.r();
            function3 = function2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: bv.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.g(modifier, str, z2Var, j, i, z2Var2, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final z2 d(o1<z2> o1Var) {
        return (z2) o1Var.getValue();
    }

    private static final void e(o1<z2> o1Var, z2 z2Var) {
        o1Var.setValue(z2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(z2 z2Var, Function1 function1, o1 o1Var, u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "it");
        if (u2Var.n() > 1) {
            e(o1Var, z2Var);
        }
        if (function1 != null) {
            function1.invoke(Integer.valueOf(u2Var.n()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, String str, z2 z2Var, long j, int i, z2 z2Var2, Function1 function1, int i2, int i3, Composer composer, int i4) {
        c(modifier, str, z2Var, j, i, z2Var2, function1, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
