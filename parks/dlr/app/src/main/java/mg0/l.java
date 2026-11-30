package mg0;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import d0.w0;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001aM\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\"\b\u0002\u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\"\b\u0002\u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\u000e\u0010\r\u001aO\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "code", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "", "f", "(Ljava/lang/String;Lj3/g3;Ln1/m;II)V", "content", "Lro0/a;", "node", "Lkotlin/Function3;", "block", "m", "(Ljava/lang/String;Lro0/a;Lj3/g3;Lkotlin/jvm/functions/Function5;Ln1/m;II)V", "k", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/foundation/t;", "border", "Lx3/h;", "elevation", "Lkotlin/Function0;", "h", "(JLandroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;FLkotlin/jvm/functions/Function2;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,118:1\n75#2:119\n75#2:120\n75#2:121\n75#2:122\n75#2:124\n75#2:125\n113#3:123\n113#3:126\n1247#4,6:127\n1247#4,6:133\n70#5:139\n67#5,9:140\n77#5:179\n79#6,6:149\n86#6,3:164\n89#6,2:173\n93#6:178\n347#7,9:155\n356#7,3:175\n4206#8,6:167\n*S KotlinDebug\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt\n*L\n34#1:119\n36#1:120\n37#1:121\n38#1:122\n62#1:124\n85#1:125\n44#1:123\n100#1:126\n109#1:127,6\n112#1:133,6\n103#1:139\n103#1:140,9\n103#1:179\n103#1:149,6\n103#1:164,3\n103#1:173,2\n103#1:178\n103#1:155,9\n103#1:175,3\n103#1:167,6\n*E\n"})
public final class l {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt$MarkdownCode$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,118:1\n75#2:119\n*S KotlinDebug\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt$MarkdownCode$1\n*L\n49#1:119\n*E\n"})
    static final class a implements Function2<n1.m, Integer, Unit> {
        final /* synthetic */ s2 a;
        final /* synthetic */ String b;
        final /* synthetic */ g3 c;

        a(s2 s2Var, String str, g3 g3Var) {
            this.a = s2Var;
            this.b = str;
            this.c = g3Var;
        }

