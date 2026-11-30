package com.disney.wdpro.ma.orion.compose.ui.pam.jam.components;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y1;
import androidx.compose.ui.platform.x2;
import c1.k0;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestComposeKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.util.Streams;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestComposableConfig;", "data", "", "textWithAccessibility", "orderIdentifier", "", "index", "group", "", "MAPamJamGuestCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestComposableConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ln1/m;II)V", "guest", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "maImageAsset", "(Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestComposableConfig;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "imageType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "createMAImageAsset", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPamJamGuestCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPamJamGuestCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamGuestComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,132:1\n113#2:133\n113#2:134\n113#2:135\n113#2:136\n113#2:137\n113#2:138\n113#2:145\n113#2:185\n113#2:223\n1282#3,6:139\n1282#3,6:146\n1282#3,6:224\n99#4,6:152\n106#4:233\n80#5,6:158\n87#5,3:173\n90#5,2:182\n80#5,6:192\n87#5,3:207\n90#5,2:216\n94#5:221\n94#5:232\n391#6,9:164\n400#6:184\n391#6,9:198\n400#6,3:218\n401#6,2:230\n4360#7,6:176\n4360#7,6:210\n87#8,6:186\n94#8:222\n*S KotlinDebug\n*F\n+ 1 MAPamJamGuestCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamGuestComposeKt\n*L\n58#1:133\n59#1:134\n60#1:135\n62#1:136\n63#1:137\n65#1:138\n75#1:145\n83#1:185\n93#1:223\n71#1:139,6\n78#1:146,6\n95#1:224,6\n69#1:152,6\n69#1:233\n69#1:158,6\n69#1:173,3\n69#1:182,2\n82#1:192,6\n82#1:207,3\n82#1:216,2\n82#1:221\n69#1:232\n69#1:164,9\n69#1:184\n82#1:198,9\n82#1:218,3\n69#1:230,2\n69#1:176,6\n82#1:210,6\n82#1:186,6\n82#1:222\n*E\n"})
public final class MAPamJamGuestComposeKt {
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x0151  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void MAPamJamGuestCompose(@Nullable e eVar, @NotNull final JamGuestComposableConfig jamGuestComposableConfig, @NotNull final String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        Integer num3;
        int i4;
        Integer num4;
        int i5;
        boolean z;
        m mVar2;
        final String str3;
        final e eVar3;
        final Integer num5;
        final Integer num6;
        w3 w3VarC;
        e eVar4;
        String str4;
        final Integer num7;
        final Integer num8 = 0;
        Intrinsics.checkNotNullParameter(jamGuestComposableConfig, "data");
        Intrinsics.checkNotNullParameter(str, "textWithAccessibility");
        m mVarA = mVar.A(17052980);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(jamGuestComposableConfig) : mVarA.P(jamGuestComposableConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                num3 = num;
                i3 |= mVarA.changed(num3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    num4 = num2;
                    if (mVarA.changed(num4)) {
                        i5 = 131072;
                    } else {
                        i5 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i5;
                }
                if ((73875 & i3) != 73874) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i7 != 0) {
                        num7 = num8;
                    } else {
                        num7 = num3;
                    }
                    num8 = i4 == 0 ? num4 : 0;
                    if (w.P()) {
                        w.Y(17052980, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestCompose (MAPamJamGuestCompose.kt:51)");
                    }
                    float f = 16;
                    String str5 = str4;
                    Integer num9 = num7;
                    mVar2 = mVarA;
                    k0.a(p2.r(h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), x3.h.h(f), 2, (Object) null), o0.h.d(x3.h.h(3)), 0L, 0L, new t(x3.h.h(1), new y1(MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), x3.h.h(0), v.e(-1348529743, true, new Function2() { // from class: yz.d
                        public final Object invoke(Object obj, Object obj2) {
                            return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0(num8, num7, str, jamGuestComposableConfig, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVar2, 1769472, 12);
                    if (w.P()) {
                        w.X();
                    }
                    str3 = str5;
                    num5 = num9;
                    num6 = num8;
                    eVar3 = eVar4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    str3 = str2;
                    eVar3 = eVar2;
                    num5 = num3;
                    num6 = num4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: yz.e
                        public final Object invoke(Object obj, Object obj2) {
                            return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$1(eVar3, jamGuestComposableConfig, str, str3, num5, num6, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            num4 = num2;
            if ((73875 & i3) != 73874) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i7 != 0) {
                    num7 = num8;
                } else {
                    num7 = num3;
                }
                if (i4 == 0) {
                }
                if (w.P()) {
                    w.Y(17052980, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestCompose (MAPamJamGuestCompose.kt:51)");
                }
                float f2 = 16;
                String str6 = str4;
                Integer num10 = num7;
                mVar2 = mVarA;
                k0.a(p2.r(h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f2), 0.0f, x3.h.h(f2), x3.h.h(f2), 2, (Object) null), o0.h.d(x3.h.h(3)), 0L, 0L, new t(x3.h.h(1), new y1(MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), x3.h.h(0), v.e(-1348529743, true, new Function2() { // from class: yz.d
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0(num8, num7, str, jamGuestComposableConfig, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVar2, 1769472, 12);
                if (w.P()) {
                    w.X();
                }
                str3 = str6;
                num5 = num10;
                num6 = num8;
                eVar3 = eVar4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str3 = str2;
                eVar3 = eVar2;
                num5 = num3;
                num6 = num4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: yz.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$1(eVar3, jamGuestComposableConfig, str, str3, num5, num6, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        num3 = num;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                num4 = num2;
                if (mVarA.changed(num4)) {
                    i5 = 131072;
                } else {
                    i5 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i5;
            }
            if ((73875 & i3) != 73874) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i7 != 0) {
                    num7 = num8;
                } else {
                    num7 = num3;
                }
                if (i4 == 0) {
                }
                if (w.P()) {
                    w.Y(17052980, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestCompose (MAPamJamGuestCompose.kt:51)");
                }
                float f3 = 16;
                String str7 = str4;
                Integer num11 = num7;
                mVar2 = mVarA;
                k0.a(p2.r(h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f3), 0.0f, x3.h.h(f3), x3.h.h(f3), 2, (Object) null), o0.h.d(x3.h.h(3)), 0L, 0L, new t(x3.h.h(1), new y1(MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), x3.h.h(0), v.e(-1348529743, true, new Function2() { // from class: yz.d
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0(num8, num7, str, jamGuestComposableConfig, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVar2, 1769472, 12);
                if (w.P()) {
                    w.X();
                }
                str3 = str7;
                num5 = num11;
                num6 = num8;
                eVar3 = eVar4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str3 = str2;
                eVar3 = eVar2;
                num5 = num3;
                num6 = num4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: yz.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$1(eVar3, jamGuestComposableConfig, str, str3, num5, num6, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        num4 = num2;
        if ((73875 & i3) != 73874) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i6 != 0) {
                eVar4 = e.a;
            } else {
                eVar4 = eVar2;
            }
            if ((i2 & 8) != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i7 != 0) {
                num7 = num8;
            } else {
                num7 = num3;
            }
            if (i4 == 0) {
            }
            if (w.P()) {
                w.Y(17052980, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestCompose (MAPamJamGuestCompose.kt:51)");
            }
            float f4 = 16;
            String str8 = str4;
            Integer num12 = num7;
            mVar2 = mVarA;
            k0.a(p2.r(h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f4), 0.0f, x3.h.h(f4), x3.h.h(f4), 2, (Object) null), o0.h.d(x3.h.h(3)), 0L, 0L, new t(x3.h.h(1), new y1(MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), x3.h.h(0), v.e(-1348529743, true, new Function2() { // from class: yz.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0(num8, num7, str, jamGuestComposableConfig, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVar2, 1769472, 12);
            if (w.P()) {
                w.X();
            }
            str3 = str8;
            num5 = num12;
            num6 = num8;
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str3 = str2;
            eVar3 = eVar2;
            num5 = num3;
            num6 = num4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: yz.e
                public final Object invoke(Object obj, Object obj2) {
                    return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$1(eVar3, jamGuestComposableConfig, str, str3, num5, num6, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestCompose$lambda$0(Integer num, Integer num2, final String str, JamGuestComposableConfig jamGuestComposableConfig, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1348529743, i, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestCompose.<anonymous> (MAPamJamGuestCompose.kt:68)");
            }
            e.a aVar = e.a;
            Object objN = mVar.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: yz.a
                    public final Object invoke(Object obj) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0$0$0((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            float f = 16;
            e eVarH = i3.h(h.d(p2.n(x2.a(u.f(aVar, false, (Function1) objN, 1, (Object) null), "bwgs_group-" + num + "-guest_card_id-" + num2), x3.h.h(f)), i0.b.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            Object objN2 = mVar.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: yz.b
                    public final Object invoke(Object obj) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0$1$0((g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            e eVarE = u.e(eVarH, true, (Function1) objN2);
            b2.e.a aVar3 = b2.e.a;
            b2.e.c cVarI = aVar3.i();
            j jVar = j.a;
            d0 d0VarB = c3.b(jVar.j(), cVarI, mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            e eVarE2 = c.e(mVar, eVarE);
            g.a aVar4 = g.k0;
            Function0 function0A = aVar4.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar4.e());
            z4.b(mVarA, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            g3 g3Var = g3.a;
            e eVarR = i3.r(aVar, x3.h.h(54));
            d0 d0VarA = c0.a(jVar.e(), aVar3.g(), mVar, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            e eVarE3 = c.e(mVar, eVarR);
            Function0 function0A2 = aVar4.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA, aVar4.e());
            z4.b(mVarA2, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE3, aVar4.f());
            MAAssetComposableKt.MAAssetComposable(androidx.compose.foundation.layout.g0.a.b(aVar, aVar3.g()), maImageAsset(jamGuestComposableConfig), (String) null, (x2.h) null, mVar, 0, 12);
            mVar.i();
            l3.a(i3.w(aVar, x3.h.h(f)), mVar, 6);
            boolean zChanged = mVar.changed(str);
            Object objN3 = mVar.N();
            if (zChanged || objN3 == aVar2.a()) {
                objN3 = new Function1() { // from class: yz.c
                    public final Object invoke(Object obj) {
                        return MAPamJamGuestComposeKt.MAPamJamGuestCompose$lambda$0$2$1$0(str, (g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            oa.l(jamGuestComposableConfig.getGuestName().getText(), u.f(aVar, false, (Function1) objN3, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar, 0, 0, 65532);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestCompose$lambda$0$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.e0.a(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestCompose$lambda$0$1$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestCompose$lambda$0$2$1$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestCompose$lambda$1(e eVar, JamGuestComposableConfig jamGuestComposableConfig, String str, String str2, Integer num, Integer num2, int i, int i2, m mVar, int i3) {
        MAPamJamGuestCompose(eVar, jamGuestComposableConfig, str, str2, num, num2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final MAAssetType.MAImageAsset createMAImageAsset(MAImageAssetType.MAImageUrl mAImageUrl) {
        String url = mAImageUrl.getUrl();
        Integer placeholderResId = mAImageUrl.getPlaceholderResId();
        Float sizeInDp = mAImageUrl.getSizeInDp();
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(url, placeholderResId, Float.valueOf(sizeInDp != null ? sizeInDp.floatValue() : 54.0f), (MADrawableSpec) null), MAImageCropStrategy.CIRCULAR);
    }

    private static final MAAssetType maImageAsset(JamGuestComposableConfig jamGuestComposableConfig) {
        MAAssetType.MAImageAsset imageAssetType = jamGuestComposableConfig.getImageAssetType();
        if (!(imageAssetType instanceof MAAssetType.MAImageAsset)) {
            return jamGuestComposableConfig.getImageAssetType();
        }
        MAImageAssetType.MAImageUrl imageType = imageAssetType.getImageType();
        return imageType instanceof MAImageAssetType.MAImageUrl ? createMAImageAsset(imageType) : jamGuestComposableConfig.getImageAssetType();
    }
}
