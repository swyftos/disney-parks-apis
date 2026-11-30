package com.disney.wdpro.ma.orion.compose.ui.party.components;

import a0.a1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.party.MAHeaderAnimationSpec;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "Lcom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderTextStyleConfiguration;", "textStyleConfiguration", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;", "animationSpec", "", "MAPartyHeaderComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderTextStyleConfiguration;Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;Ln1/m;II)V", "PartyHeaderComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderTextStyleConfiguration;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyHeaderComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyHeaderComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,109:1\n1282#2,6:110\n1282#2,6:116\n113#3:122\n*S KotlinDebug\n*F\n+ 1 MAPartyHeaderComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderComposableKt\n*L\n47#1:110,6\n78#1:116,6\n81#1:122\n*E\n"})
public final class MAPartyHeaderComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x0162  */
    /* JADX WARN: Code duplicated, block: B:88:0x016e  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void MAPartyHeaderComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final TextWithAccessibility textWithAccessibility, @Nullable MAPartyHeaderTextStyleConfiguration mAPartyHeaderTextStyleConfiguration, @Nullable MAHeaderAnimationSpec mAHeaderAnimationSpec, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        MAPartyHeaderTextStyleConfiguration mAPartyHeaderTextStyleConfiguration2;
        MAHeaderAnimationSpec mAHeaderAnimationSpec2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final MAPartyHeaderTextStyleConfiguration defaultPartyHeaderTextStyleConfiguration;
        final MAHeaderAnimationSpec mAHeaderAnimationSpec3;
        w3 w3VarC;
        int i4;
        Object objN;
        Object obj;
        int i5;
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        n1.m mVarA = mVar.A(-1186457641);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= mVarA.P(textWithAccessibility) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                mAPartyHeaderTextStyleConfiguration2 = mAPartyHeaderTextStyleConfiguration;
                i3 |= mVarA.changed(mAPartyHeaderTextStyleConfiguration2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
                    if (mVarA.P(mAHeaderAnimationSpec2)) {
                        i5 = 2048;
                    }
                    i3 |= i5;
                } else {
                    mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
                }
                i5 = Defaults.RESPONSE_BODY_LIMIT;
                i3 |= i5;
            } else {
                mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i7 != 0) {
                        defaultPartyHeaderTextStyleConfiguration = MAPartyHeaderDefaults.INSTANCE.getDefaultPartyHeaderTextStyleConfiguration();
                    } else {
                        defaultPartyHeaderTextStyleConfiguration = mAPartyHeaderTextStyleConfiguration2;
                    }
                    if ((i2 & 8) != 0) {
                        i4 = i3 & (-7169);
                        mAHeaderAnimationSpec3 = MAHeaderAnimationSpec.None.INSTANCE;
                    } else {
                        i4 = i3;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1186457641, i4, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyHeaderComposable (MAPartyHeaderComposable.kt:36)");
                    }
                    if (Intrinsics.areEqual(mAHeaderAnimationSpec3, MAHeaderAnimationSpec.None.INSTANCE)) {
                        mVarA.s(1821585482);
                        PartyHeaderComposable(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, mVarA, i4 & 1022);
                        mVarA.q();
                    } else {
                        if (!(mAHeaderAnimationSpec3 instanceof MAHeaderAnimationSpec.Animate)) {
                            mVarA.s(-2019449648);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1821845975);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            obj = objN;
                            MAHeaderAnimationSpec.Animate animate = (MAHeaderAnimationSpec.Animate) mAHeaderAnimationSpec3;
                            a1 a1Var = new a1(Boolean.valueOf(animate.getStartVisible()));
                            a1Var.h(Boolean.valueOf(!animate.getStartVisible()));
                            mVarA.G(a1Var);
                            obj = a1Var;
                        }
                        obj = objN;
                        a1 a1Var2 = (a1) obj;
                        MAHeaderAnimationSpec.Animate animate2 = (MAHeaderAnimationSpec.Animate) mAHeaderAnimationSpec3;
                        z.d.d(a1Var2, (androidx.compose.ui.e) null, animate2.getEnter(), animate2.getExit(), (String) null, v1.v.e(732424016, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.y
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return MAPartyHeaderComposableKt.MAPartyHeaderComposable$lambda$1(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, (z.e) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                            }
                        }, mVarA, 54), mVarA, a1.d | 196608, 18);
                        mVarA.q();
                    }
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    eVar3 = eVar2;
                    i4 = i3;
                    defaultPartyHeaderTextStyleConfiguration = mAPartyHeaderTextStyleConfiguration2;
                }
                mAHeaderAnimationSpec3 = mAHeaderAnimationSpec2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1186457641, i4, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyHeaderComposable (MAPartyHeaderComposable.kt:36)");
                }
                if (Intrinsics.areEqual(mAHeaderAnimationSpec3, MAHeaderAnimationSpec.None.INSTANCE)) {
                    mVarA.s(1821585482);
                    PartyHeaderComposable(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, mVarA, i4 & 1022);
                    mVarA.q();
                } else {
                    if (!(mAHeaderAnimationSpec3 instanceof MAHeaderAnimationSpec.Animate)) {
                        mVarA.s(-2019449648);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1821845975);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        obj = objN;
                        MAHeaderAnimationSpec.Animate animate3 = (MAHeaderAnimationSpec.Animate) mAHeaderAnimationSpec3;
                        a1 a1Var3 = new a1(Boolean.valueOf(animate3.getStartVisible()));
                        a1Var3.h(Boolean.valueOf(!animate3.getStartVisible()));
                        mVarA.G(a1Var3);
                        obj = a1Var3;
                    }
                    obj = objN;
                    a1 a1Var4 = (a1) obj;
                    MAHeaderAnimationSpec.Animate animate4 = (MAHeaderAnimationSpec.Animate) mAHeaderAnimationSpec3;
                    z.d.d(a1Var4, (androidx.compose.ui.e) null, animate4.getEnter(), animate4.getExit(), (String) null, v1.v.e(732424016, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.y
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return MAPartyHeaderComposableKt.MAPartyHeaderComposable$lambda$1(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, (z.e) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                        }
                    }, mVarA, 54), mVarA, a1.d | 196608, 18);
                    mVarA.q();
                }
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                defaultPartyHeaderTextStyleConfiguration = mAPartyHeaderTextStyleConfiguration2;
                mAHeaderAnimationSpec3 = mAHeaderAnimationSpec2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.z
                    public final Object invoke(Object obj2, Object obj3) {
                        return MAPartyHeaderComposableKt.MAPartyHeaderComposable$lambda$2(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, mAHeaderAnimationSpec3, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        mAPartyHeaderTextStyleConfiguration2 = mAPartyHeaderTextStyleConfiguration;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
                if (mVarA.P(mAHeaderAnimationSpec2)) {
                    i5 = 2048;
                }
                i3 |= i5;
            } else {
                mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
            }
            i5 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i5;
        } else {
            mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    defaultPartyHeaderTextStyleConfiguration = MAPartyHeaderDefaults.INSTANCE.getDefaultPartyHeaderTextStyleConfiguration();
                } else {
                    defaultPartyHeaderTextStyleConfiguration = mAPartyHeaderTextStyleConfiguration2;
                }
                if ((i2 & 8) != 0) {
                    i4 = i3 & (-7169);
                    mAHeaderAnimationSpec3 = MAHeaderAnimationSpec.None.INSTANCE;
                } else {
                    i4 = i3;
                    mAHeaderAnimationSpec3 = mAHeaderAnimationSpec2;
                }
            } else {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i7 != 0) {
                    defaultPartyHeaderTextStyleConfiguration = MAPartyHeaderDefaults.INSTANCE.getDefaultPartyHeaderTextStyleConfiguration();
                } else {
                    defaultPartyHeaderTextStyleConfiguration = mAPartyHeaderTextStyleConfiguration2;
                }
                if ((i2 & 8) != 0) {
                    i4 = i3 & (-7169);
                    mAHeaderAnimationSpec3 = MAHeaderAnimationSpec.None.INSTANCE;
                } else {
                    i4 = i3;
                    mAHeaderAnimationSpec3 = mAHeaderAnimationSpec2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1186457641, i4, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyHeaderComposable (MAPartyHeaderComposable.kt:36)");
            }
            if (Intrinsics.areEqual(mAHeaderAnimationSpec3, MAHeaderAnimationSpec.None.INSTANCE)) {
                mVarA.s(1821585482);
                PartyHeaderComposable(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, mVarA, i4 & 1022);
                mVarA.q();
            } else {
                if (!(mAHeaderAnimationSpec3 instanceof MAHeaderAnimationSpec.Animate)) {
                    mVarA.s(-2019449648);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1821845975);
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    obj = objN;
                    MAHeaderAnimationSpec.Animate animate5 = (MAHeaderAnimationSpec.Animate) mAHeaderAnimationSpec3;
                    a1 a1Var5 = new a1(Boolean.valueOf(animate5.getStartVisible()));
                    a1Var5.h(Boolean.valueOf(!animate5.getStartVisible()));
                    mVarA.G(a1Var5);
                    obj = a1Var5;
                }
                obj = objN;
                a1 a1Var6 = (a1) obj;
                MAHeaderAnimationSpec.Animate animate6 = (MAHeaderAnimationSpec.Animate) mAHeaderAnimationSpec3;
                z.d.d(a1Var6, (androidx.compose.ui.e) null, animate6.getEnter(), animate6.getExit(), (String) null, v1.v.e(732424016, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.y
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return MAPartyHeaderComposableKt.MAPartyHeaderComposable$lambda$1(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, (z.e) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                    }
                }, mVarA, 54), mVarA, a1.d | 196608, 18);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
            defaultPartyHeaderTextStyleConfiguration = mAPartyHeaderTextStyleConfiguration2;
            mAHeaderAnimationSpec3 = mAHeaderAnimationSpec2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.z
                public final Object invoke(Object obj2, Object obj3) {
                    return MAPartyHeaderComposableKt.MAPartyHeaderComposable$lambda$2(eVar3, textWithAccessibility, defaultPartyHeaderTextStyleConfiguration, mAHeaderAnimationSpec3, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyHeaderComposable$lambda$1(androidx.compose.ui.e eVar, TextWithAccessibility textWithAccessibility, MAPartyHeaderTextStyleConfiguration mAPartyHeaderTextStyleConfiguration, z.e eVar2, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar2, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(732424016, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyHeaderComposable.<anonymous> (MAPartyHeaderComposable.kt:57)");
        }
        PartyHeaderComposable(eVar, textWithAccessibility, mAPartyHeaderTextStyleConfiguration, mVar, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAPartyHeaderComposable$lambda$2(androidx.compose.ui.e eVar, TextWithAccessibility textWithAccessibility, MAPartyHeaderTextStyleConfiguration mAPartyHeaderTextStyleConfiguration, MAHeaderAnimationSpec mAHeaderAnimationSpec, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        MAPartyHeaderComposable(eVar, textWithAccessibility, mAPartyHeaderTextStyleConfiguration, mAHeaderAnimationSpec, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PartyHeaderComposable(final androidx.compose.ui.e eVar, final TextWithAccessibility textWithAccessibility, final MAPartyHeaderTextStyleConfiguration mAPartyHeaderTextStyleConfiguration, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(649858525);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(textWithAccessibility) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(mAPartyHeaderTextStyleConfiguration) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(649858525, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.PartyHeaderComposable (MAPartyHeaderComposable.kt:72)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.h(eVar, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.w
                    public final Object invoke(Object obj) {
                        return MAPartyHeaderComposableKt.PartyHeaderComposable$lambda$0$0(textWithAccessibility, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(textWithAccessibility.getText(), p2.n(g3.u.f(eVarD, false, (Function1) objN, 1, (Object) null), x3.h.h(16)), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, mAPartyHeaderTextStyleConfiguration.getFontWeight(), mAPartyHeaderTextStyleConfiguration.getFontSize(), mAPartyHeaderTextStyleConfiguration.m316getColor0d7_KjU(), (n3.m) null, Integer.valueOf(mAPartyHeaderTextStyleConfiguration.getLineHeight()), 8, (Object) null), mVar2, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.x
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyHeaderComposableKt.PartyHeaderComposable$lambda$1(eVar, textWithAccessibility, mAPartyHeaderTextStyleConfiguration, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartyHeaderComposable$lambda$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartyHeaderComposable$lambda$1(androidx.compose.ui.e eVar, TextWithAccessibility textWithAccessibility, MAPartyHeaderTextStyleConfiguration mAPartyHeaderTextStyleConfiguration, int i, n1.m mVar, int i2) {
        PartyHeaderComposable(eVar, textWithAccessibility, mAPartyHeaderTextStyleConfiguration, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
