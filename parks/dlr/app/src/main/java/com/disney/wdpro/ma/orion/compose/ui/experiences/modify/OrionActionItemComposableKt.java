package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y1;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a~\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\f\u0010\u0018\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;", "actionItemDisplayType", "Lkotlin/Function0;", "", "onClick", "", "isEnabled", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemConfiguration;", "buttonConfiguration", "Lf0/m;", "interactionSource", "", "contentDescription", "", "debounceDelay", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "content", "OrionActionItemComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;Lkotlin/jvm/functions/Function0;ZLcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemConfiguration;Lf0/m;Ljava/lang/String;JLkotlin/jvm/functions/Function3;Ln1/m;II)V", ComposeSessionReplayConstants.CSS.STYLE, "isPressed", "Landroidx/compose/ui/graphics/i0;", "getStrokeColor", "(Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;ZZLn1/m;I)J", AnalyticsAttribute.TYPE_ATTRIBUTE, "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemColors;", "getActionItemColors", "(Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;Z)Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemColors;", "lastClickTime", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionActionItemComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,214:1\n1282#2,6:215\n1282#2,6:221\n1282#2,6:227\n1282#2,6:233\n85#3:239\n85#3:240\n117#3,2:241\n*S KotlinDebug\n*F\n+ 1 OrionActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemComposableKt\n*L\n49#1:215,6\n56#1:221,6\n57#1:227,6\n66#1:233,6\n54#1:239\n56#1:240\n56#1:241,2\n*E\n"})
public final class OrionActionItemComposableKt {
    /* JADX WARN: Code duplicated, block: B:107:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x014d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x015e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x017b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0187  */
    /* JADX WARN: Code duplicated, block: B:123:0x0191  */
    /* JADX WARN: Code duplicated, block: B:125:0x0194  */
    /* JADX WARN: Code duplicated, block: B:127:0x0197  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x0206  */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:153:0x0215  */
    /* JADX WARN: Code duplicated, block: B:158:0x0222  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0125  */
    public static final void OrionActionItemComposable(@Nullable androidx.compose.ui.e eVar, @Nullable OrionActionItemDisplayType orionActionItemDisplayType, @NotNull final Function0<Unit> function0, boolean z, @Nullable OrionActionItemConfiguration orionActionItemConfiguration, @Nullable f0.m mVar, @Nullable String str, long j, @NotNull final Function3<? super f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar2, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z2;
        OrionActionItemConfiguration orionActionItemConfiguration2;
        int i4;
        f0.m mVar3;
        int i5;
        int i6;
        final String str2;
        int i7;
        int i8;
        long j2;
        int i9;
        boolean z3;
        final OrionActionItemDisplayType orionActionItemDisplayType2;
        final String str3;
        final androidx.compose.ui.e eVar3;
        final long j3;
        final f0.m mVar4;
        final boolean z4;
        final OrionActionItemConfiguration orionActionItemConfiguration3;
        w3 w3VarC;
        OrionActionItemDisplayType orionActionItemDisplayType3;
        OrionActionItemConfiguration orionActionItemConfiguration4;
        f0.m mVar5;
        int i10;
        f0.m mVar6;
        final long j4;
        OrionActionItemConfiguration orionActionItemConfiguration5;
        OrionActionItemDisplayType orionActionItemDisplayType4;
        androidx.compose.ui.e eVar4;
        boolean z5;
        Object objN;
        Object objN2;
        n1.m.a aVar;
        final b2 b2Var;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objN3;
        androidx.compose.ui.e eVarF;
        boolean z9;
        Object objN4;
        int i11;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function3, "content");
        n1.m mVarA = mVar2.A(668721750);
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
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.w(orionActionItemDisplayType == null ? -1 : orionActionItemDisplayType.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i14 = i2 & 8;
        if (i14 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= mVarA.t(z2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    orionActionItemConfiguration2 = orionActionItemConfiguration;
                    int i15 = mVarA.changed(orionActionItemConfiguration2) ? 16384 : 8192;
                    i3 |= i15;
                } else {
                    orionActionItemConfiguration2 = orionActionItemConfiguration;
                }
                i3 |= i15;
            } else {
                orionActionItemConfiguration2 = orionActionItemConfiguration;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                i3 |= 196608;
                mVar3 = mVar;
            } else {
                mVar3 = mVar;
                if ((i & 196608) == 0) {
                    if (mVarA.changed(mVar3)) {
                        i5 = 131072;
                    } else {
                        i5 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i5;
                }
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                str2 = str;
            } else {
                str2 = str;
                if ((i & 1572864) == 0) {
                    if (mVarA.changed(str2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i8 != 0) {
                i3 |= 12582912;
                j2 = j;
            } else {
                j2 = j;
                if ((i & 12582912) == 0) {
                    if (mVarA.x(j2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 100663296) == 0) {
                if (mVarA.P(function3)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            if ((i3 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.a;
                    }
                    if (i13 != 0) {
                        orionActionItemDisplayType3 = OrionActionItemDisplayType.BLUE_STROKE;
                    } else {
                        orionActionItemDisplayType3 = orionActionItemDisplayType;
                    }
                    if (i14 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        OrionActionItemComposableDefaults orionActionItemComposableDefaults = OrionActionItemComposableDefaults.INSTANCE;
                        orionActionItemConfiguration4 = new OrionActionItemConfiguration(orionActionItemComposableDefaults.getContentPadding(), o0.h.d(orionActionItemComposableDefaults.m281getActionItemCornerRadiusD9Ej5fM()), orionActionItemComposableDefaults.m282getActionItemStrokeWidthD9Ej5fM(), null);
                        i3 &= -57345;
                    } else {
                        orionActionItemConfiguration4 = orionActionItemConfiguration2;
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVar5 = (f0.m) objN;
                    } else {
                        mVar5 = mVar3;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        j2 = 1000;
                    }
                    i10 = i3;
                    mVar6 = mVar5;
                    j4 = j2;
                    orionActionItemConfiguration5 = orionActionItemConfiguration4;
                    orionActionItemDisplayType4 = orionActionItemDisplayType3;
                    eVar4 = eVar2;
                    z5 = z2;
                } else {
                    mVarA.n();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    orionActionItemDisplayType4 = orionActionItemDisplayType;
                    eVar4 = eVar2;
                    j4 = j2;
                    z5 = z2;
                    orionActionItemConfiguration5 = orionActionItemConfiguration2;
                    i10 = i3;
                    mVar6 = mVar3;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(668721750, i10, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemComposable (OrionActionItemComposable.kt:52)");
                }
                v4 v4VarA = f0.p.a(mVar6, mVarA, (i10 >> 15) & 14);
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(0L, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                if ((29360128 & i10) == 8388608) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i10 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7;
                objN3 = mVarA.N();
                if (z8 || objN3 == aVar.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.a
                        public final Object invoke() {
                            return OrionActionItemComposableKt.OrionActionItemComposable$lambda$5$0(j4, function0, b2Var);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function0 function1 = (Function0) objN3;
                if (str2 != null) {
                    mVarA.s(1832535321);
                    if ((3670016 & i10) == 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN4 = mVarA.N();
                    if (z9 || objN4 == aVar.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.b
                            public final Object invoke(Object obj) {
                                return OrionActionItemComposableKt.OrionActionItemComposable$lambda$6$0(str2, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    eVarF = g3.u.f(eVar4, false, (Function1) objN4, 1, (Object) null);
                    mVarA.q();
                } else {
                    mVarA.s(-1603449186);
                    mVarA.q();
                    eVarF = eVar4;
                }
                OrionActionItemColors actionItemColors = getActionItemColors(orionActionItemDisplayType4, OrionActionItemComposable$lambda$1(v4VarA));
                s2 contentPadding = orionActionItemConfiguration5.getContentPadding();
                long j5 = j4;
                x1 shape = orionActionItemConfiguration5.getShape();
                int i16 = i10;
                androidx.compose.ui.e eVar5 = eVar4;
                androidx.compose.ui.e eVar6 = eVarF;
                int i17 = i16 >> 3;
                f0.m mVar7 = mVar6;
                androidx.compose.foundation.t tVar = new androidx.compose.foundation.t(orionActionItemConfiguration5.m286getStrokeWidthD9Ej5fM(), new y1(getStrokeColor(orionActionItemDisplayType4, OrionActionItemComposable$lambda$1(v4VarA), z5, mVarA, i17 & 910), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                int i18 = (i17 & 896) | 24576 | ((i16 >> 6) & 7168) | (1879048192 & (i16 << 3));
                OrionActionItemDisplayType orionActionItemDisplayType5 = orionActionItemDisplayType4;
                String str4 = str2;
                c1.j0.c(function1, eVar6, z5, mVar7, (c1.g0) null, shape, tVar, actionItemColors, contentPadding, function3, mVarA, i18, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                orionActionItemDisplayType2 = orionActionItemDisplayType5;
                z4 = z5;
                orionActionItemConfiguration3 = orionActionItemConfiguration5;
                j3 = j5;
                eVar3 = eVar5;
                mVar4 = mVar7;
            } else {
                mVarA.n();
                orionActionItemDisplayType2 = orionActionItemDisplayType;
                str3 = str2;
                eVar3 = eVar2;
                j3 = j2;
                mVar4 = mVar3;
                z4 = z2;
                orionActionItemConfiguration3 = orionActionItemConfiguration2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.c
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionActionItemComposableKt.OrionActionItemComposable$lambda$7(eVar3, orionActionItemDisplayType2, function0, z4, orionActionItemConfiguration3, mVar4, str3, j3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                orionActionItemConfiguration2 = orionActionItemConfiguration;
                if (mVarA.changed(orionActionItemConfiguration2)) {
                }
                i3 |= i15;
            } else {
                orionActionItemConfiguration2 = orionActionItemConfiguration;
            }
            i3 |= i15;
        } else {
            orionActionItemConfiguration2 = orionActionItemConfiguration;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= 196608;
            mVar3 = mVar;
        } else {
            mVar3 = mVar;
            if ((i & 196608) == 0) {
                if (mVarA.changed(mVar3)) {
                    i5 = 131072;
                } else {
                    i5 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i5;
            }
        }
        i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            str2 = str;
        } else {
            str2 = str;
            if ((i & 1572864) == 0) {
                if (mVarA.changed(str2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & Gestures.TYPE_LONG_PRESS;
        if (i8 != 0) {
            i3 |= 12582912;
            j2 = j;
        } else {
            j2 = j;
            if ((i & 12582912) == 0) {
                if (mVarA.x(j2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
        }
        if ((i & 100663296) == 0) {
            if (mVarA.P(function3)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i3 |= i11;
        }
        if ((i3 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (i13 != 0) {
                    orionActionItemDisplayType3 = OrionActionItemDisplayType.BLUE_STROKE;
                } else {
                    orionActionItemDisplayType3 = orionActionItemDisplayType;
                }
                if (i14 != 0) {
                    z2 = true;
                }
                if ((i2 & 16) != 0) {
                    OrionActionItemComposableDefaults orionActionItemComposableDefaults2 = OrionActionItemComposableDefaults.INSTANCE;
                    orionActionItemConfiguration4 = new OrionActionItemConfiguration(orionActionItemComposableDefaults2.getContentPadding(), o0.h.d(orionActionItemComposableDefaults2.m281getActionItemCornerRadiusD9Ej5fM()), orionActionItemComposableDefaults2.m282getActionItemStrokeWidthD9Ej5fM(), null);
                    i3 &= -57345;
                } else {
                    orionActionItemConfiguration4 = orionActionItemConfiguration2;
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    mVar5 = (f0.m) objN;
                } else {
                    mVar5 = mVar3;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                if (i8 != 0) {
                    j2 = 1000;
                }
                i10 = i3;
                mVar6 = mVar5;
                j4 = j2;
                orionActionItemConfiguration5 = orionActionItemConfiguration4;
                orionActionItemDisplayType4 = orionActionItemDisplayType3;
                eVar4 = eVar2;
                z5 = z2;
            } else {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (i13 != 0) {
                    orionActionItemDisplayType3 = OrionActionItemDisplayType.BLUE_STROKE;
                } else {
                    orionActionItemDisplayType3 = orionActionItemDisplayType;
                }
                if (i14 != 0) {
                    z2 = true;
                }
                if ((i2 & 16) != 0) {
                    OrionActionItemComposableDefaults orionActionItemComposableDefaults3 = OrionActionItemComposableDefaults.INSTANCE;
                    orionActionItemConfiguration4 = new OrionActionItemConfiguration(orionActionItemComposableDefaults3.getContentPadding(), o0.h.d(orionActionItemComposableDefaults3.m281getActionItemCornerRadiusD9Ej5fM()), orionActionItemComposableDefaults3.m282getActionItemStrokeWidthD9Ej5fM(), null);
                    i3 &= -57345;
                } else {
                    orionActionItemConfiguration4 = orionActionItemConfiguration2;
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    mVar5 = (f0.m) objN;
                } else {
                    mVar5 = mVar3;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                if (i8 != 0) {
                    j2 = 1000;
                }
                i10 = i3;
                mVar6 = mVar5;
                j4 = j2;
                orionActionItemConfiguration5 = orionActionItemConfiguration4;
                orionActionItemDisplayType4 = orionActionItemDisplayType3;
                eVar4 = eVar2;
                z5 = z2;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(668721750, i10, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemComposable (OrionActionItemComposable.kt:52)");
            }
            v4 v4VarA2 = f0.p.a(mVar6, mVarA, (i10 >> 15) & 14);
            objN2 = mVarA.N();
            aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = j4.i(0L, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            b2Var = (b2) objN2;
            if ((29360128 & i10) == 8388608) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((i10 & 896) == 256) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z6 | z7;
            objN3 = mVarA.N();
            if (z8) {
                objN3 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.a
                    public final Object invoke() {
                        return OrionActionItemComposableKt.OrionActionItemComposable$lambda$5$0(j4, function0, b2Var);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.a
                    public final Object invoke() {
                        return OrionActionItemComposableKt.OrionActionItemComposable$lambda$5$0(j4, function0, b2Var);
                    }
                };
                mVarA.G(objN3);
            }
            Function0 function2 = (Function0) objN3;
            if (str2 != null) {
                mVarA.s(1832535321);
                if ((3670016 & i10) == 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN4 = mVarA.N();
                if (z9) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.b
                        public final Object invoke(Object obj) {
                            return OrionActionItemComposableKt.OrionActionItemComposable$lambda$6$0(str2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.b
                        public final Object invoke(Object obj) {
                            return OrionActionItemComposableKt.OrionActionItemComposable$lambda$6$0(str2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                eVarF = g3.u.f(eVar4, false, (Function1) objN4, 1, (Object) null);
                mVarA.q();
            } else {
                mVarA.s(-1603449186);
                mVarA.q();
                eVarF = eVar4;
            }
            OrionActionItemColors actionItemColors2 = getActionItemColors(orionActionItemDisplayType4, OrionActionItemComposable$lambda$1(v4VarA2));
            s2 contentPadding2 = orionActionItemConfiguration5.getContentPadding();
            long j6 = j4;
            x1 shape2 = orionActionItemConfiguration5.getShape();
            int i19 = i10;
            androidx.compose.ui.e eVar7 = eVar4;
            androidx.compose.ui.e eVar8 = eVarF;
            int i110 = i19 >> 3;
            f0.m mVar8 = mVar6;
            androidx.compose.foundation.t tVar2 = new androidx.compose.foundation.t(orionActionItemConfiguration5.m286getStrokeWidthD9Ej5fM(), new y1(getStrokeColor(orionActionItemDisplayType4, OrionActionItemComposable$lambda$1(v4VarA2), z5, mVarA, i110 & 910), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            int i111 = (i110 & 896) | 24576 | ((i19 >> 6) & 7168) | (1879048192 & (i19 << 3));
            OrionActionItemDisplayType orionActionItemDisplayType6 = orionActionItemDisplayType4;
            String str5 = str2;
            c1.j0.c(function2, eVar8, z5, mVar8, (c1.g0) null, shape2, tVar2, actionItemColors2, contentPadding2, function3, mVarA, i111, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            str3 = str5;
            orionActionItemDisplayType2 = orionActionItemDisplayType6;
            z4 = z5;
            orionActionItemConfiguration3 = orionActionItemConfiguration5;
            j3 = j6;
            eVar3 = eVar7;
            mVar4 = mVar8;
        } else {
            mVarA.n();
            orionActionItemDisplayType2 = orionActionItemDisplayType;
            str3 = str2;
            eVar3 = eVar2;
            j3 = j2;
            mVar4 = mVar3;
            z4 = z2;
            orionActionItemConfiguration3 = orionActionItemConfiguration2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionActionItemComposableKt.OrionActionItemComposable$lambda$7(eVar3, orionActionItemDisplayType2, function0, z4, orionActionItemConfiguration3, mVar4, str3, j3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OrionActionItemComposable$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final long OrionActionItemComposable$lambda$3(b2<Long> b2Var) {
        return ((Number) b2Var.getValue()).longValue();
    }

    private static final void OrionActionItemComposable$lambda$4(b2<Long> b2Var, long j) {
        b2Var.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionActionItemComposable$lambda$5$0(long j, Function0 function0, b2 b2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - OrionActionItemComposable$lambda$3(b2Var) >= j) {
            OrionActionItemComposable$lambda$4(b2Var, jCurrentTimeMillis);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionActionItemComposable$lambda$6$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionActionItemComposable$lambda$7(androidx.compose.ui.e eVar, OrionActionItemDisplayType orionActionItemDisplayType, Function0 function0, boolean z, OrionActionItemConfiguration orionActionItemConfiguration, f0.m mVar, String str, long j, Function3 function3, int i, int i2, n1.m mVar2, int i3) {
        OrionActionItemComposable(eVar, orionActionItemDisplayType, function0, z, orionActionItemConfiguration, mVar, str, j, function3, mVar2, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final OrionActionItemColors getActionItemColors(OrionActionItemDisplayType orionActionItemDisplayType, boolean z) {
        MAHyperionColorSelectionStates backgroundColorStates = orionActionItemDisplayType.getBackgroundColorStates();
        MAHyperionColorSelectionStates contentColorStates = orionActionItemDisplayType.getContentColorStates();
        return new OrionActionItemColors(z ? backgroundColorStates.getPressed-0d7_KjU() : backgroundColorStates.getEnabled-0d7_KjU(), z ? contentColorStates.getPressed-0d7_KjU() : contentColorStates.getEnabled-0d7_KjU(), backgroundColorStates.getDisabled-0d7_KjU(), contentColorStates.getDisabled-0d7_KjU(), null);
    }

    private static final long getStrokeColor(OrionActionItemDisplayType orionActionItemDisplayType, boolean z, boolean z2, n1.m mVar, int i) {
        long j;
        if (n1.w.P()) {
            n1.w.Y(-1258610008, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.getStrokeColor (OrionActionItemComposable.kt:95)");
        }
        MAHyperionColorSelectionStates strokeColorStates = orionActionItemDisplayType.getStrokeColorStates();
        if (z) {
            j = strokeColorStates.getPressed-0d7_KjU();
        } else {
            j = z2 ? strokeColorStates.getEnabled-0d7_KjU() : strokeColorStates.getDisabled-0d7_KjU();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return j;
    }
}
