package kotlin;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import c1.f0;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aQ\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lkotlin/Function0;", "", "onClick", "", "enabled", "hapticFeedbackEnabled", "c", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZZLn1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransactionalButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionalButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/TransactionalButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,46:1\n1282#2,6:47\n*S KotlinDebug\n*F\n+ 1 TransactionalButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/TransactionalButtonKt\n*L\n18#1:47,6\n*E\n"})
public final class x {
    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:111:0x0231  */
    /* JADX WARN: Code duplicated, block: B:114:0x0242  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void c(@Nullable e eVar, @Nullable s2 s2Var, @Nullable String str, @Nullable Function0<Unit> function0, boolean z, boolean z2, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        s2 s2Var2;
        String str2;
        int i4;
        Function0<Unit> function1;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        m mVar2;
        final e eVar3;
        final s2 s2Var3;
        final String str3;
        final Function0<Unit> function2;
        final boolean z6;
        final boolean z7;
        w3 w3VarC;
        e eVar4;
        s2 s2VarC;
        s2 s2Var4;
        boolean z8;
        String str4;
        e eVar5;
        Object objN;
        m mVarA = mVar.A(1682344884);
        int i10 = i2 & 1;
        if (i10 != 0) {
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
                s2Var2 = s2Var;
                int i11 = mVarA.changed(s2Var2) ? 32 : 16;
                i3 |= i11;
            } else {
                s2Var2 = s2Var;
            }
            i3 |= i11;
        } else {
            s2Var2 = s2Var;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= mVarA.changed(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (mVarA.P(function1)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        z3 = z;
                        if (mVarA.t(z3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            z4 = z2;
                            if (mVarA.t(z4)) {
                                i9 = 131072;
                            } else {
                                i9 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i3 |= i9;
                        }
                        if ((74899 & i3) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i3 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0 || mVarA.p()) {
                                if (i10 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i2 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i3 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i12 != 0) {
                                    str2 = "Transactional Button";
                                }
                                if (i4 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.a.a()) {
                                        objN = new Function0() { // from class: fq.v
                                            public final Object invoke() {
                                                return x.d();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function1 = (Function0) objN;
                                }
                                if (i6 != 0) {
                                    z3 = true;
                                }
                                s2Var4 = s2VarC;
                                if (i8 != 0) {
                                    z8 = false;
                                } else {
                                    z8 = z4;
                                }
                                str4 = str2;
                                eVar5 = eVar4;
                            } else {
                                mVarA.n();
                                if ((i2 & 2) != 0) {
                                    i3 &= -113;
                                }
                                s2Var4 = s2Var2;
                                z3 = z3;
                                z8 = z4;
                                function1 = function1;
                                str4 = str2;
                                eVar5 = eVar2;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                            }
                            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                            i0.a aVar = i0.b;
                            mVar2 = mVarA;
                            m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar.k())), TuplesKt.to("active", i0.m(aVar.k())), TuplesKt.to("hover", i0.m(aVar.k())), TuplesKt.to("disabled", i0.m(aVar.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            s2Var3 = s2Var4;
                            str3 = str4;
                            z6 = z3;
                            function2 = function1;
                            z7 = z8;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            function2 = function1;
                            z6 = z3;
                            z7 = z4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: fq.w
                                public final Object invoke(Object obj, Object obj2) {
                                    return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 196608;
                    z4 = z2;
                    if ((74899 & i3) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                        }
                        Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                        i0.a aVar2 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf2, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar2.k())), TuplesKt.to("active", i0.m(aVar2.k())), TuplesKt.to("hover", i0.m(aVar2.k())), TuplesKt.to("disabled", i0.m(aVar2.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var3 = s2Var4;
                        str3 = str4;
                        z6 = z3;
                        function2 = function1;
                        z7 = z8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        function2 = function1;
                        z6 = z3;
                        z7 = z4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.w
                            public final Object invoke(Object obj, Object obj2) {
                                return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z3 = z;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        z4 = z2;
                        if (mVarA.t(z4)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                        }
                        Map mapMapOf3 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                        i0.a aVar3 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf3, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar3.k())), TuplesKt.to("active", i0.m(aVar3.k())), TuplesKt.to("hover", i0.m(aVar3.k())), TuplesKt.to("disabled", i0.m(aVar3.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var3 = s2Var4;
                        str3 = str4;
                        z6 = z3;
                        function2 = function1;
                        z7 = z8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        function2 = function1;
                        z6 = z3;
                        z7 = z4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.w
                            public final Object invoke(Object obj, Object obj2) {
                                return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                z4 = z2;
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                    }
                    Map mapMapOf4 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                    i0.a aVar4 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf4, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar4.k())), TuplesKt.to("active", i0.m(aVar4.k())), TuplesKt.to("hover", i0.m(aVar4.k())), TuplesKt.to("disabled", i0.m(aVar4.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var3 = s2Var4;
                    str3 = str4;
                    z6 = z3;
                    function2 = function1;
                    z7 = z8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    function2 = function1;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.w
                        public final Object invoke(Object obj, Object obj2) {
                            return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z;
                    if (mVarA.t(z3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        z4 = z2;
                        if (mVarA.t(z4)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                        }
                        Map mapMapOf5 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                        i0.a aVar5 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf5, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar5.k())), TuplesKt.to("active", i0.m(aVar5.k())), TuplesKt.to("hover", i0.m(aVar5.k())), TuplesKt.to("disabled", i0.m(aVar5.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var3 = s2Var4;
                        str3 = str4;
                        z6 = z3;
                        function2 = function1;
                        z7 = z8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        function2 = function1;
                        z6 = z3;
                        z7 = z4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.w
                            public final Object invoke(Object obj, Object obj2) {
                                return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                z4 = z2;
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                    }
                    Map mapMapOf6 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                    i0.a aVar6 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf6, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar6.k())), TuplesKt.to("active", i0.m(aVar6.k())), TuplesKt.to("hover", i0.m(aVar6.k())), TuplesKt.to("disabled", i0.m(aVar6.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var3 = s2Var4;
                    str3 = str4;
                    z6 = z3;
                    function2 = function1;
                    z7 = z8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    function2 = function1;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.w
                        public final Object invoke(Object obj, Object obj2) {
                            return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                    }
                    Map mapMapOf7 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                    i0.a aVar7 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf7, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar7.k())), TuplesKt.to("active", i0.m(aVar7.k())), TuplesKt.to("hover", i0.m(aVar7.k())), TuplesKt.to("disabled", i0.m(aVar7.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var3 = s2Var4;
                    str3 = str4;
                    z6 = z3;
                    function2 = function1;
                    z7 = z8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    function2 = function1;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.w
                        public final Object invoke(Object obj, Object obj2) {
                            return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z4 = z2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                }
                Map mapMapOf8 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                i0.a aVar8 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf8, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar8.k())), TuplesKt.to("active", i0.m(aVar8.k())), TuplesKt.to("hover", i0.m(aVar8.k())), TuplesKt.to("disabled", i0.m(aVar8.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var3 = s2Var4;
                str3 = str4;
                z6 = z3;
                function2 = function1;
                z7 = z8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                function2 = function1;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.w
                    public final Object invoke(Object obj, Object obj2) {
                        return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                if (mVarA.P(function1)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z;
                    if (mVarA.t(z3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        z4 = z2;
                        if (mVarA.t(z4)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i3 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i2 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i3 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i12 != 0) {
                                str2 = "Transactional Button";
                            }
                            if (i4 != 0) {
                                objN = mVarA.N();
                                if (objN == m.a.a()) {
                                    objN = new Function0() { // from class: fq.v
                                        public final Object invoke() {
                                            return x.d();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function1 = (Function0) objN;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            s2Var4 = s2VarC;
                            if (i8 != 0) {
                                z8 = false;
                            } else {
                                z8 = z4;
                            }
                            str4 = str2;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                        }
                        Map mapMapOf9 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                        i0.a aVar9 = i0.b;
                        mVar2 = mVarA;
                        m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf9, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar9.k())), TuplesKt.to("active", i0.m(aVar9.k())), TuplesKt.to("hover", i0.m(aVar9.k())), TuplesKt.to("disabled", i0.m(aVar9.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        s2Var3 = s2Var4;
                        str3 = str4;
                        z6 = z3;
                        function2 = function1;
                        z7 = z8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        function2 = function1;
                        z6 = z3;
                        z7 = z4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: fq.w
                            public final Object invoke(Object obj, Object obj2) {
                                return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                z4 = z2;
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                    }
                    Map mapMapOf10 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                    i0.a aVar10 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf10, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar10.k())), TuplesKt.to("active", i0.m(aVar10.k())), TuplesKt.to("hover", i0.m(aVar10.k())), TuplesKt.to("disabled", i0.m(aVar10.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var3 = s2Var4;
                    str3 = str4;
                    z6 = z3;
                    function2 = function1;
                    z7 = z8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    function2 = function1;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.w
                        public final Object invoke(Object obj, Object obj2) {
                            return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                    }
                    Map mapMapOf11 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                    i0.a aVar11 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf11, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar11.k())), TuplesKt.to("active", i0.m(aVar11.k())), TuplesKt.to("hover", i0.m(aVar11.k())), TuplesKt.to("disabled", i0.m(aVar11.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var3 = s2Var4;
                    str3 = str4;
                    z6 = z3;
                    function2 = function1;
                    z7 = z8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    function2 = function1;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.w
                        public final Object invoke(Object obj, Object obj2) {
                            return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z4 = z2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                }
                Map mapMapOf12 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                i0.a aVar12 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf12, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar12.k())), TuplesKt.to("active", i0.m(aVar12.k())), TuplesKt.to("hover", i0.m(aVar12.k())), TuplesKt.to("disabled", i0.m(aVar12.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var3 = s2Var4;
                str3 = str4;
                z6 = z3;
                function2 = function1;
                z7 = z8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                function2 = function1;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.w
                    public final Object invoke(Object obj, Object obj2) {
                        return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                z3 = z;
                if (mVarA.t(z3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i3 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i12 != 0) {
                            str2 = "Transactional Button";
                        }
                        if (i4 != 0) {
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: fq.v
                                    public final Object invoke() {
                                        return x.d();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function1 = (Function0) objN;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        s2Var4 = s2VarC;
                        if (i8 != 0) {
                            z8 = false;
                        } else {
                            z8 = z4;
                        }
                        str4 = str2;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                    }
                    Map mapMapOf13 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                    i0.a aVar13 = i0.b;
                    mVar2 = mVarA;
                    m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf13, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar13.k())), TuplesKt.to("active", i0.m(aVar13.k())), TuplesKt.to("hover", i0.m(aVar13.k())), TuplesKt.to("disabled", i0.m(aVar13.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    s2Var3 = s2Var4;
                    str3 = str4;
                    z6 = z3;
                    function2 = function1;
                    z7 = z8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    function2 = function1;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: fq.w
                        public final Object invoke(Object obj, Object obj2) {
                            return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z4 = z2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                }
                Map mapMapOf14 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                i0.a aVar14 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf14, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar14.k())), TuplesKt.to("active", i0.m(aVar14.k())), TuplesKt.to("hover", i0.m(aVar14.k())), TuplesKt.to("disabled", i0.m(aVar14.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var3 = s2Var4;
                str3 = str4;
                z6 = z3;
                function2 = function1;
                z7 = z8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                function2 = function1;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.w
                    public final Object invoke(Object obj, Object obj2) {
                        return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z3 = z;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                z4 = z2;
                if (mVarA.t(z4)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i3 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i12 != 0) {
                        str2 = "Transactional Button";
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: fq.v
                                public final Object invoke() {
                                    return x.d();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    s2Var4 = s2VarC;
                    if (i8 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    str4 = str2;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
                }
                Map mapMapOf15 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
                i0.a aVar15 = i0.b;
                mVar2 = mVarA;
                m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf15, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar15.k())), TuplesKt.to("active", i0.m(aVar15.k())), TuplesKt.to("hover", i0.m(aVar15.k())), TuplesKt.to("disabled", i0.m(aVar15.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                s2Var3 = s2Var4;
                str3 = str4;
                z6 = z3;
                function2 = function1;
                z7 = z8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                function2 = function1;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: fq.w
                    public final Object invoke(Object obj, Object obj2) {
                        return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        z4 = z2;
        if ((74899 & i3) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    s2VarC = f0.a.c();
                    i3 &= -113;
                } else {
                    s2VarC = s2Var2;
                }
                if (i12 != 0) {
                    str2 = "Transactional Button";
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: fq.v
                            public final Object invoke() {
                                return x.d();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                s2Var4 = s2VarC;
                if (i8 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                str4 = str2;
                eVar5 = eVar4;
            } else {
                if (i10 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    s2VarC = f0.a.c();
                    i3 &= -113;
                } else {
                    s2VarC = s2Var2;
                }
                if (i12 != 0) {
                    str2 = "Transactional Button";
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: fq.v
                            public final Object invoke() {
                                return x.d();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                s2Var4 = s2VarC;
                if (i8 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                str4 = str2;
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1682344884, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.TransactionalButton (TransactionalButton.kt:20)");
            }
            Map mapMapOf16 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))});
            i0.a aVar16 = i0.b;
            mVar2 = mVarA;
            m.e(eVar5, s2Var4, str4, 0L, z3, function1, mapMapOf16, MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(a.k())), TuplesKt.to("active", i0.m(a.m())), TuplesKt.to("hover", i0.m(a.l())), TuplesKt.to("disabled", i0.m(a.j()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to("default", i0.m(aVar16.k())), TuplesKt.to("active", i0.m(aVar16.k())), TuplesKt.to("hover", i0.m(aVar16.k())), TuplesKt.to("disabled", i0.m(aVar16.k()))}), z8, null, mVar2, (i3 & 14) | 114819072 | (i3 & 112) | (i3 & 896) | (57344 & i3) | (458752 & (i3 << 6)) | ((i3 << 12) & 1879048192), 0, 1032);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            s2Var3 = s2Var4;
            str3 = str4;
            z6 = z3;
            function2 = function1;
            z7 = z8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            s2Var3 = s2Var2;
            str3 = str2;
            function2 = function1;
            z6 = z3;
            z7 = z4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: fq.w
                public final Object invoke(Object obj, Object obj2) {
                    return x.e(eVar3, s2Var3, str3, function2, z6, z7, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e eVar, s2 s2Var, String str, Function0 function0, boolean z, boolean z2, int i, int i2, m mVar, int i3) {
        c(eVar, s2Var, str, function0, z, z2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
