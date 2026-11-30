package tk;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import d3.f0;
import d3.u;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import k3.d0;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ltk/h;", "model", "Landroidx/compose/ui/graphics/i0;", "color", "Lom/i;", "typography", "Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "c", "(Ltk/h;JLom/i;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaText.kt\ncom/disney/components/atoms/VistaTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,70:1\n75#2:71\n1282#3,6:72\n*S KotlinDebug\n*F\n+ 1 VistaText.kt\ncom/disney/components/atoms/VistaTextKt\n*L\n33#1:71\n41#1:72,6\n*E\n"})
public final class t {
    /* JADX WARN: Code duplicated, block: B:100:0x0189  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:81:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0127  */
    /* JADX WARN: Code duplicated, block: B:85:0x012c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0179  */
    /* JADX WARN: Code duplicated, block: B:97:0x017d  */
    public static final void c(final VistaMoleculeTextModel vistaMoleculeTextModel, final long j, final om.i iVar, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        String semanticsLabel;
        boolean z2;
        Modifier modifier5;
        om.i iVarE;
        float fB;
        int iC;
        float fD;
        float fE;
        boolean z3;
        Object objO;
        Intrinsics.checkNotNullParameter(vistaMoleculeTextModel, "model");
        Composer composerD = composer.D(1688146511);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(vistaMoleculeTextModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.A(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerD.changed(iVar) : composerD.R(iVar) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1688146511, i3, -1, "com.disney.components.atoms.VistaText (VistaText.kt:31)");
                }
                mm.a aVar = (mm.a) composerD.p(mm.c.c());
                if (iVar != null || aVar == null || (lVarB = aVar.a(iVar.a(), iVar.c())) == null) {
                }
                k3.l lVar = lVarB;
                semanticsLabel = vistaMoleculeTextModel.getSemanticsLabel();
                if (semanticsLabel != null || semanticsLabel.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    composerD.v(1801192635);
                    composerD.t();
                    modifier5 = modifier4;
                } else {
                    composerD.v(1801089839);
                    if ((i3 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO = composerD.O();
                    if (z3 || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: tk.r
                            public final Object invoke(Object obj) {
                                return t.d(vistaMoleculeTextModel, (f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = u.f(modifier4, false, (Function1) objO, 1, (Object) null);
                    composerD.t();
                    modifier5 = modifierF;
                }
                iVarE = om.b.a.e();
                modifier3 = modifier4;
                String text = vistaMoleculeTextModel.getText();
                if (iVar != null) {
                    fB = iVar.b();
                } else {
                    fB = iVarE.b();
                }
                long jE = w.e(fB);
                if (iVar != null) {
                    iC = iVar.c();
                } else {
                    iC = iVarE.c();
                }
                d0 d0Var = new d0(iC);
                if (iVar != null) {
                    fD = iVar.d();
                } else {
                    fD = iVarE.d();
                }
                long jE2 = w.e(fD);
                if (iVar != null) {
                    fE = iVar.e();
                } else {
                    fE = iVarE.e();
                }
                composer2 = composerD;
                af.g(text, modifier5, j, (i3) null, jE, (y) null, d0Var, lVar, jE2, (r3.k) null, (r3.j) null, w.e(fE), 0, false, 0, 0, (Function1) null, (z2) null, composer2, (i3 << 3) & 896, 0, 259624);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: tk.s
                    public final Object invoke(Object obj, Object obj2) {
                        return t.e(vistaMoleculeTextModel, j, iVar, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1688146511, i3, -1, "com.disney.components.atoms.VistaText (VistaText.kt:31)");
            }
            mm.a aVar2 = (mm.a) composerD.p(mm.c.c());
            k3.l lVarB = iVar != null ? k3.l.b.b() : k3.l.b.b();
            k3.l lVar2 = lVarB;
            semanticsLabel = vistaMoleculeTextModel.getSemanticsLabel();
            if (semanticsLabel != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (z2) {
                composerD.v(1801089839);
                if ((i3 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO = composerD.O();
                if (z3) {
                    objO = new Function1() { // from class: tk.r
                        public final Object invoke(Object obj) {
                            return t.d(vistaMoleculeTextModel, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: tk.r
                        public final Object invoke(Object obj) {
                            return t.d(vistaMoleculeTextModel, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF2 = u.f(modifier4, false, (Function1) objO, 1, (Object) null);
                composerD.t();
                modifier5 = modifierF2;
            } else {
                composerD.v(1801192635);
                composerD.t();
                modifier5 = modifier4;
            }
            iVarE = om.b.a.e();
            modifier3 = modifier4;
            String text2 = vistaMoleculeTextModel.getText();
            if (iVar != null) {
                fB = iVar.b();
            } else {
                fB = iVarE.b();
            }
            long jE3 = w.e(fB);
            if (iVar != null) {
                iC = iVar.c();
            } else {
                iC = iVarE.c();
            }
            d0 d0Var2 = new d0(iC);
            if (iVar != null) {
                fD = iVar.d();
            } else {
                fD = iVarE.d();
            }
            long jE4 = w.e(fD);
            if (iVar != null) {
                fE = iVar.e();
            } else {
                fE = iVarE.e();
            }
            composer2 = composerD;
            af.g(text2, modifier5, j, (i3) null, jE3, (y) null, d0Var2, lVar2, jE4, (r3.k) null, (r3.j) null, w.e(fE), 0, false, 0, 0, (Function1) null, (z2) null, composer2, (i3 << 3) & 896, 0, 259624);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tk.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(vistaMoleculeTextModel, j, iVar, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(VistaMoleculeTextModel vistaMoleculeTextModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, vistaMoleculeTextModel.getSemanticsLabel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(VistaMoleculeTextModel vistaMoleculeTextModel, long j, om.i iVar, Modifier modifier, int i, int i2, Composer composer, int i3) {
        c(vistaMoleculeTextModel, j, iVar, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
