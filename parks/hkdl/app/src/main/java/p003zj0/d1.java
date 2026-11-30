package p003zj0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import b3.h;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import d3.u;
import g1.af;
import g1.u7;
import g3.i0;
import g3.z2;
import i2.q;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import oj0.c;
import r3.j;
import r3.k;
import r3.s;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u0017*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u0017*\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\"\u0018\u0010!\u001a\u00020\u001e*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0018\u0010%\u001a\u00020\"*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "", "timestamp", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "error", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "fileType", "", "showFooter", "", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "text", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Landroidx/compose/runtime/Composer;II)V", "group", "Lkotlin/Pair;", "Li2/d;", "n", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "attachmentType", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "Landroidx/compose/ui/graphics/i0;", "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Landroidx/compose/runtime/Composer;I)J", "color", "Lg3/z2;", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Landroidx/compose/runtime/Composer;I)Lg3/z2;", "style", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutboundFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutboundFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/OutboundFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n1282#2,6:216\n1282#2,6:222\n99#3,6:228\n106#3:264\n80#4,6:234\n87#4,3:249\n90#4,2:258\n94#4:263\n391#5,9:240\n400#5,3:260\n4360#6,6:252\n1#7:265\n*S KotlinDebug\n*F\n+ 1 OutboundFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/OutboundFooterKt\n*L\n54#1:216,6\n56#1:222,6\n48#1:228,6\n48#1:264\n48#1:234,6\n48#1:249,3\n48#1:258,2\n48#1:263\n48#1:240,9\n48#1:260,3\n48#1:252,6\n*E\n"})
public final class d1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ConversationEntryStatus.values().length];
            try {
                iArr[ConversationEntryStatus.Error.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConversationEntryStatus.Sending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConversationEntryStatus.Sent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConversationEntryStatus.Delivered.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConversationEntryStatus.Read.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ConversationEntryStatus.PreconditionFailedError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[AttachmentType.values().length];
            try {
                iArr2[AttachmentType.Image.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AttachmentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AttachmentType.Audio.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AttachmentType.Text.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AttachmentType.Other.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            b = iArr2;
        }
    }

    private static final void e(Modifier modifier, final String str, final ConversationEntryStatus conversationEntryStatus, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Composer composerD = composer.D(-1213626392);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.z(conversationEntryStatus.ordinal()) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(-1213626392, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterText (OutboundFooter.kt:70)");
            }
            int i5 = (i3 >> 6) & 14;
            int i6 = ((i3 >> 3) & 14) | ((i3 << 3) & 112);
            composer2 = composerD;
            Modifier modifier5 = modifier4;
            af.g(str, modifier5, l(conversationEntryStatus, composerD, i5), (i3) null, 0L, (y) null, (d0) null, (l) null, 0L, (k) null, j.h(j.b.c()), 0L, 0, false, 0, 0, (Function1) null, m(conversationEntryStatus, composerD, i5), composer2, i6, 0, 130040);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.c1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.f(modifier3, str, conversationEntryStatus, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Modifier modifier, String str, ConversationEntryStatus conversationEntryStatus, int i, int i2, Composer composer, int i3) {
        e(modifier, str, conversationEntryStatus, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0165  */
    /* JADX WARN: Code duplicated, block: B:79:0x0169  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void g(final ConversationEntryStatus conversationEntryStatus, final long j, final NetworkError networkError, final AttachmentConfiguration attachmentConfiguration, final AttachmentType attachmentType, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        NetworkError networkError2;
        boolean z2;
        int i4;
        boolean z3;
        d3 d3VarF;
        final Pair<String, i2.d> pairN;
        final String strL;
        Object objO;
        Composer.a aVar;
        boolean zR;
        Object objO2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Intrinsics.checkNotNullParameter(conversationEntryStatus, "status");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Composer composerD = composer.D(-341508925);
        if ((i & 6) == 0) {
            i3 = (composerD.z(conversationEntryStatus.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.A(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            networkError2 = networkError;
            i3 |= composerD.R(networkError2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            networkError2 = networkError;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(attachmentConfiguration) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.z(attachmentType == null ? -1 : attachmentType.ordinal()) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 131072 : 65536;
            }
            i4 = i3;
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i4 & 1)) {
                if (i5 != 0) {
                    z2 = true;
                }
                if (d.P()) {
                    d.Y(-341508925, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.OutboundFooter (OutboundFooter.kt:43)");
                }
                int i6 = i4 >> 3;
                pairN = n(conversationEntryStatus, networkError2, attachmentConfiguration, attachmentType, composerD, (i4 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168));
                composerD = composerD;
                strL = c.a.l(j);
                e.a aVar2 = e.a;
                e.c cVarI = aVar2.i();
                i.e eVarS = i.a.s(pk0.a.c.a.e(), aVar2.j());
                Modifier.a aVar3 = Modifier.a;
                Modifier modifierH = g3.h(aVar3, 0.0f, 1, (Object) null);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: zj0.z0
                        public final Object invoke(Object obj) {
                            return d1.h((Modifier) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierP = q.p(modifierH, z2, (Function1) objO);
                zR = composerD.R(pairN) | composerD.changed(strL);
                objO2 = composerD.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: zj0.a1
                        public final Object invoke(Object obj) {
                            return d1.i(pairN, strL, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF = u.f(modifierP, false, (Function1) objO2, 1, (Object) null);
                u2.d0 d0VarB = b3.b(eVarS, cVarI, composerD, 54);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                int i7 = (i4 << 6) & 896;
                e(f3.a.a(aVar3, 1.0f, false), (String) pairN.getFirst(), conversationEntryStatus, composerD, i7, 0);
                e(null, h.a(kj0.h.E0, composerD, 0), conversationEntryStatus, composerD, i7, 1);
                e(null, strL, conversationEntryStatus, composerD, i7, 1);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final boolean z4 = z2;
                d3VarF.a(new Function2() { // from class: zj0.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.j(conversationEntryStatus, j, networkError, attachmentConfiguration, attachmentType, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        z2 = z;
        i4 = i3;
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i4 & 1)) {
            if (i5 != 0) {
                z2 = true;
            }
            if (d.P()) {
                d.Y(-341508925, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.OutboundFooter (OutboundFooter.kt:43)");
            }
            int i8 = i4 >> 3;
            pairN = n(conversationEntryStatus, networkError2, attachmentConfiguration, attachmentType, composerD, (i4 & 14) | (i8 & 112) | (i8 & 896) | (i8 & 7168));
            composerD = composerD;
            strL = c.a.l(j);
            e.a aVar5 = e.a;
            e.c cVarI2 = aVar5.i();
            i.e eVarS2 = i.a.s(pk0.a.c.a.e(), aVar5.j());
            Modifier.a aVar6 = Modifier.a;
            Modifier modifierH2 = g3.h(aVar6, 0.0f, 1, (Object) null);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: zj0.z0
                    public final Object invoke(Object obj) {
                        return d1.h((Modifier) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierP2 = q.p(modifierH2, z2, (Function1) objO);
            zR = composerD.R(pairN) | composerD.changed(strL);
            objO2 = composerD.O();
            if (zR) {
                objO2 = new Function1() { // from class: zj0.a1
                    public final Object invoke(Object obj) {
                        return d1.i(pairN, strL, (f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: zj0.a1
                    public final Object invoke(Object obj) {
                        return d1.i(pairN, strL, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF2 = u.f(modifierP2, false, (Function1) objO2, 1, (Object) null);
            u2.d0 d0VarB2 = b3.b(eVarS2, cVarI2, composerD, 54);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
            w2.g.a aVar7 = w2.g.y0;
            function0A = aVar7.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, aVar7.e());
            q3.b(composerA, c0VarI2, aVar7.g());
            function2B = aVar7.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar7.f());
            int i9 = (i4 << 6) & 896;
            e(f3.a.a(aVar6, 1.0f, false), (String) pairN.getFirst(), conversationEntryStatus, composerD, i9, 0);
            e(null, h.a(kj0.h.E0, composerD, 0), conversationEntryStatus, composerD, i9, 1);
            e(null, strL, conversationEntryStatus, composerD, i9, 1);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final boolean z5 = z2;
            d3VarF.a(new Function2() { // from class: zj0.b1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.j(conversationEntryStatus, j, networkError, attachmentConfiguration, attachmentType, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier h(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "$this$visible");
        return t1.a(Modifier.a, v1.Max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Pair pair, String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, pair.getFirst() + " - " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ConversationEntryStatus conversationEntryStatus, long j, NetworkError networkError, AttachmentConfiguration attachmentConfiguration, AttachmentType attachmentType, boolean z, int i, int i2, Composer composer, int i3) {
        g(conversationEntryStatus, j, networkError, attachmentConfiguration, attachmentType, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    private static final Pair<String, i2.d> k(NetworkError networkError, AttachmentConfiguration attachmentConfiguration, AttachmentType attachmentType, Composer composer, int i) {
        String strA;
        List image;
        String strJoinToString$default;
        List listTake;
        if (d.P()) {
            d.Y(-1043998612, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.errorResources (OutboundFooter.kt:109)");
        }
        composer.v(1739734366);
        if (networkError instanceof NetworkError.FileSizeLimitError) {
            composer.v(1739688557);
            strA = h.b(kj0.h.S, new Object[]{((NetworkError.FileSizeLimitError) networkError).getFileSizeLimit() + h.a(kj0.h.T, composer, 0)}, composer, 0);
            composer.t();
        } else if (networkError instanceof NetworkError.PreconditionFailedError) {
            composer.v(1739695699);
            strA = h.a(kj0.h.y, composer, 0);
            composer.t();
        } else if (networkError instanceof NetworkError.UnsupportedFileTypeError) {
            composer.v(-1903859222);
            int i2 = attachmentType != null ? a.b[attachmentType.ordinal()] : -1;
            String strB = null;
            if (i2 == 1) {
                image = attachmentConfiguration.getAllowedFileTypes().getImage();
            } else if (i2 == 2) {
                image = attachmentConfiguration.getAllowedFileTypes().getVideo();
            } else if (i2 == 3) {
                image = attachmentConfiguration.getAllowedFileTypes().getAudio();
            } else if (i2 != 4) {
                image = i2 != 5 ? null : attachmentConfiguration.getAllowedFileTypes().getOther();
            } else {
                image = attachmentConfiguration.getAllowedFileTypes().getText();
            }
            if (image == null) {
                strJoinToString$default = null;
            } else {
                if (image.isEmpty()) {
                    image = null;
                }
                if (image == null || (listTake = CollectionsKt.take(image, 3)) == null) {
                    strJoinToString$default = null;
                } else {
                    strJoinToString$default = CollectionsKt.joinToString$default(listTake, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
            }
            if (strJoinToString$default == null) {
                composer.v(-1903188569);
            } else {
                composer.v(-1903188568);
                strB = h.b(kj0.h.R, new Object[]{strJoinToString$default}, composer, 0);
            }
            composer.t();
            if (strB == null) {
                composer.v(1739725728);
                strA = h.a(kj0.h.Q, composer, 0);
                composer.t();
            } else {
                composer.v(1739717947);
                composer.t();
                strA = strB;
            }
            composer.t();
        } else if (networkError instanceof NetworkError.ExpectationFailedError) {
            composer.v(1739729406);
            strA = h.a(kj0.h.x, composer, 0);
            composer.t();
        } else {
            composer.v(1739732542);
            strA = h.a(kj0.h.w, composer, 0);
            composer.t();
        }
        Pair<String, i2.d> pair = new Pair<>(strA, pk0.k.k(u7.a, composer, u7.b).H(composer, 0));
        composer.t();
        if (d.P()) {
            d.X();
        }
        return pair;
    }

    @JvmName(name = "getColor")
    private static final long l(ConversationEntryStatus conversationEntryStatus, Composer composer, int i) {
        long timestamp;
        if (d.P()) {
            d.Y(1902544084, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.<get-color> (OutboundFooter.kt:76)");
        }
        if (a.a[conversationEntryStatus.ordinal()] == 1) {
            composer.v(-1311199751);
            timestamp = u7.a.a(composer, u7.b).q();
            composer.t();
        } else {
            composer.v(-1311197891);
            timestamp = pk0.k.j(u7.a, composer, u7.b).getChatFeed().getTimestamp();
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return timestamp;
    }

    @JvmName(name = "getStyle")
    private static final z2 m(ConversationEntryStatus conversationEntryStatus, Composer composer, int i) {
        if (d.P()) {
            d.Y(2037889489, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.<get-style> (OutboundFooter.kt:83)");
        }
        composer.v(-93283023);
        z2 z2VarC = z2.c(u7.a.e(composer, u7.b).e(), 0L, 0L, a.a[conversationEntryStatus.ordinal()] == 1 ? d0.b.g() : d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null);
        composer.t();
        if (d.P()) {
            d.X();
        }
        return z2VarC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Pair<String, i2.d> n(ConversationEntryStatus conversationEntryStatus, NetworkError networkError, AttachmentConfiguration attachmentConfiguration, AttachmentType attachmentType, Composer composer, int i) throws NoWhenBranchMatchedException {
        Pair<String, i2.d> pairK;
        if (d.P()) {
            d.Y(728232367, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.statusResources (OutboundFooter.kt:95)");
        }
        switch (a.a[conversationEntryStatus.ordinal()]) {
            case 1:
            case 6:
                composer.v(-248337891);
                pairK = k(networkError, attachmentConfiguration, attachmentType, composer, (i >> 3) & 1022);
                composer.t();
                break;
            case 2:
                composer.v(-248356788);
                pairK = new Pair<>(h.a(kj0.h.A, composer, 0), pk0.k.k(u7.a, composer, u7.b).J(composer, 0));
                composer.t();
                break;
            case 3:
                composer.v(-248352506);
                pairK = new Pair<>(h.a(kj0.h.B, composer, 0), pk0.k.k(u7.a, composer, u7.b).K(composer, 0));
                composer.t();
                break;
            case 4:
                composer.v(-248348245);
                pairK = new Pair<>(h.a(kj0.h.v, composer, 0), pk0.k.k(u7.a, composer, u7.b).K(composer, 0));
                composer.t();
                break;
            case 5:
                composer.v(-248343994);
                pairK = new Pair<>(h.a(kj0.h.z, composer, 0), pk0.k.k(u7.a, composer, u7.b).I(composer, 0));
                composer.t();
                break;
            default:
                composer.v(-248358004);
                composer.t();
                throw new NoWhenBranchMatchedException();
        }
        if (d.P()) {
            d.X();
        }
        return pairK;
    }
}
