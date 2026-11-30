package kotlin;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import c1.f0;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import j3.g3;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.a;
import org.jetbrains.annotations.Nullable;
import x3.v;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ag\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lx3/v;", "textSize", "Lkotlin/Function0;", "", "onClick", "", "enabled", "hapticFeedbackEnabled", "Lj3/g3;", "buttonTextStyle", "c", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ZZLj3/g3;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrimaryButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimaryButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/PrimaryButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,55:1\n1282#2,6:56\n*S KotlinDebug\n*F\n+ 1 PrimaryButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/PrimaryButtonKt\n*L\n24#1:56,6\n*E\n"})
public final class r {
    /* JADX WARN: Code duplicated, block: B:102:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x013c  */
    /* JADX WARN: Code duplicated, block: B:104:0x013f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0154  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0169  */
    /* JADX WARN: Code duplicated, block: B:119:0x0177  */
    /* JADX WARN: Code duplicated, block: B:122:0x017c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x019d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0288  */
    /* JADX WARN: Code duplicated, block: B:134:0x0298  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    public static final void c(@Nullable e eVar, @Nullable s2 s2Var, @Nullable String str, long j, @Nullable Function0<Unit> function0, boolean z, boolean z2, @Nullable g3 g3Var, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        s2 s2VarC;
        String str2;
        int i4;
        long jA;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        m mVar2;
        final boolean z4;
        final g3 g3Var2;
        final e eVar3;
        final s2 s2Var2;
        final String str3;
        final long j2;
        final Function0<Unit> function2;
        final boolean z5;
        w3 w3VarC;
        e eVar4;
        g3 g3Var3;
        long j3;
        Function0<Unit> function3;
        boolean z6;
        boolean z7;
        e eVar5;
        s2 s2Var3;
        String str4;
        int i14;
        Object objN;
        m mVarA = mVar.A(-1953157593);
        int i15 = i2 & 1;
        if (i15 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                s2VarC = s2Var;
                int i16 = mVarA.changed(s2VarC) ? 32 : 16;
                i3 |= i16;
            } else {
                s2VarC = s2Var;
            }
            i3 |= i16;
        } else {
            s2VarC = s2Var;
        }
        int i17 = i2 & 4;
        if (i17 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= mVarA.changed(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
                jA = j;
            } else {
                jA = j;
                if ((i & 3072) == 0) {
                    if (mVarA.x(jA)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (mVarA.P(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA.t(z)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA.t(z2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 4793491) != 4793490) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (mVarA.e(z3, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0 || mVarA.p()) {
                            if (i15 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i17 != 0) {
                                str2 = "Primary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.p
                                        public final Object invoke() {
                                            return r.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            boolean z8 = i8 == 0 ? z : true;
                            boolean z9 = i10 == 0 ? z2 : false;
                            if (i12 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            j3 = jA;
                            function3 = function1;
                            z6 = z9;
                            z7 = z8;
                            eVar5 = eVar4;
                            s2Var3 = s2VarC;
                            str4 = str2;
                            i14 = -1953157593;
                        } else {
                            mVarA.n();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                            z7 = z;
                            z6 = z2;
                            g3Var3 = g3Var;
                            j3 = jA;
                            function3 = function1;
                            i14 = -1953157593;
                            eVar5 = eVar2;
                            s2Var3 = s2VarC;
                            str4 = str2;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                        }
                        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                        i0.a aVar = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar.k())), TuplesKt.to("active", i0.m(aVar.k())), TuplesKt.to("hover", i0.m(aVar.k())), TuplesKt.to("disabled", i0.m(aVar.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var2 = s2Var3;
                        str3 = str4;
                        j2 = j3;
                        z5 = z7;
                        function2 = function3;
                        z4 = z6;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z4 = z2;
                        g3Var2 = g3Var;
                        eVar3 = eVar2;
                        s2Var2 = s2VarC;
                        str3 = str2;
                        j2 = jA;
                        function2 = function1;
                        z5 = z;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.q
                            public final Object invoke(Object obj, Object obj2) {
                                return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 12582912;
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.p
                                    public final Object invoke() {
                                        return r.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        eVar5 = eVar4;
                        s2Var3 = s2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.p
                                    public final Object invoke() {
                                        return r.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        eVar5 = eVar4;
                        s2Var3 = s2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                    }
                    Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                    i0.a aVar2 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf2, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar2.k())), TuplesKt.to("active", i0.m(aVar2.k())), TuplesKt.to("hover", i0.m(aVar2.k())), TuplesKt.to("disabled", i0.m(aVar2.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var3;
                    str3 = str4;
                    j2 = j3;
                    z5 = z7;
                    function2 = function3;
                    z4 = z6;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z4 = z2;
                    g3Var2 = g3Var;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                    z5 = z;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.q
                        public final Object invoke(Object obj, Object obj2) {
                            return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA.t(z)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA.t(z2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.p
                                    public final Object invoke() {
                                        return r.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        eVar5 = eVar4;
                        s2Var3 = s2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.p
                                    public final Object invoke() {
                                        return r.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        eVar5 = eVar4;
                        s2Var3 = s2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                    }
                    Map mapMapOf3 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                    i0.a aVar3 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf3, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar3.k())), TuplesKt.to("active", i0.m(aVar3.k())), TuplesKt.to("hover", i0.m(aVar3.k())), TuplesKt.to("disabled", i0.m(aVar3.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var3;
                    str3 = str4;
                    j2 = j3;
                    z5 = z7;
                    function2 = function3;
                    z4 = z6;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z4 = z2;
                    g3Var2 = g3Var;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                    z5 = z;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.q
                        public final Object invoke(Object obj, Object obj2) {
                            return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.p
                                public final Object invoke() {
                                    return r.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    eVar5 = eVar4;
                    s2Var3 = s2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.p
                                public final Object invoke() {
                                    return r.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    eVar5 = eVar4;
                    s2Var3 = s2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                }
                Map mapMapOf4 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                i0.a aVar4 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf4, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar4.k())), TuplesKt.to("active", i0.m(aVar4.k())), TuplesKt.to("hover", i0.m(aVar4.k())), TuplesKt.to("disabled", i0.m(aVar4.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var3;
                str3 = str4;
                j2 = j3;
                z5 = z7;
                function2 = function3;
                z4 = z6;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z4 = z2;
                g3Var2 = g3Var;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
                z5 = z;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.q
                    public final Object invoke(Object obj, Object obj2) {
                        return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            jA = j;
        } else {
            jA = j;
            if ((i & 3072) == 0) {
                if (mVarA.x(jA)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
        }
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (mVarA.P(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA.t(z)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA.t(z2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.p
                                    public final Object invoke() {
                                        return r.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        eVar5 = eVar4;
                        s2Var3 = s2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i17 != 0) {
                            str2 = "Primary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.p
                                    public final Object invoke() {
                                        return r.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        j3 = jA;
                        function3 = function1;
                        z6 = z9;
                        z7 = z8;
                        eVar5 = eVar4;
                        s2Var3 = s2VarC;
                        str4 = str2;
                        i14 = -1953157593;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                    }
                    Map mapMapOf5 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                    i0.a aVar5 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf5, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar5.k())), TuplesKt.to("active", i0.m(aVar5.k())), TuplesKt.to("hover", i0.m(aVar5.k())), TuplesKt.to("disabled", i0.m(aVar5.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var3;
                    str3 = str4;
                    j2 = j3;
                    z5 = z7;
                    function2 = function3;
                    z4 = z6;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z4 = z2;
                    g3Var2 = g3Var;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                    z5 = z;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.q
                        public final Object invoke(Object obj, Object obj2) {
                            return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.p
                                public final Object invoke() {
                                    return r.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    eVar5 = eVar4;
                    s2Var3 = s2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.p
                                public final Object invoke() {
                                    return r.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    eVar5 = eVar4;
                    s2Var3 = s2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                }
                Map mapMapOf6 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                i0.a aVar6 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf6, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar6.k())), TuplesKt.to("active", i0.m(aVar6.k())), TuplesKt.to("hover", i0.m(aVar6.k())), TuplesKt.to("disabled", i0.m(aVar6.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var3;
                str3 = str4;
                j2 = j3;
                z5 = z7;
                function2 = function3;
                z4 = z6;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z4 = z2;
                g3Var2 = g3Var;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
                z5 = z;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.q
                    public final Object invoke(Object obj, Object obj2) {
                        return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if (mVarA.t(z)) {
                i9 = 131072;
            } else {
                i9 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i3 |= i9;
        }
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (mVarA.t(z2)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        i12 = i2 & 128;
        if (i12 != 0) {
            if ((i & 12582912) == 0) {
                if (mVarA.changed(g3Var)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.p
                                public final Object invoke() {
                                    return r.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    eVar5 = eVar4;
                    s2Var3 = s2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i17 != 0) {
                        str2 = "Primary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.p
                                public final Object invoke() {
                                    return r.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    j3 = jA;
                    function3 = function1;
                    z6 = z9;
                    z7 = z8;
                    eVar5 = eVar4;
                    s2Var3 = s2VarC;
                    str4 = str2;
                    i14 = -1953157593;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
                }
                Map mapMapOf7 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
                i0.a aVar7 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf7, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar7.k())), TuplesKt.to("active", i0.m(aVar7.k())), TuplesKt.to("hover", i0.m(aVar7.k())), TuplesKt.to("disabled", i0.m(aVar7.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var3;
                str3 = str4;
                j2 = j3;
                z5 = z7;
                function2 = function3;
                z4 = z6;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z4 = z2;
                g3Var2 = g3Var;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
                z5 = z;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.q
                    public final Object invoke(Object obj, Object obj2) {
                        return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        if ((i3 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    s2VarC = f0.a.c();
                }
                if (i17 != 0) {
                    str2 = "Primary Button";
                }
                if (i4 != 0) {
                    jA = v.b.a();
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: fq.p
                            public final Object invoke() {
                                return r.d();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if (i8 == 0) {
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    g3Var3 = null;
                } else {
                    g3Var3 = g3Var;
                }
                j3 = jA;
                function3 = function1;
                z6 = z9;
                z7 = z8;
                eVar5 = eVar4;
                s2Var3 = s2VarC;
                str4 = str2;
                i14 = -1953157593;
            } else {
                if (i15 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    s2VarC = f0.a.c();
                }
                if (i17 != 0) {
                    str2 = "Primary Button";
                }
                if (i4 != 0) {
                    jA = v.b.a();
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: fq.p
                            public final Object invoke() {
                                return r.d();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if (i8 == 0) {
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    g3Var3 = null;
                } else {
                    g3Var3 = g3Var;
                }
                j3 = jA;
                function3 = function1;
                z6 = z9;
                z7 = z8;
                eVar5 = eVar4;
                s2Var3 = s2VarC;
                str4 = str2;
                i14 = -1953157593;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(i14, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.PrimaryButton (PrimaryButton.kt:27)");
            }
            Map mapMapOf8 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))});
            i0.a aVar8 = i0.b;
            mVar2 = mVarA;
            m.e(eVar5, s2Var3, str4, j3, z7, function3, mapMapOf8, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar8.k())), TuplesKt.to("active", i0.m(aVar8.k())), TuplesKt.to("hover", i0.m(aVar8.k())), TuplesKt.to("disabled", i0.m(aVar8.k()))}), z6, g3Var3, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            s2Var2 = s2Var3;
            str3 = str4;
            j2 = j3;
            z5 = z7;
            function2 = function3;
            z4 = z6;
            g3Var2 = g3Var3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z4 = z2;
            g3Var2 = g3Var;
            eVar3 = eVar2;
            s2Var2 = s2VarC;
            str3 = str2;
            j2 = jA;
            function2 = function1;
            z5 = z;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: fq.q
                public final Object invoke(Object obj, Object obj2) {
                    return r.e(eVar3, s2Var2, str3, j2, function2, z5, z4, g3Var2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, s2 s2Var, String str, long j, Function0 function0, boolean z, boolean z2, g3 g3Var, int i, int i2, m mVar, int i3) {
        c(eVar, s2Var, str, j, function0, z, z2, g3Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