        public final void a(n1.m mVar, int i) {
            if ((i & 3) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-1509917333, i, -1, "com.mikepenz.markdown.compose.elements.MarkdownCode.<anonymous> (MarkdownCode.kt:45)");
            }
            long codeText = ((p001qg0.u) mVar.l(w2.I())).getCodeText();
            ng0.d.d(this.b, this.c, p2.l(l2.c(androidx.compose.ui.e.a, l2.d(0, mVar, 0, 1), false, (w0) null, false, 14, (Object) null), this.a), codeText, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, null, mVar, 0, 0, 131056);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {
        public static final b a = new b();

        b() {
        }

        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(final String str, final g3 g3Var, n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(1079174087);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && mVarA.changed(g3Var)) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                g3Var = ((p001qg0.i0) mVarA.l(w2.O())).getCode();
                i3 &= -113;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1079174087, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCode (MarkdownCode.kt:34)");
            }
            h(((p001qg0.u) mVarA.l(w2.I())).getCodeBackground(), p2.p(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, x3.h.h(8), 1, (Object) null), o0.h.d(((p001qg0.v) mVarA.l(w2.K())).getCodeBackgroundCornerSize()), null, 0.0f, v1.v.e(-1509917333, true, new a(((p001qg0.e0) mVarA.l(w2.N())).getCodeBlock(), str, g3Var), mVarA, 54), mVarA, 196656, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.i
                public final Object invoke(Object obj, Object obj2) {
                    return l.g(str, g3Var, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, g3 g3Var, int i, int i2, n1.m mVar, int i3) {
        f(str, g3Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0182  */
    /* JADX WARN: Code duplicated, block: B:103:0x018e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0192  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131  */
    /* JADX WARN: Code duplicated, block: B:97:0x0151  */
    public static final void h(final long j, @Nullable androidx.compose.ui.e eVar, @Nullable x1 x1Var, @Nullable androidx.compose.foundation.t tVar, float f, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        x1 x1Var2;
        int i5;
        int i6;
        androidx.compose.foundation.t tVar2;
        int i7;
        int i8;
        float f2;
        int i9;
        int i10;
        androidx.compose.ui.e eVar3;
        x1 x1VarA;
        float fH;
        androidx.compose.ui.e eVarG;
        Object objN;
        n1.m.a aVar;
        Object objN2;
        int iA;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final x1 x1Var3;
        final androidx.compose.foundation.t tVar3;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(function2, "content");
        n1.m mVarA2 = mVar.A(-1417459198);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA2.x(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA2.changed(x1Var2)) {
                        i5 = 256;
                    } else {
                        i5 = Gestures.TYPE_LONG_PRESS;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        tVar2 = tVar;
                        if (mVarA2.changed(tVar2)) {
                            i7 = 2048;
                        } else {
                            i7 = Defaults.RESPONSE_BODY_LIMIT;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            f2 = f;
                            if (mVarA2.u(f2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i2 & 32) != 0) {
                            i3 |= 196608;
                        } else if ((i & 196608) == 0) {
                            if (mVarA2.P(function2)) {
                                i10 = 131072;
                            } else {
                                i10 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898 || !mVarA2.b()) {
                            if (i11 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i4 != 0) {
                                x1VarA = q1.a();
                            } else {
                                x1VarA = x1Var2;
                            }
                            if (i6 != 0) {
                                tVar2 = null;
                            }
                            if (i8 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f2;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                            }
                            androidx.compose.ui.e eVarB = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                            x1Var2 = x1VarA;
                            eVarG = androidx.compose.ui.e.a;
                            if (tVar2 != null) {
                                eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                            }
                            androidx.compose.ui.e eVarA = f2.e.a(androidx.compose.foundation.h.c(eVarB.then(eVarG), j, x1Var2), x1Var2);
                            mVarA2.s(1849434622);
                            objN = mVarA2.N();
                            aVar = n1.m.a;
                            if (objN == aVar.a()) {
                                objN = new Function1() { // from class: mg0.j
                                    public final Object invoke(Object obj) {
                                        return l.i((g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            mVarA2.q();
                            androidx.compose.ui.e eVarE = g3.u.e(eVarA, false, (Function1) objN);
                            Unit unit = Unit.INSTANCE;
                            mVarA2.s(1849434622);
                            objN2 = mVarA2.N();
                            if (objN2 == aVar.a()) {
                                objN2 = b.a;
                                mVarA2.G(objN2);
                            }
                            mVarA2.q();
                            androidx.compose.ui.e eVarC = t2.t0.c(eVarE, unit, (PointerInputEventHandler) objN2);
                            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                            iA = n1.h.a(mVarA2, 0);
                            n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarC);
                            z2.g.a aVar2 = z2.g.k0;
                            function0A = aVar2.a();
                            if (mVarA2.B() == null) {
                                n1.h.d();
                            }
                            mVarA2.k();
                            if (mVarA2.z()) {
                                mVarA2.T(function0A);
                            } else {
                                mVarA2.g();
                            }
                            mVarA = z4.a(mVarA2);
                            z4.b(mVarA, d0VarI, aVar2.e());
                            z4.b(mVarA, i0VarF, aVar2.g());
                            function2B = aVar2.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                                mVarA.G(Integer.valueOf(iA));
                                mVarA.c(Integer.valueOf(iA), function2B);
                            }
                            z4.b(mVarA, eVarE2, aVar2.f());
                            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                            function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                            mVarA2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            eVar2 = eVar3;
                            f2 = fH;
                        } else {
                            mVarA2.n();
                        }
                        x1Var3 = x1Var2;
                        tVar3 = tVar2;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar4 = eVar2;
                            final float f3 = f2;
                            w3VarC.a(new Function2() { // from class: mg0.k
                                public final Object invoke(Object obj, Object obj2) {
                                    return l.j(j, eVar4, x1Var3, tVar3, f3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    f2 = f;
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (mVarA2.P(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB2 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA2 = f2.e.a(androidx.compose.foundation.h.c(eVarB2.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE3 = g3.u.e(eVarA2, false, (Function1) objN);
                        Unit unit2 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC2 = t2.t0.c(eVarE3, unit2, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarC2);
                        z2.g.a aVar3 = z2.g.k0;
                        function0A = aVar3.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI2, aVar3.e());
                        z4.b(mVarA, i0VarF2, aVar3.g());
                        function2B = aVar3.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE4, aVar3.f());
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB3 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA3 = f2.e.a(androidx.compose.foundation.h.c(eVarB3.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE5 = g3.u.e(eVarA3, false, (Function1) objN);
                        Unit unit3 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC3 = t2.t0.c(eVarE5, unit3, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarC3);
                        z2.g.a aVar4 = z2.g.k0;
                        function0A = aVar4.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI3, aVar4.e());
                        z4.b(mVarA, i0VarF3, aVar4.g());
                        function2B = aVar4.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE6, aVar4.f());
                        androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar5 = eVar2;
                        final float f4 = f2;
                        w3VarC.a(new Function2() { // from class: mg0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, eVar5, x1Var3, tVar3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                tVar2 = tVar;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (mVarA2.u(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (mVarA2.P(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB4 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA4 = f2.e.a(androidx.compose.foundation.h.c(eVarB4.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE7 = g3.u.e(eVarA4, false, (Function1) objN);
                        Unit unit4 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC4 = t2.t0.c(eVarE7, unit4, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF4 = mVarA2.f();
                        androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarC4);
                        z2.g.a aVar5 = z2.g.k0;
                        function0A = aVar5.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI4, aVar5.e());
                        z4.b(mVarA, i0VarF4, aVar5.g());
                        function2B = aVar5.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE8, aVar5.f());
                        androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB5 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA5 = f2.e.a(androidx.compose.foundation.h.c(eVarB5.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE9 = g3.u.e(eVarA5, false, (Function1) objN);
                        Unit unit5 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC5 = t2.t0.c(eVarE9, unit5, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarC5);
                        z2.g.a aVar6 = z2.g.k0;
                        function0A = aVar6.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI5, aVar6.e());
                        z4.b(mVarA, i0VarF5, aVar6.g());
                        function2B = aVar6.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE10, aVar6.f());
                        androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar6 = eVar2;
                        final float f5 = f2;
                        w3VarC.a(new Function2() { // from class: mg0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, eVar6, x1Var3, tVar3, f5, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB6 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA6 = f2.e.a(androidx.compose.foundation.h.c(eVarB6.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE11 = g3.u.e(eVarA6, false, (Function1) objN);
                    Unit unit6 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC6 = t2.t0.c(eVarE11, unit6, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarC6);
                    z2.g.a aVar7 = z2.g.k0;
                    function0A = aVar7.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI6, aVar7.e());
                    z4.b(mVarA, i0VarF6, aVar7.g());
                    function2B = aVar7.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE12, aVar7.f());
                    androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB7 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA7 = f2.e.a(androidx.compose.foundation.h.c(eVarB7.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE13 = g3.u.e(eVarA7, false, (Function1) objN);
                    Unit unit7 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC7 = t2.t0.c(eVarE13, unit7, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarC7);
                    z2.g.a aVar8 = z2.g.k0;
                    function0A = aVar8.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI7, aVar8.e());
                    z4.b(mVarA, i0VarF7, aVar8.g());
                    function2B = aVar8.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE14, aVar8.f());
                    androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar7 = eVar2;
                    final float f6 = f2;
                    w3VarC.a(new Function2() { // from class: mg0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, eVar7, x1Var3, tVar3, f6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            x1Var2 = x1Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    tVar2 = tVar;
                    if (mVarA2.changed(tVar2)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (mVarA2.u(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (mVarA2.P(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB8 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA8 = f2.e.a(androidx.compose.foundation.h.c(eVarB8.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE15 = g3.u.e(eVarA8, false, (Function1) objN);
                        Unit unit8 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC8 = t2.t0.c(eVarE15, unit8, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF8 = mVarA2.f();
                        androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarC8);
                        z2.g.a aVar9 = z2.g.k0;
                        function0A = aVar9.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI8, aVar9.e());
                        z4.b(mVarA, i0VarF8, aVar9.g());
                        function2B = aVar9.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE16, aVar9.f());
                        androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB9 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA9 = f2.e.a(androidx.compose.foundation.h.c(eVarB9.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE17 = g3.u.e(eVarA9, false, (Function1) objN);
                        Unit unit9 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC9 = t2.t0.c(eVarE17, unit9, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI9 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA2, eVarC9);
                        z2.g.a aVar10 = z2.g.k0;
                        function0A = aVar10.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI9, aVar10.e());
                        z4.b(mVarA, i0VarF9, aVar10.g());
                        function2B = aVar10.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE18, aVar10.f());
                        androidx.compose.foundation.layout.w wVar9 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar8 = eVar2;
                        final float f7 = f2;
                        w3VarC.a(new Function2() { // from class: mg0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, eVar8, x1Var3, tVar3, f7, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB10 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA10 = f2.e.a(androidx.compose.foundation.h.c(eVarB10.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE19 = g3.u.e(eVarA10, false, (Function1) objN);
                    Unit unit10 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC10 = t2.t0.c(eVarE19, unit10, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI10 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA2, eVarC10);
                    z2.g.a aVar11 = z2.g.k0;
                    function0A = aVar11.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI10, aVar11.e());
                    z4.b(mVarA, i0VarF10, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE110, aVar11.f());
                    androidx.compose.foundation.layout.w wVar10 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB11 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA11 = f2.e.a(androidx.compose.foundation.h.c(eVarB11.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE111 = g3.u.e(eVarA11, false, (Function1) objN);
                    Unit unit11 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC11 = t2.t0.c(eVarE111, unit11, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI11 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA2, eVarC11);
                    z2.g.a aVar12 = z2.g.k0;
                    function0A = aVar12.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI11, aVar12.e());
                    z4.b(mVarA, i0VarF11, aVar12.g());
                    function2B = aVar12.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE112, aVar12.f());
                    androidx.compose.foundation.layout.w wVar11 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar9 = eVar2;
                    final float f8 = f2;
                    w3VarC.a(new Function2() { // from class: mg0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, eVar9, x1Var3, tVar3, f8, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            tVar2 = tVar;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (mVarA2.u(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB12 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA12 = f2.e.a(androidx.compose.foundation.h.c(eVarB12.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE113 = g3.u.e(eVarA12, false, (Function1) objN);
                    Unit unit12 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC12 = t2.t0.c(eVarE113, unit12, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI12 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF12 = mVarA2.f();
                    androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA2, eVarC12);
                    z2.g.a aVar13 = z2.g.k0;
                    function0A = aVar13.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI12, aVar13.e());
                    z4.b(mVarA, i0VarF12, aVar13.g());
                    function2B = aVar13.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE114, aVar13.f());
                    androidx.compose.foundation.layout.w wVar12 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB13 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA13 = f2.e.a(androidx.compose.foundation.h.c(eVarB13.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE115 = g3.u.e(eVarA13, false, (Function1) objN);
                    Unit unit13 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC13 = t2.t0.c(eVarE115, unit13, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI13 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA2, eVarC13);
                    z2.g.a aVar14 = z2.g.k0;
                    function0A = aVar14.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI13, aVar14.e());
                    z4.b(mVarA, i0VarF13, aVar14.g());
                    function2B = aVar14.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE116, aVar14.f());
                    androidx.compose.foundation.layout.w wVar13 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar10 = eVar2;
                    final float f9 = f2;
                    w3VarC.a(new Function2() { // from class: mg0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, eVar10, x1Var3, tVar3, f9, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.P(function2)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB14 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA14 = f2.e.a(androidx.compose.foundation.h.c(eVarB14.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE117 = g3.u.e(eVarA14, false, (Function1) objN);
                Unit unit14 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC14 = t2.t0.c(eVarE117, unit14, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI14 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE118 = androidx.compose.ui.c.e(mVarA2, eVarC14);
                z2.g.a aVar15 = z2.g.k0;
                function0A = aVar15.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI14, aVar15.e());
                z4.b(mVarA, i0VarF14, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE118, aVar15.f());
                androidx.compose.foundation.layout.w wVar14 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB15 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA15 = f2.e.a(androidx.compose.foundation.h.c(eVarB15.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE119 = g3.u.e(eVarA15, false, (Function1) objN);
                Unit unit15 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC15 = t2.t0.c(eVarE119, unit15, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI15 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA2, eVarC15);
                z2.g.a aVar16 = z2.g.k0;
                function0A = aVar16.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI15, aVar16.e());
                z4.b(mVarA, i0VarF15, aVar16.g());
                function2B = aVar16.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE1110, aVar16.f());
                androidx.compose.foundation.layout.w wVar15 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar11 = eVar2;
                final float f10 = f2;
                w3VarC.a(new Function2() { // from class: mg0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, eVar11, x1Var3, tVar3, f10, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                x1Var2 = x1Var;
                if (mVarA2.changed(x1Var2)) {
                    i5 = 256;
                } else {
                    i5 = Gestures.TYPE_LONG_PRESS;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    tVar2 = tVar;
                    if (mVarA2.changed(tVar2)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (mVarA2.u(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (mVarA2.P(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB16 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA16 = f2.e.a(androidx.compose.foundation.h.c(eVarB16.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE1111 = g3.u.e(eVarA16, false, (Function1) objN);
                        Unit unit16 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC16 = t2.t0.c(eVarE1111, unit16, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI16 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF16 = mVarA2.f();
                        androidx.compose.ui.e eVarE1112 = androidx.compose.ui.c.e(mVarA2, eVarC16);
                        z2.g.a aVar17 = z2.g.k0;
                        function0A = aVar17.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI16, aVar17.e());
                        z4.b(mVarA, i0VarF16, aVar17.g());
                        function2B = aVar17.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE1112, aVar17.f());
                        androidx.compose.foundation.layout.w wVar16 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        androidx.compose.ui.e eVarB17 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        eVarG = androidx.compose.ui.e.a;
                        if (tVar2 != null) {
                            eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                        }
                        androidx.compose.ui.e eVarA17 = f2.e.a(androidx.compose.foundation.h.c(eVarB17.then(eVarG), j, x1Var2), x1Var2);
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: mg0.j
                                public final Object invoke(Object obj) {
                                    return l.i((g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarE1113 = g3.u.e(eVarA17, false, (Function1) objN);
                        Unit unit17 = Unit.INSTANCE;
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = b.a;
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        androidx.compose.ui.e eVarC17 = t2.t0.c(eVarE1113, unit17, (PointerInputEventHandler) objN2);
                        x2.d0 d0VarI17 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF17 = mVarA2.f();
                        androidx.compose.ui.e eVarE1114 = androidx.compose.ui.c.e(mVarA2, eVarC17);
                        z2.g.a aVar18 = z2.g.k0;
                        function0A = aVar18.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI17, aVar18.e());
                        z4.b(mVarA, i0VarF17, aVar18.g());
                        function2B = aVar18.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE1114, aVar18.f());
                        androidx.compose.foundation.layout.w wVar17 = androidx.compose.foundation.layout.w.a;
                        function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar12 = eVar2;
                        final float f11 = f2;
                        w3VarC.a(new Function2() { // from class: mg0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, eVar12, x1Var3, tVar3, f11, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB18 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA18 = f2.e.a(androidx.compose.foundation.h.c(eVarB18.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE1115 = g3.u.e(eVarA18, false, (Function1) objN);
                    Unit unit18 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC18 = t2.t0.c(eVarE1115, unit18, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI18 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF18 = mVarA2.f();
                    androidx.compose.ui.e eVarE1116 = androidx.compose.ui.c.e(mVarA2, eVarC18);
                    z2.g.a aVar19 = z2.g.k0;
                    function0A = aVar19.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI18, aVar19.e());
                    z4.b(mVarA, i0VarF18, aVar19.g());
                    function2B = aVar19.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE1116, aVar19.f());
                    androidx.compose.foundation.layout.w wVar18 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB19 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA19 = f2.e.a(androidx.compose.foundation.h.c(eVarB19.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE1117 = g3.u.e(eVarA19, false, (Function1) objN);
                    Unit unit19 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC19 = t2.t0.c(eVarE1117, unit19, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI19 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF19 = mVarA2.f();
                    androidx.compose.ui.e eVarE1118 = androidx.compose.ui.c.e(mVarA2, eVarC19);
                    z2.g.a aVar110 = z2.g.k0;
                    function0A = aVar110.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI19, aVar110.e());
                    z4.b(mVarA, i0VarF19, aVar110.g());
                    function2B = aVar110.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE1118, aVar110.f());
                    androidx.compose.foundation.layout.w wVar19 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar13 = eVar2;
                    final float f12 = f2;
                    w3VarC.a(new Function2() { // from class: mg0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, eVar13, x1Var3, tVar3, f12, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            tVar2 = tVar;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (mVarA2.u(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB110 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA110 = f2.e.a(androidx.compose.foundation.h.c(eVarB110.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE1119 = g3.u.e(eVarA110, false, (Function1) objN);
                    Unit unit110 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC110 = t2.t0.c(eVarE1119, unit110, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI110 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF110 = mVarA2.f();
                    androidx.compose.ui.e eVarE11110 = androidx.compose.ui.c.e(mVarA2, eVarC110);
                    z2.g.a aVar111 = z2.g.k0;
                    function0A = aVar111.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI110, aVar111.e());
                    z4.b(mVarA, i0VarF110, aVar111.g());
                    function2B = aVar111.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE11110, aVar111.f());
                    androidx.compose.foundation.layout.w wVar110 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB111 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA111 = f2.e.a(androidx.compose.foundation.h.c(eVarB111.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE11111 = g3.u.e(eVarA111, false, (Function1) objN);
                    Unit unit111 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC111 = t2.t0.c(eVarE11111, unit111, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI111 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF111 = mVarA2.f();
                    androidx.compose.ui.e eVarE11112 = androidx.compose.ui.c.e(mVarA2, eVarC111);
                    z2.g.a aVar112 = z2.g.k0;
                    function0A = aVar112.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI111, aVar112.e());
                    z4.b(mVarA, i0VarF111, aVar112.g());
                    function2B = aVar112.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE11112, aVar112.f());
                    androidx.compose.foundation.layout.w wVar111 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar14 = eVar2;
                    final float f13 = f2;
                    w3VarC.a(new Function2() { // from class: mg0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, eVar14, x1Var3, tVar3, f13, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.P(function2)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB112 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA112 = f2.e.a(androidx.compose.foundation.h.c(eVarB112.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE11113 = g3.u.e(eVarA112, false, (Function1) objN);
                Unit unit112 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC112 = t2.t0.c(eVarE11113, unit112, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI112 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF112 = mVarA2.f();
                androidx.compose.ui.e eVarE11114 = androidx.compose.ui.c.e(mVarA2, eVarC112);
                z2.g.a aVar113 = z2.g.k0;
                function0A = aVar113.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI112, aVar113.e());
                z4.b(mVarA, i0VarF112, aVar113.g());
                function2B = aVar113.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE11114, aVar113.f());
                androidx.compose.foundation.layout.w wVar112 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB113 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA113 = f2.e.a(androidx.compose.foundation.h.c(eVarB113.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE11115 = g3.u.e(eVarA113, false, (Function1) objN);
                Unit unit113 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC113 = t2.t0.c(eVarE11115, unit113, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI113 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF113 = mVarA2.f();
                androidx.compose.ui.e eVarE11116 = androidx.compose.ui.c.e(mVarA2, eVarC113);
                z2.g.a aVar114 = z2.g.k0;
                function0A = aVar114.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI113, aVar114.e());
                z4.b(mVarA, i0VarF113, aVar114.g());
                function2B = aVar114.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE11116, aVar114.f());
                androidx.compose.foundation.layout.w wVar113 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar15 = eVar2;
                final float f14 = f2;
                w3VarC.a(new Function2() { // from class: mg0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, eVar15, x1Var3, tVar3, f14, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        x1Var2 = x1Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                tVar2 = tVar;
                if (mVarA2.changed(tVar2)) {
                    i7 = 2048;
                } else {
                    i7 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (mVarA2.u(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB114 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA114 = f2.e.a(androidx.compose.foundation.h.c(eVarB114.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE11117 = g3.u.e(eVarA114, false, (Function1) objN);
                    Unit unit114 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC114 = t2.t0.c(eVarE11117, unit114, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI114 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF114 = mVarA2.f();
                    androidx.compose.ui.e eVarE11118 = androidx.compose.ui.c.e(mVarA2, eVarC114);
                    z2.g.a aVar115 = z2.g.k0;
                    function0A = aVar115.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI114, aVar115.e());
                    z4.b(mVarA, i0VarF114, aVar115.g());
                    function2B = aVar115.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE11118, aVar115.f());
                    androidx.compose.foundation.layout.w wVar114 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    androidx.compose.ui.e eVarB115 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    eVarG = androidx.compose.ui.e.a;
                    if (tVar2 != null) {
                        eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                    }
                    androidx.compose.ui.e eVarA115 = f2.e.a(androidx.compose.foundation.h.c(eVarB115.then(eVarG), j, x1Var2), x1Var2);
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: mg0.j
                            public final Object invoke(Object obj) {
                                return l.i((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarE11119 = g3.u.e(eVarA115, false, (Function1) objN);
                    Unit unit115 = Unit.INSTANCE;
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = b.a;
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC115 = t2.t0.c(eVarE11119, unit115, (PointerInputEventHandler) objN2);
                    x2.d0 d0VarI115 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF115 = mVarA2.f();
                    androidx.compose.ui.e eVarE111110 = androidx.compose.ui.c.e(mVarA2, eVarC115);
                    z2.g.a aVar116 = z2.g.k0;
                    function0A = aVar116.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI115, aVar116.e());
                    z4.b(mVarA, i0VarF115, aVar116.g());
                    function2B = aVar116.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE111110, aVar116.f());
                    androidx.compose.foundation.layout.w wVar115 = androidx.compose.foundation.layout.w.a;
                    function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar16 = eVar2;
                    final float f15 = f2;
                    w3VarC.a(new Function2() { // from class: mg0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, eVar16, x1Var3, tVar3, f15, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.P(function2)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB116 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA116 = f2.e.a(androidx.compose.foundation.h.c(eVarB116.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE111111 = g3.u.e(eVarA116, false, (Function1) objN);
                Unit unit116 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC116 = t2.t0.c(eVarE111111, unit116, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI116 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF116 = mVarA2.f();
                androidx.compose.ui.e eVarE111112 = androidx.compose.ui.c.e(mVarA2, eVarC116);
                z2.g.a aVar117 = z2.g.k0;
                function0A = aVar117.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI116, aVar117.e());
                z4.b(mVarA, i0VarF116, aVar117.g());
                function2B = aVar117.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE111112, aVar117.f());
                androidx.compose.foundation.layout.w wVar116 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB117 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA117 = f2.e.a(androidx.compose.foundation.h.c(eVarB117.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE111113 = g3.u.e(eVarA117, false, (Function1) objN);
                Unit unit117 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC117 = t2.t0.c(eVarE111113, unit117, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI117 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF117 = mVarA2.f();
                androidx.compose.ui.e eVarE111114 = androidx.compose.ui.c.e(mVarA2, eVarC117);
                z2.g.a aVar118 = z2.g.k0;
                function0A = aVar118.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI117, aVar118.e());
                z4.b(mVarA, i0VarF117, aVar118.g());
                function2B = aVar118.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE111114, aVar118.f());
                androidx.compose.foundation.layout.w wVar117 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar17 = eVar2;
                final float f16 = f2;
                w3VarC.a(new Function2() { // from class: mg0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, eVar17, x1Var3, tVar3, f16, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        tVar2 = tVar;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                if (mVarA2.u(f2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.P(function2)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB118 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA118 = f2.e.a(androidx.compose.foundation.h.c(eVarB118.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE111115 = g3.u.e(eVarA118, false, (Function1) objN);
                Unit unit118 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC118 = t2.t0.c(eVarE111115, unit118, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI118 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF118 = mVarA2.f();
                androidx.compose.ui.e eVarE111116 = androidx.compose.ui.c.e(mVarA2, eVarC118);
                z2.g.a aVar119 = z2.g.k0;
                function0A = aVar119.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI118, aVar119.e());
                z4.b(mVarA, i0VarF118, aVar119.g());
                function2B = aVar119.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE111116, aVar119.f());
                androidx.compose.foundation.layout.w wVar118 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                androidx.compose.ui.e eVarB119 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                eVarG = androidx.compose.ui.e.a;
                if (tVar2 != null) {
                    eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
                }
                androidx.compose.ui.e eVarA119 = f2.e.a(androidx.compose.foundation.h.c(eVarB119.then(eVarG), j, x1Var2), x1Var2);
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: mg0.j
                        public final Object invoke(Object obj) {
                            return l.i((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarE111117 = g3.u.e(eVarA119, false, (Function1) objN);
                Unit unit119 = Unit.INSTANCE;
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = b.a;
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC119 = t2.t0.c(eVarE111117, unit119, (PointerInputEventHandler) objN2);
                x2.d0 d0VarI119 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF119 = mVarA2.f();
                androidx.compose.ui.e eVarE111118 = androidx.compose.ui.c.e(mVarA2, eVarC119);
                z2.g.a aVar1110 = z2.g.k0;
                function0A = aVar1110.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI119, aVar1110.e());
                z4.b(mVarA, i0VarF119, aVar1110.g());
                function2B = aVar1110.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE111118, aVar1110.f());
                androidx.compose.foundation.layout.w wVar119 = androidx.compose.foundation.layout.w.a;
                function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar18 = eVar2;
                final float f17 = f2;
                w3VarC.a(new Function2() { // from class: mg0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, eVar18, x1Var3, tVar3, f17, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        f2 = f;
        if ((i2 & 32) != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if (mVarA2.P(function2)) {
                i10 = 131072;
            } else {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i3 |= i10;
        }
        if ((74899 & i3) == 74898) {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                x1VarA = q1.a();
            } else {
                x1VarA = x1Var2;
            }
            if (i6 != 0) {
                tVar2 = null;
            }
            if (i8 != 0) {
                fH = x3.h.h(0);
            } else {
                fH = f2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
            }
            androidx.compose.ui.e eVarB1110 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
            x1Var2 = x1VarA;
            eVarG = androidx.compose.ui.e.a;
            if (tVar2 != null) {
                eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
            }
            androidx.compose.ui.e eVarA1110 = f2.e.a(androidx.compose.foundation.h.c(eVarB1110.then(eVarG), j, x1Var2), x1Var2);
            mVarA2.s(1849434622);
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: mg0.j
                    public final Object invoke(Object obj) {
                        return l.i((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            mVarA2.q();
            androidx.compose.ui.e eVarE111119 = g3.u.e(eVarA1110, false, (Function1) objN);
            Unit unit1110 = Unit.INSTANCE;
            mVarA2.s(1849434622);
            objN2 = mVarA2.N();
            if (objN2 == aVar.a()) {
                objN2 = b.a;
                mVarA2.G(objN2);
            }
            mVarA2.q();
            androidx.compose.ui.e eVarC1110 = t2.t0.c(eVarE111119, unit1110, (PointerInputEventHandler) objN2);
            x2.d0 d0VarI1110 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
            iA = n1.h.a(mVarA2, 0);
            n1.i0 i0VarF1110 = mVarA2.f();
            androidx.compose.ui.e eVarE1111110 = androidx.compose.ui.c.e(mVarA2, eVarC1110);
            z2.g.a aVar1111 = z2.g.k0;
            function0A = aVar1111.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI1110, aVar1111.e());
            z4.b(mVarA, i0VarF1110, aVar1111.g());
            function2B = aVar1111.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE1111110, aVar1111.f());
            androidx.compose.foundation.layout.w wVar1110 = androidx.compose.foundation.layout.w.a;
            function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
            f2 = fH;
        } else {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                x1VarA = q1.a();
            } else {
                x1VarA = x1Var2;
            }
            if (i6 != 0) {
                tVar2 = null;
            }
            if (i8 != 0) {
                fH = x3.h.h(0);
            } else {
                fH = f2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
            }
            androidx.compose.ui.e eVarB1111 = f2.m.b(eVar3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
            x1Var2 = x1VarA;
            eVarG = androidx.compose.ui.e.a;
            if (tVar2 != null) {
                eVarG = androidx.compose.foundation.m.g(eVarG, tVar2, x1Var2);
            }
            androidx.compose.ui.e eVarA1111 = f2.e.a(androidx.compose.foundation.h.c(eVarB1111.then(eVarG), j, x1Var2), x1Var2);
            mVarA2.s(1849434622);
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: mg0.j
                    public final Object invoke(Object obj) {
                        return l.i((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            mVarA2.q();
            androidx.compose.ui.e eVarE1111111 = g3.u.e(eVarA1111, false, (Function1) objN);
            Unit unit1111 = Unit.INSTANCE;
            mVarA2.s(1849434622);
            objN2 = mVarA2.N();
            if (objN2 == aVar.a()) {
                objN2 = b.a;
                mVarA2.G(objN2);
            }
            mVarA2.q();
            androidx.compose.ui.e eVarC1111 = t2.t0.c(eVarE1111111, unit1111, (PointerInputEventHandler) objN2);
            x2.d0 d0VarI1111 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), true);
            iA = n1.h.a(mVarA2, 0);
            n1.i0 i0VarF1111 = mVarA2.f();
            androidx.compose.ui.e eVarE1111112 = androidx.compose.ui.c.e(mVarA2, eVarC1111);
            z2.g.a aVar1112 = z2.g.k0;
            function0A = aVar1112.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI1111, aVar1112.e());
            z4.b(mVarA, i0VarF1111, aVar1112.g());
            function2B = aVar1112.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE1111112, aVar1112.f());
            androidx.compose.foundation.layout.w wVar1111 = androidx.compose.foundation.layout.w.a;
            function2.invoke(mVarA2, Integer.valueOf((i3 >> 15) & 14));
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
            f2 = fH;
        }
        x1Var3 = x1Var2;
        tVar3 = tVar2;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar19 = eVar2;
            final float f18 = f2;
            w3VarC.a(new Function2() { // from class: mg0.k
                public final Object invoke(Object obj, Object obj2) {
                    return l.j(j, eVar19, x1Var3, tVar3, f18, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(long j, androidx.compose.ui.e eVar, x1 x1Var, androidx.compose.foundation.t tVar, float f, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        h(j, eVar, x1Var, tVar, f, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void k(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable g3 g3Var, @Nullable Function5<? super String, ? super String, ? super g3, ? super n1.m, ? super Integer, Unit> function5, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final Function5<? super String, ? super String, ? super g3, ? super n1.m, ? super Integer, Unit> function6;
        final g3 g3Var2;
        CharSequence charSequenceB;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(-1394309178);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && mVarA.changed(g3Var)) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= mVarA.P(function5) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i3 & 1171) == 1170 && mVarA.b()) {
            mVarA.n();
            g3Var2 = g3Var;
            function6 = function5;
        } else {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 4) != 0) {
                    g3Var = ((p001qg0.i0) mVarA.l(w2.O())).getCode();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    function5 = mg0.a.a.b();
                }
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            g3 g3Var3 = g3Var;
            Function5<? super String, ? super String, ? super g3, ? super n1.m, ? super Integer, Unit> function7 = function5;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1394309178, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBlock (MarkdownCode.kt:86)");
            }
            int iB = ((ro0.a) aVar.getChildren().get(0)).b();
            int iA = ((ro0.a) aVar.getChildren().get(aVar.getChildren().size() - 1)).a();
            ro0.a aVarA = ro0.d.a(aVar, qo0.e.E);
            function7.invoke(StringsKt.replaceIndent$default(str.subSequence(iB, iA).toString(), (String) null, 1, (Object) null), (aVarA == null || (charSequenceB = ro0.d.b(aVarA, str)) == null) ? null : charSequenceB.toString(), g3Var3, mVarA, Integer.valueOf(i3 & 8064));
            if (n1.w.P()) {
                n1.w.X();
            }
            function6 = function7;
            g3Var2 = g3Var3;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.h
                public final Object invoke(Object obj, Object obj2) {
                    return l.l(str, aVar, g3Var2, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, ro0.a aVar, g3 g3Var, Function5 function5, int i, int i2, n1.m mVar, int i3) {
        k(str, aVar, g3Var, function5, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void m(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable g3 g3Var, @Nullable Function5<? super String, ? super String, ? super g3, ? super n1.m, ? super Integer, Unit> function5, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        g3 code;
        Function5<? super String, ? super String, ? super g3, ? super n1.m, ? super Integer, Unit> function5A;
        g3 g3Var2;
        final Function5<? super String, ? super String, ? super g3, ? super n1.m, ? super Integer, Unit> function6;
        final g3 g3Var3;
        CharSequence charSequenceB;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(1859183210);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && mVarA.changed(g3Var)) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= mVarA.P(function5) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i3 & 1171) == 1170 && mVarA.b()) {
            mVarA.n();
            g3Var3 = g3Var;
            function6 = function5;
        } else {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 4) != 0) {
                    code = ((p001qg0.i0) mVarA.l(w2.O())).getCode();
                    i3 &= -897;
                } else {
                    code = g3Var;
                }
                if (i4 != 0) {
                    g3Var2 = code;
                    function5A = mg0.a.a.a();
                } else {
                    function5A = function5;
                    g3Var2 = code;
                }
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                g3Var2 = g3Var;
                function5A = function5;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1859183210, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeFence (MarkdownCode.kt:63)");
            }
            ro0.a aVarA = ro0.d.a(aVar, qo0.e.E);
            String string = (aVarA == null || (charSequenceB = ro0.d.b(aVarA, str)) == null) ? null : charSequenceB.toString();
            if (aVar.getChildren().size() >= 3) {
                function5A.invoke(StringsKt.replaceIndent$default(str.subSequence(((ro0.a) aVar.getChildren().get(2)).b(), ((ro0.a) aVar.getChildren().get(RangesKt.coerceAtLeast(aVar.getChildren().size() - 2, (string == null || aVar.getChildren().size() <= 3) ? 2 : 3))).a()).toString(), (String) null, 1, (Object) null), string, g3Var2, mVarA, Integer.valueOf(i3 & 8064));
            }
            if (n1.w.P()) {
                n1.w.X();
            }
            function6 = function5A;
            g3Var3 = g3Var2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.g
                public final Object invoke(Object obj, Object obj2) {
                    return l.n(str, aVar, g3Var3, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String str, ro0.a aVar, g3 g3Var, Function5 function5, int i, int i2, n1.m mVar, int i3) {
        m(str, aVar, g3Var, function5, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
