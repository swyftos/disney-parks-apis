package ak0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "timestamp", "", "name", "Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "roleType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "operation", "", "useHumanAgentAvatar", "", "c", "(JLjava/lang/String;Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;ZLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParticipantChangedEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParticipantChangedEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ParticipantChangedEntryKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,70:1\n99#2:71\n95#2,10:72\n106#2:112\n80#3,6:82\n87#3,3:97\n90#3,2:106\n94#3:111\n391#4,9:88\n400#4,3:108\n4360#5,6:100\n*S KotlinDebug\n*F\n+ 1 ParticipantChangedEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ParticipantChangedEntryKt\n*L\n30#1:71\n30#1:72,10\n30#1:112\n30#1:82,6\n30#1:97,3\n30#1:106,2\n30#1:111\n30#1:88,9\n30#1:108,3\n30#1:100,6\n*E\n"})
public final class d1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ParticipantChangedOperation.values().length];
            try {
                iArr[ParticipantChangedOperation.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void c(final long j, final String str, final ParticipantRoleType participantRoleType, final ParticipantChangedOperation participantChangedOperation, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(participantRoleType, "roleType");
        Intrinsics.checkNotNullParameter(participantChangedOperation, "operation");
        Composer composerD = composer.D(-1485806685);
        if ((i & 6) == 0) {
            i3 = (composerD.A(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.z(participantRoleType.ordinal()) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.z(participantChangedOperation.ordinal()) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i4 != 0) {
                    z2 = false;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1485806685, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ParticipantChangedEntry (ParticipantChangedEntry.kt:27)");
                }
                d0.e(j, false, null, s1.v.e(2035693490, true, new Function2() { // from class: ak0.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.d(str, participantRoleType, z2, participantChangedOperation, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, (i3 & 14) | 3120, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.e(j, str, participantRoleType, participantChangedOperation, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z2 = z;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            if (i4 != 0) {
                z2 = false;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1485806685, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ParticipantChangedEntry (ParticipantChangedEntry.kt:27)");
            }
            d0.e(j, false, null, s1.v.e(2035693490, true, new Function2() { // from class: ak0.b1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.d(str, participantRoleType, z2, participantChangedOperation, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, (i3 & 14) | 3120, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.c1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.e(j, str, participantRoleType, participantChangedOperation, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, ParticipantRoleType participantRoleType, boolean z, ParticipantChangedOperation participantChangedOperation, Composer composer, int i) {
        String strB;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2035693490, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ParticipantChangedEntry.<anonymous> (ParticipantChangedEntry.kt:29)");
            }
            androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.a.r(pk0.a.c.a.f());
            y1.e.c cVarI = y1.e.a.i();
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarB = b3.b(fVarR, cVarI, composer, 54);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            k1.q1.D(str, participantRoleType, false, pk0.a.b.a.a(), null, 0L, 0L, z, composer, 3072, 116);
            if (a.a[participantChangedOperation.ordinal()] == 1) {
                composer.v(1294021102);
                strB = b3.h.b(kj0.h.L0, new Object[]{str}, composer, 0);
                composer.t();
            } else {
                composer.v(1294027214);
                strB = b3.h.b(kj0.h.M0, new Object[]{str}, composer, 0);
                composer.t();
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            af.g(strB, (Modifier) null, androidx.compose.ui.graphics.i0.p(pk0.k.j(u7Var, composer, i2).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composer, i2).e(), composer, 0, 0, 131066);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(long j, String str, ParticipantRoleType participantRoleType, ParticipantChangedOperation participantChangedOperation, boolean z, int i, int i2, Composer composer, int i3) {
        c(j, str, participantRoleType, participantChangedOperation, z, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
