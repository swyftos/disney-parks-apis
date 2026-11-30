package kotlin;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.u;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import c1.e0;
import c1.f0;
import c1.g0;
import c1.j0;
import c1.oa;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import f0.i;
import f0.l;
import f0.p;
import j3.g3;
import j3.o0;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n3.a0;
import n3.z;
import o0.g;
import o2.a;
import o2.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import u3.q;
import u3.s;
import x3.h;
import x3.v;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a©\u0001\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0012\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001e²\u0006\f\u0010\u001c\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lx3/v;", "textSize", "", "enabled", "Lkotlin/Function0;", "", "onClick", "", "Landroidx/compose/ui/graphics/i0;", "mapColorBackground", "mapColorBorder", "mapColorText", "hapticFeedbackEnabled", "Lj3/g3;", "buttonTextStyle", "e", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Ljava/lang/String;JZLkotlin/jvm/functions/Function0;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ZLj3/g3;Ln1/m;III)V", "COLOR_KEY_DEFAULT", "Ljava/lang/String;", "COLOR_KEY_ACTIVE", "COLOR_KEY_HOVER", "COLOR_KEY_DISABLED", "isPressed", "isHover", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnbBaseButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnbBaseButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/FnbBaseButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,113:1\n1282#2,6:114\n1282#2,6:120\n1282#2,6:129\n75#3:126\n113#4:127\n113#4:128\n113#4:137\n113#4:138\n85#5:135\n85#5:136\n*S KotlinDebug\n*F\n+ 1 FnbBaseButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/button/FnbBaseButtonKt\n*L\n41#1:114,6\n48#1:120,6\n75#1:129,6\n54#1:126\n88#1:127\n91#1:128\n99#1:137\n100#1:138\n49#1:135\n50#1:136\n*E\n"})
public final class m {

    @NotNull
    public static final String COLOR_KEY_ACTIVE = "active";

    @NotNull
    public static final String COLOR_KEY_DEFAULT = "default";

    @NotNull
    public static final String COLOR_KEY_DISABLED = "disabled";

    @NotNull
    public static final String COLOR_KEY_HOVER = "hover";

