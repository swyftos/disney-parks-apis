package dl0;

import android.net.Uri;
import i1.jg;
import i1.p7;
import i1.z7;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0077v;
import n1.BubbleColors;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "isLocal", "", "entryId", MessageBundle.TITLE_ENTRY, "Landroid/net/Uri;", "uri", "Ljava/io/File;", "image", "", "f", "(ZLjava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/io/File;Ln1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "d", "(Landroidx/compose/ui/e;Ljava/lang/String;Landroid/net/Uri;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRichLinkEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichLinkEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/RichLinkEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,164:1\n70#2:165\n68#2,8:166\n77#2:242\n80#3,6:174\n87#3,3:189\n90#3,2:198\n80#3,6:208\n87#3,3:223\n90#3,2:232\n94#3:237\n94#3:241\n80#3,6:254\n87#3,3:269\n90#3,2:278\n94#3:283\n391#4,9:180\n400#4:200\n391#4,9:214\n400#4,3:234\n401#4,2:239\n391#4,9:260\n400#4,3:280\n4360#5,6:192\n4360#5,6:226\n4360#5,6:272\n49#6:201\n87#7,6:202\n94#7:238\n87#7:243\n83#7,10:244\n94#7:284\n*S KotlinDebug\n*F\n+ 1 RichLinkEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/RichLinkEntryKt\n*L\n88#1:165\n88#1:166,8\n88#1:242\n88#1:174,6\n88#1:189,3\n88#1:198,2\n92#1:208,6\n92#1:223,3\n92#1:232,2\n92#1:237\n88#1:241\n56#1:254,6\n56#1:269,3\n56#1:278,2\n56#1:283\n88#1:180,9\n88#1:200\n92#1:214,9\n92#1:234,3\n88#1:239,2\n56#1:260,9\n56#1:280,3\n88#1:192,6\n92#1:226,6\n56#1:272,6\n93#1:201\n92#1:202,6\n92#1:238\n56#1:243\n56#1:244,10\n56#1:284\n*E\n"})
public final class a2 {
    private static final void d(androidx.compose.ui.e eVar, final String str, final Uri uri, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(-1697883988);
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
            i3 |= mVarA.P(uri) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1697883988, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.InfoBar (RichLinkEntry.kt:83)");
            }
            z7 z7Var = z7.a;
            int i5 = z7.b;
            long receivedBubbleText = sl0.k.j(z7Var, mVarA, i5).getChatFeed().getReceivedBubbleText();
            float fA = sl0.a.b.a.a();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            sl0.a.c cVar = sl0.a.c.a;
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(aVar, cVar.a());
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.f(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarN);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, 0.0f, 0.0f, x3.h.h(cVar.f() + fA), 0.0f, 11, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.t(cVar.e(), aVar2.i()), aVar2.k(), mVarA, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            int i6 = (i3 << 3) & 112;
            jg.j(str, eVar4, receivedBubbleText, (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVarA, i5).e(), mVarA, ((i3 >> 3) & 14) | i6, 0, 131064);
            n1.m mVar3 = mVarA;
            String authority = uri != null ? uri.getAuthority() : null;
            if (authority == null) {
                mVar3.s(12703752);
                mVar3.q();
            } else {
                mVar3.s(12703753);
                jg.j(authority, eVar4, receivedBubbleText, (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar3, i5).g(), mVar3, i6, 0, 131064);
                mVar3 = mVar3;
                mVar3.q();
            }
            mVar3.i();
            p7.d(sl0.k.k(z7Var, mVar3, i5).j(mVar3, 0), (String) null, androidx.compose.foundation.layout.i3.r(aVar, fA), C0077v.b(sl0.k.j(z7Var, mVar3, i5).getCommon().getIconBackgroundSecondary(), sl0.k.k(z7Var, mVar3, i5).j(mVar3, 0)), mVar3, 432, 0);
            mVar2 = mVar3;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.z1
                public final Object invoke(Object obj, Object obj2) {
                    return a2.e(eVar3, str, uri, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.compose.ui.e eVar, String str, Uri uri, int i, int i2, n1.m mVar, int i3) {
        d(eVar, str, uri, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void f(final boolean z, @NotNull final String str, @NotNull final String str2, @Nullable final Uri uri, @Nullable File file, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        boolean z2;
        int i3;
        File file2;
        boolean z3;
        final File file3;
        w3 w3VarC;
        final File file4;
        androidx.compose.ui.e.a aVar;
        boolean z4;
        final androidx.compose.ui.e eVarY;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, MessageBundle.TITLE_ENTRY);
        n1.m mVarA = mVar.A(1052781223);
        if ((i & 6) == 0) {
            z2 = z;
            i3 = (mVarA.t(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(uri) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                file2 = file;
                i3 |= mVarA.P(file2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i4 != 0) {
                    file4 = null;
                } else {
                    file4 = file2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1052781223, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.RichLinkEntry (RichLinkEntry.kt:40)");
                }
                aVar = androidx.compose.ui.e.a;
                z4 = file4 != null;
                if (z4) {
                    eVarY = androidx.compose.foundation.layout.i3.h(aVar, 0.0f, 1, (Object) null);
                } else {
                    if (!z4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    eVarY = androidx.compose.foundation.layout.i3.y(aVar, sl0.a.e.a.b(), 0.0f, 2, (Object) null);
                }
                BubbleColors bubbleColorsU = n1.y0.u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                androidx.compose.foundation.layout.s2 s2VarE = androidx.compose.foundation.layout.p2.e(sl0.a.a.a());
                v1.b bVarE = v1.v.e(655259718, true, new Function2() { // from class: dl0.x1
                    public final Object invoke(Object obj, Object obj2) {
                        return a2.g(file4, eVarY, str2, uri, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                int i5 = i3 << 3;
                File file5 = file4;
                n1.y0.h(null, z2, str, bubbleColorsU, null, s2VarE, 0.0f, false, null, bVarE, mVarA, (i5 & 112) | 818085888 | (i5 & 896), 337);
                if (n1.w.P()) {
                    n1.w.X();
                }
                file3 = file5;
            } else {
                mVarA.n();
                file3 = file2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: dl0.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return a2.h(z, str, str2, uri, file3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        file2 = file;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i4 != 0) {
                file4 = null;
            } else {
                file4 = file2;
            }
            if (n1.w.P()) {
                n1.w.Y(1052781223, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.RichLinkEntry (RichLinkEntry.kt:40)");
            }
            aVar = androidx.compose.ui.e.a;
            if (file4 != null) {
            }
            if (z4) {
                eVarY = androidx.compose.foundation.layout.i3.h(aVar, 0.0f, 1, (Object) null);
            } else {
                if (!z4) {
                    throw new NoWhenBranchMatchedException();
                }
                eVarY = androidx.compose.foundation.layout.i3.y(aVar, sl0.a.e.a.b(), 0.0f, 2, (Object) null);
            }
            BubbleColors bubbleColorsU2 = n1.y0.u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
            androidx.compose.foundation.layout.s2 s2VarE2 = androidx.compose.foundation.layout.p2.e(sl0.a.a.a());
            v1.b bVarE2 = v1.v.e(655259718, true, new Function2() { // from class: dl0.x1
                public final Object invoke(Object obj, Object obj2) {
                    return a2.g(file4, eVarY, str2, uri, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            int i6 = i3 << 3;
            File file6 = file4;
            n1.y0.h(null, z2, str, bubbleColorsU2, null, s2VarE2, 0.0f, false, null, bVarE2, mVarA, (i6 & 112) | 818085888 | (i6 & 896), 337);
            if (n1.w.P()) {
                n1.w.X();
            }
            file3 = file6;
        } else {
            mVarA.n();
            file3 = file2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.y1
                public final Object invoke(Object obj, Object obj2) {
                    return a2.h(z, str, str2, uri, file3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(File file, androidx.compose.ui.e eVar, String str, Uri uri, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(655259718, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.RichLinkEntry.<anonymous> (RichLinkEntry.kt:55)");
            }
            b2.e.b bVarG = b2.e.a.g();
            androidx.compose.foundation.layout.j.f fVarH = androidx.compose.foundation.layout.j.a.h();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarH, bVarG, mVar, 54);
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
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (file == null) {
                mVar.s(-2109942658);
                mVar.q();
            } else {
                mVar.s(-2109942657);
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, 0.0f, 1, (Object) null);
                sl0.a.e eVar2 = sl0.a.e.a;
                n1.v.k(androidx.compose.foundation.layout.i3.v(eVarH, 0.0f, eVar2.h(), 0.0f, eVar2.e(), 5, (Object) null), file, null, null, null, e3.h.a(nk0.h.smi_image_accessibility, mVar, 0), mVar, 0, 28);
                mVar.q();
            }
            d(eVar, str, uri, mVar, 0, 0);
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(boolean z, String str, String str2, Uri uri, File file, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        f(z, str, str2, uri, file, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
