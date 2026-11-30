package n1;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import e3.h;
import g3.g0;
import g3.u;
import i1.jg;
import i1.z7;
import j3.o0;
import java.util.List;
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
import l2.d;
import l2.q;
import n3.a0;
import n3.e0;
import n3.m;
import n3.z;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import rk0.c;
import u3.j;
import u3.k;
import u3.s;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u0017*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u0017*\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\"\u0018\u0010!\u001a\u00020\u001e*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0018\u0010%\u001a\u00020\"*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "", "timestamp", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "error", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "fileType", "", "showFooter", "", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;ZLn1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "", TextBundle.TEXT_ENTRY, "e", "(Landroidx/compose/ui/e;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Ln1/m;II)V", "group", "Lkotlin/Pair;", "Ll2/d;", "n", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;Ln1/m;I)Lkotlin/Pair;", "attachmentType", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;Ln1/m;I)Lkotlin/Pair;", "Landroidx/compose/ui/graphics/i0;", "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Ln1/m;I)J", "color", "Lj3/g3;", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Ln1/m;I)Lj3/g3;", "style", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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

    private static final void e(e eVar, final String str, final ConversationEntryStatus conversationEntryStatus, m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        m mVarA = mVar.A(-1213626392);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.w(conversationEntryStatus.ordinal()) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-1213626392, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterText (OutboundFooter.kt:70)");
            }
            int i5 = (i3 >> 6) & 14;
            int i6 = ((i3 >> 3) & 14) | ((i3 << 3) & 112);
            mVar2 = mVarA;
            e eVar5 = eVar4;
            jg.j(str, eVar5, l(conversationEntryStatus, mVarA, i5), (i3) null, 0L, (z) null, (e0) null, (m) null, 0L, (k) null, j.h(j.b.c()), 0L, 0, false, 0, 0, (Function1) null, m(conversationEntryStatus, mVarA, i5), mVar2, i6, 0, 130040);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: cl0.c1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.f(eVar3, str, conversationEntryStatus, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e eVar, String str, ConversationEntryStatus conversationEntryStatus, int i, int i2, m mVar, int i3) {
        e(eVar, str, conversationEntryStatus, mVar, b3.a(i | 1), i2);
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
    public static final void g(@NotNull final ConversationEntryStatus conversationEntryStatus, final long j, @Nullable final NetworkError networkError, @NotNull final AttachmentConfiguration attachmentConfiguration, @Nullable final AttachmentType attachmentType, boolean z, @Nullable m mVar, final int i, final int i2) {
        int i3;
        NetworkError networkError2;
        boolean z2;
        int i4;
        boolean z3;
        w3 w3VarC;
        final Pair<String, d> pairN;
        final String strL;
        Object objN;
        m.a aVar;
        boolean zP;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        Intrinsics.checkNotNullParameter(conversationEntryStatus, "status");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        m mVarA2 = mVar.A(-341508925);
        if ((i & 6) == 0) {
            i3 = (mVarA2.w(conversationEntryStatus.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.x(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            networkError2 = networkError;
            i3 |= mVarA2.P(networkError2) ? 256 : 128;
        } else {
            networkError2 = networkError;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA2.P(attachmentConfiguration) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA2.w(attachmentType == null ? -1 : attachmentType.ordinal()) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i3 |= mVarA2.t(z2) ? 131072 : 65536;
            }
            i4 = i3;
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i4 & 1)) {
                if (i5 != 0) {
                    z2 = true;
                }
                if (w.P()) {
                    w.Y(-341508925, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.OutboundFooter (OutboundFooter.kt:43)");
                }
                int i6 = i4 >> 3;
                pairN = n(conversationEntryStatus, networkError2, attachmentConfiguration, attachmentType, mVarA2, (i4 & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168));
                mVarA2 = mVarA2;
                strL = c.a.l(j);
                b2.e.a aVar2 = b2.e.a;
                b2.e.c cVarI = aVar2.i();
                androidx.compose.foundation.layout.j.e eVarS = androidx.compose.foundation.layout.j.a.s(sl0.a.c.a.e(), aVar2.j());
                e.a aVar3 = e.a;
                e eVarH = androidx.compose.foundation.layout.i3.h(aVar3, 0.0f, 1, (Object) null);
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: cl0.z0
                        public final Object invoke(Object obj) {
                            return d1.h((e) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarP = q.p(eVarH, z2, (Function1) objN);
                zP = mVarA2.P(pairN) | mVarA2.changed(strL);
                objN2 = mVarA2.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: cl0.a1
                        public final Object invoke(Object obj) {
                            return d1.i(pairN, strL, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarF = u.f(eVarP, false, (Function1) objN2, 1, (Object) null);
                d0 d0VarB = c3.b(eVarS, cVarI, mVarA2, 54);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                e eVarE = androidx.compose.ui.c.e(mVarA2, eVarF);
                g.a aVar4 = g.k0;
                function0A = aVar4.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar4.e());
                z4.b(mVarA, i0VarF, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar4.f());
                int i7 = (i4 << 6) & 896;
                e(g3.a.a(aVar3, 1.0f, false), (String) pairN.getFirst(), conversationEntryStatus, mVarA2, i7, 0);
                e(null, h.a(nk0.h.smi_misc_separator, mVarA2, 0), conversationEntryStatus, mVarA2, i7, 1);
                e(null, strL, conversationEntryStatus, mVarA2, i7, 1);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final boolean z4 = z2;
                w3VarC.a(new Function2() { // from class: cl0.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.j(conversationEntryStatus, j, networkError, attachmentConfiguration, attachmentType, z4, i, i2, (m) obj, ((Integer) obj2).intValue());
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
        if (mVarA2.e(z3, i4 & 1)) {
            if (i5 != 0) {
                z2 = true;
            }
            if (w.P()) {
                w.Y(-341508925, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.OutboundFooter (OutboundFooter.kt:43)");
            }
            int i8 = i4 >> 3;
            pairN = n(conversationEntryStatus, networkError2, attachmentConfiguration, attachmentType, mVarA2, (i4 & 14) | (i8 & 112) | (i8 & 896) | (i8 & 7168));
            mVarA2 = mVarA2;
            strL = c.a.l(j);
            b2.e.a aVar5 = b2.e.a;
            b2.e.c cVarI2 = aVar5.i();
            androidx.compose.foundation.layout.j.e eVarS2 = androidx.compose.foundation.layout.j.a.s(sl0.a.c.a.e(), aVar5.j());
            e.a aVar6 = e.a;
            e eVarH2 = androidx.compose.foundation.layout.i3.h(aVar6, 0.0f, 1, (Object) null);
            objN = mVarA2.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: cl0.z0
                    public final Object invoke(Object obj) {
                        return d1.h((e) obj);
                    }
                };
                mVarA2.G(objN);
            }
            e eVarP2 = q.p(eVarH2, z2, (Function1) objN);
            zP = mVarA2.P(pairN) | mVarA2.changed(strL);
            objN2 = mVarA2.N();
            if (zP) {
                objN2 = new Function1() { // from class: cl0.a1
                    public final Object invoke(Object obj) {
                        return d1.i(pairN, strL, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: cl0.a1
                    public final Object invoke(Object obj) {
                        return d1.i(pairN, strL, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            e eVarF2 = u.f(eVarP2, false, (Function1) objN2, 1, (Object) null);
            d0 d0VarB2 = c3.b(eVarS2, cVarI2, mVarA2, 54);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarF2);
            g.a aVar7 = g.k0;
            function0A = aVar7.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar7.e());
            z4.b(mVarA, i0VarF2, aVar7.g());
            function2B = aVar7.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar7.f());
            int i9 = (i4 << 6) & 896;
            e(g3.a.a(aVar6, 1.0f, false), (String) pairN.getFirst(), conversationEntryStatus, mVarA2, i9, 0);
            e(null, h.a(nk0.h.smi_misc_separator, mVarA2, 0), conversationEntryStatus, mVarA2, i9, 1);
            e(null, strL, conversationEntryStatus, mVarA2, i9, 1);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final boolean z5 = z2;
            w3VarC.a(new Function2() { // from class: cl0.b1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.j(conversationEntryStatus, j, networkError, attachmentConfiguration, attachmentType, z5, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e h(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "$this$visible");
        return u1.a(e.a, w1.Max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Pair pair, String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, pair.getFirst() + " - " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ConversationEntryStatus conversationEntryStatus, long j, NetworkError networkError, AttachmentConfiguration attachmentConfiguration, AttachmentType attachmentType, boolean z, int i, int i2, m mVar, int i3) {
        g(conversationEntryStatus, j, networkError, attachmentConfiguration, attachmentType, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    private static final Pair<String, d> k(NetworkError networkError, AttachmentConfiguration attachmentConfiguration, AttachmentType attachmentType, m mVar, int i) {
        String strA;
        List image;
        String strJoinToString$default;
        List listTake;
        if (w.P()) {
            w.Y(-1043998612, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.errorResources (OutboundFooter.kt:109)");
        }
        mVar.s(1739734366);
        if (networkError instanceof NetworkError.FileSizeLimitError) {
            mVar.s(1739688557);
            strA = h.b(nk0.h.smi_file_size_exceeded, new Object[]{((NetworkError.FileSizeLimitError) networkError).getFileSizeLimit() + h.a(nk0.h.smi_file_size_megabyte, mVar, 0)}, mVar, 0);
            mVar.q();
        } else if (networkError instanceof NetworkError.PreconditionFailedError) {
            mVar.s(1739695699);
            strA = h.a(nk0.h.smi_delivery_status_error_unsupportedMediaType, mVar, 0);
            mVar.q();
        } else if (networkError instanceof NetworkError.UnsupportedFileTypeError) {
            mVar.s(-1903859222);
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
                mVar.s(-1903188569);
            } else {
                mVar.s(-1903188568);
                strB = h.b(nk0.h.smi_file_format_unsupported_alternate, new Object[]{strJoinToString$default}, mVar, 0);
            }
            mVar.q();
            if (strB == null) {
                mVar.s(1739725728);
                strA = h.a(nk0.h.smi_file_format_unsupported, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1739717947);
                mVar.q();
                strA = strB;
            }
            mVar.q();
        } else if (networkError instanceof NetworkError.ExpectationFailedError) {
            mVar.s(1739729406);
            strA = h.a(nk0.h.smi_delivery_status_error_additional_information_required, mVar, 0);
            mVar.q();
        } else {
            mVar.s(1739732542);
            strA = h.a(nk0.h.smi_delivery_status_error, mVar, 0);
            mVar.q();
        }
        Pair<String, d> pair = new Pair<>(strA, sl0.k.k(z7.a, mVar, z7.b).H(mVar, 0));
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return pair;
    }

    @JvmName(name = "getColor")
    private static final long l(ConversationEntryStatus conversationEntryStatus, m mVar, int i) {
        long timestamp;
        if (w.P()) {
            w.Y(1902544084, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.<get-color> (OutboundFooter.kt:76)");
        }
        if (a.a[conversationEntryStatus.ordinal()] == 1) {
            mVar.s(-1311199751);
            timestamp = z7.a.a(mVar, z7.b).t();
            mVar.q();
        } else {
            mVar.s(-1311197891);
            timestamp = sl0.k.j(z7.a, mVar, z7.b).getChatFeed().getTimestamp();
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return timestamp;
    }

    @JvmName(name = "getStyle")
    private static final j3.g3 m(ConversationEntryStatus conversationEntryStatus, m mVar, int i) {
        if (w.P()) {
            w.Y(2037889489, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.<get-style> (OutboundFooter.kt:83)");
        }
        mVar.s(-93283023);
        j3.g3 g3VarC = j3.g3.c(z7.a.e(mVar, z7.b).g(), 0L, 0L, a.a[conversationEntryStatus.ordinal()] == 1 ? e0.b.g() : e0.b.f(), (z) null, (a0) null, (m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null);
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return g3VarC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Pair<String, d> n(ConversationEntryStatus conversationEntryStatus, NetworkError networkError, AttachmentConfiguration attachmentConfiguration, AttachmentType attachmentType, m mVar, int i) throws NoWhenBranchMatchedException {
        Pair<String, d> pairK;
        if (w.P()) {
            w.Y(728232367, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.statusResources (OutboundFooter.kt:95)");
        }
        switch (a.a[conversationEntryStatus.ordinal()]) {
            case 1:
            case 6:
                mVar.s(-248337891);
                pairK = k(networkError, attachmentConfiguration, attachmentType, mVar, (i >> 3) & 1022);
                mVar.q();
                break;
            case 2:
                mVar.s(-248356788);
                pairK = new Pair<>(h.a(nk0.h.smi_delivery_status_sending, mVar, 0), sl0.k.k(z7.a, mVar, z7.b).J(mVar, 0));
                mVar.q();
                break;
            case 3:
                mVar.s(-248352506);
                pairK = new Pair<>(h.a(nk0.h.smi_delivery_status_sent, mVar, 0), sl0.k.k(z7.a, mVar, z7.b).K(mVar, 0));
                mVar.q();
                break;
            case 4:
                mVar.s(-248348245);
                pairK = new Pair<>(h.a(nk0.h.smi_delivery_status_delivered, mVar, 0), sl0.k.k(z7.a, mVar, z7.b).K(mVar, 0));
                mVar.q();
                break;
            case 5:
                mVar.s(-248343994);
                pairK = new Pair<>(h.a(nk0.h.smi_delivery_status_read, mVar, 0), sl0.k.k(z7.a, mVar, z7.b).I(mVar, 0));
                mVar.q();
                break;
            default:
                mVar.s(-248358004);
                mVar.q();
                throw new NoWhenBranchMatchedException();
        }
        if (w.P()) {
            w.X();
        }
        return pairK;
    }
}