    /* JADX WARN: Code duplicated, block: B:101:0x011e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:108:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0155  */
    /* JADX WARN: Code duplicated, block: B:118:0x0158  */
    /* JADX WARN: Code duplicated, block: B:120:0x015f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0171  */
    /* JADX WARN: Code duplicated, block: B:127:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x0189  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01da  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:166:0x0203  */
    /* JADX WARN: Code duplicated, block: B:168:0x0207  */
    /* JADX WARN: Code duplicated, block: B:169:0x020c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0210  */
    /* JADX WARN: Code duplicated, block: B:172:0x0213  */
    /* JADX WARN: Code duplicated, block: B:174:0x0217  */
    /* JADX WARN: Code duplicated, block: B:176:0x021d  */
    /* JADX WARN: Code duplicated, block: B:179:0x022b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0236  */
    /* JADX WARN: Code duplicated, block: B:183:0x0244  */
    /* JADX WARN: Code duplicated, block: B:186:0x0285  */
    /* JADX WARN: Code duplicated, block: B:187:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x029e  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:191:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:199:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:203:0x0314  */
    /* JADX WARN: Code duplicated, block: B:205:0x031d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0346  */
    /* JADX WARN: Code duplicated, block: B:209:0x0348  */
    /* JADX WARN: Code duplicated, block: B:212:0x0358  */
    /* JADX WARN: Code duplicated, block: B:213:0x035b  */
    /* JADX WARN: Code duplicated, block: B:216:0x0365  */
    /* JADX WARN: Code duplicated, block: B:218:0x036b  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:223:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:226:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    public static final void e(@Nullable e eVar, @Nullable s2 s2Var, @Nullable String str, long j, boolean z, @Nullable Function0<Unit> function0, @Nullable Map<String, i0> map, @Nullable Map<String, i0> map2, @Nullable Map<String, i0> map3, boolean z2, @Nullable g3 g3Var, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        e eVar2;
        int i4;
        s2 s2Var2;
        String str2;
        int i5;
        long j2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z3;
        final boolean z4;
        final Map<String, i0> map4;
        final Map<String, i0> map5;
        e eVar3;
        final s2 s2Var3;
        final String str3;
        final long j3;
        final Function0<Unit> function1;
        final Map<String, i0> map6;
        final boolean z5;
        final g3 g3Var2;
        w3 w3VarC;
        e eVar4;
        s2 s2VarC;
        String str4;
        long jA;
        boolean z6;
        final Function0<Unit> function2;
        Map<String, i0> mapEmptyMap;
        Map<String, i0> mapEmptyMap2;
        Map<String, i0> mapEmptyMap3;
        boolean z7;
        g3 g3Var3;
        int i22;
        final boolean z8;
        Object objN;
        Object objN2;
        n1.m.a aVar;
        v4 v4VarA;
        v4 v4VarA2;
        i0 i0Var;
        final Ref.ObjectRef objectRef;
        int i23;
        i0 i0Var2;
        final a aVar2;
        long jD;
        i0 i0Var3;
        i0 i0Var4;
        long jK;
        long jD2;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objN3;
        n1.m mVarA = mVar.A(448908247);
        int i24 = i3 & 1;
        if (i24 != 0) {
            i4 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                s2Var2 = s2Var;
                int i25 = mVarA.changed(s2Var2) ? 32 : 16;
                i4 |= i25;
            } else {
                s2Var2 = s2Var;
            }
            i4 |= i25;
        } else {
            s2Var2 = s2Var;
        }
        int i26 = i3 & 4;
        if (i26 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i4 |= mVarA.changed(str2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    j2 = j;
                    if (mVarA.x(j2)) {
                        i6 = 2048;
                    } else {
                        i6 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i & 24576) == 0) {
                        if (mVarA.t(z)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        i4 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (mVarA.P(function0)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (mVarA.P(map)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 128;
                    if (i13 != 0) {
                        if ((i & 12582912) == 0) {
                            if (mVarA.P(map2)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i4 |= i14;
                        }
                        i15 = i3 & 256;
                        if (i15 != 0) {
                            if ((i & 100663296) == 0) {
                                if (mVarA.P(map3)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i4 |= i16;
                            }
                            i17 = i3 & 512;
                            if (i17 != 0) {
                                if ((i & 805306368) == 0) {
                                    if (mVarA.t(z2)) {
                                        i18 = 536870912;
                                    } else {
                                        i18 = 268435456;
                                    }
                                    i4 |= i18;
                                }
                                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                                if (i19 != 0) {
                                    i20 = i2 | 6;
                                } else if ((i2 & 6) == 0) {
                                    if (mVarA.changed(g3Var)) {
                                        i21 = 4;
                                    } else {
                                        i21 = 2;
                                    }
                                    i20 = i2 | i21;
                                } else {
                                    i20 = i2;
                                }
                                if ((i4 & 306783379) == 306783378 || (i20 & 3) != 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (mVarA.e(z3, i4 & 1)) {
                                    mVarA.Q();
                                    if ((i & 1) != 0 || mVarA.p()) {
                                        if (i24 != 0) {
                                            eVar4 = e.a;
                                        } else {
                                            eVar4 = eVar2;
                                        }
                                        if ((i3 & 2) != 0) {
                                            s2VarC = f0.a.c();
                                            i4 &= -113;
                                        } else {
                                            s2VarC = s2Var2;
                                        }
                                        if (i26 != 0) {
                                            str4 = "";
                                        } else {
                                            str4 = str2;
                                        }
                                        if (i5 != 0) {
                                            jA = v.b.a();
                                        } else {
                                            jA = j2;
                                        }
                                        if (i7 != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = z;
                                        }
                                        if (i9 != 0) {
                                            objN = mVarA.N();
                                            if (objN == n1.m.a.a()) {
                                                objN = new Function0() { // from class: fq.i
                                                    public final Object invoke() {
                                                        return m.f();
                                                    }
                                                };
                                                mVarA.G(objN);
                                            }
                                            function2 = (Function0) objN;
                                        } else {
                                            function2 = function0;
                                        }
                                        if (i11 != 0) {
                                            mapEmptyMap = MapsKt.emptyMap();
                                        } else {
                                            mapEmptyMap = map;
                                        }
                                        if (i13 != 0) {
                                            mapEmptyMap2 = MapsKt.emptyMap();
                                        } else {
                                            mapEmptyMap2 = map2;
                                        }
                                        if (i15 != 0) {
                                            mapEmptyMap3 = MapsKt.emptyMap();
                                        } else {
                                            mapEmptyMap3 = map3;
                                        }
                                        if (i17 != 0) {
                                            z7 = false;
                                        } else {
                                            z7 = z2;
                                        }
                                        if (i19 != 0) {
                                            g3Var3 = null;
                                        } else {
                                            g3Var3 = g3Var;
                                        }
                                        i22 = i4;
                                        z8 = z7;
                                    } else {
                                        mVarA.n();
                                        if ((i3 & 2) != 0) {
                                            i4 &= -113;
                                        }
                                        function2 = function0;
                                        mapEmptyMap3 = map3;
                                        g3Var3 = g3Var;
                                        eVar4 = eVar2;
                                        i22 = i4;
                                        s2VarC = s2Var2;
                                        str4 = str2;
                                        jA = j2;
                                        z6 = z;
                                        mapEmptyMap = map;
                                        mapEmptyMap2 = map2;
                                        z8 = z2;
                                    }
                                    mVarA.H();
                                    s2 s2Var4 = s2VarC;
                                    if (w.P()) {
                                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                    }
                                    objN2 = mVarA.N();
                                    aVar = n1.m.a;
                                    if (objN2 == aVar.a()) {
                                        objN2 = l.a();
                                        mVarA.G(objN2);
                                    }
                                    f0.m mVar2 = (f0.m) objN2;
                                    v4VarA = p.a(mVar2, mVarA, 6);
                                    v4VarA2 = i.a(mVar2, mVarA, 6);
                                    i0Var = mapEmptyMap.get("default");
                                    objectRef = new Ref.ObjectRef();
                                    i23 = i22;
                                    objectRef.element = mapEmptyMap3.get("default");
                                    i0Var2 = mapEmptyMap2.get("default");
                                    aVar2 = (a) mVarA.l(g1.j());
                                    if (g(v4VarA)) {
                                        i0Var = mapEmptyMap.get("active");
                                        objectRef.element = mapEmptyMap3.get("active");
                                        i0Var2 = mapEmptyMap2.get("active");
                                    } else if (!z6) {
                                        i0Var = mapEmptyMap.get("disabled");
                                        objectRef.element = mapEmptyMap3.get("disabled");
                                        i0Var2 = mapEmptyMap2.get("disabled");
                                    } else if (h(v4VarA2)) {
                                        i0Var = mapEmptyMap.get("hover");
                                        objectRef.element = mapEmptyMap3.get("hover");
                                        i0Var2 = mapEmptyMap2.get("hover");
                                    }
                                    f0 f0Var = f0.a;
                                    if (i0Var != null) {
                                        jD = i0Var.A();
                                    } else {
                                        jD = n3.a.d();
                                    }
                                    i0Var3 = i0Var2;
                                    i0Var4 = (i0) objectRef.element;
                                    if (i0Var4 != null) {
                                        jK = i0Var4.A();
                                    } else {
                                        jK = i0.b.k();
                                    }
                                    e0 e0VarH = f0Var.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                    float fH = h.h(2);
                                    if (i0Var3 != null) {
                                        jD2 = i0Var3.A();
                                    } else {
                                        jD2 = n3.a.d();
                                    }
                                    final long j4 = jA;
                                    t tVarA = u.a(fH, jD2);
                                    g gVarA = o0.h.a(50);
                                    float f = 0;
                                    e eVarO = p2.o(eVar4, h.h(f), h.h(f));
                                    if ((i23 & 1879048192) == 536870912) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    boolean zP = z9 | mVarA.P(aVar2);
                                    if ((i23 & 458752) == 131072) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    z11 = zP | z10;
                                    objN3 = mVarA.N();
                                    if (z11 || objN3 == aVar.a()) {
                                        objN3 = new Function0() { // from class: fq.j
                                            public final Object invoke() {
                                                return m.i(z8, aVar2, function2);
                                            }
                                        };
                                        mVarA.G(objN3);
                                    }
                                    final String str5 = str4;
                                    final g3 g3Var4 = g3Var3;
                                    eVar3 = eVar4;
                                    j0.g((Function0) objN3, eVarO, z6, mVar2, (g0) null, gVarA, tVarA, e0VarH, s2Var4, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return m.j(g3Var4, objectRef, str5, j4, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                    if (w.P()) {
                                        w.X();
                                    }
                                    s2Var3 = s2Var4;
                                    function1 = function2;
                                    map4 = mapEmptyMap;
                                    map5 = mapEmptyMap3;
                                    str3 = str5;
                                    j3 = j4;
                                    z5 = z8;
                                    z4 = z6;
                                    map6 = mapEmptyMap2;
                                    g3Var2 = g3Var3;
                                } else {
                                    mVarA.n();
                                    z4 = z;
                                    map4 = map;
                                    map5 = map3;
                                    eVar3 = eVar2;
                                    s2Var3 = s2Var2;
                                    str3 = str2;
                                    j3 = j2;
                                    function1 = function0;
                                    map6 = map2;
                                    z5 = z2;
                                    g3Var2 = g3Var;
                                }
                                w3VarC = mVarA.C();
                                if (w3VarC != null) {
                                    final e eVar5 = eVar3;
                                    w3VarC.a(new Function2() { // from class: fq.l
                                        public final Object invoke(Object obj, Object obj2) {
                                            return m.k(eVar5, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i4 |= 805306368;
                            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (mVarA.changed(g3Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (mVarA.e(z3, i4 & 1)) {
                                mVarA.Q();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                mVarA.H();
                                s2 s2Var5 = s2VarC;
                                if (w.P()) {
                                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objN2 = mVarA.N();
                                aVar = n1.m.a;
                                if (objN2 == aVar.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                f0.m mVar3 = (f0.m) objN2;
                                v4VarA = p.a(mVar3, mVarA, 6);
                                v4VarA2 = i.a(mVar3, mVarA, 6);
                                i0Var = mapEmptyMap.get("default");
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get("default");
                                i0Var2 = mapEmptyMap2.get("default");
                                aVar2 = (a) mVarA.l(g1.j());
                                if (g(v4VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(v4VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                f0 f0Var2 = f0.a;
                                if (i0Var != null) {
                                    jD = i0Var.A();
                                } else {
                                    jD = n3.a.d();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    jK = i0Var4.A();
                                } else {
                                    jK = i0.b.k();
                                }
                                e0 e0VarH2 = f0Var2.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                float fH2 = h.h(2);
                                if (i0Var3 != null) {
                                    jD2 = i0Var3.A();
                                } else {
                                    jD2 = n3.a.d();
                                }
                                final long j5 = jA;
                                t tVarA2 = u.a(fH2, jD2);
                                g gVarA2 = o0.h.a(50);
                                float f2 = 0;
                                e eVarO2 = p2.o(eVar4, h.h(f2), h.h(f2));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zP2 = z9 | mVarA.P(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zP2 | z10;
                                objN3 = mVarA.N();
                                if (z11) {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                } else {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                final String str6 = str4;
                                final g3 g3Var5 = g3Var3;
                                eVar3 = eVar4;
                                j0.g((Function0) objN3, eVarO2, z6, mVar3, (g0) null, gVarA2, tVarA2, e0VarH2, s2Var5, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m.j(g3Var5, objectRef, str6, j5, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                    }
                                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (w.P()) {
                                    w.X();
                                }
                                s2Var3 = s2Var5;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str6;
                                j3 = j5;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                g3Var2 = g3Var3;
                            } else {
                                mVarA.n();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                eVar3 = eVar2;
                                s2Var3 = s2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final e eVar6 = eVar3;
                                w3VarC.a(new Function2() { // from class: fq.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return m.k(eVar6, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 100663296;
                        i17 = i3 & 512;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (mVarA.t(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (mVarA.changed(g3Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (mVarA.e(z3, i4 & 1)) {
                                mVarA.Q();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                mVarA.H();
                                s2 s2Var6 = s2VarC;
                                if (w.P()) {
                                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objN2 = mVarA.N();
                                aVar = n1.m.a;
                                if (objN2 == aVar.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                f0.m mVar4 = (f0.m) objN2;
                                v4VarA = p.a(mVar4, mVarA, 6);
                                v4VarA2 = i.a(mVar4, mVarA, 6);
                                i0Var = mapEmptyMap.get("default");
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get("default");
                                i0Var2 = mapEmptyMap2.get("default");
                                aVar2 = (a) mVarA.l(g1.j());
                                if (g(v4VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(v4VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                f0 f0Var3 = f0.a;
                                if (i0Var != null) {
                                    jD = i0Var.A();
                                } else {
                                    jD = n3.a.d();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    jK = i0Var4.A();
                                } else {
                                    jK = i0.b.k();
                                }
                                e0 e0VarH3 = f0Var3.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                float fH3 = h.h(2);
                                if (i0Var3 != null) {
                                    jD2 = i0Var3.A();
                                } else {
                                    jD2 = n3.a.d();
                                }
                                final long j6 = jA;
                                t tVarA3 = u.a(fH3, jD2);
                                g gVarA3 = o0.h.a(50);
                                float f3 = 0;
                                e eVarO3 = p2.o(eVar4, h.h(f3), h.h(f3));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zP3 = z9 | mVarA.P(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zP3 | z10;
                                objN3 = mVarA.N();
                                if (z11) {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                } else {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                final String str7 = str4;
                                final g3 g3Var6 = g3Var3;
                                eVar3 = eVar4;
                                j0.g((Function0) objN3, eVarO3, z6, mVar4, (g0) null, gVarA3, tVarA3, e0VarH3, s2Var6, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m.j(g3Var6, objectRef, str7, j6, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                    }
                                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (w.P()) {
                                    w.X();
                                }
                                s2Var3 = s2Var6;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str7;
                                j3 = j6;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                g3Var2 = g3Var3;
                            } else {
                                mVarA.n();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                eVar3 = eVar2;
                                s2Var3 = s2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final e eVar7 = eVar3;
                                w3VarC.a(new Function2() { // from class: fq.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return m.k(eVar7, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var7 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar5 = (f0.m) objN2;
                            v4VarA = p.a(mVar5, mVarA, 6);
                            v4VarA2 = i.a(mVar5, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var4 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH4 = f0Var4.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH4 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j7 = jA;
                            t tVarA4 = u.a(fH4, jD2);
                            g gVarA4 = o0.h.a(50);
                            float f4 = 0;
                            e eVarO4 = p2.o(eVar4, h.h(f4), h.h(f4));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP4 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP4 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str8 = str4;
                            final g3 g3Var7 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO4, z6, mVar5, (g0) null, gVarA4, tVarA4, e0VarH4, s2Var7, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var7, objectRef, str8, j7, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var7;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str8;
                            j3 = j7;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar8 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar8, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 12582912;
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (mVarA.P(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 512;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (mVarA.t(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (mVarA.changed(g3Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (mVarA.e(z3, i4 & 1)) {
                                mVarA.Q();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                mVarA.H();
                                s2 s2Var8 = s2VarC;
                                if (w.P()) {
                                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objN2 = mVarA.N();
                                aVar = n1.m.a;
                                if (objN2 == aVar.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                f0.m mVar6 = (f0.m) objN2;
                                v4VarA = p.a(mVar6, mVarA, 6);
                                v4VarA2 = i.a(mVar6, mVarA, 6);
                                i0Var = mapEmptyMap.get("default");
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get("default");
                                i0Var2 = mapEmptyMap2.get("default");
                                aVar2 = (a) mVarA.l(g1.j());
                                if (g(v4VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(v4VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                f0 f0Var5 = f0.a;
                                if (i0Var != null) {
                                    jD = i0Var.A();
                                } else {
                                    jD = n3.a.d();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    jK = i0Var4.A();
                                } else {
                                    jK = i0.b.k();
                                }
                                e0 e0VarH5 = f0Var5.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                float fH5 = h.h(2);
                                if (i0Var3 != null) {
                                    jD2 = i0Var3.A();
                                } else {
                                    jD2 = n3.a.d();
                                }
                                final long j8 = jA;
                                t tVarA5 = u.a(fH5, jD2);
                                g gVarA5 = o0.h.a(50);
                                float f5 = 0;
                                e eVarO5 = p2.o(eVar4, h.h(f5), h.h(f5));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zP5 = z9 | mVarA.P(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zP5 | z10;
                                objN3 = mVarA.N();
                                if (z11) {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                } else {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                final String str9 = str4;
                                final g3 g3Var8 = g3Var3;
                                eVar3 = eVar4;
                                j0.g((Function0) objN3, eVarO5, z6, mVar6, (g0) null, gVarA5, tVarA5, e0VarH5, s2Var8, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m.j(g3Var8, objectRef, str9, j8, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                    }
                                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (w.P()) {
                                    w.X();
                                }
                                s2Var3 = s2Var8;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str9;
                                j3 = j8;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                g3Var2 = g3Var3;
                            } else {
                                mVarA.n();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                eVar3 = eVar2;
                                s2Var3 = s2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final e eVar9 = eVar3;
                                w3VarC.a(new Function2() { // from class: fq.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return m.k(eVar9, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var9 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar7 = (f0.m) objN2;
                            v4VarA = p.a(mVar7, mVarA, 6);
                            v4VarA2 = i.a(mVar7, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var6 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH6 = f0Var6.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH6 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j9 = jA;
                            t tVarA6 = u.a(fH6, jD2);
                            g gVarA6 = o0.h.a(50);
                            float f6 = 0;
                            e eVarO6 = p2.o(eVar4, h.h(f6), h.h(f6));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP6 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP6 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str10 = str4;
                            final g3 g3Var9 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO6, z6, mVar7, (g0) null, gVarA6, tVarA6, e0VarH6, s2Var9, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var9, objectRef, str10, j9, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var9;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str10;
                            j3 = j9;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar10 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar10, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var10 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar8 = (f0.m) objN2;
                            v4VarA = p.a(mVar8, mVarA, 6);
                            v4VarA2 = i.a(mVar8, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var7 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH7 = f0Var7.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH7 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j10 = jA;
                            t tVarA7 = u.a(fH7, jD2);
                            g gVarA7 = o0.h.a(50);
                            float f7 = 0;
                            e eVarO7 = p2.o(eVar4, h.h(f7), h.h(f7));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP7 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP7 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str11 = str4;
                            final g3 g3Var10 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO7, z6, mVar8, (g0) null, gVarA7, tVarA7, e0VarH7, s2Var10, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var10, objectRef, str11, j10, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var10;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str11;
                            j3 = j10;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar11 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar11, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var11 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar9 = (f0.m) objN2;
                        v4VarA = p.a(mVar9, mVarA, 6);
                        v4VarA2 = i.a(mVar9, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var8 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH8 = f0Var8.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH8 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j11 = jA;
                        t tVarA8 = u.a(fH8, jD2);
                        g gVarA8 = o0.h.a(50);
                        float f8 = 0;
                        e eVarO8 = p2.o(eVar4, h.h(f8), h.h(f8));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP8 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP8 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str12 = str4;
                        final g3 g3Var11 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO8, z6, mVar9, (g0) null, gVarA8, tVarA8, e0VarH8, s2Var11, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var11, objectRef, str12, j11, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var11;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str12;
                        j3 = j11;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar12 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar12, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA.P(function0)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA.P(map)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 128;
                if (i13 != 0) {
                    if ((i & 12582912) == 0) {
                        if (mVarA.P(map2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (mVarA.P(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 512;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (mVarA.t(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (mVarA.changed(g3Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (mVarA.e(z3, i4 & 1)) {
                                mVarA.Q();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                mVarA.H();
                                s2 s2Var12 = s2VarC;
                                if (w.P()) {
                                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objN2 = mVarA.N();
                                aVar = n1.m.a;
                                if (objN2 == aVar.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                f0.m mVar10 = (f0.m) objN2;
                                v4VarA = p.a(mVar10, mVarA, 6);
                                v4VarA2 = i.a(mVar10, mVarA, 6);
                                i0Var = mapEmptyMap.get("default");
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get("default");
                                i0Var2 = mapEmptyMap2.get("default");
                                aVar2 = (a) mVarA.l(g1.j());
                                if (g(v4VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(v4VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                f0 f0Var9 = f0.a;
                                if (i0Var != null) {
                                    jD = i0Var.A();
                                } else {
                                    jD = n3.a.d();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    jK = i0Var4.A();
                                } else {
                                    jK = i0.b.k();
                                }
                                e0 e0VarH9 = f0Var9.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                float fH9 = h.h(2);
                                if (i0Var3 != null) {
                                    jD2 = i0Var3.A();
                                } else {
                                    jD2 = n3.a.d();
                                }
                                final long j12 = jA;
                                t tVarA9 = u.a(fH9, jD2);
                                g gVarA9 = o0.h.a(50);
                                float f9 = 0;
                                e eVarO9 = p2.o(eVar4, h.h(f9), h.h(f9));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zP9 = z9 | mVarA.P(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zP9 | z10;
                                objN3 = mVarA.N();
                                if (z11) {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                } else {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                final String str13 = str4;
                                final g3 g3Var12 = g3Var3;
                                eVar3 = eVar4;
                                j0.g((Function0) objN3, eVarO9, z6, mVar10, (g0) null, gVarA9, tVarA9, e0VarH9, s2Var12, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m.j(g3Var12, objectRef, str13, j12, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                    }
                                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (w.P()) {
                                    w.X();
                                }
                                s2Var3 = s2Var12;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str13;
                                j3 = j12;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                g3Var2 = g3Var3;
                            } else {
                                mVarA.n();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                eVar3 = eVar2;
                                s2Var3 = s2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final e eVar13 = eVar3;
                                w3VarC.a(new Function2() { // from class: fq.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return m.k(eVar13, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var13 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar11 = (f0.m) objN2;
                            v4VarA = p.a(mVar11, mVarA, 6);
                            v4VarA2 = i.a(mVar11, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var10 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH10 = f0Var10.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH10 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j13 = jA;
                            t tVarA10 = u.a(fH10, jD2);
                            g gVarA10 = o0.h.a(50);
                            float f10 = 0;
                            e eVarO10 = p2.o(eVar4, h.h(f10), h.h(f10));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP10 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP10 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str14 = str4;
                            final g3 g3Var13 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO10, z6, mVar11, (g0) null, gVarA10, tVarA10, e0VarH10, s2Var13, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var13, objectRef, str14, j13, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var13;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str14;
                            j3 = j13;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar14 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar14, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var14 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar12 = (f0.m) objN2;
                            v4VarA = p.a(mVar12, mVarA, 6);
                            v4VarA2 = i.a(mVar12, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var11 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH11 = f0Var11.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH11 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j14 = jA;
                            t tVarA11 = u.a(fH11, jD2);
                            g gVarA11 = o0.h.a(50);
                            float f11 = 0;
                            e eVarO11 = p2.o(eVar4, h.h(f11), h.h(f11));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP11 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP11 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str15 = str4;
                            final g3 g3Var14 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO11, z6, mVar12, (g0) null, gVarA11, tVarA11, e0VarH11, s2Var14, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var14, objectRef, str15, j14, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var14;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str15;
                            j3 = j14;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar15 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar15, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var15 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar13 = (f0.m) objN2;
                        v4VarA = p.a(mVar13, mVarA, 6);
                        v4VarA2 = i.a(mVar13, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var12 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH12 = f0Var12.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH12 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j15 = jA;
                        t tVarA12 = u.a(fH12, jD2);
                        g gVarA12 = o0.h.a(50);
                        float f12 = 0;
                        e eVarO12 = p2.o(eVar4, h.h(f12), h.h(f12));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP12 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP12 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str16 = str4;
                        final g3 g3Var15 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO12, z6, mVar13, (g0) null, gVarA12, tVarA12, e0VarH12, s2Var15, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var15, objectRef, str16, j15, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var15;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str16;
                        j3 = j15;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar16 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar16, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 12582912;
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.P(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var16 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar14 = (f0.m) objN2;
                            v4VarA = p.a(mVar14, mVarA, 6);
                            v4VarA2 = i.a(mVar14, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var13 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH13 = f0Var13.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH13 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j16 = jA;
                            t tVarA13 = u.a(fH13, jD2);
                            g gVarA13 = o0.h.a(50);
                            float f13 = 0;
                            e eVarO13 = p2.o(eVar4, h.h(f13), h.h(f13));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP13 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP13 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str17 = str4;
                            final g3 g3Var16 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO13, z6, mVar14, (g0) null, gVarA13, tVarA13, e0VarH13, s2Var16, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var16, objectRef, str17, j16, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var16;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str17;
                            j3 = j16;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar17 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar17, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var17 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar15 = (f0.m) objN2;
                        v4VarA = p.a(mVar15, mVarA, 6);
                        v4VarA2 = i.a(mVar15, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var14 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH14 = f0Var14.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH14 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j17 = jA;
                        t tVarA14 = u.a(fH14, jD2);
                        g gVarA14 = o0.h.a(50);
                        float f14 = 0;
                        e eVarO14 = p2.o(eVar4, h.h(f14), h.h(f14));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP14 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP14 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str18 = str4;
                        final g3 g3Var17 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO14, z6, mVar15, (g0) null, gVarA14, tVarA14, e0VarH14, s2Var17, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var17, objectRef, str18, j17, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var17;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str18;
                        j3 = j17;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar18 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar18, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var18 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar16 = (f0.m) objN2;
                        v4VarA = p.a(mVar16, mVarA, 6);
                        v4VarA2 = i.a(mVar16, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var15 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH15 = f0Var15.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH15 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j18 = jA;
                        t tVarA15 = u.a(fH15, jD2);
                        g gVarA15 = o0.h.a(50);
                        float f15 = 0;
                        e eVarO15 = p2.o(eVar4, h.h(f15), h.h(f15));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP15 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP15 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str19 = str4;
                        final g3 g3Var18 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO15, z6, mVar16, (g0) null, gVarA15, tVarA15, e0VarH15, s2Var18, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var18, objectRef, str19, j18, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var18;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str19;
                        j3 = j18;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar19 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar19, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var19 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar17 = (f0.m) objN2;
                    v4VarA = p.a(mVar17, mVarA, 6);
                    v4VarA2 = i.a(mVar17, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var16 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH16 = f0Var16.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH16 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j19 = jA;
                    t tVarA16 = u.a(fH16, jD2);
                    g gVarA16 = o0.h.a(50);
                    float f16 = 0;
                    e eVarO16 = p2.o(eVar4, h.h(f16), h.h(f16));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP16 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP16 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str110 = str4;
                    final g3 g3Var19 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO16, z6, mVar17, (g0) null, gVarA16, tVarA16, e0VarH16, s2Var19, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var19, objectRef, str110, j19, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var19;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str110;
                    j3 = j19;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar110 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar110, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            j2 = j;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (mVarA.t(z)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA.P(function0)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA.P(map)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 128;
                if (i13 != 0) {
                    if ((i & 12582912) == 0) {
                        if (mVarA.P(map2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (mVarA.P(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 512;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (mVarA.t(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (mVarA.changed(g3Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (mVarA.e(z3, i4 & 1)) {
                                mVarA.Q();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                mVarA.H();
                                s2 s2Var110 = s2VarC;
                                if (w.P()) {
                                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objN2 = mVarA.N();
                                aVar = n1.m.a;
                                if (objN2 == aVar.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                f0.m mVar18 = (f0.m) objN2;
                                v4VarA = p.a(mVar18, mVarA, 6);
                                v4VarA2 = i.a(mVar18, mVarA, 6);
                                i0Var = mapEmptyMap.get("default");
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get("default");
                                i0Var2 = mapEmptyMap2.get("default");
                                aVar2 = (a) mVarA.l(g1.j());
                                if (g(v4VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(v4VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                f0 f0Var17 = f0.a;
                                if (i0Var != null) {
                                    jD = i0Var.A();
                                } else {
                                    jD = n3.a.d();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    jK = i0Var4.A();
                                } else {
                                    jK = i0.b.k();
                                }
                                e0 e0VarH17 = f0Var17.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                float fH17 = h.h(2);
                                if (i0Var3 != null) {
                                    jD2 = i0Var3.A();
                                } else {
                                    jD2 = n3.a.d();
                                }
                                final long j110 = jA;
                                t tVarA17 = u.a(fH17, jD2);
                                g gVarA17 = o0.h.a(50);
                                float f17 = 0;
                                e eVarO17 = p2.o(eVar4, h.h(f17), h.h(f17));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zP17 = z9 | mVarA.P(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zP17 | z10;
                                objN3 = mVarA.N();
                                if (z11) {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                } else {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                final String str111 = str4;
                                final g3 g3Var110 = g3Var3;
                                eVar3 = eVar4;
                                j0.g((Function0) objN3, eVarO17, z6, mVar18, (g0) null, gVarA17, tVarA17, e0VarH17, s2Var110, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m.j(g3Var110, objectRef, str111, j110, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                    }
                                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (w.P()) {
                                    w.X();
                                }
                                s2Var3 = s2Var110;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str111;
                                j3 = j110;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                g3Var2 = g3Var3;
                            } else {
                                mVarA.n();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                eVar3 = eVar2;
                                s2Var3 = s2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final e eVar111 = eVar3;
                                w3VarC.a(new Function2() { // from class: fq.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return m.k(eVar111, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var111 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar19 = (f0.m) objN2;
                            v4VarA = p.a(mVar19, mVarA, 6);
                            v4VarA2 = i.a(mVar19, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var18 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH18 = f0Var18.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH18 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j111 = jA;
                            t tVarA18 = u.a(fH18, jD2);
                            g gVarA18 = o0.h.a(50);
                            float f18 = 0;
                            e eVarO18 = p2.o(eVar4, h.h(f18), h.h(f18));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP18 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP18 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str112 = str4;
                            final g3 g3Var111 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO18, z6, mVar19, (g0) null, gVarA18, tVarA18, e0VarH18, s2Var111, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var111, objectRef, str112, j111, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var111;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str112;
                            j3 = j111;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar112 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar112, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var112 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar110 = (f0.m) objN2;
                            v4VarA = p.a(mVar110, mVarA, 6);
                            v4VarA2 = i.a(mVar110, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var19 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH19 = f0Var19.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH19 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j112 = jA;
                            t tVarA19 = u.a(fH19, jD2);
                            g gVarA19 = o0.h.a(50);
                            float f19 = 0;
                            e eVarO19 = p2.o(eVar4, h.h(f19), h.h(f19));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP19 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP19 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str113 = str4;
                            final g3 g3Var112 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO19, z6, mVar110, (g0) null, gVarA19, tVarA19, e0VarH19, s2Var112, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var112, objectRef, str113, j112, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var112;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str113;
                            j3 = j112;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar113 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar113, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var113 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar111 = (f0.m) objN2;
                        v4VarA = p.a(mVar111, mVarA, 6);
                        v4VarA2 = i.a(mVar111, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var110 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH110 = f0Var110.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH110 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j113 = jA;
                        t tVarA110 = u.a(fH110, jD2);
                        g gVarA110 = o0.h.a(50);
                        float f110 = 0;
                        e eVarO110 = p2.o(eVar4, h.h(f110), h.h(f110));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP110 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP110 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str114 = str4;
                        final g3 g3Var113 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO110, z6, mVar111, (g0) null, gVarA110, tVarA110, e0VarH110, s2Var113, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var113, objectRef, str114, j113, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var113;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str114;
                        j3 = j113;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar114 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar114, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 12582912;
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.P(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var114 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar112 = (f0.m) objN2;
                            v4VarA = p.a(mVar112, mVarA, 6);
                            v4VarA2 = i.a(mVar112, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var111 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH111 = f0Var111.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH111 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j114 = jA;
                            t tVarA111 = u.a(fH111, jD2);
                            g gVarA111 = o0.h.a(50);
                            float f111 = 0;
                            e eVarO111 = p2.o(eVar4, h.h(f111), h.h(f111));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP111 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP111 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str115 = str4;
                            final g3 g3Var114 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO111, z6, mVar112, (g0) null, gVarA111, tVarA111, e0VarH111, s2Var114, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var114, objectRef, str115, j114, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var114;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str115;
                            j3 = j114;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar115 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar115, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var115 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar113 = (f0.m) objN2;
                        v4VarA = p.a(mVar113, mVarA, 6);
                        v4VarA2 = i.a(mVar113, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var112 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH112 = f0Var112.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH112 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j115 = jA;
                        t tVarA112 = u.a(fH112, jD2);
                        g gVarA112 = o0.h.a(50);
                        float f112 = 0;
                        e eVarO112 = p2.o(eVar4, h.h(f112), h.h(f112));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP112 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP112 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str116 = str4;
                        final g3 g3Var115 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO112, z6, mVar113, (g0) null, gVarA112, tVarA112, e0VarH112, s2Var115, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var115, objectRef, str116, j115, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var115;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str116;
                        j3 = j115;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar116 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar116, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var116 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar114 = (f0.m) objN2;
                        v4VarA = p.a(mVar114, mVarA, 6);
                        v4VarA2 = i.a(mVar114, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var113 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH113 = f0Var113.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH113 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j116 = jA;
                        t tVarA113 = u.a(fH113, jD2);
                        g gVarA113 = o0.h.a(50);
                        float f113 = 0;
                        e eVarO113 = p2.o(eVar4, h.h(f113), h.h(f113));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP113 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP113 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str117 = str4;
                        final g3 g3Var116 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO113, z6, mVar114, (g0) null, gVarA113, tVarA113, e0VarH113, s2Var116, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var116, objectRef, str117, j116, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var116;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str117;
                        j3 = j116;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar117 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar117, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var117 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar115 = (f0.m) objN2;
                    v4VarA = p.a(mVar115, mVarA, 6);
                    v4VarA2 = i.a(mVar115, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var114 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH114 = f0Var114.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH114 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j117 = jA;
                    t tVarA114 = u.a(fH114, jD2);
                    g gVarA114 = o0.h.a(50);
                    float f114 = 0;
                    e eVarO114 = p2.o(eVar4, h.h(f114), h.h(f114));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP114 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP114 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str118 = str4;
                    final g3 g3Var117 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO114, z6, mVar115, (g0) null, gVarA114, tVarA114, e0VarH114, s2Var117, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var117, objectRef, str118, j117, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var117;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str118;
                    j3 = j117;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar118 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar118, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA.P(function0)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA.P(map)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i3 & 128;
            if (i13 != 0) {
                if ((i & 12582912) == 0) {
                    if (mVarA.P(map2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.P(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var118 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar116 = (f0.m) objN2;
                            v4VarA = p.a(mVar116, mVarA, 6);
                            v4VarA2 = i.a(mVar116, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var115 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH115 = f0Var115.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH115 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j118 = jA;
                            t tVarA115 = u.a(fH115, jD2);
                            g gVarA115 = o0.h.a(50);
                            float f115 = 0;
                            e eVarO115 = p2.o(eVar4, h.h(f115), h.h(f115));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP115 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP115 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str119 = str4;
                            final g3 g3Var118 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO115, z6, mVar116, (g0) null, gVarA115, tVarA115, e0VarH115, s2Var118, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var118, objectRef, str119, j118, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var118;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str119;
                            j3 = j118;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar119 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar119, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var119 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar117 = (f0.m) objN2;
                        v4VarA = p.a(mVar117, mVarA, 6);
                        v4VarA2 = i.a(mVar117, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var116 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH116 = f0Var116.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH116 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j119 = jA;
                        t tVarA116 = u.a(fH116, jD2);
                        g gVarA116 = o0.h.a(50);
                        float f116 = 0;
                        e eVarO116 = p2.o(eVar4, h.h(f116), h.h(f116));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP116 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP116 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str1110 = str4;
                        final g3 g3Var119 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO116, z6, mVar117, (g0) null, gVarA116, tVarA116, e0VarH116, s2Var119, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var119, objectRef, str1110, j119, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var119;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1110;
                        j3 = j119;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar1110 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar1110, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var1110 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar118 = (f0.m) objN2;
                        v4VarA = p.a(mVar118, mVarA, 6);
                        v4VarA2 = i.a(mVar118, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var117 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH117 = f0Var117.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH117 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j1110 = jA;
                        t tVarA117 = u.a(fH117, jD2);
                        g gVarA117 = o0.h.a(50);
                        float f117 = 0;
                        e eVarO117 = p2.o(eVar4, h.h(f117), h.h(f117));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP117 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP117 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str1111 = str4;
                        final g3 g3Var1110 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO117, z6, mVar118, (g0) null, gVarA117, tVarA117, e0VarH117, s2Var1110, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var1110, objectRef, str1111, j1110, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var1110;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1111;
                        j3 = j1110;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar1111 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar1111, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var1111 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar119 = (f0.m) objN2;
                    v4VarA = p.a(mVar119, mVarA, 6);
                    v4VarA2 = i.a(mVar119, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var118 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH118 = f0Var118.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH118 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j1111 = jA;
                    t tVarA118 = u.a(fH118, jD2);
                    g gVarA118 = o0.h.a(50);
                    float f118 = 0;
                    e eVarO118 = p2.o(eVar4, h.h(f118), h.h(f118));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP118 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP118 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str1112 = str4;
                    final g3 g3Var1111 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO118, z6, mVar119, (g0) null, gVarA118, tVarA118, e0VarH118, s2Var1111, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var1111, objectRef, str1112, j1111, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var1111;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1112;
                    j3 = j1111;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar1112 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar1112, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 12582912;
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.P(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var1112 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar1110 = (f0.m) objN2;
                        v4VarA = p.a(mVar1110, mVarA, 6);
                        v4VarA2 = i.a(mVar1110, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var119 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH119 = f0Var119.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH119 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j1112 = jA;
                        t tVarA119 = u.a(fH119, jD2);
                        g gVarA119 = o0.h.a(50);
                        float f119 = 0;
                        e eVarO119 = p2.o(eVar4, h.h(f119), h.h(f119));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP119 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP119 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str1113 = str4;
                        final g3 g3Var1112 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO119, z6, mVar1110, (g0) null, gVarA119, tVarA119, e0VarH119, s2Var1112, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var1112, objectRef, str1113, j1112, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var1112;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1113;
                        j3 = j1112;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar1113 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar1113, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var1113 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar1111 = (f0.m) objN2;
                    v4VarA = p.a(mVar1111, mVarA, 6);
                    v4VarA2 = i.a(mVar1111, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var1110 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH1110 = f0Var1110.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH1110 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j1113 = jA;
                    t tVarA1110 = u.a(fH1110, jD2);
                    g gVarA1110 = o0.h.a(50);
                    float f1110 = 0;
                    e eVarO1110 = p2.o(eVar4, h.h(f1110), h.h(f1110));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP1110 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP1110 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str1114 = str4;
                    final g3 g3Var1113 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO1110, z6, mVar1111, (g0) null, gVarA1110, tVarA1110, e0VarH1110, s2Var1113, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var1113, objectRef, str1114, j1113, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var1113;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1114;
                    j3 = j1113;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar1114 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar1114, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.t(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var1114 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar1112 = (f0.m) objN2;
                    v4VarA = p.a(mVar1112, mVarA, 6);
                    v4VarA2 = i.a(mVar1112, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var1111 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH1111 = f0Var1111.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH1111 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j1114 = jA;
                    t tVarA1111 = u.a(fH1111, jD2);
                    g gVarA1111 = o0.h.a(50);
                    float f1111 = 0;
                    e eVarO1111 = p2.o(eVar4, h.h(f1111), h.h(f1111));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP1111 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP1111 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str1115 = str4;
                    final g3 g3Var1114 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO1111, z6, mVar1112, (g0) null, gVarA1111, tVarA1111, e0VarH1111, s2Var1114, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var1114, objectRef, str1115, j1114, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var1114;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1115;
                    j3 = j1114;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar1115 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar1115, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.changed(g3Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                mVarA.H();
                s2 s2Var1115 = s2VarC;
                if (w.P()) {
                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                f0.m mVar1113 = (f0.m) objN2;
                v4VarA = p.a(mVar1113, mVarA, 6);
                v4VarA2 = i.a(mVar1113, mVarA, 6);
                i0Var = mapEmptyMap.get("default");
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get("default");
                i0Var2 = mapEmptyMap2.get("default");
                aVar2 = (a) mVarA.l(g1.j());
                if (g(v4VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(v4VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                f0 f0Var1112 = f0.a;
                if (i0Var != null) {
                    jD = i0Var.A();
                } else {
                    jD = n3.a.d();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    jK = i0Var4.A();
                } else {
                    jK = i0.b.k();
                }
                e0 e0VarH1112 = f0Var1112.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                float fH1112 = h.h(2);
                if (i0Var3 != null) {
                    jD2 = i0Var3.A();
                } else {
                    jD2 = n3.a.d();
                }
                final long j1115 = jA;
                t tVarA1112 = u.a(fH1112, jD2);
                g gVarA1112 = o0.h.a(50);
                float f1112 = 0;
                e eVarO1112 = p2.o(eVar4, h.h(f1112), h.h(f1112));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zP1112 = z9 | mVarA.P(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP1112 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                }
                final String str1116 = str4;
                final g3 g3Var1115 = g3Var3;
                eVar3 = eVar4;
                j0.g((Function0) objN3, eVarO1112, z6, mVar1113, (g0) null, gVarA1112, tVarA1112, e0VarH1112, s2Var1115, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.j(g3Var1115, objectRef, str1116, j1115, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (w.P()) {
                    w.X();
                }
                s2Var3 = s2Var1115;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1116;
                j3 = j1115;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                g3Var2 = g3Var3;
            } else {
                mVarA.n();
                z4 = z;
                map4 = map;
                map5 = map3;
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                g3Var2 = g3Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar1116 = eVar3;
                w3VarC.a(new Function2() { // from class: fq.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(eVar1116, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        str2 = str;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                j2 = j;
                if (mVarA.x(j2)) {
                    i6 = 2048;
                } else {
                    i6 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (mVarA.t(z)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA.P(function0)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA.P(map)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 128;
                if (i13 != 0) {
                    if ((i & 12582912) == 0) {
                        if (mVarA.P(map2)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 256;
                    if (i15 != 0) {
                        if ((i & 100663296) == 0) {
                            if (mVarA.P(map3)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 512;
                        if (i17 != 0) {
                            if ((i & 805306368) == 0) {
                                if (mVarA.t(z2)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i4 |= i18;
                            }
                            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                            if (i19 != 0) {
                                i20 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (mVarA.changed(g3Var)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i2 | i21;
                            } else {
                                i20 = i2;
                            }
                            if ((i4 & 306783379) == 306783378) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (mVarA.e(z3, i4 & 1)) {
                                mVarA.Q();
                                if ((i & 1) != 0) {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                } else {
                                    if (i24 != 0) {
                                        eVar4 = e.a;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i3 & 2) != 0) {
                                        s2VarC = f0.a.c();
                                        i4 &= -113;
                                    } else {
                                        s2VarC = s2Var2;
                                    }
                                    if (i26 != 0) {
                                        str4 = "";
                                    } else {
                                        str4 = str2;
                                    }
                                    if (i5 != 0) {
                                        jA = v.b.a();
                                    } else {
                                        jA = j2;
                                    }
                                    if (i7 != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z;
                                    }
                                    if (i9 != 0) {
                                        objN = mVarA.N();
                                        if (objN == n1.m.a.a()) {
                                            objN = new Function0() { // from class: fq.i
                                                public final Object invoke() {
                                                    return m.f();
                                                }
                                            };
                                            mVarA.G(objN);
                                        }
                                        function2 = (Function0) objN;
                                    } else {
                                        function2 = function0;
                                    }
                                    if (i11 != 0) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap = map;
                                    }
                                    if (i13 != 0) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = map2;
                                    }
                                    if (i15 != 0) {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap3 = map3;
                                    }
                                    if (i17 != 0) {
                                        z7 = false;
                                    } else {
                                        z7 = z2;
                                    }
                                    if (i19 != 0) {
                                        g3Var3 = null;
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    i22 = i4;
                                    z8 = z7;
                                }
                                mVarA.H();
                                s2 s2Var1116 = s2VarC;
                                if (w.P()) {
                                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                                }
                                objN2 = mVarA.N();
                                aVar = n1.m.a;
                                if (objN2 == aVar.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                f0.m mVar1114 = (f0.m) objN2;
                                v4VarA = p.a(mVar1114, mVarA, 6);
                                v4VarA2 = i.a(mVar1114, mVarA, 6);
                                i0Var = mapEmptyMap.get("default");
                                objectRef = new Ref.ObjectRef();
                                i23 = i22;
                                objectRef.element = mapEmptyMap3.get("default");
                                i0Var2 = mapEmptyMap2.get("default");
                                aVar2 = (a) mVarA.l(g1.j());
                                if (g(v4VarA)) {
                                    i0Var = mapEmptyMap.get("active");
                                    objectRef.element = mapEmptyMap3.get("active");
                                    i0Var2 = mapEmptyMap2.get("active");
                                } else if (!z6) {
                                    i0Var = mapEmptyMap.get("disabled");
                                    objectRef.element = mapEmptyMap3.get("disabled");
                                    i0Var2 = mapEmptyMap2.get("disabled");
                                } else if (h(v4VarA2)) {
                                    i0Var = mapEmptyMap.get("hover");
                                    objectRef.element = mapEmptyMap3.get("hover");
                                    i0Var2 = mapEmptyMap2.get("hover");
                                }
                                f0 f0Var1113 = f0.a;
                                if (i0Var != null) {
                                    jD = i0Var.A();
                                } else {
                                    jD = n3.a.d();
                                }
                                i0Var3 = i0Var2;
                                i0Var4 = (i0) objectRef.element;
                                if (i0Var4 != null) {
                                    jK = i0Var4.A();
                                } else {
                                    jK = i0.b.k();
                                }
                                e0 e0VarH1113 = f0Var1113.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                                float fH1113 = h.h(2);
                                if (i0Var3 != null) {
                                    jD2 = i0Var3.A();
                                } else {
                                    jD2 = n3.a.d();
                                }
                                final long j1116 = jA;
                                t tVarA1113 = u.a(fH1113, jD2);
                                g gVarA1113 = o0.h.a(50);
                                float f1113 = 0;
                                e eVarO1113 = p2.o(eVar4, h.h(f1113), h.h(f1113));
                                if ((i23 & 1879048192) == 536870912) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zP1113 = z9 | mVarA.P(aVar2);
                                if ((i23 & 458752) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = zP1113 | z10;
                                objN3 = mVarA.N();
                                if (z11) {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                } else {
                                    objN3 = new Function0() { // from class: fq.j
                                        public final Object invoke() {
                                            return m.i(z8, aVar2, function2);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                final String str1117 = str4;
                                final g3 g3Var1116 = g3Var3;
                                eVar3 = eVar4;
                                j0.g((Function0) objN3, eVarO1113, z6, mVar1114, (g0) null, gVarA1113, tVarA1113, e0VarH1113, s2Var1116, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return m.j(g3Var1116, objectRef, str1117, j1116, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                    }
                                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                                if (w.P()) {
                                    w.X();
                                }
                                s2Var3 = s2Var1116;
                                function1 = function2;
                                map4 = mapEmptyMap;
                                map5 = mapEmptyMap3;
                                str3 = str1117;
                                j3 = j1116;
                                z5 = z8;
                                z4 = z6;
                                map6 = mapEmptyMap2;
                                g3Var2 = g3Var3;
                            } else {
                                mVarA.n();
                                z4 = z;
                                map4 = map;
                                map5 = map3;
                                eVar3 = eVar2;
                                s2Var3 = s2Var2;
                                str3 = str2;
                                j3 = j2;
                                function1 = function0;
                                map6 = map2;
                                z5 = z2;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final e eVar1117 = eVar3;
                                w3VarC.a(new Function2() { // from class: fq.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return m.k(eVar1117, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var1117 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar1115 = (f0.m) objN2;
                            v4VarA = p.a(mVar1115, mVarA, 6);
                            v4VarA2 = i.a(mVar1115, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var1114 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH1114 = f0Var1114.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH1114 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j1117 = jA;
                            t tVarA1114 = u.a(fH1114, jD2);
                            g gVarA1114 = o0.h.a(50);
                            float f1114 = 0;
                            e eVarO1114 = p2.o(eVar4, h.h(f1114), h.h(f1114));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP1114 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP1114 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str1118 = str4;
                            final g3 g3Var1117 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO1114, z6, mVar1115, (g0) null, gVarA1114, tVarA1114, e0VarH1114, s2Var1117, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var1117, objectRef, str1118, j1117, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var1117;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str1118;
                            j3 = j1117;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar1118 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar1118, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var1118 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar1116 = (f0.m) objN2;
                            v4VarA = p.a(mVar1116, mVarA, 6);
                            v4VarA2 = i.a(mVar1116, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var1115 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH1115 = f0Var1115.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH1115 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j1118 = jA;
                            t tVarA1115 = u.a(fH1115, jD2);
                            g gVarA1115 = o0.h.a(50);
                            float f1115 = 0;
                            e eVarO1115 = p2.o(eVar4, h.h(f1115), h.h(f1115));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP1115 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP1115 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str1119 = str4;
                            final g3 g3Var1118 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO1115, z6, mVar1116, (g0) null, gVarA1115, tVarA1115, e0VarH1115, s2Var1118, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var1118, objectRef, str1119, j1118, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var1118;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str1119;
                            j3 = j1118;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar1119 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar1119, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var1119 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar1117 = (f0.m) objN2;
                        v4VarA = p.a(mVar1117, mVarA, 6);
                        v4VarA2 = i.a(mVar1117, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var1116 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH1116 = f0Var1116.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH1116 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j1119 = jA;
                        t tVarA1116 = u.a(fH1116, jD2);
                        g gVarA1116 = o0.h.a(50);
                        float f1116 = 0;
                        e eVarO1116 = p2.o(eVar4, h.h(f1116), h.h(f1116));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP1116 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP1116 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str11110 = str4;
                        final g3 g3Var1119 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO1116, z6, mVar1117, (g0) null, gVarA1116, tVarA1116, e0VarH1116, s2Var1119, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var1119, objectRef, str11110, j1119, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var1119;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11110;
                        j3 = j1119;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar11110 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar11110, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 12582912;
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.P(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var11110 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar1118 = (f0.m) objN2;
                            v4VarA = p.a(mVar1118, mVarA, 6);
                            v4VarA2 = i.a(mVar1118, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var1117 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH1117 = f0Var1117.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH1117 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j11110 = jA;
                            t tVarA1117 = u.a(fH1117, jD2);
                            g gVarA1117 = o0.h.a(50);
                            float f1117 = 0;
                            e eVarO1117 = p2.o(eVar4, h.h(f1117), h.h(f1117));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP1117 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP1117 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str11111 = str4;
                            final g3 g3Var11110 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO1117, z6, mVar1118, (g0) null, gVarA1117, tVarA1117, e0VarH1117, s2Var11110, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var11110, objectRef, str11111, j11110, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var11110;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str11111;
                            j3 = j11110;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar11111 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar11111, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var11111 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar1119 = (f0.m) objN2;
                        v4VarA = p.a(mVar1119, mVarA, 6);
                        v4VarA2 = i.a(mVar1119, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var1118 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH1118 = f0Var1118.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH1118 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j11111 = jA;
                        t tVarA1118 = u.a(fH1118, jD2);
                        g gVarA1118 = o0.h.a(50);
                        float f1118 = 0;
                        e eVarO1118 = p2.o(eVar4, h.h(f1118), h.h(f1118));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP1118 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP1118 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str11112 = str4;
                        final g3 g3Var11111 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO1118, z6, mVar1119, (g0) null, gVarA1118, tVarA1118, e0VarH1118, s2Var11111, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var11111, objectRef, str11112, j11111, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var11111;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11112;
                        j3 = j11111;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar11112 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar11112, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var11112 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar11110 = (f0.m) objN2;
                        v4VarA = p.a(mVar11110, mVarA, 6);
                        v4VarA2 = i.a(mVar11110, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var1119 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH1119 = f0Var1119.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH1119 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j11112 = jA;
                        t tVarA1119 = u.a(fH1119, jD2);
                        g gVarA1119 = o0.h.a(50);
                        float f1119 = 0;
                        e eVarO1119 = p2.o(eVar4, h.h(f1119), h.h(f1119));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP1119 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP1119 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str11113 = str4;
                        final g3 g3Var11112 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO1119, z6, mVar11110, (g0) null, gVarA1119, tVarA1119, e0VarH1119, s2Var11112, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var11112, objectRef, str11113, j11112, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var11112;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11113;
                        j3 = j11112;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar11113 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar11113, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var11113 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar11111 = (f0.m) objN2;
                    v4VarA = p.a(mVar11111, mVarA, 6);
                    v4VarA2 = i.a(mVar11111, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var11110 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH11110 = f0Var11110.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH11110 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j11113 = jA;
                    t tVarA11110 = u.a(fH11110, jD2);
                    g gVarA11110 = o0.h.a(50);
                    float f11110 = 0;
                    e eVarO11110 = p2.o(eVar4, h.h(f11110), h.h(f11110));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP11110 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP11110 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str11114 = str4;
                    final g3 g3Var11113 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO11110, z6, mVar11111, (g0) null, gVarA11110, tVarA11110, e0VarH11110, s2Var11113, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var11113, objectRef, str11114, j11113, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var11113;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str11114;
                    j3 = j11113;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar11114 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar11114, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA.P(function0)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA.P(map)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i3 & 128;
            if (i13 != 0) {
                if ((i & 12582912) == 0) {
                    if (mVarA.P(map2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.P(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var11114 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar11112 = (f0.m) objN2;
                            v4VarA = p.a(mVar11112, mVarA, 6);
                            v4VarA2 = i.a(mVar11112, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var11111 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH11111 = f0Var11111.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH11111 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j11114 = jA;
                            t tVarA11111 = u.a(fH11111, jD2);
                            g gVarA11111 = o0.h.a(50);
                            float f11111 = 0;
                            e eVarO11111 = p2.o(eVar4, h.h(f11111), h.h(f11111));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP11111 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP11111 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str11115 = str4;
                            final g3 g3Var11114 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO11111, z6, mVar11112, (g0) null, gVarA11111, tVarA11111, e0VarH11111, s2Var11114, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var11114, objectRef, str11115, j11114, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var11114;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str11115;
                            j3 = j11114;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar11115 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar11115, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var11115 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar11113 = (f0.m) objN2;
                        v4VarA = p.a(mVar11113, mVarA, 6);
                        v4VarA2 = i.a(mVar11113, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var11112 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH11112 = f0Var11112.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH11112 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j11115 = jA;
                        t tVarA11112 = u.a(fH11112, jD2);
                        g gVarA11112 = o0.h.a(50);
                        float f11112 = 0;
                        e eVarO11112 = p2.o(eVar4, h.h(f11112), h.h(f11112));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP11112 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP11112 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str11116 = str4;
                        final g3 g3Var11115 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO11112, z6, mVar11113, (g0) null, gVarA11112, tVarA11112, e0VarH11112, s2Var11115, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var11115, objectRef, str11116, j11115, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var11115;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11116;
                        j3 = j11115;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar11116 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar11116, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var11116 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar11114 = (f0.m) objN2;
                        v4VarA = p.a(mVar11114, mVarA, 6);
                        v4VarA2 = i.a(mVar11114, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var11113 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH11113 = f0Var11113.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH11113 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j11116 = jA;
                        t tVarA11113 = u.a(fH11113, jD2);
                        g gVarA11113 = o0.h.a(50);
                        float f11113 = 0;
                        e eVarO11113 = p2.o(eVar4, h.h(f11113), h.h(f11113));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP11113 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP11113 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str11117 = str4;
                        final g3 g3Var11116 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO11113, z6, mVar11114, (g0) null, gVarA11113, tVarA11113, e0VarH11113, s2Var11116, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var11116, objectRef, str11117, j11116, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var11116;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11117;
                        j3 = j11116;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar11117 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar11117, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var11117 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar11115 = (f0.m) objN2;
                    v4VarA = p.a(mVar11115, mVarA, 6);
                    v4VarA2 = i.a(mVar11115, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var11114 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH11114 = f0Var11114.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH11114 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j11117 = jA;
                    t tVarA11114 = u.a(fH11114, jD2);
                    g gVarA11114 = o0.h.a(50);
                    float f11114 = 0;
                    e eVarO11114 = p2.o(eVar4, h.h(f11114), h.h(f11114));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP11114 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP11114 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str11118 = str4;
                    final g3 g3Var11117 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO11114, z6, mVar11115, (g0) null, gVarA11114, tVarA11114, e0VarH11114, s2Var11117, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var11117, objectRef, str11118, j11117, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var11117;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str11118;
                    j3 = j11117;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar11118 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar11118, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 12582912;
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.P(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var11118 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar11116 = (f0.m) objN2;
                        v4VarA = p.a(mVar11116, mVarA, 6);
                        v4VarA2 = i.a(mVar11116, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var11115 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH11115 = f0Var11115.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH11115 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j11118 = jA;
                        t tVarA11115 = u.a(fH11115, jD2);
                        g gVarA11115 = o0.h.a(50);
                        float f11115 = 0;
                        e eVarO11115 = p2.o(eVar4, h.h(f11115), h.h(f11115));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP11115 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP11115 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str11119 = str4;
                        final g3 g3Var11118 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO11115, z6, mVar11116, (g0) null, gVarA11115, tVarA11115, e0VarH11115, s2Var11118, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var11118, objectRef, str11119, j11118, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var11118;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str11119;
                        j3 = j11118;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar11119 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar11119, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var11119 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar11117 = (f0.m) objN2;
                    v4VarA = p.a(mVar11117, mVarA, 6);
                    v4VarA2 = i.a(mVar11117, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var11116 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH11116 = f0Var11116.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH11116 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j11119 = jA;
                    t tVarA11116 = u.a(fH11116, jD2);
                    g gVarA11116 = o0.h.a(50);
                    float f11116 = 0;
                    e eVarO11116 = p2.o(eVar4, h.h(f11116), h.h(f11116));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP11116 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP11116 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str111110 = str4;
                    final g3 g3Var11119 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO11116, z6, mVar11117, (g0) null, gVarA11116, tVarA11116, e0VarH11116, s2Var11119, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var11119, objectRef, str111110, j11119, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var11119;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111110;
                    j3 = j11119;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar111110 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar111110, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.t(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var111110 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar11118 = (f0.m) objN2;
                    v4VarA = p.a(mVar11118, mVarA, 6);
                    v4VarA2 = i.a(mVar11118, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var11117 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH11117 = f0Var11117.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH11117 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j111110 = jA;
                    t tVarA11117 = u.a(fH11117, jD2);
                    g gVarA11117 = o0.h.a(50);
                    float f11117 = 0;
                    e eVarO11117 = p2.o(eVar4, h.h(f11117), h.h(f11117));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP11117 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP11117 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str111111 = str4;
                    final g3 g3Var111110 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO11117, z6, mVar11118, (g0) null, gVarA11117, tVarA11117, e0VarH11117, s2Var111110, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var111110, objectRef, str111111, j111110, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var111110;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111111;
                    j3 = j111110;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar111111 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar111111, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.changed(g3Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                mVarA.H();
                s2 s2Var111111 = s2VarC;
                if (w.P()) {
                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                f0.m mVar11119 = (f0.m) objN2;
                v4VarA = p.a(mVar11119, mVarA, 6);
                v4VarA2 = i.a(mVar11119, mVarA, 6);
                i0Var = mapEmptyMap.get("default");
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get("default");
                i0Var2 = mapEmptyMap2.get("default");
                aVar2 = (a) mVarA.l(g1.j());
                if (g(v4VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(v4VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                f0 f0Var11118 = f0.a;
                if (i0Var != null) {
                    jD = i0Var.A();
                } else {
                    jD = n3.a.d();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    jK = i0Var4.A();
                } else {
                    jK = i0.b.k();
                }
                e0 e0VarH11118 = f0Var11118.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                float fH11118 = h.h(2);
                if (i0Var3 != null) {
                    jD2 = i0Var3.A();
                } else {
                    jD2 = n3.a.d();
                }
                final long j111111 = jA;
                t tVarA11118 = u.a(fH11118, jD2);
                g gVarA11118 = o0.h.a(50);
                float f11118 = 0;
                e eVarO11118 = p2.o(eVar4, h.h(f11118), h.h(f11118));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zP11118 = z9 | mVarA.P(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP11118 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                }
                final String str111112 = str4;
                final g3 g3Var111111 = g3Var3;
                eVar3 = eVar4;
                j0.g((Function0) objN3, eVarO11118, z6, mVar11119, (g0) null, gVarA11118, tVarA11118, e0VarH11118, s2Var111111, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.j(g3Var111111, objectRef, str111112, j111111, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (w.P()) {
                    w.X();
                }
                s2Var3 = s2Var111111;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str111112;
                j3 = j111111;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                g3Var2 = g3Var3;
            } else {
                mVarA.n();
                z4 = z;
                map4 = map;
                map5 = map3;
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                g3Var2 = g3Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar111112 = eVar3;
                w3VarC.a(new Function2() { // from class: fq.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(eVar111112, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        j2 = j;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i & 24576) == 0) {
                if (mVarA.t(z)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA.P(function0)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA.P(map)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i3 & 128;
            if (i13 != 0) {
                if ((i & 12582912) == 0) {
                    if (mVarA.P(map2)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 256;
                if (i15 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA.P(map3)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 512;
                    if (i17 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA.t(z2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                        if (i19 != 0) {
                            i20 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA.changed(g3Var)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i2 | i21;
                        } else {
                            i20 = i2;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (mVarA.e(z3, i4 & 1)) {
                            mVarA.Q();
                            if ((i & 1) != 0) {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            } else {
                                if (i24 != 0) {
                                    eVar4 = e.a;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i3 & 2) != 0) {
                                    s2VarC = f0.a.c();
                                    i4 &= -113;
                                } else {
                                    s2VarC = s2Var2;
                                }
                                if (i26 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i5 != 0) {
                                    jA = v.b.a();
                                } else {
                                    jA = j2;
                                }
                                if (i7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                if (i9 != 0) {
                                    objN = mVarA.N();
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function0() { // from class: fq.i
                                            public final Object invoke() {
                                                return m.f();
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    function2 = (Function0) objN;
                                } else {
                                    function2 = function0;
                                }
                                if (i11 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i13 != 0) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = map2;
                                }
                                if (i15 != 0) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap3 = map3;
                                }
                                if (i17 != 0) {
                                    z7 = false;
                                } else {
                                    z7 = z2;
                                }
                                if (i19 != 0) {
                                    g3Var3 = null;
                                } else {
                                    g3Var3 = g3Var;
                                }
                                i22 = i4;
                                z8 = z7;
                            }
                            mVarA.H();
                            s2 s2Var111112 = s2VarC;
                            if (w.P()) {
                                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                            }
                            objN2 = mVarA.N();
                            aVar = n1.m.a;
                            if (objN2 == aVar.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            f0.m mVar111110 = (f0.m) objN2;
                            v4VarA = p.a(mVar111110, mVarA, 6);
                            v4VarA2 = i.a(mVar111110, mVarA, 6);
                            i0Var = mapEmptyMap.get("default");
                            objectRef = new Ref.ObjectRef();
                            i23 = i22;
                            objectRef.element = mapEmptyMap3.get("default");
                            i0Var2 = mapEmptyMap2.get("default");
                            aVar2 = (a) mVarA.l(g1.j());
                            if (g(v4VarA)) {
                                i0Var = mapEmptyMap.get("active");
                                objectRef.element = mapEmptyMap3.get("active");
                                i0Var2 = mapEmptyMap2.get("active");
                            } else if (!z6) {
                                i0Var = mapEmptyMap.get("disabled");
                                objectRef.element = mapEmptyMap3.get("disabled");
                                i0Var2 = mapEmptyMap2.get("disabled");
                            } else if (h(v4VarA2)) {
                                i0Var = mapEmptyMap.get("hover");
                                objectRef.element = mapEmptyMap3.get("hover");
                                i0Var2 = mapEmptyMap2.get("hover");
                            }
                            f0 f0Var11119 = f0.a;
                            if (i0Var != null) {
                                jD = i0Var.A();
                            } else {
                                jD = n3.a.d();
                            }
                            i0Var3 = i0Var2;
                            i0Var4 = (i0) objectRef.element;
                            if (i0Var4 != null) {
                                jK = i0Var4.A();
                            } else {
                                jK = i0.b.k();
                            }
                            e0 e0VarH11119 = f0Var11119.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                            float fH11119 = h.h(2);
                            if (i0Var3 != null) {
                                jD2 = i0Var3.A();
                            } else {
                                jD2 = n3.a.d();
                            }
                            final long j111112 = jA;
                            t tVarA11119 = u.a(fH11119, jD2);
                            g gVarA11119 = o0.h.a(50);
                            float f11119 = 0;
                            e eVarO11119 = p2.o(eVar4, h.h(f11119), h.h(f11119));
                            if ((i23 & 1879048192) == 536870912) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean zP11119 = z9 | mVarA.P(aVar2);
                            if ((i23 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP11119 | z10;
                            objN3 = mVarA.N();
                            if (z11) {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function0() { // from class: fq.j
                                    public final Object invoke() {
                                        return m.i(z8, aVar2, function2);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            final String str111113 = str4;
                            final g3 g3Var111112 = g3Var3;
                            eVar3 = eVar4;
                            j0.g((Function0) objN3, eVarO11119, z6, mVar111110, (g0) null, gVarA11119, tVarA11119, e0VarH11119, s2Var111112, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m.j(g3Var111112, objectRef, str111113, j111112, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                            if (w.P()) {
                                w.X();
                            }
                            s2Var3 = s2Var111112;
                            function1 = function2;
                            map4 = mapEmptyMap;
                            map5 = mapEmptyMap3;
                            str3 = str111113;
                            j3 = j111112;
                            z5 = z8;
                            z4 = z6;
                            map6 = mapEmptyMap2;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            z4 = z;
                            map4 = map;
                            map5 = map3;
                            eVar3 = eVar2;
                            s2Var3 = s2Var2;
                            str3 = str2;
                            j3 = j2;
                            function1 = function0;
                            map6 = map2;
                            z5 = z2;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final e eVar111113 = eVar3;
                            w3VarC.a(new Function2() { // from class: fq.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return m.k(eVar111113, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var111113 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar111111 = (f0.m) objN2;
                        v4VarA = p.a(mVar111111, mVarA, 6);
                        v4VarA2 = i.a(mVar111111, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var111110 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH111110 = f0Var111110.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH111110 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j111113 = jA;
                        t tVarA111110 = u.a(fH111110, jD2);
                        g gVarA111110 = o0.h.a(50);
                        float f111110 = 0;
                        e eVarO111110 = p2.o(eVar4, h.h(f111110), h.h(f111110));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP111110 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP111110 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str111114 = str4;
                        final g3 g3Var111113 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO111110, z6, mVar111111, (g0) null, gVarA111110, tVarA111110, e0VarH111110, s2Var111113, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var111113, objectRef, str111114, j111113, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var111113;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str111114;
                        j3 = j111113;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar111114 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar111114, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var111114 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar111112 = (f0.m) objN2;
                        v4VarA = p.a(mVar111112, mVarA, 6);
                        v4VarA2 = i.a(mVar111112, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var111111 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH111111 = f0Var111111.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH111111 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j111114 = jA;
                        t tVarA111111 = u.a(fH111111, jD2);
                        g gVarA111111 = o0.h.a(50);
                        float f111111 = 0;
                        e eVarO111111 = p2.o(eVar4, h.h(f111111), h.h(f111111));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP111111 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP111111 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str111115 = str4;
                        final g3 g3Var111114 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO111111, z6, mVar111112, (g0) null, gVarA111111, tVarA111111, e0VarH111111, s2Var111114, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var111114, objectRef, str111115, j111114, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var111114;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str111115;
                        j3 = j111114;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar111115 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar111115, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var111115 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar111113 = (f0.m) objN2;
                    v4VarA = p.a(mVar111113, mVarA, 6);
                    v4VarA2 = i.a(mVar111113, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var111112 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH111112 = f0Var111112.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH111112 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j111115 = jA;
                    t tVarA111112 = u.a(fH111112, jD2);
                    g gVarA111112 = o0.h.a(50);
                    float f111112 = 0;
                    e eVarO111112 = p2.o(eVar4, h.h(f111112), h.h(f111112));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP111112 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP111112 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str111116 = str4;
                    final g3 g3Var111115 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO111112, z6, mVar111113, (g0) null, gVarA111112, tVarA111112, e0VarH111112, s2Var111115, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var111115, objectRef, str111116, j111115, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var111115;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111116;
                    j3 = j111115;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar111116 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar111116, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 12582912;
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.P(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var111116 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar111114 = (f0.m) objN2;
                        v4VarA = p.a(mVar111114, mVarA, 6);
                        v4VarA2 = i.a(mVar111114, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var111113 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH111113 = f0Var111113.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH111113 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j111116 = jA;
                        t tVarA111113 = u.a(fH111113, jD2);
                        g gVarA111113 = o0.h.a(50);
                        float f111113 = 0;
                        e eVarO111113 = p2.o(eVar4, h.h(f111113), h.h(f111113));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP111113 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP111113 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str111117 = str4;
                        final g3 g3Var111116 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO111113, z6, mVar111114, (g0) null, gVarA111113, tVarA111113, e0VarH111113, s2Var111116, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var111116, objectRef, str111117, j111116, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var111116;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str111117;
                        j3 = j111116;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar111117 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar111117, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var111117 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar111115 = (f0.m) objN2;
                    v4VarA = p.a(mVar111115, mVarA, 6);
                    v4VarA2 = i.a(mVar111115, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var111114 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH111114 = f0Var111114.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH111114 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j111117 = jA;
                    t tVarA111114 = u.a(fH111114, jD2);
                    g gVarA111114 = o0.h.a(50);
                    float f111114 = 0;
                    e eVarO111114 = p2.o(eVar4, h.h(f111114), h.h(f111114));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP111114 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP111114 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str111118 = str4;
                    final g3 g3Var111117 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO111114, z6, mVar111115, (g0) null, gVarA111114, tVarA111114, e0VarH111114, s2Var111117, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var111117, objectRef, str111118, j111117, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var111117;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111118;
                    j3 = j111117;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar111118 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar111118, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.t(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var111118 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar111116 = (f0.m) objN2;
                    v4VarA = p.a(mVar111116, mVarA, 6);
                    v4VarA2 = i.a(mVar111116, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var111115 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH111115 = f0Var111115.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH111115 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j111118 = jA;
                    t tVarA111115 = u.a(fH111115, jD2);
                    g gVarA111115 = o0.h.a(50);
                    float f111115 = 0;
                    e eVarO111115 = p2.o(eVar4, h.h(f111115), h.h(f111115));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP111115 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP111115 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str111119 = str4;
                    final g3 g3Var111118 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO111115, z6, mVar111116, (g0) null, gVarA111115, tVarA111115, e0VarH111115, s2Var111118, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var111118, objectRef, str111119, j111118, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var111118;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str111119;
                    j3 = j111118;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar111119 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar111119, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.changed(g3Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                mVarA.H();
                s2 s2Var111119 = s2VarC;
                if (w.P()) {
                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                f0.m mVar111117 = (f0.m) objN2;
                v4VarA = p.a(mVar111117, mVarA, 6);
                v4VarA2 = i.a(mVar111117, mVarA, 6);
                i0Var = mapEmptyMap.get("default");
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get("default");
                i0Var2 = mapEmptyMap2.get("default");
                aVar2 = (a) mVarA.l(g1.j());
                if (g(v4VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(v4VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                f0 f0Var111116 = f0.a;
                if (i0Var != null) {
                    jD = i0Var.A();
                } else {
                    jD = n3.a.d();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    jK = i0Var4.A();
                } else {
                    jK = i0.b.k();
                }
                e0 e0VarH111116 = f0Var111116.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                float fH111116 = h.h(2);
                if (i0Var3 != null) {
                    jD2 = i0Var3.A();
                } else {
                    jD2 = n3.a.d();
                }
                final long j111119 = jA;
                t tVarA111116 = u.a(fH111116, jD2);
                g gVarA111116 = o0.h.a(50);
                float f111116 = 0;
                e eVarO111116 = p2.o(eVar4, h.h(f111116), h.h(f111116));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zP111116 = z9 | mVarA.P(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP111116 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                }
                final String str1111110 = str4;
                final g3 g3Var111119 = g3Var3;
                eVar3 = eVar4;
                j0.g((Function0) objN3, eVarO111116, z6, mVar111117, (g0) null, gVarA111116, tVarA111116, e0VarH111116, s2Var111119, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.j(g3Var111119, objectRef, str1111110, j111119, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (w.P()) {
                    w.X();
                }
                s2Var3 = s2Var111119;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111110;
                j3 = j111119;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                g3Var2 = g3Var3;
            } else {
                mVarA.n();
                z4 = z;
                map4 = map;
                map5 = map3;
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                g3Var2 = g3Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar1111110 = eVar3;
                w3VarC.a(new Function2() { // from class: fq.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(eVar1111110, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        i9 = i3 & 32;
        if (i9 != 0) {
            i4 |= 196608;
        } else if ((i & 196608) == 0) {
            if (mVarA.P(function0)) {
                i10 = 131072;
            } else {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 |= i10;
        }
        i11 = i3 & 64;
        if (i11 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (mVarA.P(map)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i4 |= i12;
        }
        i13 = i3 & 128;
        if (i13 != 0) {
            if ((i & 12582912) == 0) {
                if (mVarA.P(map2)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
            i15 = i3 & 256;
            if (i15 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA.P(map3)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA.t(z2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                    i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                    if (i19 != 0) {
                        i20 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA.changed(g3Var)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i2 | i21;
                    } else {
                        i20 = i2;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i & 1) != 0) {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        } else {
                            if (i24 != 0) {
                                eVar4 = e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i3 & 2) != 0) {
                                s2VarC = f0.a.c();
                                i4 &= -113;
                            } else {
                                s2VarC = s2Var2;
                            }
                            if (i26 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i5 != 0) {
                                jA = v.b.a();
                            } else {
                                jA = j2;
                            }
                            if (i7 != 0) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            if (i9 != 0) {
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: fq.i
                                        public final Object invoke() {
                                            return m.f();
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function0) objN;
                            } else {
                                function2 = function0;
                            }
                            if (i11 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i13 != 0) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = map2;
                            }
                            if (i15 != 0) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap3 = map3;
                            }
                            if (i17 != 0) {
                                z7 = false;
                            } else {
                                z7 = z2;
                            }
                            if (i19 != 0) {
                                g3Var3 = null;
                            } else {
                                g3Var3 = g3Var;
                            }
                            i22 = i4;
                            z8 = z7;
                        }
                        mVarA.H();
                        s2 s2Var1111110 = s2VarC;
                        if (w.P()) {
                            w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                        }
                        objN2 = mVarA.N();
                        aVar = n1.m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        f0.m mVar111118 = (f0.m) objN2;
                        v4VarA = p.a(mVar111118, mVarA, 6);
                        v4VarA2 = i.a(mVar111118, mVarA, 6);
                        i0Var = mapEmptyMap.get("default");
                        objectRef = new Ref.ObjectRef();
                        i23 = i22;
                        objectRef.element = mapEmptyMap3.get("default");
                        i0Var2 = mapEmptyMap2.get("default");
                        aVar2 = (a) mVarA.l(g1.j());
                        if (g(v4VarA)) {
                            i0Var = mapEmptyMap.get("active");
                            objectRef.element = mapEmptyMap3.get("active");
                            i0Var2 = mapEmptyMap2.get("active");
                        } else if (!z6) {
                            i0Var = mapEmptyMap.get("disabled");
                            objectRef.element = mapEmptyMap3.get("disabled");
                            i0Var2 = mapEmptyMap2.get("disabled");
                        } else if (h(v4VarA2)) {
                            i0Var = mapEmptyMap.get("hover");
                            objectRef.element = mapEmptyMap3.get("hover");
                            i0Var2 = mapEmptyMap2.get("hover");
                        }
                        f0 f0Var111117 = f0.a;
                        if (i0Var != null) {
                            jD = i0Var.A();
                        } else {
                            jD = n3.a.d();
                        }
                        i0Var3 = i0Var2;
                        i0Var4 = (i0) objectRef.element;
                        if (i0Var4 != null) {
                            jK = i0Var4.A();
                        } else {
                            jK = i0.b.k();
                        }
                        e0 e0VarH111117 = f0Var111117.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                        float fH111117 = h.h(2);
                        if (i0Var3 != null) {
                            jD2 = i0Var3.A();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j1111110 = jA;
                        t tVarA111117 = u.a(fH111117, jD2);
                        g gVarA111117 = o0.h.a(50);
                        float f111117 = 0;
                        e eVarO111117 = p2.o(eVar4, h.h(f111117), h.h(f111117));
                        if ((i23 & 1879048192) == 536870912) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean zP111117 = z9 | mVarA.P(aVar2);
                        if ((i23 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP111117 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: fq.j
                                public final Object invoke() {
                                    return m.i(z8, aVar2, function2);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        final String str1111111 = str4;
                        final g3 g3Var1111110 = g3Var3;
                        eVar3 = eVar4;
                        j0.g((Function0) objN3, eVarO111117, z6, mVar111118, (g0) null, gVarA111117, tVarA111117, e0VarH111117, s2Var1111110, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return m.j(g3Var1111110, objectRef, str1111111, j1111110, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                        if (w.P()) {
                            w.X();
                        }
                        s2Var3 = s2Var1111110;
                        function1 = function2;
                        map4 = mapEmptyMap;
                        map5 = mapEmptyMap3;
                        str3 = str1111111;
                        j3 = j1111110;
                        z5 = z8;
                        z4 = z6;
                        map6 = mapEmptyMap2;
                        g3Var2 = g3Var3;
                    } else {
                        mVarA.n();
                        z4 = z;
                        map4 = map;
                        map5 = map3;
                        eVar3 = eVar2;
                        s2Var3 = s2Var2;
                        str3 = str2;
                        j3 = j2;
                        function1 = function0;
                        map6 = map2;
                        z5 = z2;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar1111111 = eVar3;
                        w3VarC.a(new Function2() { // from class: fq.l
                            public final Object invoke(Object obj, Object obj2) {
                                return m.k(eVar1111111, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var1111111 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar111119 = (f0.m) objN2;
                    v4VarA = p.a(mVar111119, mVarA, 6);
                    v4VarA2 = i.a(mVar111119, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var111118 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH111118 = f0Var111118.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH111118 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j1111111 = jA;
                    t tVarA111118 = u.a(fH111118, jD2);
                    g gVarA111118 = o0.h.a(50);
                    float f111118 = 0;
                    e eVarO111118 = p2.o(eVar4, h.h(f111118), h.h(f111118));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP111118 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP111118 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str1111112 = str4;
                    final g3 g3Var1111111 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO111118, z6, mVar111119, (g0) null, gVarA111118, tVarA111118, e0VarH111118, s2Var1111111, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var1111111, objectRef, str1111112, j1111111, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var1111111;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1111112;
                    j3 = j1111111;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar1111112 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar1111112, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.t(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var1111112 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar1111110 = (f0.m) objN2;
                    v4VarA = p.a(mVar1111110, mVarA, 6);
                    v4VarA2 = i.a(mVar1111110, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var111119 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH111119 = f0Var111119.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH111119 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j1111112 = jA;
                    t tVarA111119 = u.a(fH111119, jD2);
                    g gVarA111119 = o0.h.a(50);
                    float f111119 = 0;
                    e eVarO111119 = p2.o(eVar4, h.h(f111119), h.h(f111119));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP111119 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP111119 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str1111113 = str4;
                    final g3 g3Var1111112 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO111119, z6, mVar1111110, (g0) null, gVarA111119, tVarA111119, e0VarH111119, s2Var1111112, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var1111112, objectRef, str1111113, j1111112, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var1111112;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1111113;
                    j3 = j1111112;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar1111113 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar1111113, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.changed(g3Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                mVarA.H();
                s2 s2Var1111113 = s2VarC;
                if (w.P()) {
                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                f0.m mVar1111111 = (f0.m) objN2;
                v4VarA = p.a(mVar1111111, mVarA, 6);
                v4VarA2 = i.a(mVar1111111, mVarA, 6);
                i0Var = mapEmptyMap.get("default");
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get("default");
                i0Var2 = mapEmptyMap2.get("default");
                aVar2 = (a) mVarA.l(g1.j());
                if (g(v4VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(v4VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                f0 f0Var1111110 = f0.a;
                if (i0Var != null) {
                    jD = i0Var.A();
                } else {
                    jD = n3.a.d();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    jK = i0Var4.A();
                } else {
                    jK = i0.b.k();
                }
                e0 e0VarH1111110 = f0Var1111110.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                float fH1111110 = h.h(2);
                if (i0Var3 != null) {
                    jD2 = i0Var3.A();
                } else {
                    jD2 = n3.a.d();
                }
                final long j1111113 = jA;
                t tVarA1111110 = u.a(fH1111110, jD2);
                g gVarA1111110 = o0.h.a(50);
                float f1111110 = 0;
                e eVarO1111110 = p2.o(eVar4, h.h(f1111110), h.h(f1111110));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zP1111110 = z9 | mVarA.P(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP1111110 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                }
                final String str1111114 = str4;
                final g3 g3Var1111113 = g3Var3;
                eVar3 = eVar4;
                j0.g((Function0) objN3, eVarO1111110, z6, mVar1111111, (g0) null, gVarA1111110, tVarA1111110, e0VarH1111110, s2Var1111113, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.j(g3Var1111113, objectRef, str1111114, j1111113, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (w.P()) {
                    w.X();
                }
                s2Var3 = s2Var1111113;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111114;
                j3 = j1111113;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                g3Var2 = g3Var3;
            } else {
                mVarA.n();
                z4 = z;
                map4 = map;
                map5 = map3;
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                g3Var2 = g3Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar1111114 = eVar3;
                w3VarC.a(new Function2() { // from class: fq.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(eVar1111114, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 12582912;
        i15 = i3 & 256;
        if (i15 != 0) {
            if ((i & 100663296) == 0) {
                if (mVarA.P(map3)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i4 |= i16;
            }
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.t(z2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
                i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
                if (i19 != 0) {
                    i20 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.changed(g3Var)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i2 | i21;
                } else {
                    i20 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0) {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    } else {
                        if (i24 != 0) {
                            eVar4 = e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i3 & 2) != 0) {
                            s2VarC = f0.a.c();
                            i4 &= -113;
                        } else {
                            s2VarC = s2Var2;
                        }
                        if (i26 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i5 != 0) {
                            jA = v.b.a();
                        } else {
                            jA = j2;
                        }
                        if (i7 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: fq.i
                                    public final Object invoke() {
                                        return m.f();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
                        } else {
                            function2 = function0;
                        }
                        if (i11 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i13 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (i15 != 0) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap3 = map3;
                        }
                        if (i17 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if (i19 != 0) {
                            g3Var3 = null;
                        } else {
                            g3Var3 = g3Var;
                        }
                        i22 = i4;
                        z8 = z7;
                    }
                    mVarA.H();
                    s2 s2Var1111114 = s2VarC;
                    if (w.P()) {
                        w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                    }
                    objN2 = mVarA.N();
                    aVar = n1.m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    f0.m mVar1111112 = (f0.m) objN2;
                    v4VarA = p.a(mVar1111112, mVarA, 6);
                    v4VarA2 = i.a(mVar1111112, mVarA, 6);
                    i0Var = mapEmptyMap.get("default");
                    objectRef = new Ref.ObjectRef();
                    i23 = i22;
                    objectRef.element = mapEmptyMap3.get("default");
                    i0Var2 = mapEmptyMap2.get("default");
                    aVar2 = (a) mVarA.l(g1.j());
                    if (g(v4VarA)) {
                        i0Var = mapEmptyMap.get("active");
                        objectRef.element = mapEmptyMap3.get("active");
                        i0Var2 = mapEmptyMap2.get("active");
                    } else if (!z6) {
                        i0Var = mapEmptyMap.get("disabled");
                        objectRef.element = mapEmptyMap3.get("disabled");
                        i0Var2 = mapEmptyMap2.get("disabled");
                    } else if (h(v4VarA2)) {
                        i0Var = mapEmptyMap.get("hover");
                        objectRef.element = mapEmptyMap3.get("hover");
                        i0Var2 = mapEmptyMap2.get("hover");
                    }
                    f0 f0Var1111111 = f0.a;
                    if (i0Var != null) {
                        jD = i0Var.A();
                    } else {
                        jD = n3.a.d();
                    }
                    i0Var3 = i0Var2;
                    i0Var4 = (i0) objectRef.element;
                    if (i0Var4 != null) {
                        jK = i0Var4.A();
                    } else {
                        jK = i0.b.k();
                    }
                    e0 e0VarH1111111 = f0Var1111111.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                    float fH1111111 = h.h(2);
                    if (i0Var3 != null) {
                        jD2 = i0Var3.A();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j1111114 = jA;
                    t tVarA1111111 = u.a(fH1111111, jD2);
                    g gVarA1111111 = o0.h.a(50);
                    float f1111111 = 0;
                    e eVarO1111111 = p2.o(eVar4, h.h(f1111111), h.h(f1111111));
                    if ((i23 & 1879048192) == 536870912) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean zP1111111 = z9 | mVarA.P(aVar2);
                    if ((i23 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP1111111 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: fq.j
                            public final Object invoke() {
                                return m.i(z8, aVar2, function2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    final String str1111115 = str4;
                    final g3 g3Var1111114 = g3Var3;
                    eVar3 = eVar4;
                    j0.g((Function0) objN3, eVarO1111111, z6, mVar1111112, (g0) null, gVarA1111111, tVarA1111111, e0VarH1111111, s2Var1111114, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m.j(g3Var1111114, objectRef, str1111115, j1111114, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                    if (w.P()) {
                        w.X();
                    }
                    s2Var3 = s2Var1111114;
                    function1 = function2;
                    map4 = mapEmptyMap;
                    map5 = mapEmptyMap3;
                    str3 = str1111115;
                    j3 = j1111114;
                    z5 = z8;
                    z4 = z6;
                    map6 = mapEmptyMap2;
                    g3Var2 = g3Var3;
                } else {
                    mVarA.n();
                    z4 = z;
                    map4 = map;
                    map5 = map3;
                    eVar3 = eVar2;
                    s2Var3 = s2Var2;
                    str3 = str2;
                    j3 = j2;
                    function1 = function0;
                    map6 = map2;
                    z5 = z2;
                    g3Var2 = g3Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar1111115 = eVar3;
                    w3VarC.a(new Function2() { // from class: fq.l
                        public final Object invoke(Object obj, Object obj2) {
                            return m.k(eVar1111115, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.changed(g3Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                mVarA.H();
                s2 s2Var1111115 = s2VarC;
                if (w.P()) {
                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                f0.m mVar1111113 = (f0.m) objN2;
                v4VarA = p.a(mVar1111113, mVarA, 6);
                v4VarA2 = i.a(mVar1111113, mVarA, 6);
                i0Var = mapEmptyMap.get("default");
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get("default");
                i0Var2 = mapEmptyMap2.get("default");
                aVar2 = (a) mVarA.l(g1.j());
                if (g(v4VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(v4VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                f0 f0Var1111112 = f0.a;
                if (i0Var != null) {
                    jD = i0Var.A();
                } else {
                    jD = n3.a.d();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    jK = i0Var4.A();
                } else {
                    jK = i0.b.k();
                }
                e0 e0VarH1111112 = f0Var1111112.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                float fH1111112 = h.h(2);
                if (i0Var3 != null) {
                    jD2 = i0Var3.A();
                } else {
                    jD2 = n3.a.d();
                }
                final long j1111115 = jA;
                t tVarA1111112 = u.a(fH1111112, jD2);
                g gVarA1111112 = o0.h.a(50);
                float f1111112 = 0;
                e eVarO1111112 = p2.o(eVar4, h.h(f1111112), h.h(f1111112));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zP1111112 = z9 | mVarA.P(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP1111112 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                }
                final String str1111116 = str4;
                final g3 g3Var1111115 = g3Var3;
                eVar3 = eVar4;
                j0.g((Function0) objN3, eVarO1111112, z6, mVar1111113, (g0) null, gVarA1111112, tVarA1111112, e0VarH1111112, s2Var1111115, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.j(g3Var1111115, objectRef, str1111116, j1111115, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (w.P()) {
                    w.X();
                }
                s2Var3 = s2Var1111115;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111116;
                j3 = j1111115;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                g3Var2 = g3Var3;
            } else {
                mVarA.n();
                z4 = z;
                map4 = map;
                map5 = map3;
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                g3Var2 = g3Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar1111116 = eVar3;
                w3VarC.a(new Function2() { // from class: fq.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(eVar1111116, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i17 = i3 & 512;
        if (i17 != 0) {
            if ((i & 805306368) == 0) {
                if (mVarA.t(z2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i4 |= i18;
            }
            i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
            if (i19 != 0) {
                i20 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.changed(g3Var)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i2 | i21;
            } else {
                i20 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                } else {
                    if (i24 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 2) != 0) {
                        s2VarC = f0.a.c();
                        i4 &= -113;
                    } else {
                        s2VarC = s2Var2;
                    }
                    if (i26 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i5 != 0) {
                        jA = v.b.a();
                    } else {
                        jA = j2;
                    }
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: fq.i
                                public final Object invoke() {
                                    return m.f();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
                    } else {
                        function2 = function0;
                    }
                    if (i11 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i13 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (i15 != 0) {
                        mapEmptyMap3 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap3 = map3;
                    }
                    if (i17 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i19 != 0) {
                        g3Var3 = null;
                    } else {
                        g3Var3 = g3Var;
                    }
                    i22 = i4;
                    z8 = z7;
                }
                mVarA.H();
                s2 s2Var1111116 = s2VarC;
                if (w.P()) {
                    w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
                }
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                f0.m mVar1111114 = (f0.m) objN2;
                v4VarA = p.a(mVar1111114, mVarA, 6);
                v4VarA2 = i.a(mVar1111114, mVarA, 6);
                i0Var = mapEmptyMap.get("default");
                objectRef = new Ref.ObjectRef();
                i23 = i22;
                objectRef.element = mapEmptyMap3.get("default");
                i0Var2 = mapEmptyMap2.get("default");
                aVar2 = (a) mVarA.l(g1.j());
                if (g(v4VarA)) {
                    i0Var = mapEmptyMap.get("active");
                    objectRef.element = mapEmptyMap3.get("active");
                    i0Var2 = mapEmptyMap2.get("active");
                } else if (!z6) {
                    i0Var = mapEmptyMap.get("disabled");
                    objectRef.element = mapEmptyMap3.get("disabled");
                    i0Var2 = mapEmptyMap2.get("disabled");
                } else if (h(v4VarA2)) {
                    i0Var = mapEmptyMap.get("hover");
                    objectRef.element = mapEmptyMap3.get("hover");
                    i0Var2 = mapEmptyMap2.get("hover");
                }
                f0 f0Var1111113 = f0.a;
                if (i0Var != null) {
                    jD = i0Var.A();
                } else {
                    jD = n3.a.d();
                }
                i0Var3 = i0Var2;
                i0Var4 = (i0) objectRef.element;
                if (i0Var4 != null) {
                    jK = i0Var4.A();
                } else {
                    jK = i0.b.k();
                }
                e0 e0VarH1111113 = f0Var1111113.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
                float fH1111113 = h.h(2);
                if (i0Var3 != null) {
                    jD2 = i0Var3.A();
                } else {
                    jD2 = n3.a.d();
                }
                final long j1111116 = jA;
                t tVarA1111113 = u.a(fH1111113, jD2);
                g gVarA1111113 = o0.h.a(50);
                float f1111113 = 0;
                e eVarO1111113 = p2.o(eVar4, h.h(f1111113), h.h(f1111113));
                if ((i23 & 1879048192) == 536870912) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean zP1111113 = z9 | mVarA.P(aVar2);
                if ((i23 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP1111113 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: fq.j
                        public final Object invoke() {
                            return m.i(z8, aVar2, function2);
                        }
                    };
                    mVarA.G(objN3);
                }
                final String str1111117 = str4;
                final g3 g3Var1111116 = g3Var3;
                eVar3 = eVar4;
                j0.g((Function0) objN3, eVarO1111113, z6, mVar1111114, (g0) null, gVarA1111113, tVarA1111113, e0VarH1111113, s2Var1111116, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.j(g3Var1111116, objectRef, str1111117, j1111116, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
                if (w.P()) {
                    w.X();
                }
                s2Var3 = s2Var1111116;
                function1 = function2;
                map4 = mapEmptyMap;
                map5 = mapEmptyMap3;
                str3 = str1111117;
                j3 = j1111116;
                z5 = z8;
                z4 = z6;
                map6 = mapEmptyMap2;
                g3Var2 = g3Var3;
            } else {
                mVarA.n();
                z4 = z;
                map4 = map;
                map5 = map3;
                eVar3 = eVar2;
                s2Var3 = s2Var2;
                str3 = str2;
                j3 = j2;
                function1 = function0;
                map6 = map2;
                z5 = z2;
                g3Var2 = g3Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar1111117 = eVar3;
                w3VarC.a(new Function2() { // from class: fq.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(eVar1111117, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i19 = i3 & Defaults.RESPONSE_BODY_LIMIT;
        if (i19 != 0) {
            i20 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (mVarA.changed(g3Var)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i2 | i21;
        } else {
            i20 = i2;
        }
        if ((i4 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (mVarA.e(z3, i4 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i24 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i3 & 2) != 0) {
                    s2VarC = f0.a.c();
                    i4 &= -113;
                } else {
                    s2VarC = s2Var2;
                }
                if (i26 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i5 != 0) {
                    jA = v.b.a();
                } else {
                    jA = j2;
                }
                if (i7 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i9 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: fq.i
                            public final Object invoke() {
                                return m.f();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function0) objN;
                } else {
                    function2 = function0;
                }
                if (i11 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i13 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (i15 != 0) {
                    mapEmptyMap3 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap3 = map3;
                }
                if (i17 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i19 != 0) {
                    g3Var3 = null;
                } else {
                    g3Var3 = g3Var;
                }
                i22 = i4;
                z8 = z7;
            } else {
                if (i24 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i3 & 2) != 0) {
                    s2VarC = f0.a.c();
                    i4 &= -113;
                } else {
                    s2VarC = s2Var2;
                }
                if (i26 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i5 != 0) {
                    jA = v.b.a();
                } else {
                    jA = j2;
                }
                if (i7 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i9 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: fq.i
                            public final Object invoke() {
                                return m.f();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function0) objN;
                } else {
                    function2 = function0;
                }
                if (i11 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i13 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (i15 != 0) {
                    mapEmptyMap3 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap3 = map3;
                }
                if (i17 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i19 != 0) {
                    g3Var3 = null;
                } else {
                    g3Var3 = g3Var;
                }
                i22 = i4;
                z8 = z7;
            }
            mVarA.H();
            s2 s2Var1111117 = s2VarC;
            if (w.P()) {
                w.Y(448908247, i22, i20, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton (FnbBaseButton.kt:46)");
            }
            objN2 = mVarA.N();
            aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = l.a();
                mVarA.G(objN2);
            }
            f0.m mVar1111115 = (f0.m) objN2;
            v4VarA = p.a(mVar1111115, mVarA, 6);
            v4VarA2 = i.a(mVar1111115, mVarA, 6);
            i0Var = mapEmptyMap.get("default");
            objectRef = new Ref.ObjectRef();
            i23 = i22;
            objectRef.element = mapEmptyMap3.get("default");
            i0Var2 = mapEmptyMap2.get("default");
            aVar2 = (a) mVarA.l(g1.j());
            if (g(v4VarA)) {
                i0Var = mapEmptyMap.get("active");
                objectRef.element = mapEmptyMap3.get("active");
                i0Var2 = mapEmptyMap2.get("active");
            } else if (!z6) {
                i0Var = mapEmptyMap.get("disabled");
                objectRef.element = mapEmptyMap3.get("disabled");
                i0Var2 = mapEmptyMap2.get("disabled");
            } else if (h(v4VarA2)) {
                i0Var = mapEmptyMap.get("hover");
                objectRef.element = mapEmptyMap3.get("hover");
                i0Var2 = mapEmptyMap2.get("hover");
            }
            f0 f0Var1111114 = f0.a;
            if (i0Var != null) {
                jD = i0Var.A();
            } else {
                jD = n3.a.d();
            }
            i0Var3 = i0Var2;
            i0Var4 = (i0) objectRef.element;
            if (i0Var4 != null) {
                jK = i0Var4.A();
            } else {
                jK = i0.b.k();
            }
            e0 e0VarH1111114 = f0Var1111114.h(jD, jK, 0L, mVarA, f0.l << 9, 4);
            float fH1111114 = h.h(2);
            if (i0Var3 != null) {
                jD2 = i0Var3.A();
            } else {
                jD2 = n3.a.d();
            }
            final long j1111117 = jA;
            t tVarA1111114 = u.a(fH1111114, jD2);
            g gVarA1111114 = o0.h.a(50);
            float f1111114 = 0;
            e eVarO1111114 = p2.o(eVar4, h.h(f1111114), h.h(f1111114));
            if ((i23 & 1879048192) == 536870912) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean zP1111114 = z9 | mVarA.P(aVar2);
            if ((i23 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zP1111114 | z10;
            objN3 = mVarA.N();
            if (z11) {
                objN3 = new Function0() { // from class: fq.j
                    public final Object invoke() {
                        return m.i(z8, aVar2, function2);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function0() { // from class: fq.j
                    public final Object invoke() {
                        return m.i(z8, aVar2, function2);
                    }
                };
                mVarA.G(objN3);
            }
            final String str1111118 = str4;
            final g3 g3Var1111117 = g3Var3;
            eVar3 = eVar4;
            j0.g((Function0) objN3, eVarO1111114, z6, mVar1111115, (g0) null, gVarA1111114, tVarA1111114, e0VarH1111114, s2Var1111117, v1.v.e(1358231881, true, new Function3() { // from class: fq.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.j(g3Var1111117, objectRef, str1111118, j1111117, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i23 >> 6) & 896) | 805309440 | ((i23 << 21) & 234881024), 16);
            if (w.P()) {
                w.X();
            }
            s2Var3 = s2Var1111117;
            function1 = function2;
            map4 = mapEmptyMap;
            map5 = mapEmptyMap3;
            str3 = str1111118;
            j3 = j1111117;
            z5 = z8;
            z4 = z6;
            map6 = mapEmptyMap2;
            g3Var2 = g3Var3;
        } else {
            mVarA.n();
            z4 = z;
            map4 = map;
            map5 = map3;
            eVar3 = eVar2;
            s2Var3 = s2Var2;
            str3 = str2;
            j3 = j2;
            function1 = function0;
            map6 = map2;
            z5 = z2;
            g3Var2 = g3Var;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar1111118 = eVar3;
            w3VarC.a(new Function2() { // from class: fq.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(eVar1111118, s2Var3, str3, j3, z4, function1, map4, map6, map5, z5, g3Var2, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f() {
        return Unit.INSTANCE;
    }

    private static final boolean g(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final boolean h(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(boolean z, a aVar, Function0 function0) {
        if (z) {
            aVar.a(b.a.f());
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(g3 g3Var, Ref.ObjectRef objectRef, String str, long j, f3 f3Var, n1.m mVar, int i) {
        g3 g3VarC;
        Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(1358231881, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.button.FnbBaseButton.<anonymous> (FnbBaseButton.kt:94)");
            }
            float f = 1;
            e eVarA = i3.a(p2.n(e.a, h.h(0)), h.h(f), h.h(f));
            if (g3Var == null) {
                g3 g3VarJ = n3.g3.j();
                i0 i0Var = (i0) objectRef.element;
                g3VarC = g3.c(g3VarJ, i0Var != null ? i0Var.A() : i0.b.k(), 0L, (n3.e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
            } else {
                g3VarC = g3Var;
            }
            oa.l(str, eVarA, 0L, j, (z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVar, 0, 0, 65524);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(e eVar, s2 s2Var, String str, long j, boolean z, Function0 function0, Map map, Map map2, Map map3, boolean z2, g3 g3Var, int i, int i2, int i3, n1.m mVar, int i4) {
        e(eVar, s2Var, str, j, z, function0, map, map2, map3, z2, g3Var, mVar, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }
}
