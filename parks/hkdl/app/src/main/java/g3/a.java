package g3;

import androidx.compose.ui.graphics.v1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g2.g;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l0;
import n3.e;
import no0.c;
import o0.e2;
import oo0.d;
import p001lh0.C0087c;
import r3.k;
import r3.q;
import so0.b;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0010\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u000f\u001a)\u0010\u0011\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u000f\u001a)\u0010\u0012\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u000f\u001a/\u0010\u0015\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {MMEConstants.EMPTY, "Loo0/a;", "textNode", "Lg3/z2;", "style", "Ldh0/b;", "annotatorSettings", "Lg3/e;", "d", "(Ljava/lang/String;Loo0/a;Lg3/z2;Ldh0/b;)Lg3/e;", "Lg3/e$b;", "content", "node", MMEConstants.EMPTY, "b", "(Lg3/e$b;Ljava/lang/String;Loo0/a;Ldh0/b;)V", "c", "a", "f", MMEConstants.EMPTY, "children", "e", "(Lg3/e$b;Ljava/lang/String;Ljava/util/List;Ldh0/b;)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedStringKtx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringKtx.kt\ncom/mikepenz/markdown/annotator/AnnotatedStringKtxKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n295#2,2:329\n295#2,2:346\n1869#2,2:354\n1565#3:331\n1565#3:332\n1473#3,6:333\n1473#3,6:340\n1473#3,6:348\n1#4:339\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringKtx.kt\ncom/mikepenz/markdown/annotator/AnnotatedStringKtxKt\n*L\n88#1:329,2\n202#1:346,2\n249#1:354,2\n91#1:331\n114#1:332\n144#1:333,6\n181#1:340,6\n208#1:348,6\n*E\n"})
public final class a {
    public static final void a(e.b bVar, String str, oo0.a aVar, b bVar2) {
        Object next;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        Iterator it = aVar.getChildren().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((oo0.a) next).getType().a(), c.w.a()));
        oo0.a aVar2 = (oo0.a) next;
        if (aVar2 != null) {
            aVar = aVar2;
        }
        String strC = C0087c.c(aVar, str);
        l0 referenceLinkHandler = bVar2.getReferenceLinkHandler();
        if (referenceLinkHandler != null) {
            referenceLinkHandler.a(strC, strC);
        }
        int iS = bVar.s(new k.b(strC, bVar2.getLinkTextSpanStyle(), bVar2.getLinkInteractionListener()));
        try {
            bVar.m(strC);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.r(iS);
        }
    }

    public static final void b(e.b bVar, String str, oo0.a aVar, b bVar2) {
        l0 referenceLinkHandler;
        List children;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        oo0.a aVarA = d.a(aVar, c.r);
        List<oo0.a> listD = (aVarA == null || (children = aVarA.getChildren()) == null) ? null : C0087c.d(children);
        if (listD == null) {
            bVar.m(C0087c.c(aVar, str));
            return;
        }
        oo0.a aVar2 = (oo0.a) CollectionsKt.firstOrNull(listD);
        String strC = aVar2 != null ? C0087c.c(aVar2, str) : null;
        oo0.a aVarA2 = d.a(aVar, c.p);
        String strC2 = aVarA2 != null ? C0087c.c(aVarA2, str) : null;
        oo0.a aVarA3 = d.a(aVar, c.o);
        String strC3 = aVarA3 != null ? C0087c.c(aVarA3, str) : null;
        if (strC2 == null) {
            strC2 = strC3;
        }
        if (strC2 == null) {
            e(bVar, str, listD, bVar2);
            return;
        }
        if (strC != null && (referenceLinkHandler = bVar2.getReferenceLinkHandler()) != null) {
            referenceLinkHandler.a(strC, strC2);
        }
        int iS = bVar.s(new k.b(strC2, bVar2.getLinkTextSpanStyle(), bVar2.getLinkInteractionListener()));
        try {
            e(bVar, str, C0087c.h(listD, null, 1, null), bVar2);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.r(iS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public static final void c(e.b bVar, String str, oo0.a aVar, b bVar2) {
        List children;
        List<oo0.a> listD;
        String strB;
        List children2;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        boolean zAreEqual = Intrinsics.areEqual(aVar.getType(), c.t);
        oo0.a aVarA = d.a(aVar, c.o);
        if (zAreEqual) {
            oo0.a aVarA2 = d.a(aVar, c.r);
            if (aVarA2 == null || (children2 = aVarA2.getChildren()) == null) {
                listD = null;
            } else {
                listD = C0087c.d(children2);
            }
        } else if (aVarA == null || (children = aVarA.getChildren()) == null) {
            listD = null;
        } else {
            listD = C0087c.d(children);
        }
        if (listD == null || aVarA == null) {
            bVar.m(C0087c.c(aVar, str));
            return;
        }
        String strC = C0087c.c(aVarA, str);
        l0 referenceLinkHandler = bVar2.getReferenceLinkHandler();
        if (referenceLinkHandler == null || (strB = referenceLinkHandler.b(strC)) == null || strB.length() <= 0) {
            strB = null;
        }
        if (strB == null) {
            bVar.m(C0087c.c(aVar, str));
            return;
        }
        int iS = bVar.s(new k.b(strB, bVar2.getLinkTextSpanStyle(), bVar2.getLinkInteractionListener()));
        try {
            e(bVar, str, C0087c.h(listD, null, 1, null), bVar2);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.r(iS);
        }
    }

    public static final e d(String str, oo0.a aVar, z2 z2Var, b bVar) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "textNode");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Intrinsics.checkNotNullParameter(bVar, "annotatorSettings");
        e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
        bVar2.v(z2Var.P());
        f(bVar2, str, aVar, bVar);
        bVar2.q();
        return bVar2.w();
    }

    public static final void e(e.b bVar, String str, List<? extends oo0.a> list, b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(list, "children");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        Function3<e.b, String, oo0.a, Boolean> function3A = bVar2.getAnnotator().a();
        boolean eolAsNewLine = bVar2.getAnnotator().getConfig().getEolAsNewLine();
        while (true) {
            no0.a aVar = null;
            for (oo0.a aVar2 : list) {
                if (aVar == null || !Intrinsics.areEqual(aVar, aVar2.getType())) {
                    if (function3A == null || !((Boolean) function3A.invoke(bVar, str, aVar2)).booleanValue()) {
                        oo0.a parent = aVar2.getParent();
                        no0.a type = parent != null ? parent.getType() : null;
                        no0.a type2 = aVar2.getType();
                        if (Intrinsics.areEqual(type2, c.k)) {
                            f(bVar, str, aVar2, bVar2);
                        } else if (Intrinsics.areEqual(type2, c.v)) {
                            oo0.a aVarA = C0087c.a(aVar2, c.p);
                            if (aVarA != null) {
                                e2.a(bVar, "MARKDOWN_IMAGE_URL", C0087c.c(aVarA, str));
                            }
                        } else {
                            no0.a aVar3 = c.l;
                            if (Intrinsics.areEqual(type2, aVar3)) {
                                bVar.v(new j2(0L, 0L, (d0) null, y.c(y.b.a()), (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (h0) null, (g) null, 65527, (DefaultConstructorMarker) null));
                                f(bVar, str, aVar2, bVar2);
                                bVar.q();
                            } else {
                                no0.a aVar4 = c.m;
                                if (Intrinsics.areEqual(type2, aVar4)) {
                                    bVar.v(new j2(0L, 0L, d0.b.b(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (h0) null, (g) null, 65531, (DefaultConstructorMarker) null));
                                    f(bVar, str, aVar2, bVar2);
                                    bVar.q();
                                } else if (Intrinsics.areEqual(type2, b.b)) {
                                    bVar.v(new j2(0L, 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, k.b.b(), (v1) null, (h0) null, (g) null, 61439, (DefaultConstructorMarker) null));
                                    f(bVar, str, aVar2, bVar2);
                                    bVar.q();
                                } else if (Intrinsics.areEqual(type2, c.i)) {
                                    bVar.v(bVar2.getCodeSpanStyle());
                                    bVar.h(' ');
                                    e(bVar, str, C0087c.d(aVar2.getChildren()), bVar2);
                                    bVar.h(' ');
                                    bVar.q();
                                } else if (Intrinsics.areEqual(type2, c.w)) {
                                    a(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, c.s)) {
                                    b(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, c.u)) {
                                    c(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, c.t)) {
                                    c(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, no0.e.b)) {
                                    bVar.m(C0087c.c(aVar2, str));
                                } else if (Intrinsics.areEqual(type2, so0.e.d)) {
                                    if (Intrinsics.areEqual(aVar2.getParent(), c.r)) {
                                        bVar.m(C0087c.c(aVar2, str));
                                    } else {
                                        a(bVar, str, aVar2, bVar2);
                                    }
                                } else if (Intrinsics.areEqual(type2, no0.e.f)) {
                                    bVar.h('\'');
                                } else if (Intrinsics.areEqual(type2, no0.e.g)) {
                                    bVar.h('\"');
                                } else if (Intrinsics.areEqual(type2, no0.e.h)) {
                                    bVar.h('(');
                                } else if (Intrinsics.areEqual(type2, no0.e.i)) {
                                    bVar.h(')');
                                } else if (Intrinsics.areEqual(type2, no0.e.j)) {
                                    bVar.h('[');
                                } else if (Intrinsics.areEqual(type2, no0.e.k)) {
                                    bVar.h(']');
                                } else if (Intrinsics.areEqual(type2, no0.e.l)) {
                                    bVar.h('<');
                                } else if (Intrinsics.areEqual(type2, no0.e.m)) {
                                    bVar.h('>');
                                } else if (Intrinsics.areEqual(type2, no0.e.n)) {
                                    bVar.h(':');
                                } else if (Intrinsics.areEqual(type2, no0.e.o)) {
                                    bVar.h('!');
                                } else if (Intrinsics.areEqual(type2, no0.e.y)) {
                                    bVar.h('`');
                                } else if (Intrinsics.areEqual(type2, no0.e.p)) {
                                    bVar.h('\n');
                                    aVar = no0.e.q;
                                } else if (Intrinsics.areEqual(type2, no0.e.x)) {
                                    if (!Intrinsics.areEqual(type, aVar3) && !Intrinsics.areEqual(type, aVar4)) {
                                        bVar.h('*');
                                    }
                                } else if (!Intrinsics.areEqual(type2, no0.e.q)) {
                                    no0.a aVar5 = no0.e.N;
                                    if (Intrinsics.areEqual(type2, aVar5)) {
                                        if (bVar.o() > 0) {
                                            bVar.h(' ');
                                        }
                                    } else if (Intrinsics.areEqual(type2, no0.e.d)) {
                                        aVar = aVar5;
                                    }
                                } else if (eolAsNewLine) {
                                    bVar.h('\n');
                                } else {
                                    bVar.h(' ');
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    public static final void f(e.b bVar, String str, oo0.a aVar, b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        e(bVar, str, aVar.getChildren(), bVar2);
    }
}
