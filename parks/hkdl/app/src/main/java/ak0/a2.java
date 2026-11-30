package ak0;

import android.net.Uri;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import com.venuenext.vncoredata.data.Device;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import g1.af;
import g1.k7;
import g1.u7;
import i2.C0108v;
import java.io.File;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import p003zj0.BubbleColors;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "isLocal", "", "entryId", "title", "Landroid/net/Uri;", "uri", "Ljava/io/File;", StorageUtil.StorageKeyNames.IMAGE, "", "f", "(ZLjava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/io/File;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroid/net/Uri;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRichLinkEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichLinkEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/RichLinkEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,164:1\n70#2:165\n68#2,8:166\n77#2:242\n80#3,6:174\n87#3,3:189\n90#3,2:198\n80#3,6:208\n87#3,3:223\n90#3,2:232\n94#3:237\n94#3:241\n80#3,6:254\n87#3,3:269\n90#3,2:278\n94#3:283\n391#4,9:180\n400#4:200\n391#4,9:214\n400#4,3:234\n401#4,2:239\n391#4,9:260\n400#4,3:280\n4360#5,6:192\n4360#5,6:226\n4360#5,6:272\n49#6:201\n87#7,6:202\n94#7:238\n87#7:243\n83#7,10:244\n94#7:284\n*S KotlinDebug\n*F\n+ 1 RichLinkEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/RichLinkEntryKt\n*L\n88#1:165\n88#1:166,8\n88#1:242\n88#1:174,6\n88#1:189,3\n88#1:198,2\n92#1:208,6\n92#1:223,3\n92#1:232,2\n92#1:237\n88#1:241\n56#1:254,6\n56#1:269,3\n56#1:278,2\n56#1:283\n88#1:180,9\n88#1:200\n92#1:214,9\n92#1:234,3\n88#1:239,2\n56#1:260,9\n56#1:280,3\n88#1:192,6\n92#1:226,6\n56#1:272,6\n93#1:201\n92#1:202,6\n92#1:238\n56#1:243\n56#1:244,10\n56#1:284\n*E\n"})
public final class a2 {
    private static final void d(Modifier modifier, final String str, final Uri uri, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Composer composerD = composer.D(-1697883988);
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
            i3 |= composerD.R(uri) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1697883988, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.InfoBar (RichLinkEntry.kt:83)");
            }
            u7 u7Var = u7.a;
            int i5 = u7.b;
            long receivedBubbleText = pk0.k.j(u7Var, composerD, i5).getChatFeed().getReceivedBubbleText();
            float fA = pk0.a.b.a.a();
            Modifier.a aVar = Modifier.a;
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierN = androidx.compose.foundation.layout.o2.n(aVar, cVar.a());
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.f(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierN);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            Modifier modifierR = androidx.compose.foundation.layout.o2.r(aVar, 0.0f, 0.0f, u3.h.h(cVar.f() + fA), 0.0f, 11, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.t(cVar.e(), aVar2.i()), aVar2.k(), composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            int i6 = (i3 << 3) & 112;
            af.g(str, modifier4, receivedBubbleText, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composerD, i5).c(), composerD, ((i3 >> 3) & 14) | i6, 0, 131064);
            Composer composer3 = composerD;
            String authority = uri != null ? uri.getAuthority() : null;
            if (authority == null) {
                composer3.v(12703752);
                composer3.t();
            } else {
                composer3.v(12703753);
                af.g(authority, modifier4, receivedBubbleText, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composer3, i5).e(), composer3, i6, 0, 131064);
                composer3 = composer3;
                composer3.t();
            }
            composer3.l();
            k7.d(pk0.k.k(u7Var, composer3, i5).j(composer3, 0), (String) null, g3.r(aVar, fA), C0108v.b(pk0.k.j(u7Var, composer3, i5).getCommon().getIconBackgroundSecondary(), pk0.k.k(u7Var, composer3, i5).j(composer3, 0)), composer3, 432, 0);
            composer2 = composer3;
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.z1
                public final Object invoke(Object obj, Object obj2) {
                    return a2.e(modifier3, str, uri, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, String str, Uri uri, int i, int i2, Composer composer, int i3) {
        d(modifier, str, uri, composer, k1.k2.a(i | 1), i2);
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
    public static final void f(final boolean z, final String str, final String str2, final Uri uri, File file, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        boolean z2;
        int i3;
        File file2;
        boolean z3;
        final File file3;
        d3 d3VarF;
        final File file4;
        Modifier.a aVar;
        boolean z4;
        final Modifier modifierY;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, "title");
        Composer composerD = composer.D(1052781223);
        if ((i & 6) == 0) {
            z2 = z;
            i3 = (composerD.w(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(uri) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                file2 = file;
                i3 |= composerD.R(file2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i4 != 0) {
                    file4 = null;
                } else {
                    file4 = file2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1052781223, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.RichLinkEntry (RichLinkEntry.kt:40)");
                }
                aVar = Modifier.a;
                z4 = file4 != null;
                if (z4) {
                    modifierY = g3.h(aVar, 0.0f, 1, (Object) null);
                } else {
                    if (!z4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    modifierY = g3.y(aVar, pk0.a.e.a.b(), 0.0f, 2, (Object) null);
                }
                BubbleColors bubbleColorsU = p003zj0.y0.u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                androidx.compose.foundation.layout.r2 r2VarE = androidx.compose.foundation.layout.o2.e(pk0.a.a.a());
                s1.b bVarE = s1.v.e(655259718, true, new Function2() { // from class: ak0.x1
                    public final Object invoke(Object obj, Object obj2) {
                        return a2.g(file4, modifierY, str2, uri, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
                int i5 = i3 << 3;
                File file5 = file4;
                p003zj0.y0.h(null, z2, str, bubbleColorsU, null, r2VarE, 0.0f, false, null, bVarE, composerD, (i5 & 112) | 818085888 | (i5 & 896), 337);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                file3 = file5;
            } else {
                composerD.r();
                file3 = file2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return a2.h(z, str, str2, uri, file3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z3, i3 & 1)) {
            if (i4 != 0) {
                file4 = null;
            } else {
                file4 = file2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1052781223, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.RichLinkEntry (RichLinkEntry.kt:40)");
            }
            aVar = Modifier.a;
            if (file4 != null) {
            }
            if (z4) {
                modifierY = g3.h(aVar, 0.0f, 1, (Object) null);
            } else {
                if (!z4) {
                    throw new NoWhenBranchMatchedException();
                }
                modifierY = g3.y(aVar, pk0.a.e.a.b(), 0.0f, 2, (Object) null);
            }
            BubbleColors bubbleColorsU2 = p003zj0.y0.u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
            androidx.compose.foundation.layout.r2 r2VarE2 = androidx.compose.foundation.layout.o2.e(pk0.a.a.a());
            s1.b bVarE2 = s1.v.e(655259718, true, new Function2() { // from class: ak0.x1
                public final Object invoke(Object obj, Object obj2) {
                    return a2.g(file4, modifierY, str2, uri, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54);
            int i6 = i3 << 3;
            File file6 = file4;
            p003zj0.y0.h(null, z2, str, bubbleColorsU2, null, r2VarE2, 0.0f, false, null, bVarE2, composerD, (i6 & 112) | 818085888 | (i6 & 896), 337);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            file3 = file6;
        } else {
            composerD.r();
            file3 = file2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.y1
                public final Object invoke(Object obj, Object obj2) {
                    return a2.h(z, str, str2, uri, file3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(File file, Modifier modifier, String str, Uri uri, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(655259718, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.RichLinkEntry.<anonymous> (RichLinkEntry.kt:55)");
            }
            y1.e.b bVarG = y1.e.a.g();
            androidx.compose.foundation.layout.i.f fVarH = androidx.compose.foundation.layout.i.a.h();
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(fVarH, bVarG, composer, 54);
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            if (file == null) {
                composer.v(-2109942658);
                composer.t();
            } else {
                composer.v(-2109942657);
                Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
                pk0.a.e eVar = pk0.a.e.a;
                p003zj0.v.k(g3.v(modifierH, 0.0f, eVar.h(), 0.0f, eVar.e(), 5, (Object) null), file, null, null, null, b3.h.a(kj0.h.p0, composer, 0), composer, 0, 28);
                composer.t();
            }
            d(modifier, str, uri, composer, 0, 0);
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(boolean z, String str, String str2, Uri uri, File file, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        f(z, str, str2, uri, file, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
