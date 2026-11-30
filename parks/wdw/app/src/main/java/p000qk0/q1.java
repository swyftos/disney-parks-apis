package p000qk0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.draw.b;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import e3.h;
import g3.g0;
import i1.jg;
import i1.p7;
import i1.z7;
import j2.g;
import j3.g3;
import j3.o0;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0077v;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sl0.k;
import u3.j;
import u3.q;
import u3.s;
import u3.u;
import v1.v;
import x2.d0;
import x3.w;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001aE\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010 \u001a\u00020\b*\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\"\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010 ¨\u0006,²\u0006\u000e\u0010*\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"", "name", "Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "roleType", "", "isVisible", "Lx3/h;", "size", "Lj3/g3;", "textStyle", "Landroidx/compose/ui/graphics/i0;", "foregroundColor", "backgroundColor", "useHumanAgentAvatar", "", "D", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;ZFLj3/g3;JJZLn1/m;II)V", "G", "(FLn1/m;II)V", "Lkotlin/Function0;", "container", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "(FLkotlin/jvm/functions/Function2;Ln1/m;I)V", "z", "(FJJLn1/m;II)V", "B", "m", "(Ljava/lang/String;FLj3/g3;JJZLn1/m;II)V", "o", "(Ljava/lang/String;FLj3/g3;JJLn1/m;II)V", "", "scaleFactor", "J", "(Lj3/g3;F)Lj3/g3;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Lx3/v;", "b", "MIN_FONT_SIZE", "scaledTextStyle", "readyToDraw", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParticipantAvatar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParticipantAvatar.kt\ncom/salesforce/android/smi/ui/internal/common/component/ParticipantAvatarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,288:1\n1282#2,6:289\n1282#2,6:372\n1282#2,6:378\n1282#2,6:384\n1282#2,6:390\n70#3:295\n67#3,9:296\n77#3:335\n70#3:336\n68#3,8:337\n77#3:399\n80#4,6:305\n87#4,3:320\n90#4,2:329\n94#4:334\n80#4,6:345\n87#4,3:360\n90#4,2:369\n94#4:398\n391#5,9:311\n400#5,3:331\n391#5,9:351\n400#5:371\n401#5,2:396\n4360#6,6:323\n4360#6,6:363\n147#7,2:400\n187#7,2:408\n85#8:402\n117#8,2:403\n85#8:405\n117#8,2:406\n*S KotlinDebug\n*F\n+ 1 ParticipantAvatar.kt\ncom/salesforce/android/smi/ui/internal/common/component/ParticipantAvatarKt\n*L\n90#1:289,6\n170#1:372,6\n171#1:378,6\n176#1:384,6\n188#1:390,6\n87#1:295\n87#1:296,9\n87#1:335\n163#1:336\n163#1:337,8\n163#1:399\n87#1:305,6\n87#1:320,3\n87#1:329,2\n87#1:334\n163#1:345,6\n163#1:360,3\n163#1:369,2\n163#1:398\n87#1:311,9\n87#1:331,3\n163#1:351,9\n163#1:371\n163#1:396,2\n87#1:323,6\n163#1:363,6\n205#1:400,2\n189#1:408,2\n170#1:402\n170#1:403,2\n171#1:405\n171#1:406,2\n*E\n"})
public final class q1 {
    private static final Logger a = Logger.getLogger("ParticipantAvatar");
    private static final long b = w.i(4);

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
    public static final Unit A(float f, long j, long j2, int i, int i2, m mVar, int i3) {
        z(f, j, j2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void B(final float f, long j, long j2, m mVar, final int i, final int i2) {
        int i3;
        long avatarForeground;
        long avatarBackground;
        final long j3;
        final long j4;
        m mVarA = mVar.A(-525639670);
        if ((i & 6) == 0) {
            i3 = (mVarA.u(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                avatarForeground = j;
                int i4 = mVarA.x(avatarForeground) ? 32 : 16;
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
            i3 |= ((i2 & 4) == 0 && mVarA.x(avatarBackground)) ? 256 : 128;
        } else {
            avatarBackground = j2;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 2) != 0) {
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                    i3 &= -897;
                }
            } else {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-525639670, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.EndUserAvatar (ParticipantAvatar.kt:118)");
            }
            z7 z7Var = z7.a;
            int i5 = z7.b;
            long j5 = avatarBackground;
            p7.d(k.k(z7Var, mVarA, i5).L(mVarA, 0), h.a(nk0.h.smi_message_search_user_avatar_accessibility, mVarA, 0), p2.n(androidx.compose.foundation.h.c(i3.r(e.a, f), avatarBackground, o0.h.g()), sl0.a.c.a.f()), C0077v.b(avatarForeground, k.k(z7Var, mVarA, i5).L(mVarA, 0)), mVarA, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            j3 = avatarForeground;
            j4 = j5;
        } else {
            mVarA.n();
            j3 = avatarForeground;
            j4 = avatarBackground;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.k1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.C(f, j3, j4, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(float f, long j, long j2, int i, int i2, m mVar, int i3) {
        B(f, j, j2, mVar, b3.a(i | 1), i2);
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
    public static final void D(@NotNull final String str, @NotNull final ParticipantRoleType participantRoleType, boolean z, float f, @Nullable g3 g3Var, long j, long j2, boolean z2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        int i4;
        float f2;
        int i5;
        g3 g3Var2;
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
        final g3 g3Var3;
        final long j3;
        final long j4;
        w3 w3VarC;
        boolean z6;
        g3 g3VarC;
        int i10;
        int i11;
        final boolean z7;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(participantRoleType, "roleType");
        m mVarA = mVar.A(-1435078353);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.w(participantRoleType.ordinal()) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                i3 |= mVarA.t(z) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f2 = f;
                    if (mVarA.u(f2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        g3Var2 = g3Var;
                        int i15 = mVarA.changed(g3Var2) ? 16384 : 8192;
                        i3 |= i15;
                    } else {
                        g3Var2 = g3Var;
                    }
                    i3 |= i15;
                } else {
                    g3Var2 = g3Var;
                }
                if ((196608 & i) == 0) {
                    avatarForeground = j;
                    if ((i2 & 32) == 0 || !mVarA.x(avatarForeground)) {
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
                    if ((i2 & 64) == 0 || !mVarA.x(avatarBackground)) {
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
                    if (mVarA.t(z2)) {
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
                if (mVarA.e(z3, i9 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i14 != 0) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        if (i4 != 0) {
                            fC = sl0.a.b.a.c();
                        } else {
                            fC = f2;
                        }
                        if ((i2 & 16) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                            i10 = i9 & (-57345);
                        } else {
                            g3VarC = g3Var2;
                            i10 = i9;
                        }
                        if ((i2 & 32) != 0) {
                            avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                            i10 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                            i10 = (-3670017) & i10;
                        }
                        long j5 = avatarBackground;
                        g3Var3 = g3VarC;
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
                        mVarA.n();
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
                        g3Var3 = g3Var2;
                        j3 = j7;
                        j4 = j6;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
                    }
                    w(fC, v.e(585009171, true, new Function2() { // from class: qk0.e1
                        public final Object invoke(Object obj, Object obj2) {
                            return q1.E(z7, participantRoleType, str, fC, g3Var3, j4, j3, z5, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i11 >> 9) & 14) | 48);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z4 = z7;
                } else {
                    mVarA.n();
                    z4 = z;
                    z5 = z2;
                    fC = f2;
                    long j8 = avatarBackground;
                    g3Var3 = g3Var2;
                    j3 = j8;
                    j4 = avatarForeground;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: qk0.h1
                        public final Object invoke(Object obj, Object obj2) {
                            return q1.F(str, participantRoleType, z4, fC, g3Var3, j4, j3, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    g3Var2 = g3Var;
                    if (mVarA.changed(g3Var2)) {
                    }
                    i3 |= i15;
                } else {
                    g3Var2 = g3Var;
                }
                i3 |= i15;
            } else {
                g3Var2 = g3Var;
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
                if (mVarA.t(z2)) {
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
            if (mVarA.e(z3, i9 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i4 != 0) {
                        fC = sl0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        g3VarC = g3Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j9 = avatarBackground;
                    g3Var3 = g3VarC;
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
                        fC = sl0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        g3VarC = g3Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j10 = avatarBackground;
                    g3Var3 = g3VarC;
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
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
                }
                w(fC, v.e(585009171, true, new Function2() { // from class: qk0.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.E(z7, participantRoleType, str, fC, g3Var3, j4, j3, z5, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i11 >> 9) & 14) | 48);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z7;
            } else {
                mVarA.n();
                z4 = z;
                z5 = z2;
                fC = f2;
                long j11 = avatarBackground;
                g3Var3 = g3Var2;
                j3 = j11;
                j4 = avatarForeground;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: qk0.h1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.F(str, participantRoleType, z4, fC, g3Var3, j4, j3, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                if (mVarA.u(f2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    g3Var2 = g3Var;
                    if (mVarA.changed(g3Var2)) {
                    }
                    i3 |= i15;
                } else {
                    g3Var2 = g3Var;
                }
                i3 |= i15;
            } else {
                g3Var2 = g3Var;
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
                if (mVarA.t(z2)) {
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
            if (mVarA.e(z3, i9 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i4 != 0) {
                        fC = sl0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        g3VarC = g3Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j12 = avatarBackground;
                    g3Var3 = g3VarC;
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
                        fC = sl0.a.b.a.c();
                    } else {
                        fC = f2;
                    }
                    if ((i2 & 16) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                        i10 = i9 & (-57345);
                    } else {
                        g3VarC = g3Var2;
                        i10 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                        i10 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                        i10 = (-3670017) & i10;
                    }
                    long j13 = avatarBackground;
                    g3Var3 = g3VarC;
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
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
                }
                w(fC, v.e(585009171, true, new Function2() { // from class: qk0.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.E(z7, participantRoleType, str, fC, g3Var3, j4, j3, z5, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i11 >> 9) & 14) | 48);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z7;
            } else {
                mVarA.n();
                z4 = z;
                z5 = z2;
                fC = f2;
                long j14 = avatarBackground;
                g3Var3 = g3Var2;
                j3 = j14;
                j4 = avatarForeground;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: qk0.h1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.F(str, participantRoleType, z4, fC, g3Var3, j4, j3, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                g3Var2 = g3Var;
                if (mVarA.changed(g3Var2)) {
                }
                i3 |= i15;
            } else {
                g3Var2 = g3Var;
            }
            i3 |= i15;
        } else {
            g3Var2 = g3Var;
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
            if (mVarA.t(z2)) {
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
        if (mVarA.e(z3, i9 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z;
                }
                if (i4 != 0) {
                    fC = sl0.a.b.a.c();
                } else {
                    fC = f2;
                }
                if ((i2 & 16) != 0) {
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                    i10 = i9 & (-57345);
                } else {
                    g3VarC = g3Var2;
                    i10 = i9;
                }
                if ((i2 & 32) != 0) {
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i10 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                    i10 = (-3670017) & i10;
                }
                long j15 = avatarBackground;
                g3Var3 = g3VarC;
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
                    fC = sl0.a.b.a.c();
                } else {
                    fC = f2;
                }
                if ((i2 & 16) != 0) {
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).u(), 0L, w.i(i6), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null);
                    i10 = i9 & (-57345);
                } else {
                    g3VarC = g3Var2;
                    i10 = i9;
                }
                if ((i2 & 32) != 0) {
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i10 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                    i10 = (-3670017) & i10;
                }
                long j16 = avatarBackground;
                g3Var3 = g3VarC;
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
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1435078353, i11, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar (ParticipantAvatar.kt:52)");
            }
            w(fC, v.e(585009171, true, new Function2() { // from class: qk0.e1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.E(z7, participantRoleType, str, fC, g3Var3, j4, j3, z5, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i11 >> 9) & 14) | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z7;
        } else {
            mVarA.n();
            z4 = z;
            z5 = z2;
            fC = f2;
            long j17 = avatarBackground;
            g3Var3 = g3Var2;
            j3 = j17;
            j4 = avatarForeground;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.h1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.F(str, participantRoleType, z4, fC, g3Var3, j4, j3, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(boolean z, ParticipantRoleType participantRoleType, String str, float f, g3 g3Var, long j, long j2, boolean z2, m mVar, int i) {
        m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(585009171, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantAvatar.<anonymous> (ParticipantAvatar.kt:54)");
            }
            if (z) {
                mVar2.s(-969020275);
                int i2 = a.a[participantRoleType.ordinal()];
                if (i2 == 1) {
                    mVar2.s(-446899092);
                    m(str, f, g3Var, j, j2, z2, mVar2, 0, 0);
                    mVar2 = mVar2;
                    mVar2.q();
                } else if (i2 == 2) {
                    mVar2.s(-446894744);
                    z(f, j, j2, mVar2, 0, 0);
                    mVar2.q();
                } else if (i2 != 3) {
                    mVar2.s(-446888980);
                    m(str, f, g3Var, j, j2, z2, mVar2, 0, 0);
                    mVar2 = mVar2;
                    mVar2.q();
                } else {
                    mVar2.s(-446891512);
                    B(f, j, j2, mVar2, 0, 0);
                    mVar2.q();
                }
            } else {
                mVar2.s(-971572753);
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(String str, ParticipantRoleType participantRoleType, boolean z, float f, g3 g3Var, long j, long j2, boolean z2, int i, int i2, m mVar, int i3) {
        D(str, participantRoleType, z, f, g3Var, j, j2, z2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void G(final float f, @Nullable m mVar, final int i, final int i2) {
        int i3;
        m mVarA = mVar.A(-1197404390);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.u(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                f = sl0.a.b.a.c();
            }
            if (n1.w.P()) {
                n1.w.Y(-1197404390, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantMoreAvatar (ParticipantAvatar.kt:66)");
            }
            w(f, v.e(493075894, true, new Function2() { // from class: qk0.i1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.H(f, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.j1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.I(f, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(float f, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(493075894, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ParticipantMoreAvatar.<anonymous> (ParticipantAvatar.kt:68)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(k.k(z7Var, mVar, i2).a(mVar, 0), h.a(nk0.h.smi_message_search_user_avatar_accessibility, mVar, 0), p2.n(androidx.compose.foundation.h.c(i3.r(e.a, f), k.j(z7Var, mVar, i2).getChatFeed().getAvatarBackground(), o0.h.g()), sl0.a.c.a.e()), C0077v.b(k.j(z7Var, mVar, i2).getChatFeed().getAvatarForeground(), k.k(z7Var, mVar, i2).a(mVar, 0)), mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(float f, int i, int i2, m mVar, int i3) {
        G(f, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final g3 J(g3 g3Var, float f) {
        long jL = g3Var.l();
        w.b(jL);
        long jK = w.k(x3.v.f(jL), x3.v.h(jL) * f);
        long jS = g3Var.s();
        w.b(jS);
        return g3.c(g3Var, 0L, jK, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (g) null, j.b.a(), 0, w.k(x3.v.f(jS), x3.v.h(jS) * f), (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16613373, (Object) null);
    }

    static /* synthetic */ g3 K(g3 g3Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.85f;
        }
        return J(g3Var, f);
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
    private static final void m(final String str, final float f, final g3 g3Var, long j, long j2, boolean z, m mVar, final int i, final int i2) {
        int i3;
        long avatarForeground;
        long avatarBackground;
        boolean z2;
        boolean z3;
        final boolean z4;
        final long j3;
        final long j4;
        w3 w3VarC;
        long j5;
        boolean z5;
        int i4;
        long j6;
        long j7;
        m mVarA = mVar.A(-1941181334);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.u(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(g3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                avatarForeground = j;
                int i5 = mVarA.x(avatarForeground) ? 2048 : 1024;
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
                int i6 = mVarA.x(avatarBackground) ? 16384 : 8192;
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
                i3 |= mVarA.t(z2) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if ((i2 & 8) != 0) {
                        avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                        i3 &= -57345;
                    }
                    if (i7 != 0) {
                        j5 = avatarForeground;
                        z5 = false;
                    }
                    i4 = i3;
                    j6 = avatarBackground;
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1941181334, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentAvatar (ParticipantAvatar.kt:139)");
                    }
                    if (z5) {
                        mVarA.s(2001845568);
                        z7 z7Var = z7.a;
                        int i8 = z7.b;
                        j7 = j6;
                        p7.d(k.k(z7Var, mVarA, i8).b(mVarA, 0), h.a(nk0.h.smi_message_search_agent_avatar_accessibility, mVarA, 0), androidx.compose.foundation.h.c(i3.r(e.a, f), j6, o0.h.g()), C0077v.b(j5, k.k(z7Var, mVarA, i8).b(mVarA, 0)), mVarA, 0, 0);
                        mVarA.q();
                        avatarForeground = j5;
                    } else {
                        j7 = j6;
                        mVarA.s(2002221474);
                        avatarForeground = j5;
                        o(str, f, g3Var, avatarForeground, j7, mVarA, i4 & 65534, 0);
                        mVarA.q();
                    }
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z4 = z5;
                    j3 = j7;
                } else {
                    mVarA.n();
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
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1941181334, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentAvatar (ParticipantAvatar.kt:139)");
                }
                if (z5) {
                    mVarA.s(2001845568);
                    z7 z7Var2 = z7.a;
                    int i9 = z7.b;
                    j7 = j6;
                    p7.d(k.k(z7Var2, mVarA, i9).b(mVarA, 0), h.a(nk0.h.smi_message_search_agent_avatar_accessibility, mVarA, 0), androidx.compose.foundation.h.c(i3.r(e.a, f), j6, o0.h.g()), C0077v.b(j5, k.k(z7Var2, mVarA, i9).b(mVarA, 0)), mVarA, 0, 0);
                    mVarA.q();
                    avatarForeground = j5;
                } else {
                    j7 = j6;
                    mVarA.s(2002221474);
                    avatarForeground = j5;
                    o(str, f, g3Var, avatarForeground, j7, mVarA, i4 & 65534, 0);
                    mVarA.q();
                }
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z5;
                j3 = j7;
            } else {
                mVarA.n();
                z4 = z2;
                j3 = avatarBackground;
            }
            j4 = avatarForeground;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: qk0.l1
                    public final Object invoke(Object obj, Object obj2) {
                        return q1.n(str, f, g3Var, j4, j3, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z3, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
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
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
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
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1941181334, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentAvatar (ParticipantAvatar.kt:139)");
            }
            if (z5) {
                mVarA.s(2001845568);
                z7 z7Var3 = z7.a;
                int i10 = z7.b;
                j7 = j6;
                p7.d(k.k(z7Var3, mVarA, i10).b(mVarA, 0), h.a(nk0.h.smi_message_search_agent_avatar_accessibility, mVarA, 0), androidx.compose.foundation.h.c(i3.r(e.a, f), j6, o0.h.g()), C0077v.b(j5, k.k(z7Var3, mVarA, i10).b(mVarA, 0)), mVarA, 0, 0);
                mVarA.q();
                avatarForeground = j5;
            } else {
                j7 = j6;
                mVarA.s(2002221474);
                avatarForeground = j5;
                o(str, f, g3Var, avatarForeground, j7, mVarA, i4 & 65534, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z5;
            j3 = j7;
        } else {
            mVarA.n();
            z4 = z2;
            j3 = avatarBackground;
        }
        j4 = avatarForeground;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.l1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.n(str, f, g3Var, j4, j3, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String str, float f, g3 g3Var, long j, long j2, boolean z, int i, int i2, m mVar, int i3) {
        m(str, f, g3Var, j, j2, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(String str, final float f, final g3 g3Var, long j, long j2, m mVar, final int i, final int i2) {
        String str2;
        int i3;
        long avatarForeground;
        long avatarBackground;
        m mVar2;
        final long j3;
        int i4;
        m mVarA = mVar.A(-545156603);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (mVarA.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.u(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(g3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            avatarForeground = j;
            i3 |= ((i2 & 8) == 0 && mVarA.x(avatarForeground)) ? 2048 : 1024;
        } else {
            avatarForeground = j;
        }
        if ((i & 24576) == 0) {
            avatarBackground = j2;
            i3 |= ((i2 & 16) == 0 && mVarA.x(avatarBackground)) ? 16384 : 8192;
        } else {
            avatarBackground = j2;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 8) != 0) {
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                    i3 &= -57345;
                }
            } else {
                mVarA.n();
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
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-545156603, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.AgentMonogram (ParticipantAvatar.kt:161)");
            }
            e.a aVar = e.a;
            e eVarR = i3.r(androidx.compose.foundation.h.c(aVar, j3, o0.h.g()), f);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            Object objN = mVarA.N();
            m.a aVar3 = m.a;
            if (objN == aVar3.a()) {
                i4 = 2;
                objN = j4.i(g3Var, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            } else {
                i4 = 2;
            }
            final b2 b2Var = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar3.a()) {
                objN2 = j4.i(Boolean.FALSE, (i4) null, i4, (Object) null);
                mVarA.G(objN2);
            }
            final b2 b2Var2 = (b2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: qk0.p1
                    public final Object invoke(Object obj) {
                        return q1.t(b2Var2, (j2.c) obj);
                    }
                };
                mVarA.G(objN3);
            }
            e eVarD = b.d(aVar, (Function1) objN3);
            String strB = l2.k.b(str2);
            long jS = p(b2Var).s();
            int iA = j.b.a();
            g3 g3VarP = p(b2Var);
            j jVarH = j.h(iA);
            Object objN4 = mVarA.N();
            if (objN4 == aVar3.a()) {
                objN4 = new Function1() { // from class: qk0.f1
                    public final Object invoke(Object obj) {
                        return q1.u(b2Var, b2Var2, (j3.b3) obj);
                    }
                };
                mVarA.G(objN4);
            }
            mVar2 = mVarA;
            jg.j(strB, eVarD, j4, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, jVarH, jS, 0, false, 1, 0, (Function1) objN4, g3VarP, mVar2, (i5 >> 3) & 896, 1600512, 37880);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            avatarForeground = j4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            j3 = avatarBackground;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            final String str3 = str2;
            final long j5 = avatarForeground;
            w3VarC.a(new Function2() { // from class: qk0.g1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.v(str3, f, g3Var, j5, j3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final g3 p(b2<g3> b2Var) {
        return (g3) b2Var.getValue();
    }

    private static final void q(b2<g3> b2Var, g3 g3Var) {
        b2Var.setValue(g3Var);
    }

    private static final boolean r(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void s(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(b2 b2Var, j2.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$drawWithContent");
        if (r(b2Var)) {
            cVar.O0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(b2 b2Var, b2 b2Var2, j3.b3 b3Var) {
        Intrinsics.checkNotNullParameter(b3Var, "result");
        long jL = p(b2Var).l();
        long j = b;
        w.c(jL, j);
        if (Float.compare(x3.v.h(jL), x3.v.h(j)) <= 0 || !(b3Var.g() || b3Var.f())) {
            if (!r(b2Var2)) {
                a.log(Level.INFO, "Avatar fits. Apply Padding");
                q(b2Var, K(p(b2Var), 0.0f, 1, null));
            }
            s(b2Var2, true);
        } else {
            a.log(Level.INFO, "Overflow. Apply Scale: " + x3.v.k(p(b2Var).l()));
            q(b2Var, K(p(b2Var), 0.0f, 1, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(String str, float f, g3 g3Var, long j, long j2, int i, int i2, m mVar, int i3) {
        o(str, f, g3Var, j, j2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void w(final float f, final Function2<? super m, ? super Integer, Unit> function2, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-1978458750);
        if ((i & 6) == 0) {
            i2 = (mVarA.u(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1978458750, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.AvatarContainer (ParticipantAvatar.kt:85)");
            }
            e.a aVar = e.a;
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: qk0.n1
                    public final Object invoke(Object obj) {
                        return q1.x((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarR = i3.r(g3.u.c(aVar, (Function1) objN), f);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            function2.invoke(mVarA, Integer.valueOf((i2 >> 3) & 14));
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.o1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.y(f, function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(float f, Function2 function2, int i, m mVar, int i2) {
        w(f, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void z(final float f, long j, long j2, m mVar, final int i, final int i2) {
        int i3;
        long avatarForeground;
        long avatarBackground;
        final long j3;
        final long j4;
        m mVarA = mVar.A(400986643);
        if ((i & 6) == 0) {
            i3 = (mVarA.u(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                avatarForeground = j;
                int i4 = mVarA.x(avatarForeground) ? 32 : 16;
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
            i3 |= ((i2 & 4) == 0 && mVarA.x(avatarBackground)) ? 256 : 128;
        } else {
            avatarBackground = j2;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 2) != 0) {
                    avatarForeground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarForeground();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    avatarBackground = k.j(z7.a, mVarA, z7.b).getChatFeed().getAvatarBackground();
                    i3 &= -897;
                }
            } else {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(400986643, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatBotAvatar (ParticipantAvatar.kt:101)");
            }
            z7 z7Var = z7.a;
            int i5 = z7.b;
            long j5 = avatarBackground;
            p7.d(k.k(z7Var, mVarA, i5).f(mVarA, 0), h.a(nk0.h.smi_message_search_agent_bot_accessibility, mVarA, 0), androidx.compose.foundation.h.c(i3.r(e.a, f), avatarBackground, o0.h.g()), C0077v.b(avatarForeground, k.k(z7Var, mVarA, i5).f(mVarA, 0)), mVarA, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            j3 = avatarForeground;
            j4 = j5;
        } else {
            mVarA.n();
            j3 = avatarForeground;
            j4 = avatarBackground;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.m1
                public final Object invoke(Object obj, Object obj2) {
                    return q1.A(f, j3, j4, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
