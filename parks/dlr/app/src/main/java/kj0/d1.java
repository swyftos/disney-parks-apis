package kj0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import i1.jg;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "timestamp", "", "name", "Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "roleType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "operation", "", "useHumanAgentAvatar", "", "c", "(JLjava/lang/String;Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;ZLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void c(final long j, @NotNull final String str, @NotNull final ParticipantRoleType participantRoleType, @NotNull final ParticipantChangedOperation participantChangedOperation, boolean z, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(participantRoleType, "roleType");
        Intrinsics.checkNotNullParameter(participantChangedOperation, "operation");
        n1.m mVarA = mVar.A(-1485806685);
        if ((i & 6) == 0) {
            i3 = (mVarA.x(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.w(participantRoleType.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.w(participantChangedOperation.ordinal()) ? NewHope.SENDB_BYTES : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= mVarA.t(z2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i4 != 0) {
                    z2 = false;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1485806685, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ParticipantChangedEntry (ParticipantChangedEntry.kt:27)");
                }
                d0.e(j, false, null, v1.v.e(2035693490, true, new Function2() { // from class: kj0.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.d(str, participantRoleType, z2, participantChangedOperation, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i3 & 14) | 3120, 4);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.e(j, str, participantRoleType, participantChangedOperation, z2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z3, i3 & 1)) {
            if (i4 != 0) {
                z2 = false;
            }
            if (n1.w.P()) {
                n1.w.Y(-1485806685, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ParticipantChangedEntry (ParticipantChangedEntry.kt:27)");
            }
            d0.e(j, false, null, v1.v.e(2035693490, true, new Function2() { // from class: kj0.b1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.d(str, participantRoleType, z2, participantChangedOperation, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 3120, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.c1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.e(j, str, participantRoleType, participantChangedOperation, z2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, ParticipantRoleType participantRoleType, boolean z, ParticipantChangedOperation participantChangedOperation, n1.m mVar, int i) {
        String strB;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2035693490, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ParticipantChangedEntry.<anonymous> (ParticipantChangedEntry.kt:29)");
            }
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(zj0.a.c.a.f());
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarB = c3.b(fVarR, cVarI, mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            p004xi0.q1.D(str, participantRoleType, false, zj0.a.b.a.a(), null, 0L, 0L, z, mVar, 3072, 116);
            if (a.a[participantChangedOperation.ordinal()] == 1) {
                mVar.s(1294021102);
                strB = e3.h.b(ui0.h.L0, new Object[]{str}, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1294027214);
                strB = e3.h.b(ui0.h.M0, new Object[]{str}, mVar, 0);
                mVar.q();
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            jg.j(strB, (androidx.compose.ui.e) null, androidx.compose.ui.graphics.i0.q(zj0.k.j(z7Var, mVar, i2).getChatFeed().getChatSeparator(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar, i2).g(), mVar, 0, 0, 131066);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(long j, String str, ParticipantRoleType participantRoleType, ParticipantChangedOperation participantChangedOperation, boolean z, int i, int i2, n1.m mVar, int i3) {
        c(j, str, participantRoleType, participantChangedOperation, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
