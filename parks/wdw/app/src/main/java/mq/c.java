package mq;

import androidx.compose.ui.e;
import c1.oa;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import j3.b3;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import u3.v;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aW\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lj3/g3;", "textStyle", "Landroidx/compose/ui/graphics/i0;", "textColor", "", "maxLines", "onOverflowSingleLineTextStyle", "Lkotlin/Function1;", "", "onTextLinesChanged", "c", "(Landroidx/compose/ui/e;Ljava/lang/String;Lj3/g3;JILj3/g3;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "dynamicTextStyle", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    public static final void c(@NotNull final e eVar, @NotNull final String str, @NotNull final g3 g3Var, final long j, final int i, @NotNull final g3 g3Var2, @Nullable Function1<? super Integer, Unit> function1, @Nullable m mVar, final int i2, final int i3) {
        int i4;
        Function1<? super Integer, Unit> function2;
        boolean z;
        m mVar2;
        final Function1<? super Integer, Unit> function3;
        w3 w3VarC;
        final Function1<? super Integer, Unit> function4;
        Object objN;
        m.a aVar;
        final b2 b2Var;
        boolean z2;
        boolean z3;
        Object objN2;
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(str, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(g3Var, "textStyle");
        Intrinsics.checkNotNullParameter(g3Var2, "onOverflowSingleLineTextStyle");
        m mVarA = mVar.A(-1026335649);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.changed(g3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.x(j) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.w(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= mVarA.changed(g3Var2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i5 = i3 & 64;
        if (i5 == 0) {
            if ((1572864 & i2) == 0) {
                function2 = function1;
                i4 |= mVarA.P(function2) ? 1048576 : 524288;
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i5 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (w.P()) {
                    w.Y(-1026335649, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.text.AutoSizeText (AutoSizeText.kt:23)");
                }
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(g3Var, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                int iE = v.a.e();
                g3 g3VarD = d(b2Var);
                if ((458752 & i4) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((3670016 & i4) == 1048576);
                objN2 = mVarA.N();
                if (z3 || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: mq.a
                        public final Object invoke(Object obj) {
                            return c.f(g3Var2, function4, b2Var, (b3) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                int i6 = i4 >> 3;
                mVar2 = mVarA;
                Function1<? super Integer, Unit> function5 = function4;
                oa.l(str, eVar, j, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, iE, false, i, 0, (Function1) objN2, g3VarD, mVar2, (i6 & 14) | ((i4 << 3) & 112) | (i6 & 896), (i6 & 7168) | 48, 22520);
                if (w.P()) {
                    w.X();
                }
                function3 = function5;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                function3 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mq.b
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(eVar, str, g3Var, j, i, g3Var2, function3, i2, i3, (m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z, i4 & 1)) {
            if (i5 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (w.P()) {
                w.Y(-1026335649, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.text.AutoSizeText (AutoSizeText.kt:23)");
            }
            objN = mVarA.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(g3Var, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            int iE2 = v.a.e();
            g3 g3VarD2 = d(b2Var);
            if ((458752 & i4) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((3670016 & i4) == 1048576);
            objN2 = mVarA.N();
            if (z3) {
                objN2 = new Function1() { // from class: mq.a
                    public final Object invoke(Object obj) {
                        return c.f(g3Var2, function4, b2Var, (b3) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function1() { // from class: mq.a
                    public final Object invoke(Object obj) {
                        return c.f(g3Var2, function4, b2Var, (b3) obj);
                    }
                };
                mVarA.G(objN2);
            }
            int i7 = i4 >> 3;
            mVar2 = mVarA;
            Function1<? super Integer, Unit> function6 = function4;
            oa.l(str, eVar, j, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, iE2, false, i, 0, (Function1) objN2, g3VarD2, mVar2, (i7 & 14) | ((i4 << 3) & 112) | (i7 & 896), (i7 & 7168) | 48, 22520);
            if (w.P()) {
                w.X();
            }
            function3 = function6;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            function3 = function2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mq.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.g(eVar, str, g3Var, j, i, g3Var2, function3, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final g3 d(b2<g3> b2Var) {
        return (g3) b2Var.getValue();
    }

    private static final void e(b2<g3> b2Var, g3 g3Var) {
        b2Var.setValue(g3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(g3 g3Var, Function1 function1, b2 b2Var, b3 b3Var) {
        Intrinsics.checkNotNullParameter(b3Var, "it");
        if (b3Var.n() > 1) {
            e(b2Var, g3Var);
        }
        if (function1 != null) {
            function1.invoke(Integer.valueOf(b3Var.n()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(e eVar, String str, g3 g3Var, long j, int i, g3 g3Var2, Function1 function1, int i2, int i3, m mVar, int i4) {
        c(eVar, str, g3Var, j, i, g3Var2, function1, mVar, n1.b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
