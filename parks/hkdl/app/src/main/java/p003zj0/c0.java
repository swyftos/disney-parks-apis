package p003zj0;

import android.net.Uri;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j1;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.x0;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import b3.h;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReference;
import com.twobigears.audio360.AudioEngine;
import e0.m;
import g1.af;
import g1.r0;
import g1.s0;
import g1.t0;
import g1.u7;
import g1.z0;
import java.util.List;
import k1.d3;
import k1.k2;
import k3.d0;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.g;
import o0.i3;
import pk0.a;
import pk0.k;
import r3.j;
import s1.v;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a?\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "Lkotlin/Function1;", "", "", "onSelection", "j", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "index", "Landroid/net/Uri;", "uri", "label", "f", "(ILandroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCitationsFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CitationsFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/CitationsFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,91:1\n1282#2,6:92\n*S KotlinDebug\n*F\n+ 1 CitationsFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/CitationsFooterKt\n*L\n73#1:92,6\n*E\n"})
public final class c0 {
    private static final void f(final int i, final Uri uri, final String str, final Function1<? super String, Unit> function1, Composer composer, final int i2) {
        int i3;
        String host;
        Composer composerD = composer.D(-569222969);
        if ((i2 & 6) == 0) {
            i3 = (composerD.z(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.R(uri) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.changed(str) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerD.R(function1) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            if (d.P()) {
                d.Y(-569222969, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationButton (CitationsFooter.kt:56)");
            }
            if (str == null) {
                host = uri != null ? uri.getHost() : null;
            } else {
                host = str;
            }
            if (host == null) {
                composerD.v(-1190426181);
            } else {
                composerD.v(-1190426180);
                int i4 = i3;
                s0 s0Var = s0.a;
                u7 u7Var = u7.a;
                int i5 = u7.b;
                boolean z = false;
                r0 r0VarB = s0Var.b(k.j(u7Var, composerD, i5).getChatFeed().getCitationButtonBackground(), k.j(u7Var, composerD, i5).getChatFeed().getCitationButtonText(), k.j(u7Var, composerD, i5).getChatFeed().getCitationButtonBackground(), k.j(u7Var, composerD, i5).getChatFeed().getCitationButtonText(), composerD, s0.r << 12, 0);
                final String strB = h.b(kj0.h.u, new Object[]{Integer.valueOf(i + 1), host}, composerD, 0);
                g gVarD = n0.h.d(a.d.a.c());
                r2 r2VarE = o2.e(a.c.a.f());
                if ((i4 & 7168) == 2048) {
                    z = true;
                }
                boolean zR = z | composerD.R(uri);
                Object objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: zj0.z
                        public final Object invoke() {
                            return c0.g(function1, uri);
                        }
                    };
                    composerD.I(objO);
                }
                z0.m((Function0) objO, (Modifier) null, false, gVarD, r0VarB, (t0) null, (t) null, r2VarE, (m) null, v.e(1764990892, true, new Function3() { // from class: zj0.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return c0.h(strB, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 817889280, 358);
                composerD = composerD;
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.b0
                public final Object invoke(Object obj, Object obj2) {
                    return c0.i(i, uri, str, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function1 function1, Uri uri) {
        function1.invoke(String.valueOf(uri));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(1764990892, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationButton.<anonymous>.<anonymous> (CitationsFooter.kt:74)");
            }
            af.g(str, (Modifier) null, 0L, (i3) null, 0L, (y) null, (d0) null, (l) null, 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composer, u7.b).c(), composer, 0, 0, 131070);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(int i, Uri uri, String str, Function1 function1, int i2, Composer composer, int i3) {
        f(i, uri, str, function1, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void j(final CitationContent citationContent, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(citationContent, "citationContent");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        Composer composerD = composer.D(-429740430);
        if ((i & 6) == 0) {
            i2 = (composerD.R(citationContent) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-429740430, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationFooter (CitationsFooter.kt:31)");
            }
            final List citations = citationContent.getCitations();
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            a.c cVar = a.c.a;
            Modifier modifierP = o2.p(modifierH, 0.0f, cVar.f(), 1, (Object) null);
            i iVar = i.a;
            float f = cVar.f();
            e.a aVar = e.a;
            x0.g(modifierP, iVar.s(f, aVar.k()), iVar.t(cVar.f(), aVar.l()), (e.c) null, 0, 0, v.e(1989994157, true, new Function3() { // from class: zj0.x
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return c0.k(citations, function1, (j1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 1573302, 56);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.y
                public final Object invoke(Object obj, Object obj2) {
                    return c0.l(citationContent, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(List list, Function1 function1, j1 j1Var, Composer composer, int i) {
        Function1 function2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(j1Var, "$this$FlowRow");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(1989994157, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationFooter.<anonymous> (CitationsFooter.kt:41)");
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                CitedReference.LinkCitedReference citedReference = ((Citation) list.get(i2)).getCitedReference();
                CitedReference.LinkCitedReference linkCitedReference = citedReference instanceof CitedReference.LinkCitedReference ? citedReference : null;
                if (linkCitedReference == null) {
                    composer.v(1781890599);
                    composer.t();
                    function2 = function1;
                    composer2 = composer;
                } else {
                    composer.v(1781890600);
                    function2 = function1;
                    composer2 = composer;
                    f(i2, linkCitedReference.getLink().getUri(), linkCitedReference.getLabel(), function2, composer2, 0);
                    composer2.t();
                }
                i2++;
                function1 = function2;
                composer = composer2;
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(CitationContent citationContent, Function1 function1, int i, Composer composer, int i2) {
        j(citationContent, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
