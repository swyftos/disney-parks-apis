package mk;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import g3.d0;
import g3.g0;
import g3.u;
import gl.Typography;
import i1.jg;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w;
import n1.w2;
import n1.w3;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lmk/h;", "model", "Landroidx/compose/ui/graphics/i0;", "color", "Lgl/i;", "typography", "Landroidx/compose/ui/e;", "modifier", C4Constants.LogDomain.DEFAULT, "c", "(Lmk/h;JLgl/i;Landroidx/compose/ui/e;Ln1/m;II)V", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    public static final void c(@NotNull final VistaMoleculeTextModel vistaMoleculeTextModel, final long j, @Nullable final Typography typography, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        String semanticsLabel;
        boolean z2;
        androidx.compose.ui.e eVar5;
        Typography typographyE;
        float fontSize;
        int fontWeight;
        float letterSpacing;
        float lineHeight;
        boolean z3;
        Object objN;
        Intrinsics.checkNotNullParameter(vistaMoleculeTextModel, "model");
        n1.m mVarA = mVar.A(1688146511);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(vistaMoleculeTextModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.x(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? mVarA.changed(typography) : mVarA.P(typography) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1688146511, i3, -1, "com.disney.components.atoms.VistaText (VistaText.kt:31)");
                }
                n1.a aVar = (n1.a) mVarA.l(w2.c());
                if (typography != null || aVar == null || (mVarB = aVar.a(typography.getFontFamily(), typography.getFontWeight())) == null) {
                }
                n3.m mVar3 = mVarB;
                semanticsLabel = vistaMoleculeTextModel.getSemanticsLabel();
                if (semanticsLabel != null || semanticsLabel.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    mVarA.s(1801192635);
                    mVarA.q();
                    eVar5 = eVar4;
                } else {
                    mVarA.s(1801089839);
                    if ((i3 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN = mVarA.N();
                    if (z3 || objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mk.r
                            public final Object invoke(Object obj) {
                                return t.d(vistaMoleculeTextModel, (g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarF = u.f(eVar4, false, (Function1) objN, 1, (Object) null);
                    mVarA.q();
                    eVar5 = eVarF;
                }
                typographyE = gl.b.a.e();
                eVar3 = eVar4;
                String text = vistaMoleculeTextModel.getText();
                if (typography != null) {
                    fontSize = typography.getFontSize();
                } else {
                    fontSize = typographyE.getFontSize();
                }
                long jH = x3.w.h(fontSize);
                if (typography != null) {
                    fontWeight = typography.getFontWeight();
                } else {
                    fontWeight = typographyE.getFontWeight();
                }
                e0 e0Var = new e0(fontWeight);
                if (typography != null) {
                    letterSpacing = typography.getLetterSpacing();
                } else {
                    letterSpacing = typographyE.getLetterSpacing();
                }
                long jH2 = x3.w.h(letterSpacing);
                if (typography != null) {
                    lineHeight = typography.getLineHeight();
                } else {
                    lineHeight = typographyE.getLineHeight();
                }
                mVar2 = mVarA;
                jg.j(text, eVar5, j, (i3) null, jH, (z) null, e0Var, mVar3, jH2, (u3.k) null, (u3.j) null, x3.w.h(lineHeight), 0, false, 0, 0, (Function1) null, (g3) null, mVar2, (i3 << 3) & 896, 0, 259624);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mk.s
                    public final Object invoke(Object obj, Object obj2) {
                        return t.e(vistaMoleculeTextModel, j, typography, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(1688146511, i3, -1, "com.disney.components.atoms.VistaText (VistaText.kt:31)");
            }
            n1.a aVar2 = (n1.a) mVarA.l(w2.c());
            n3.m mVarB = typography != null ? n3.m.b.b() : n3.m.b.b();
            n3.m mVar4 = mVarB;
            semanticsLabel = vistaMoleculeTextModel.getSemanticsLabel();
            if (semanticsLabel != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (z2) {
                mVarA.s(1801089839);
                if ((i3 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN = mVarA.N();
                if (z3) {
                    objN = new Function1() { // from class: mk.r
                        public final Object invoke(Object obj) {
                            return t.d(vistaMoleculeTextModel, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: mk.r
                        public final Object invoke(Object obj) {
                            return t.d(vistaMoleculeTextModel, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarF2 = u.f(eVar4, false, (Function1) objN, 1, (Object) null);
                mVarA.q();
                eVar5 = eVarF2;
            } else {
                mVarA.s(1801192635);
                mVarA.q();
                eVar5 = eVar4;
            }
            typographyE = gl.b.a.e();
            eVar3 = eVar4;
            String text2 = vistaMoleculeTextModel.getText();
            if (typography != null) {
                fontSize = typography.getFontSize();
            } else {
                fontSize = typographyE.getFontSize();
            }
            long jH3 = x3.w.h(fontSize);
            if (typography != null) {
                fontWeight = typography.getFontWeight();
            } else {
                fontWeight = typographyE.getFontWeight();
            }
            e0 e0Var2 = new e0(fontWeight);
            if (typography != null) {
                letterSpacing = typography.getLetterSpacing();
            } else {
                letterSpacing = typographyE.getLetterSpacing();
            }
            long jH4 = x3.w.h(letterSpacing);
            if (typography != null) {
                lineHeight = typography.getLineHeight();
            } else {
                lineHeight = typographyE.getLineHeight();
            }
            mVar2 = mVarA;
            jg.j(text2, eVar5, j, (i3) null, jH3, (z) null, e0Var2, mVar4, jH4, (u3.k) null, (u3.j) null, x3.w.h(lineHeight), 0, false, 0, 0, (Function1) null, (g3) null, mVar2, (i3 << 3) & 896, 0, 259624);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mk.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(vistaMoleculeTextModel, j, typography, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(VistaMoleculeTextModel vistaMoleculeTextModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, vistaMoleculeTextModel.getSemanticsLabel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(VistaMoleculeTextModel vistaMoleculeTextModel, long j, Typography typography, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        c(vistaMoleculeTextModel, j, typography, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
