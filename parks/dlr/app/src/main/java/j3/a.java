package j3;

import androidx.compose.ui.graphics.v1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import j2.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.a0;
import n3.e0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import p0.e2;
import p001qg0.l0;
import p002rg0.C0106c;
import q3.e;
import qo0.c;
import ro0.d;
import u3.k;
import u3.q;
import vo0.b;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0010\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u000f\u001a)\u0010\u0011\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u000f\u001a)\u0010\u0012\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u000f\u001a/\u0010\u0015\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", "Lro0/a;", "textNode", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "Ljg0/b;", "annotatorSettings", "Lj3/e;", "d", "(Ljava/lang/String;Lro0/a;Lj3/g3;Ljg0/b;)Lj3/e;", "Lj3/e$b;", "content", "node", "", "b", "(Lj3/e$b;Ljava/lang/String;Lro0/a;Ljg0/b;)V", "c", "a", "f", "", "children", "e", "(Lj3/e$b;Ljava/lang/String;Ljava/util/List;Ljg0/b;)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedStringKtx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringKtx.kt\ncom/mikepenz/markdown/annotator/AnnotatedStringKtxKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n295#2,2:329\n295#2,2:346\n1869#2,2:354\n1565#3:331\n1565#3:332\n1473#3,6:333\n1473#3,6:340\n1473#3,6:348\n1#4:339\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringKtx.kt\ncom/mikepenz/markdown/annotator/AnnotatedStringKtxKt\n*L\n88#1:329,2\n202#1:346,2\n249#1:354,2\n91#1:331\n114#1:332\n144#1:333,6\n181#1:340,6\n208#1:348,6\n*E\n"})
public final class a {
    public static final void a(@NotNull e.b bVar, @NotNull String str, @NotNull ro0.a aVar, @NotNull b bVar2) {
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
        } while (!Intrinsics.areEqual(((ro0.a) next).getType().a(), c.w.a()));
        ro0.a aVar2 = (ro0.a) next;
        if (aVar2 != null) {
            aVar = aVar2;
        }
        String strC = C0106c.c(aVar, str);
        l0 referenceLinkHandler = bVar2.getReferenceLinkHandler();
        if (referenceLinkHandler != null) {
            referenceLinkHandler.a(strC, strC);
        }
        int iT = bVar.t(new p.b(strC, bVar2.getLinkTextSpanStyle(), bVar2.getLinkInteractionListener()));
        try {
            bVar.n(strC);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.s(iT);
        }
    }

    public static final void b(@NotNull e.b bVar, @NotNull String str, @NotNull ro0.a aVar, @NotNull b bVar2) {
        l0 referenceLinkHandler;
        List children;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        ro0.a aVarA = d.a(aVar, c.r);
        List<ro0.a> listD = (aVarA == null || (children = aVarA.getChildren()) == null) ? null : C0106c.d(children);
        if (listD == null) {
            bVar.n(C0106c.c(aVar, str));
            return;
        }
        ro0.a aVar2 = (ro0.a) CollectionsKt.firstOrNull(listD);
        String strC = aVar2 != null ? C0106c.c(aVar2, str) : null;
        ro0.a aVarA2 = d.a(aVar, c.p);
        String strC2 = aVarA2 != null ? C0106c.c(aVarA2, str) : null;
        ro0.a aVarA3 = d.a(aVar, c.o);
        String strC3 = aVarA3 != null ? C0106c.c(aVarA3, str) : null;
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
        int iT = bVar.t(new p.b(strC2, bVar2.getLinkTextSpanStyle(), bVar2.getLinkInteractionListener()));
        try {
            e(bVar, str, C0106c.h(listD, null, 1, null), bVar2);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.s(iT);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public static final void c(@NotNull e.b bVar, @NotNull String str, @NotNull ro0.a aVar, @NotNull b bVar2) {
        List children;
        List<ro0.a> listD;
        String strB;
        List children2;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        boolean zAreEqual = Intrinsics.areEqual(aVar.getType(), c.t);
        ro0.a aVarA = d.a(aVar, c.o);
        if (zAreEqual) {
            ro0.a aVarA2 = d.a(aVar, c.r);
            if (aVarA2 == null || (children2 = aVarA2.getChildren()) == null) {
                listD = null;
            } else {
                listD = C0106c.d(children2);
            }
        } else if (aVarA == null || (children = aVarA.getChildren()) == null) {
            listD = null;
        } else {
            listD = C0106c.d(children);
        }
        if (listD == null || aVarA == null) {
            bVar.n(C0106c.c(aVar, str));
            return;
        }
        String strC = C0106c.c(aVarA, str);
        l0 referenceLinkHandler = bVar2.getReferenceLinkHandler();
        if (referenceLinkHandler == null || (strB = referenceLinkHandler.b(strC)) == null || strB.length() <= 0) {
            strB = null;
        }
        if (strB == null) {
            bVar.n(C0106c.c(aVar, str));
            return;
        }
        int iT = bVar.t(new p.b(strB, bVar2.getLinkTextSpanStyle(), bVar2.getLinkInteractionListener()));
        try {
            e(bVar, str, C0106c.h(listD, null, 1, null), bVar2);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.s(iT);
        }
    }

    @NotNull
    public static final e d(@NotNull String str, @NotNull ro0.a aVar, @NotNull g3 g3Var, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "textNode");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        Intrinsics.checkNotNullParameter(bVar, "annotatorSettings");
        e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
        bVar2.w(g3Var.P());
        f(bVar2, str, aVar, bVar);
        bVar2.r();
        return bVar2.x();
    }

    public static final void e(@NotNull e.b bVar, @NotNull String str, @NotNull List<? extends ro0.a> list, @NotNull b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(list, "children");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        Function3<e.b, String, ro0.a, Boolean> function3A = bVar2.getAnnotator().a();
        boolean eolAsNewLine = bVar2.getAnnotator().getConfig().getEolAsNewLine();
        while (true) {
            qo0.a aVar = null;
            for (ro0.a aVar2 : list) {
                if (aVar == null || !Intrinsics.areEqual(aVar, aVar2.getType())) {
                    if (function3A == null || !((Boolean) function3A.invoke(bVar, str, aVar2)).booleanValue()) {
                        ro0.a parent = aVar2.getParent();
                        qo0.a type = parent != null ? parent.getType() : null;
                        qo0.a type2 = aVar2.getType();
                        if (Intrinsics.areEqual(type2, c.k)) {
                            f(bVar, str, aVar2, bVar2);
                        } else if (Intrinsics.areEqual(type2, c.v)) {
                            ro0.a aVarA = C0106c.a(aVar2, c.p);
                            if (aVarA != null) {
                                e2.a(bVar, "MARKDOWN_IMAGE_URL", C0106c.c(aVarA, str));
                            }
                        } else {
                            qo0.a aVar3 = c.l;
                            if (Intrinsics.areEqual(type2, aVar3)) {
                                bVar.w(new p2(0L, 0L, (e0) null, z.c(z.b.a()), (a0) null, (m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65527, (DefaultConstructorMarker) null));
                                f(bVar, str, aVar2, bVar2);
                                bVar.r();
                            } else {
                                qo0.a aVar4 = c.m;
                                if (Intrinsics.areEqual(type2, aVar4)) {
                                    bVar.w(new p2(0L, 0L, e0.b.b(), (z) null, (a0) null, (m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65531, (DefaultConstructorMarker) null));
                                    f(bVar, str, aVar2, bVar2);
                                    bVar.r();
                                } else if (Intrinsics.areEqual(type2, b.b)) {
                                    bVar.w(new p2(0L, 0L, (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, 0L, k.b.b(), (v1) null, (m0) null, (g) null, 61439, (DefaultConstructorMarker) null));
                                    f(bVar, str, aVar2, bVar2);
                                    bVar.r();
                                } else if (Intrinsics.areEqual(type2, c.i)) {
                                    bVar.w(bVar2.getCodeSpanStyle());
                                    bVar.i(SafeJsonPrimitive.NULL_CHAR);
                                    e(bVar, str, C0106c.d(aVar2.getChildren()), bVar2);
                                    bVar.i(SafeJsonPrimitive.NULL_CHAR);
                                    bVar.r();
                                } else if (Intrinsics.areEqual(type2, c.w)) {
                                    a(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, c.s)) {
                                    b(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, c.u)) {
                                    c(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, c.t)) {
                                    c(bVar, str, aVar2, bVar2);
                                } else if (Intrinsics.areEqual(type2, qo0.e.b)) {
                                    bVar.n(C0106c.c(aVar2, str));
                                } else if (Intrinsics.areEqual(type2, vo0.e.d)) {
                                    if (Intrinsics.areEqual(aVar2.getParent(), c.r)) {
                                        bVar.n(C0106c.c(aVar2, str));
                                    } else {
                                        a(bVar, str, aVar2, bVar2);
                                    }
                                } else if (Intrinsics.areEqual(type2, qo0.e.f)) {
                                    bVar.i('\'');
                                } else if (Intrinsics.areEqual(type2, qo0.e.g)) {
                                    bVar.i('\"');
                                } else if (Intrinsics.areEqual(type2, qo0.e.h)) {
                                    bVar.i('(');
                                } else if (Intrinsics.areEqual(type2, qo0.e.i)) {
                                    bVar.i(')');
                                } else if (Intrinsics.areEqual(type2, qo0.e.j)) {
                                    bVar.i('[');
                                } else if (Intrinsics.areEqual(type2, qo0.e.k)) {
                                    bVar.i(']');
                                } else if (Intrinsics.areEqual(type2, qo0.e.l)) {
                                    bVar.i('<');
                                } else if (Intrinsics.areEqual(type2, qo0.e.m)) {
                                    bVar.i('>');
                                } else if (Intrinsics.areEqual(type2, qo0.e.n)) {
                                    bVar.i(':');
                                } else if (Intrinsics.areEqual(type2, qo0.e.o)) {
                                    bVar.i('!');
                                } else if (Intrinsics.areEqual(type2, qo0.e.y)) {
                                    bVar.i('`');
                                } else if (Intrinsics.areEqual(type2, qo0.e.p)) {
                                    bVar.i('\n');
                                    aVar = qo0.e.q;
                                } else if (Intrinsics.areEqual(type2, qo0.e.x)) {
                                    if (!Intrinsics.areEqual(type, aVar3) && !Intrinsics.areEqual(type, aVar4)) {
                                        bVar.i('*');
                                    }
                                } else if (!Intrinsics.areEqual(type2, qo0.e.q)) {
                                    qo0.a aVar5 = qo0.e.N;
                                    if (Intrinsics.areEqual(type2, aVar5)) {
                                        if (bVar.p() > 0) {
                                            bVar.i(SafeJsonPrimitive.NULL_CHAR);
                                        }
                                    } else if (Intrinsics.areEqual(type2, qo0.e.d)) {
                                        aVar = aVar5;
                                    }
                                } else if (eolAsNewLine) {
                                    bVar.i('\n');
                                } else {
                                    bVar.i(SafeJsonPrimitive.NULL_CHAR);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    public static final void f(@NotNull e.b bVar, @NotNull String str, @NotNull ro0.a aVar, @NotNull b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(bVar2, "annotatorSettings");
        e(bVar, str, aVar.getChildren(), bVar2);
    }
}
