package k1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.draw.b;
import androidx.compose.ui.graphics.v1;
import b3.h;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import g1.af;
import g1.k7;
import g1.u7;
import g2.g;
import g3.i0;
import g3.u2;
import g3.z2;
import i2.C0108v;
import java.util.logging.Level;
import java.util.logging.Logger;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.e;
import o0.i3;
import pk0.k;
import r3.j;
import r3.q;
import r3.s;
import r3.u;
import s1.v;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001aE\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010 \u001a\u00020\b*\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\"\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010 ¨\u0006,²\u0006\u000e\u0010*\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"", "name", "Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "roleType", "", "isVisible", "Lu3/h;", "size", "Lg3/z2;", "textStyle", "Landroidx/compose/ui/graphics/i0;", "foregroundColor", "backgroundColor", "useHumanAgentAvatar", "", "D", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;ZFLg3/z2;JJZLandroidx/compose/runtime/Composer;II)V", "G", "(FLandroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "container", "w", "(FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "z", "(FJJLandroidx/compose/runtime/Composer;II)V", "B", "m", "(Ljava/lang/String;FLg3/z2;JJZLandroidx/compose/runtime/Composer;II)V", "o", "(Ljava/lang/String;FLg3/z2;JJLandroidx/compose/runtime/Composer;II)V", "", "scaleFactor", "J", "(Lg3/z2;F)Lg3/z2;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Lu3/v;", "b", "MIN_FONT_SIZE", "scaledTextStyle", "readyToDraw", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParticipantAvatar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParticipantAvatar.kt\ncom/salesforce/android/smi/ui/internal/common/component/ParticipantAvatarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,288:1\n1282#2,6:289\n1282#2,6:372\n1282#2,6:378\n1282#2,6:384\n1282#2,6:390\n70#3:295\n67#3,9:296\n77#3:335\n70#3:336\n68#3,8:337\n77#3:399\n80#4,6:305\n87#4,3:320\n90#4,2:329\n94#4:334\n80#4,6:345\n87#4,3:360\n90#4,2:369\n94#4:398\n391#5,9:311\n400#5,3:331\n391#5,9:351\n400#5:371\n401#5,2:396\n4360#6,6:323\n4360#6,6:363\n147#7,2:400\n187#7,2:408\n85#8:402\n117#8,2:403\n85#8:405\n117#8,2:406\n*S KotlinDebug\n*F\n+ 1 ParticipantAvatar.kt\ncom/salesforce/android/smi/ui/internal/common/component/ParticipantAvatarKt\n*L\n90#1:289,6\n170#1:372,6\n171#1:378,6\n176#1:384,6\n188#1:390,6\n87#1:295\n87#1:296,9\n87#1:335\n163#1:336\n163#1:337,8\n163#1:399\n87#1:305,6\n87#1:320,3\n87#1:329,2\n87#1:334\n163#1:345,6\n163#1:360,3\n163#1:369,2\n163#1:398\n87#1:311,9\n87#1:331,3\n163#1:351,9\n163#1:371\n163#1:396,2\n87#1:323,6\n163#1:363,6\n205#1:400,2\n189#1:408,2\n170#1:402\n170#1:403,2\n171#1:405\n171#1:406,2\n*E\n"})
public final class q1 {
    private static final Logger a = Logger.getLogger("ParticipantAvatar");
    private static final long b = w.f(4);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ParticipantRoleType.values().length];
            try {
                iArr[ParticipantRoleType.Agent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParticipantRoleType.Chatbot.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ParticipantRoleType.EndUser.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(float f, long j, long j2, int i, int i2, Composer composer, int i3) {
        z(f, j, j2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void B(final float f, long j, long j2, Composer composer, final int i, final int i2) {
        int i3;
        long avatarForeground;
        long avatarBackground;
        final long j3;
        final long j4;
        Composer composerD = composer.D(-525639670);
        if ((i & 6) == 0) {
            i3 = (composerD.x(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                avatarForeground = j;
                int i4 = composerD.A(avatarForeground) ? 32 : 16;
                i3 |= i4;
            } else {
                avatarForeground = j;
            }
            i3 |= i4;
        } else {
            avatarForeground = j;
        }
        if ((i & 384) == 0) {
            avatarBackground = j2;
            i3 |= ((i2 & 4) == 0 && composerD.A(avatarBackground)) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            avatarBackground = j2;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 2) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i3 &= -897;
                }
            } else {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(-525639670, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.EndUserAvatar (ParticipantAvatar.kt:118)");
            }
            u7 u7Var = u7.a;
            int i5 = u7.b;
            long j5 = avatarBackground;
            k7.d(k.k(u7Var, composerD, i5).L(composerD, 0), h.a(kj0.h.D0, composerD, 0), o2.n(androidx.compose.foundation.h.c(g3.r(Modifier.a, f), avatarBackground, n0.h.g()), pk0.a.c.a.f()), C0108v.b(avatarForeground, k.k(u7Var, composerD, i5).L(composerD, 0)), composerD, 0, 0);
            if (d.P()) {
                d.X();
            }
            j3 = avatarForeground;
            j4 = j5;
        } else {
            composerD.r();
            j3 = avatarForeground;
            j4 = avatarBackground;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.k1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.C(f, j3, j4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(float f, long j, long j2, int i, int i2, Composer composer, int i3) {
        B(f, j, j2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x0147  */
    /* JADX WARN: Code duplicated, block: B:107:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0153  */
    /* JADX WARN: Code duplicated, block: B:111:0x019d  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:127:0x020c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0211  */
    /* JADX WARN: Code duplicated, block: B:132:0x0225  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0110  */
    public static final void D(final String str, final ParticipantRoleType participantRoleType, boolean z, float f, z2 z2Var, long j, long j2, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        float f2;
        int i5;
        z2 z2Var2;
        long avatarForeground;
        long avatarBackground;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        final boolean z4;
        final boolean z5;
        final float fC;
        final z2 z2Var3;
        final long j3;
        final long j4;
        d3 d3VarF;
        boolean z6;
        z2 z2VarC;
        int i10;
        int i11;
        final boolean z7;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(participantRoleType, "roleType");
        Composer composerD = composer.D(-1435078353);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.z(participantRoleType.ordinal()) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                i3 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f2 = f;
                    if (composerD.x(f2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        z2Var2 = z2Var;
                        int i15 = composerD.changed(z2Var2) ? 16384 : 8192;
                        i3 |= i15;
                    } else {
                        z2Var2 = z2Var;
                    }
                    i3 |= i15;
                } else {
                    z2Var2 = z2Var;
                }
                if ((196608 & i) == 0) {
                    avatarForeground = j;
                    if ((i2 & 32) == 0 || !composerD.A(avatarForeground)) {
                        i13 = 65536;
                    } else {
                        i13 = 131072;
                    }
                    i3 |= i13;
                } else {
                    avatarForeground = j;
                }
                if ((1572864 & i) == 0) {
                    avatarBackground = j2;
                    i6 = 32;
                    if ((i2 & 64) == 0 || !composerD.A(avatarBackground)) {
                        i12 = 524288;
                    } else {
                        i12 = 1048576;
                    }
                    i3 |= i12;
                } else {
                    avatarBackground = j2;
                    i6 = 32;
                }
                i7 = i2 & 128;
                if (i7 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerD.w(z2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i3 |= i8;
                }
                i9 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i9 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i14 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i4 != 0) {
                            fC = pk0.a.b.a.c();
                        } else {
                            fC = f2;
                        }
                        if ((i2 & 16) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                            i10 = i9 & (-57345);
                        } else {
                            z2VarC = z2Var2;
                            i10 = i9;
                        }
                        if ((i2 & 32) != 0) {
                            avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                            i10 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                            i10 = (-3670017) & i10;
                        }
                        long j5 = avatarBackground;
                        z2Var3 = z2VarC;
                        j4 = avatarForeground;
                        i11 = i10;
                        j3 = j5;
                        if (i7 != 0) {
                            z7 = z6;
                            z5 = false;
                        } else {
                            z5 = z2;
                            z7 = z6;
                        }
                    } else {
                        composerD.r();
                        int i16 = (i2 & 16) != 0 ? i9 & (-57345) : i9;
                        if ((i2 & 32) != 0) {
                            i16 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            i16 &= -3670017;
                        }
                        z7 = z;
                        z5 = z2;
                        fC = f2;
                        long j6 = avatarForeground;
                        i11 = i16;
                        long j7 = avatarBackground;
                        z2Var3 = z2Var2;
                        j3 = j7;
                        j4 = j6;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
                    }
                    w(fC, v.e(585009171, true, new Function2() { // from class: nj0.e1
                        public final Object invoke(Object obj, Object obj2) {
                            return q1.E(z7, participantRoleType, str, fC, z2Var3, j4, j3, z5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, ((i11 >> 9) & 14) | 48);
                    if (d.P()) {
                        d.X();
                    }
                    z4 = z7;
                } else {
                    composerD.r();
                    z4 = z;
                    z5 = z2;
                    fC = f2;
                    long j8 = avatarBackground;
                    z2Var3 = z2Var2;
                    j3 = j8;
                    j4 = avatarForeground;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.h1
                        public final Object invoke(Object obj, Object obj2) {
                            return q1.F(str, participantRoleType, z4, fC, z2Var3, j4, j3, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    z2Var2 = z2Var;
                    if (composerD.changed(z2Var2)) {
                    }
                    i3 |= i15;
                } else {
                    z2Var2 = z2Var;
                }
                i3 |= i15;
            } else {
                z2Var2 = z2Var;
            }
            if ((196608 & i) == 0) {
                avatarForeground = j;
                if ((i2 & 32) == 0) {
                    i13 = 65536;
                } else {
                    i13 = 65536;
                }
                i3 |= i13;
            } else {
                avatarForeground = j;
            }
            if ((1572864 & i) == 0) {
                avatarBackground = j2;
                i6 = 32;
                if ((i2 & 64) == 0) {
                    i12 = 524288;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                avatarBackground = j2;
                i6 = 32;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.w(z2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i3 |= i8;
            }
            i9 = i3;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i9 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i4 != 0) {
                        fC = pk0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        z2VarC = z2Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j9 = avatarBackground;
                    z2Var3 = z2VarC;
                    j4 = avatarForeground;
                    i11 = i10;
                    j3 = j9;
                    if (i7 != 0) {
                        z7 = z6;
                        z5 = false;
                    } else {
                        z5 = z2;
                        z7 = z6;
                    }
                } else {
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i4 != 0) {
                        fC = pk0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        z2VarC = z2Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j10 = avatarBackground;
                    z2Var3 = z2VarC;
                    j4 = avatarForeground;
                    i11 = i10;
                    j3 = j10;
                    if (i7 != 0) {
                        z7 = z6;
                        z5 = false;
                    } else {
                        z5 = z2;
                        z7 = z6;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
                }
                w(fC, v.e(585009171, true, new Function2() { // from class: nj0.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.E(z7, participantRoleType, str, fC, z2Var3, j4, j3, z5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, ((i11 >> 9) & 14) | 48);
                if (d.P()) {
                    d.X();
                }
                z4 = z7;
            } else {
                composerD.r();
                z4 = z;
                z5 = z2;
                fC = f2;
                long j11 = avatarBackground;
                z2Var3 = z2Var2;
                j3 = j11;
                j4 = avatarForeground;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.h1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.F(str, participantRoleType, z4, fC, z2Var3, j4, j3, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                if (composerD.x(f2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    z2Var2 = z2Var;
                    if (composerD.changed(z2Var2)) {
                    }
                    i3 |= i15;
                } else {
                    z2Var2 = z2Var;
                }
                i3 |= i15;
            } else {
                z2Var2 = z2Var;
            }
            if ((196608 & i) == 0) {
                avatarForeground = j;
                if ((i2 & 32) == 0) {
                    i13 = 65536;
                } else {
                    i13 = 65536;
                }
                i3 |= i13;
            } else {
                avatarForeground = j;
            }
            if ((1572864 & i) == 0) {
                avatarBackground = j2;
                i6 = 32;
                if ((i2 & 64) == 0) {
                    i12 = 524288;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                avatarBackground = j2;
                i6 = 32;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.w(z2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i3 |= i8;
            }
            i9 = i3;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i9 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i4 != 0) {
                        fC = pk0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        z2VarC = z2Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j12 = avatarBackground;
                    z2Var3 = z2VarC;
                    j4 = avatarForeground;
                    i11 = i10;
                    j3 = j12;
                    if (i7 != 0) {
                        z7 = z6;
                        z5 = false;
                    } else {
                        z5 = z2;
                        z7 = z6;
                    }
                } else {
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i4 != 0) {
                        fC = pk0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        z2VarC = z2Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j13 = avatarBackground;
                    z2Var3 = z2VarC;
                    j4 = avatarForeground;
                    i11 = i10;
                    j3 = j13;
                    if (i7 != 0) {
                        z7 = z6;
                        z5 = false;
                    } else {
                        z5 = z2;
                        z7 = z6;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
                }
                w(fC, v.e(585009171, true, new Function2() { // from class: nj0.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.E(z7, participantRoleType, str, fC, z2Var3, j4, j3, z5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, ((i11 >> 9) & 14) | 48);
                if (d.P()) {
                    d.X();
                }
                z4 = z7;
            } else {
                composerD.r();
                z4 = z;
                z5 = z2;
                fC = f2;
                long j14 = avatarBackground;
                z2Var3 = z2Var2;
                j3 = j14;
                j4 = avatarForeground;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.h1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.F(str, participantRoleType, z4, fC, z2Var3, j4, j3, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                z2Var2 = z2Var;
                if (composerD.changed(z2Var2)) {
                }
                i3 |= i15;
            } else {
                z2Var2 = z2Var;
            }
            i3 |= i15;
        } else {
            z2Var2 = z2Var;
        }
        if ((196608 & i) == 0) {
            avatarForeground = j;
            if ((i2 & 32) == 0) {
                i13 = 65536;
            } else {
                i13 = 65536;
            }
            i3 |= i13;
        } else {
            avatarForeground = j;
        }
        if ((1572864 & i) == 0) {
            avatarBackground = j2;
            i6 = 32;
            if ((i2 & 64) == 0) {
                i12 = 524288;
            } else {
                i12 = 524288;
            }
            i3 |= i12;
        } else {
            avatarBackground = j2;
            i6 = 32;
        }
        i7 = i2 & 128;
        if (i7 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerD.w(z2)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i3 |= i8;
        }
        i9 = i3;
        if ((i3 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i9 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i4 != 0) {
                    fC = pk0.a.b.a.c();
                } else {
                    fC = f2;
                }
                if ((i2 & 16) != 0) {
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                    i10 = i9 & (-57345);
                } else {
                    z2VarC = z2Var2;
                    i10 = i9;
                }
                if ((i2 & 32) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i10 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i10 = (-3670017) & i10;
                }
                long j15 = avatarBackground;
                z2Var3 = z2VarC;
                j4 = avatarForeground;
                i11 = i10;
                j3 = j15;
                if (i7 != 0) {
                    z7 = z6;
                    z5 = false;
                } else {
                    z5 = z2;
                    z7 = z6;
                }
            } else {
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i4 != 0) {
                    fC = pk0.a.b.a.c();
                } else {
                    fC = f2;
                }
                if ((i2 & 16) != 0) {
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).s(), 0L, w.f(i6), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                    i10 = i9 & (-57345);
                } else {
                    z2VarC = z2Var2;
                    i10 = i9;
                }
                if ((i2 & 32) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i10 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i10 = (-3670017) & i10;
                }
                long j16 = avatarBackground;
                z2Var3 = z2VarC;
                j4 = avatarForeground;
                i11 = i10;
                j3 = j16;
                if (i7 != 0) {
                    z7 = z6;
                    z5 = false;
                } else {
                    z5 = z2;
                    z7 = z6;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
            }
            w(fC, v.e(585009171, true, new Function2() { // from class: nj0.e1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.E(z7, participantRoleType, str, fC, z2Var3, j4, j3, z5, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i11 >> 9) & 14) | 48);
            if (d.P()) {
                d.X();
            }
            z4 = z7;
        } else {
            composerD.r();
            z4 = z;
            z5 = z2;
            fC = f2;
            long j17 = avatarBackground;
            z2Var3 = z2Var2;
            j3 = j17;
            j4 = avatarForeground;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.h1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.F(str, participantRoleType, z4, fC, z2Var3, j4, j3, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(boolean z, ParticipantRoleType participantRoleType, String str, float f, z2 z2Var, long j, long j2, boolean z2, Composer composer, int i) {
        Composer composer2 = composer;
        if (composer2.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(585009171, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar.<anonymous> (ParticipantAvatar.kt:54)");
            }
            if (z) {
                composer2.v(-969020275);
                int i2 = a.a[participantRoleType.ordinal()];
                if (i2 == 1) {
                    composer2.v(-446899092);
                    m(str, f, z2Var, j, j2, z2, composer2, 0, 0);
                    composer2 = composer2;
                    composer2.t();
                } else if (i2 == 2) {
                    composer2.v(-446894744);
                    z(f, j, j2, composer2, 0, 0);
                    composer2.t();
                } else if (i2 != 3) {
                    composer2.v(-446888980);
                    m(str, f, z2Var, j, j2, z2, composer2, 0, 0);
                    composer2 = composer2;
                    composer2.t();
                } else {
                    composer2.v(-446891512);
                    B(f, j, j2, composer2, 0, 0);
                    composer2.t();
                }
            } else {
                composer2.v(-971572753);
            }
            composer2.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(String str, ParticipantRoleType participantRoleType, boolean z, float f, z2 z2Var, long j, long j2, boolean z2, int i, int i2, Composer composer, int i3) {
        D(str, participantRoleType, z, f, z2Var, j, j2, z2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void G(final float f, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerD = composer.D(-1197404390);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.x(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (composerD.g((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                f = pk0.a.b.a.c();
            }
            if (d.P()) {
                d.Y(-1197404390, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantMoreAvatar (ParticipantAvatar.kt:66)");
            }
            w(f, v.e(493075894, true, new Function2() { // from class: nj0.i1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.H(f, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, (i3 & 14) | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.j1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.I(f, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(float f, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(493075894, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantMoreAvatar.<anonymous> (ParticipantAvatar.kt:68)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(k.k(u7Var, composer, i2).a(composer, 0), h.a(kj0.h.D0, composer, 0), o2.n(androidx.compose.foundation.h.c(g3.r(Modifier.a, f), k.j(u7Var, composer, i2).getChatFeed().getAvatarBackground(), n0.h.g()), pk0.a.c.a.e()), C0108v.b(k.j(u7Var, composer, i2).getChatFeed().getAvatarForeground(), k.k(u7Var, composer, i2).a(composer, 0)), composer, 0, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(float f, int i, int i2, Composer composer, int i3) {
        G(f, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final z2 J(z2 z2Var, float f) {
        long jL = z2Var.l();
        w.b(jL);
        long jH = w.h(u3.v.f(jL), u3.v.h(jL) * f);
        long jS = z2Var.s();
        w.b(jS);
        return z2.c(z2Var, 0L, jH, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (r3.k) null, (v1) null, (g) null, j.b.a(), 0, w.h(u3.v.f(jS), u3.v.h(jS) * f), (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16613373, (Object) null);
    }

    static /* synthetic */ z2 K(z2 z2Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.85f;
        }
        return J(z2Var, f);
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6 A[PHI: r2 r3 r5
  0x00c6: PHI (r2v19 int) = (r2v12 int), (r2v20 int), (r2v21 int) binds: [B:82:0x00f7, B:72:0x00c3, B:73:0x00c5] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r3v16 long) = (r3v7 long), (r3v4 long), (r3v4 long) binds: [B:82:0x00f7, B:72:0x00c3, B:73:0x00c5] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r5v15 long) = (r5v3 long), (r5v2 long), (r5v2 long) binds: [B:82:0x00f7, B:72:0x00c3, B:73:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0106  */
    /* JADX WARN: Code duplicated, block: B:88:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x0185  */
    private static final void m(final String str, final float f, final z2 z2Var, long j, long j2, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        long avatarForeground;
        long avatarBackground;
        boolean z2;
        boolean z3;
        final boolean z4;
        final long j3;
        final long j4;
        d3 d3VarF;
        long j5;
        boolean z5;
        int i4;
        long j6;
        long j7;
        Composer composerD = composer.D(-1941181334);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(z2Var) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                avatarForeground = j;
                int i5 = composerD.A(avatarForeground) ? 2048 : 1024;
                i3 |= i5;
            } else {
                avatarForeground = j;
            }
            i3 |= i5;
        } else {
            avatarForeground = j;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                avatarBackground = j2;
                int i6 = composerD.A(avatarBackground) ? 16384 : 8192;
                i3 |= i6;
            } else {
                avatarBackground = j2;
            }
            i3 |= i6;
        } else {
            avatarBackground = j2;
        }
        int i7 = i2 & 32;
        if (i7 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if ((i2 & 8) != 0) {
                        avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                        i3 &= -57345;
                    }
                    if (i7 != 0) {
                        j5 = avatarForeground;
                        z5 = false;
                    }
                    i4 = i3;
                    j6 = avatarBackground;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1941181334, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentAvatar (ParticipantAvatar.kt:139)");
                    }
                    if (z5) {
                        composerD.v(2001845568);
                        u7 u7Var = u7.a;
                        int i8 = u7.b;
                        j7 = j6;
                        k7.d(k.k(u7Var, composerD, i8).b(composerD, 0), h.a(kj0.h.z0, composerD, 0), androidx.compose.foundation.h.c(g3.r(Modifier.a, f), j6, n0.h.g()), C0108v.b(j5, k.k(u7Var, composerD, i8).b(composerD, 0)), composerD, 0, 0);
                        composerD.t();
                        avatarForeground = j5;
                    } else {
                        j7 = j6;
                        composerD.v(2002221474);
                        avatarForeground = j5;
                        o(str, f, z2Var, avatarForeground, j7, composerD, i4 & 65534, 0);
                        composerD.t();
                    }
                    if (d.P()) {
                        d.X();
                    }
                    z4 = z5;
                    j3 = j7;
                } else {
                    composerD.r();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                }
                j5 = avatarForeground;
                z5 = z2;
                i4 = i3;
                j6 = avatarBackground;
                composerD.J();
                if (d.P()) {
                    d.Y(-1941181334, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentAvatar (ParticipantAvatar.kt:139)");
                }
                if (z5) {
                    composerD.v(2001845568);
                    u7 u7Var2 = u7.a;
                    int i9 = u7.b;
                    j7 = j6;
                    k7.d(k.k(u7Var2, composerD, i9).b(composerD, 0), h.a(kj0.h.z0, composerD, 0), androidx.compose.foundation.h.c(g3.r(Modifier.a, f), j6, n0.h.g()), C0108v.b(j5, k.k(u7Var2, composerD, i9).b(composerD, 0)), composerD, 0, 0);
                    composerD.t();
                    avatarForeground = j5;
                } else {
                    j7 = j6;
                    composerD.v(2002221474);
                    avatarForeground = j5;
                    o(str, f, z2Var, avatarForeground, j7, composerD, i4 & 65534, 0);
                    composerD.t();
                }
                if (d.P()) {
                    d.X();
                }
                z4 = z5;
                j3 = j7;
            } else {
                composerD.r();
                z4 = z2;
                j3 = avatarBackground;
            }
            j4 = avatarForeground;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.l1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.n(str, f, z2Var, j4, j3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        z2 = z;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i3 &= -57345;
                }
                if (i7 != 0) {
                    j5 = avatarForeground;
                    z5 = false;
                } else {
                    j5 = avatarForeground;
                    z5 = z2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i3 &= -57345;
                }
                if (i7 != 0) {
                    j5 = avatarForeground;
                    z5 = false;
                } else {
                    j5 = avatarForeground;
                    z5 = z2;
                }
            }
            i4 = i3;
            j6 = avatarBackground;
            composerD.J();
            if (d.P()) {
                d.Y(-1941181334, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentAvatar (ParticipantAvatar.kt:139)");
            }
            if (z5) {
                composerD.v(2001845568);
                u7 u7Var3 = u7.a;
                int i10 = u7.b;
                j7 = j6;
                k7.d(k.k(u7Var3, composerD, i10).b(composerD, 0), h.a(kj0.h.z0, composerD, 0), androidx.compose.foundation.h.c(g3.r(Modifier.a, f), j6, n0.h.g()), C0108v.b(j5, k.k(u7Var3, composerD, i10).b(composerD, 0)), composerD, 0, 0);
                composerD.t();
                avatarForeground = j5;
            } else {
                j7 = j6;
                composerD.v(2002221474);
                avatarForeground = j5;
                o(str, f, z2Var, avatarForeground, j7, composerD, i4 & 65534, 0);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
            z4 = z5;
            j3 = j7;
        } else {
            composerD.r();
            z4 = z2;
            j3 = avatarBackground;
        }
        j4 = avatarForeground;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.l1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.n(str, f, z2Var, j4, j3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String str, float f, z2 z2Var, long j, long j2, boolean z, int i, int i2, Composer composer, int i3) {
        m(str, f, z2Var, j, j2, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(String str, final float f, final z2 z2Var, long j, long j2, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        long avatarForeground;
        long avatarBackground;
        Composer composer2;
        final long j3;
        int i4;
        Composer composerD = composer.D(-545156603);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerD.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(z2Var) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            avatarForeground = j;
            i3 |= ((i2 & 8) == 0 && composerD.A(avatarForeground)) ? 2048 : 1024;
        } else {
            avatarForeground = j;
        }
        if ((i & 24576) == 0) {
            avatarBackground = j2;
            i3 |= ((i2 & 16) == 0 && composerD.A(avatarBackground)) ? 16384 : 8192;
        } else {
            avatarBackground = j2;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 8) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i3 &= -57345;
                }
            } else {
                composerD.r();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
            }
            long j4 = avatarForeground;
            int i5 = i3;
            j3 = avatarBackground;
            composerD.J();
            if (d.P()) {
                d.Y(-545156603, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentMonogram (ParticipantAvatar.kt:161)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierR = g3.r(androidx.compose.foundation.h.c(aVar, j3, n0.h.g()), f);
            u2.d0 d0VarI = p.i(y1.e.a.e(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierR);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            Object objO = composerD.O();
            Composer.a aVar3 = Composer.a;
            if (objO == aVar3.a()) {
                i4 = 2;
                objO = androidx.compose.runtime.d0.i(z2Var, (l3) null, 2, (Object) null);
                composerD.I(objO);
            } else {
                i4 = 2;
            }
            final o1 o1Var = (o1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar3.a()) {
                objO2 = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, i4, (Object) null);
                composerD.I(objO2);
            }
            final o1 o1Var2 = (o1) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar3.a()) {
                objO3 = new Function1() { // from class: nj0.p1
                    public final Object invoke(Object obj) {
                        return q1.t(o1Var2, (g2.c) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierD = b.d(aVar, (Function1) objO3);
            String strB = i2.k.b(str2);
            long jS = p(o1Var).s();
            int iA = j.b.a();
            z2 z2VarP = p(o1Var);
            j jVarH = j.h(iA);
            Object objO4 = composerD.O();
            if (objO4 == aVar3.a()) {
                objO4 = new Function1() { // from class: nj0.f1
                    public final Object invoke(Object obj) {
                        return q1.u(o1Var, o1Var2, (u2) obj);
                    }
                };
                composerD.I(objO4);
            }
            composer2 = composerD;
            af.g(strB, modifierD, j4, (i3) null, 0L, (y) null, (d0) null, (l) null, 0L, (r3.k) null, jVarH, jS, 0, false, 1, 0, (Function1) objO4, z2VarP, composer2, (i5 >> 3) & 896, 1600512, 37880);
            composer2.l();
            if (d.P()) {
                d.X();
            }
            avatarForeground = j4;
        } else {
            composer2 = composerD;
            composer2.r();
            j3 = avatarBackground;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            final String str3 = str2;
            final long j5 = avatarForeground;
            d3VarF.a(new Function2() { // from class: nj0.g1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.v(str3, f, z2Var, j5, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final z2 p(o1<z2> o1Var) {
        return (z2) o1Var.getValue();
    }

    private static final void q(o1<z2> o1Var, z2 z2Var) {
        o1Var.setValue(z2Var);
    }

    private static final boolean r(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void s(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(o1 o1Var, g2.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$drawWithContent");
        if (r(o1Var)) {
            cVar.M0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(o1 o1Var, o1 o1Var2, u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "result");
        long jL = p(o1Var).l();
        long j = b;
        w.c(jL, j);
        if (Float.compare(u3.v.h(jL), u3.v.h(j)) <= 0 || !(u2Var.g() || u2Var.f())) {
            if (!r(o1Var2)) {
                a.log(Level.INFO, "Avatar fits. Apply Padding");
                q(o1Var, K(p(o1Var), 0.0f, 1, null));
            }
            s(o1Var2, true);
        } else {
            a.log(Level.INFO, "Overflow. Apply Scale: " + u3.v.k(p(o1Var).l()));
            q(o1Var, K(p(o1Var), 0.0f, 1, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(String str, float f, z2 z2Var, long j, long j2, int i, int i2, Composer composer, int i3) {
        o(str, f, z2Var, j, j2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void w(final float f, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-1978458750);
        if ((i & 6) == 0) {
            i2 = (composerD.x(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-1978458750, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.AvatarContainer (ParticipantAvatar.kt:85)");
            }
            Modifier.a aVar = Modifier.a;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: nj0.n1
                    public final Object invoke(Object obj) {
                        return q1.x((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierR = g3.r(d3.u.c(aVar, (Function1) objO), f);
            u2.d0 d0VarI = p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierR);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            function2.invoke(composerD, Integer.valueOf((i2 >> 3) & 14));
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.o1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.y(f, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(float f, Function2 function2, int i, Composer composer, int i2) {
        w(f, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void z(final float f, long j, long j2, Composer composer, final int i, final int i2) {
        int i3;
        long avatarForeground;
        long avatarBackground;
        final long j3;
        final long j4;
        Composer composerD = composer.D(400986643);
        if ((i & 6) == 0) {
            i3 = (composerD.x(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                avatarForeground = j;
                int i4 = composerD.A(avatarForeground) ? 32 : 16;
                i3 |= i4;
            } else {
                avatarForeground = j;
            }
            i3 |= i4;
        } else {
            avatarForeground = j;
        }
        if ((i & 384) == 0) {
            avatarBackground = j2;
            i3 |= ((i2 & 4) == 0 && composerD.A(avatarBackground)) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            avatarBackground = j2;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 2) != 0) {
                    avatarForeground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarForeground();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    avatarBackground = k.j(u7.a, composerD, u7.b).getChatFeed().getAvatarBackground();
                    i3 &= -897;
                }
            } else {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(400986643, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatBotAvatar (ParticipantAvatar.kt:101)");
            }
            u7 u7Var = u7.a;
            int i5 = u7.b;
            long j5 = avatarBackground;
            k7.d(k.k(u7Var, composerD, i5).f(composerD, 0), h.a(kj0.h.A0, composerD, 0), androidx.compose.foundation.h.c(g3.r(Modifier.a, f), avatarBackground, n0.h.g()), C0108v.b(avatarForeground, k.k(u7Var, composerD, i5).f(composerD, 0)), composerD, 0, 0);
            if (d.P()) {
                d.X();
            }
            j3 = avatarForeground;
            j4 = j5;
        } else {
            composerD.r();
            j3 = avatarForeground;
            j4 = avatarBackground;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.m1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.A(f, j3, j4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
