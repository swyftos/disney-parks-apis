package kotlin;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import c1.f0;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a[\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lx3/v;", "textSize", "Lkotlin/Function0;", "", "onClick", "", "enabled", "hapticFeedbackEnabled", "c", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Ljava/lang/String;JLkotlin/jvm/functions/Function0;ZZLn1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecondaryButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecondaryButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/SecondaryButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,53:1\n1282#2,6:54\n*S KotlinDebug\n*F\n+ 1 SecondaryButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/SecondaryButtonKt\n*L\n23#1:54,6\n*E\n"})
public final class u {
    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0148  */
    /* JADX WARN: Code duplicated, block: B:112:0x014c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0154  */
    /* JADX WARN: Code duplicated, block: B:117:0x0163  */
    /* JADX WARN: Code duplicated, block: B:120:0x0253  */
    /* JADX WARN: Code duplicated, block: B:123:0x0260  */
    /* JADX WARN: Code duplicated, block: B:126:0x0273  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    public static final void c(@Nullable e eVar, @Nullable s2 s2Var, @Nullable String str, long j, @Nullable Function0<Unit> function0, boolean z, boolean z2, @Nullable m mVar, final int i, final int i2) {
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
        boolean z3;
        int i9;
        int i10;
        int i11;
        boolean z4;
        m mVar2;
        final boolean z5;
        final e eVar3;
        final s2 s2Var2;
        final String str3;
        final long j2;
        final Function0<Unit> function2;
        final boolean z6;
        w3 w3VarC;
        e eVar4;
        boolean z7;
        long j3;
        e eVar5;
        Object objN;
        m mVarA = mVar.A(-996642785);
        int i12 = i2 & 1;
        if (i12 != 0) {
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
                int i13 = mVarA.changed(s2VarC) ? 32 : 16;
                i3 |= i13;
            } else {
                s2VarC = s2Var;
            }
            i3 |= i13;
        } else {
            s2VarC = s2Var;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= mVarA.changed(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    jA = j;
                    if (mVarA.x(jA)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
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
                        if ((196608 & i) == 0) {
                            z3 = z;
                            if (mVarA.t(z3)) {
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
                        if ((i3 & 599187) != 599186) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (mVarA.e(z4, i3 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0 || mVarA.p()) {
                                if (i12 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i2 & 2) != 0) {
                                    i3 &= -113;
                                    s2VarC = f0.a.c();
                                }
                                if (i14 != 0) {
                                    str2 = "Secondary Button";
                                }
                                if (i4 != 0) {
                                    jA = v.b.a();
                                }
                                if (i6 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.a.a()) {
                                        objN = new Function0() { // from class: fq.s
                                            public final Object invoke() {
                                                return u.d();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function1 = (Function0) objN;
                                }
                                if (i8 != 0) {
                                    z3 = true;
                                }
                                if (i10 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                j3 = jA;
                                eVar5 = eVar4;
                            } else {
                                mVarA.n();
                                if ((i2 & 2) != 0) {
                                    i3 &= -113;
                                }
                                z7 = z2;
                                str2 = str2;
                                function1 = function1;
                                j3 = jA;
                                eVar5 = eVar2;
                            }
                            s2 s2Var3 = s2VarC;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                            }
                            i0.a aVar = i0.b;
                            mVar2 = mVarA;
                            m.e(eVar5, s2Var3, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar.k())), TuplesKt.to("hover", i0.m(aVar.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            s2Var2 = s2Var3;
                            str3 = str2;
                            j2 = j3;
                            function2 = function1;
                            z5 = z7;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z5 = z2;
                            eVar3 = eVar2;
                            s2Var2 = s2VarC;
                            str3 = str2;
                            j2 = jA;
                            function2 = function1;
                        }
                        z6 = z3;
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: fq.t
                                public final Object invoke(Object obj, Object obj2) {
                                    return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 196608;
                    z3 = z;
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
                    if ((i3 & 599187) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (mVarA.e(z4, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        } else {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        }
                        s2 s2Var4 = s2VarC;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                        }
                        i0.a aVar2 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var4, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar2.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar2.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar2.k())), TuplesKt.to("hover", i0.m(aVar2.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var2 = s2Var4;
                        str3 = str2;
                        j2 = j3;
                        function2 = function1;
                        z5 = z7;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z5 = z2;
                        eVar3 = eVar2;
                        s2Var2 = s2VarC;
                        str3 = str2;
                        j2 = jA;
                        function2 = function1;
                    }
                    z6 = z3;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.t
                            public final Object invoke(Object obj, Object obj2) {
                                return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function1 = function0;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        z3 = z;
                        if (mVarA.t(z3)) {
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
                    if ((i3 & 599187) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (mVarA.e(z4, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        } else {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        }
                        s2 s2Var5 = s2VarC;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                        }
                        i0.a aVar3 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var5, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar3.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar3.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar3.k())), TuplesKt.to("hover", i0.m(aVar3.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var2 = s2Var5;
                        str3 = str2;
                        j2 = j3;
                        function2 = function1;
                        z5 = z7;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z5 = z2;
                        eVar3 = eVar2;
                        s2Var2 = s2VarC;
                        str3 = str2;
                        j2 = jA;
                        function2 = function1;
                    }
                    z6 = z3;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.t
                            public final Object invoke(Object obj, Object obj2) {
                                return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                z3 = z;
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
                if ((i3 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    }
                    s2 s2Var6 = s2VarC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                    }
                    i0.a aVar4 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var6, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar4.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar4.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar4.k())), TuplesKt.to("hover", i0.m(aVar4.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var6;
                    str3 = str2;
                    j2 = j3;
                    function2 = function1;
                    z5 = z7;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z5 = z2;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                }
                z6 = z3;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.t
                        public final Object invoke(Object obj, Object obj2) {
                            return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            jA = j;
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
                    if ((196608 & i) == 0) {
                        z3 = z;
                        if (mVarA.t(z3)) {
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
                    if ((i3 & 599187) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (mVarA.e(z4, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        } else {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        }
                        s2 s2Var7 = s2VarC;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                        }
                        i0.a aVar5 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var7, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar5.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar5.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar5.k())), TuplesKt.to("hover", i0.m(aVar5.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var2 = s2Var7;
                        str3 = str2;
                        j2 = j3;
                        function2 = function1;
                        z5 = z7;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z5 = z2;
                        eVar3 = eVar2;
                        s2Var2 = s2VarC;
                        str3 = str2;
                        j2 = jA;
                        function2 = function1;
                    }
                    z6 = z3;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.t
                            public final Object invoke(Object obj, Object obj2) {
                                return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                z3 = z;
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
                if ((i3 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    }
                    s2 s2Var8 = s2VarC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                    }
                    i0.a aVar6 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var8, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar6.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar6.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar6.k())), TuplesKt.to("hover", i0.m(aVar6.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var8;
                    str3 = str2;
                    j2 = j3;
                    function2 = function1;
                    z5 = z7;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z5 = z2;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                }
                z6 = z3;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.t
                        public final Object invoke(Object obj, Object obj2) {
                            return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    z3 = z;
                    if (mVarA.t(z3)) {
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
                if ((i3 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    }
                    s2 s2Var9 = s2VarC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                    }
                    i0.a aVar7 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var9, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar7.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar7.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar7.k())), TuplesKt.to("hover", i0.m(aVar7.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var9;
                    str3 = str2;
                    j2 = j3;
                    function2 = function1;
                    z5 = z7;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z5 = z2;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                }
                z6 = z3;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.t
                        public final Object invoke(Object obj, Object obj2) {
                            return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z3 = z;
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
            if ((i3 & 599187) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                }
                s2 s2Var10 = s2VarC;
                mVarA.H();
                if (w.P()) {
                    w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                }
                i0.a aVar8 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var10, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar8.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar8.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar8.k())), TuplesKt.to("hover", i0.m(aVar8.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var10;
                str3 = str2;
                j2 = j3;
                function2 = function1;
                z5 = z7;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z5 = z2;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
            }
            z6 = z3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.t
                    public final Object invoke(Object obj, Object obj2) {
                        return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                jA = j;
                if (mVarA.x(jA)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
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
                    if ((196608 & i) == 0) {
                        z3 = z;
                        if (mVarA.t(z3)) {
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
                    if ((i3 & 599187) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (mVarA.e(z4, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        } else {
                            if (i12 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                s2VarC = f0.a.c();
                            }
                            if (i14 != 0) {
                                str2 = "Secondary Button";
                            }
                            if (i4 != 0) {
                                jA = v.b.a();
                            }
                            if (i6 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.s
                                        public final Object invoke() {
                                            return u.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if (i10 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            j3 = jA;
                            eVar5 = eVar4;
                        }
                        s2 s2Var11 = s2VarC;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                        }
                        i0.a aVar9 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var11, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar9.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar9.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar9.k())), TuplesKt.to("hover", i0.m(aVar9.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var2 = s2Var11;
                        str3 = str2;
                        j2 = j3;
                        function2 = function1;
                        z5 = z7;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z5 = z2;
                        eVar3 = eVar2;
                        s2Var2 = s2VarC;
                        str3 = str2;
                        j2 = jA;
                        function2 = function1;
                    }
                    z6 = z3;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.t
                            public final Object invoke(Object obj, Object obj2) {
                                return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                z3 = z;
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
                if ((i3 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    }
                    s2 s2Var12 = s2VarC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                    }
                    i0.a aVar10 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var12, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar10.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar10.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar10.k())), TuplesKt.to("hover", i0.m(aVar10.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var12;
                    str3 = str2;
                    j2 = j3;
                    function2 = function1;
                    z5 = z7;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z5 = z2;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                }
                z6 = z3;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.t
                        public final Object invoke(Object obj, Object obj2) {
                            return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    z3 = z;
                    if (mVarA.t(z3)) {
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
                if ((i3 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    }
                    s2 s2Var13 = s2VarC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                    }
                    i0.a aVar11 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var13, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar11.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar11.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar11.k())), TuplesKt.to("hover", i0.m(aVar11.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var13;
                    str3 = str2;
                    j2 = j3;
                    function2 = function1;
                    z5 = z7;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z5 = z2;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                }
                z6 = z3;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.t
                        public final Object invoke(Object obj, Object obj2) {
                            return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z3 = z;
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
            if ((i3 & 599187) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                }
                s2 s2Var14 = s2VarC;
                mVarA.H();
                if (w.P()) {
                    w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                }
                i0.a aVar12 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var14, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar12.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar12.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar12.k())), TuplesKt.to("hover", i0.m(aVar12.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var14;
                str3 = str2;
                j2 = j3;
                function2 = function1;
                z5 = z7;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z5 = z2;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
            }
            z6 = z3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.t
                    public final Object invoke(Object obj, Object obj2) {
                        return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        jA = j;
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
                if ((196608 & i) == 0) {
                    z3 = z;
                    if (mVarA.t(z3)) {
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
                if ((i3 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i12 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            s2VarC = f0.a.c();
                        }
                        if (i14 != 0) {
                            str2 = "Secondary Button";
                        }
                        if (i4 != 0) {
                            jA = v.b.a();
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.s
                                    public final Object invoke() {
                                        return u.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if (i10 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        j3 = jA;
                        eVar5 = eVar4;
                    }
                    s2 s2Var15 = s2VarC;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                    }
                    i0.a aVar13 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var15, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar13.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar13.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar13.k())), TuplesKt.to("hover", i0.m(aVar13.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var2 = s2Var15;
                    str3 = str2;
                    j2 = j3;
                    function2 = function1;
                    z5 = z7;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z5 = z2;
                    eVar3 = eVar2;
                    s2Var2 = s2VarC;
                    str3 = str2;
                    j2 = jA;
                    function2 = function1;
                }
                z6 = z3;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.t
                        public final Object invoke(Object obj, Object obj2) {
                            return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z3 = z;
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
            if ((i3 & 599187) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                }
                s2 s2Var16 = s2VarC;
                mVarA.H();
                if (w.P()) {
                    w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                }
                i0.a aVar14 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var16, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar14.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar14.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar14.k())), TuplesKt.to("hover", i0.m(aVar14.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var16;
                str3 = str2;
                j2 = j3;
                function2 = function1;
                z5 = z7;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z5 = z2;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
            }
            z6 = z3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.t
                    public final Object invoke(Object obj, Object obj2) {
                        return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                z3 = z;
                if (mVarA.t(z3)) {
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
            if ((i3 & 599187) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (mVarA.e(z4, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i12 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        s2VarC = f0.a.c();
                    }
                    if (i14 != 0) {
                        str2 = "Secondary Button";
                    }
                    if (i4 != 0) {
                        jA = v.b.a();
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.s
                                public final Object invoke() {
                                    return u.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if (i10 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    j3 = jA;
                    eVar5 = eVar4;
                }
                s2 s2Var17 = s2VarC;
                mVarA.H();
                if (w.P()) {
                    w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
                }
                i0.a aVar15 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var17, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar15.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar15.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar15.k())), TuplesKt.to("hover", i0.m(aVar15.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var2 = s2Var17;
                str3 = str2;
                j2 = j3;
                function2 = function1;
                z5 = z7;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z5 = z2;
                eVar3 = eVar2;
                s2Var2 = s2VarC;
                str3 = str2;
                j2 = jA;
                function2 = function1;
            }
            z6 = z3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.t
                    public final Object invoke(Object obj, Object obj2) {
                        return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        z3 = z;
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
        if ((i3 & 599187) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (mVarA.e(z4, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    s2VarC = f0.a.c();
                }
                if (i14 != 0) {
                    str2 = "Secondary Button";
                }
                if (i4 != 0) {
                    jA = v.b.a();
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: fq.s
                            public final Object invoke() {
                                return u.d();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                if (i10 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                j3 = jA;
                eVar5 = eVar4;
            } else {
                if (i12 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    s2VarC = f0.a.c();
                }
                if (i14 != 0) {
                    str2 = "Secondary Button";
                }
                if (i4 != 0) {
                    jA = v.b.a();
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: fq.s
                            public final Object invoke() {
                                return u.d();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                if (i10 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                j3 = jA;
                eVar5 = eVar4;
            }
            s2 s2Var18 = s2VarC;
            mVarA.H();
            if (w.P()) {
                w.Y(-996642785, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.SecondaryButton (SecondaryButton.kt:25)");
            }
            i0.a aVar16 = i0.b;
            mVar2 = mVarA;
            m.e(eVar5, s2Var18, str2, j3, z3, function1, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar16.k())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(aVar16.k()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(a.f())), TuplesKt.to("hover", i0.m(a.e())), TuplesKt.to("disabled", i0.m(a.b()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.d())), TuplesKt.to("active", i0.m(aVar16.k())), TuplesKt.to("hover", i0.m(aVar16.k())), TuplesKt.to("disabled", i0.m(a.b()))}), z7, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | ((i3 << 9) & 1879048192), 0, Defaults.RESPONSE_BODY_LIMIT);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            s2Var2 = s2Var18;
            str3 = str2;
            j2 = j3;
            function2 = function1;
            z5 = z7;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z5 = z2;
            eVar3 = eVar2;
            s2Var2 = s2VarC;
            str3 = str2;
            j2 = jA;
            function2 = function1;
        }
        z6 = z3;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: fq.t
                public final Object invoke(Object obj, Object obj2) {
                    return u.e(eVar3, s2Var2, str3, j2, function2, z6, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, s2 s2Var, String str, long j, Function0 function0, boolean z, boolean z2, int i, int i2, m mVar, int i3) {
        c(eVar, s2Var, str, j, function0, z, z2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
