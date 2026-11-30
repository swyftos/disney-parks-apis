package p003jj0;

import android.net.Uri;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.k1;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.ui.e;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReference;
import e3.h;
import i1.jg;
import i1.q0;
import i1.r0;
import i1.s0;
import i1.y0;
import i1.z7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.e0;
import n3.z;
import o0.g;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import u3.j;
import v1.v;
import zj0.a;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a?\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "Lkotlin/Function1;", "", "", "onSelection", "j", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "", "index", "Landroid/net/Uri;", "uri", AnnotatedPrivateKey.LABEL, "f", "(ILandroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCitationsFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CitationsFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/CitationsFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,91:1\n1282#2,6:92\n*S KotlinDebug\n*F\n+ 1 CitationsFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/CitationsFooterKt\n*L\n73#1:92,6\n*E\n"})
public final class c0 {
    private static final void f(final int i, final Uri uri, final String str, final Function1<? super String, Unit> function1, m mVar, final int i2) {
        int i3;
        String host;
        m mVarA = mVar.A(-569222969);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.w(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.P(uri) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            if (w.P()) {
                w.Y(-569222969, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationButton (CitationsFooter.kt:56)");
            }
            if (str == null) {
                host = uri != null ? uri.getHost() : null;
            } else {
                host = str;
            }
            if (host == null) {
                mVarA.s(-1190426181);
            } else {
                mVarA.s(-1190426180);
                int i4 = i3;
                r0 r0Var = r0.a;
                z7 z7Var = z7.a;
                int i5 = z7.b;
                boolean z = false;
                q0 q0VarB = r0Var.b(k.j(z7Var, mVarA, i5).getChatFeed().getCitationButtonBackground(), k.j(z7Var, mVarA, i5).getChatFeed().getCitationButtonText(), k.j(z7Var, mVarA, i5).getChatFeed().getCitationButtonBackground(), k.j(z7Var, mVarA, i5).getChatFeed().getCitationButtonText(), mVarA, r0.r << 12, 0);
                final String strB = h.b(ui0.h.u, new Object[]{Integer.valueOf(i + 1), host}, mVarA, 0);
                g gVarD = o0.h.d(a.d.a.c());
                s2 s2VarE = p2.e(a.c.a.f());
                if ((i4 & 7168) == 2048) {
                    z = true;
                }
                boolean zP = z | mVarA.P(uri);
                Object objN = mVarA.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function0() { // from class: jj0.z
                        public final Object invoke() {
                            return c0.g(function1, uri);
                        }
                    };
                    mVarA.G(objN);
                }
                y0.m((Function0) objN, (e) null, false, gVarD, q0VarB, (s0) null, (t) null, s2VarE, (f0.m) null, v.e(1764990892, true, new Function3() { // from class: jj0.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return c0.h(strB, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 817889280, 358);
                mVarA = mVarA;
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.b0
                public final Object invoke(Object obj, Object obj2) {
                    return c0.i(i, uri, str, function1, i2, (m) obj, ((Integer) obj2).intValue());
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
    public static final Unit h(String str, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(1764990892, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationButton.<anonymous>.<anonymous> (CitationsFooter.kt:74)");
            }
            jg.j(str, (e) null, 0L, (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVar, z7.b).e(), mVar, 0, 0, 131070);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(int i, Uri uri, String str, Function1 function1, int i2, m mVar, int i3) {
        f(i, uri, str, function1, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void j(@NotNull final CitationContent citationContent, @NotNull final Function1<? super String, Unit> function1, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(citationContent, "citationContent");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        m mVarA = mVar.A(-429740430);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(citationContent) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-429740430, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationFooter (CitationsFooter.kt:31)");
            }
            final List citations = citationContent.getCitations();
            e eVarH = androidx.compose.foundation.layout.i3.h(e.a, 0.0f, 1, (Object) null);
            a.c cVar = a.c.a;
            e eVarP = p2.p(eVarH, 0.0f, cVar.f(), 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            float f = cVar.f();
            b2.e.a aVar = b2.e.a;
            androidx.compose.foundation.layout.y0.g(eVarP, jVar.s(f, aVar.k()), jVar.t(cVar.f(), aVar.l()), (b2.e.c) null, 0, 0, v.e(1989994157, true, new Function3() { // from class: jj0.x
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return c0.k(citations, function1, (k1) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 1573302, 56);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.y
                public final Object invoke(Object obj, Object obj2) {
                    return c0.l(citationContent, function1, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(List list, Function1 function1, k1 k1Var, m mVar, int i) {
        Function1 function2;
        m mVar2;
        Intrinsics.checkNotNullParameter(k1Var, "$this$FlowRow");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(1989994157, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.CitationFooter.<anonymous> (CitationsFooter.kt:41)");
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                CitedReference.LinkCitedReference citedReference = ((Citation) list.get(i2)).getCitedReference();
                CitedReference.LinkCitedReference linkCitedReference = citedReference instanceof CitedReference.LinkCitedReference ? citedReference : null;
                if (linkCitedReference == null) {
                    mVar.s(1781890599);
                    mVar.q();
                    function2 = function1;
                    mVar2 = mVar;
                } else {
                    mVar.s(1781890600);
                    function2 = function1;
                    mVar2 = mVar;
                    f(i2, linkCitedReference.getLink().getUri(), linkCitedReference.getLabel(), function2, mVar2, 0);
                    mVar2.q();
                }
                i2++;
                function1 = function2;
                mVar = mVar2;
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(CitationContent citationContent, Function1 function1, int i, m mVar, int i2) {
        j(citationContent, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
