package p002rg0;

import androidx.compose.ui.graphics.v1;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import j2.g;
import j3.g3;
import j3.o0;
import j3.p2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.i0;
import p001qg0.u;
import q3.e;
import qo0.c;
import ro0.a;
import ro0.d;
import ro0.f;
import ro0.w2;
import u3.h;
import u3.k;
import u3.q;
import u3.s;

/* JADX INFO: renamed from: rg0.c, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\b\u0012\u0004\u0012\u00020\u00000\u00052\b\b\u0002\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u001b\u0010 \u001a\u00020\u001b*\u00020\u001a8G¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lro0/a;", "Lqo0/a;", AnalyticsAttribute.TYPE_ATTRIBUTE, "a", "(Lro0/a;Lqo0/a;)Lro0/a;", "", "d", "(Ljava/util/List;)Ljava/util/List;", "", "allFileText", "", "c", "(Lro0/a;Ljava/lang/CharSequence;)Ljava/lang/String;", "targetType", "g", "(Ljava/util/List;Lqo0/a;)Ljava/util/List;", "", "store", "node", "content", "", "recursive", "onlyDefinitions", "", "e", "(Ljava/util/Map;Lro0/a;Ljava/lang/String;ZZ)V", "Lqg0/i0;", "Lj3/p2;", "b", "(Lqg0/i0;Ln1/m;I)Lj3/p2;", "getCodeSpanStyle$annotations", "(Lqg0/i0;)V", "codeSpanStyle", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/mikepenz/markdown/utils/ExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,147:1\n1869#2,2:148\n1563#2:150\n1634#2,3:151\n295#2,2:154\n1869#2,2:156\n75#3:158\n75#3:159\n75#3:160\n75#3:161\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/mikepenz/markdown/utils/ExtensionsKt\n*L\n27#1:148,2\n76#1:150\n76#1:151,3\n108#1:154,2\n123#1:156,2\n137#1:158\n139#1:159\n140#1:160\n144#1:161\n*E\n"})
public final class C0106c {
    @Nullable
    public static final a a(@NotNull a aVar, @NotNull qo0.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, AnalyticsAttribute.TYPE_ATTRIBUTE);
        for (a aVar3 : aVar.getChildren()) {
            if (Intrinsics.areEqual(aVar3.getType(), aVar2)) {
                return aVar3;
            }
            a aVarA = a(aVar3, aVar2);
            if (aVarA != null) {
                return aVarA;
            }
        }
        return null;
    }

    @JvmName(name = "getCodeSpanStyle")
    @NotNull
    public static final p2 b(@NotNull i0 i0Var, @Nullable m mVar, int i) {
        g3 g3VarC;
        Intrinsics.checkNotNullParameter(i0Var, "<this>");
        mVar.s(456429260);
        if (w.P()) {
            w.Y(456429260, i, -1, "com.mikepenz.markdown.utils.<get-codeSpanStyle> (Extensions.kt:136)");
        }
        if (androidx.compose.ui.graphics.i0.s(((u) mVar.l(w2.I())).getInlineCodeText(), androidx.compose.ui.graphics.i0.b.j())) {
            mVar.s(-382094110);
            g3VarC = g3.c(i0Var.getInlineCode(), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, ((u) mVar.l(w2.I())).getInlineCodeBackground(), (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u3.u) null, 16775167, (Object) null);
            mVar.q();
        } else {
            mVar.s(-382276638);
            g3VarC = g3.c(i0Var.getInlineCode(), ((u) mVar.l(w2.I())).getInlineCodeText(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (e) null, ((u) mVar.l(w2.I())).getInlineCodeBackground(), (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u3.u) null, 16775166, (Object) null);
            mVar.q();
        }
        p2 p2VarP = g3VarC.P();
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return p2VarP;
    }

    @NotNull
    public static final String c(@NotNull a aVar, @NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(charSequence, "allFileText");
        return b.a.b(d.b(aVar, charSequence).toString(), false, true);
    }

    @NotNull
    public static final List<a> d(@NotNull List<? extends a> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.subList(1, list.size() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    public static final void e(@NotNull Map<String, String> map, @NotNull a aVar, @NotNull String str, boolean z, boolean z2) {
        Object next;
        String strC;
        Intrinsics.checkNotNullParameter(map, "store");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(str, "content");
        String strC2 = null;
        boolean z3 = false;
        if (Intrinsics.areEqual(aVar.getType(), c.n)) {
            a aVarA = d.a(aVar, c.o);
            if (aVarA != null) {
                strC = c(aVarA, str);
            } else {
                strC = null;
            }
        } else if (!z2 && Intrinsics.areEqual(aVar.getType(), c.s)) {
            a aVarA2 = d.a(aVar, c.r);
            if (aVarA2 != null) {
                strC = c(aVarA2, str);
            } else {
                strC = null;
            }
        } else if (z2 || !Intrinsics.areEqual(aVar.getType(), c.w)) {
            strC = null;
        } else {
            Iterator it = aVar.getChildren().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((a) next).getType().a(), c.w.a()));
            a aVar2 = (a) next;
            if (aVar2 == null) {
                aVar2 = aVar;
            }
            strC = c(aVar2, str);
            z3 = true;
        }
        if (strC != null) {
            if (z3) {
                strC2 = strC;
            } else {
                a aVarA3 = d.a(aVar, c.p);
                if (aVarA3 != null) {
                    strC2 = c(aVarA3, str);
                }
            }
            map.put(strC, strC2);
        }
        if (z) {
            Iterator it2 = aVar.getChildren().iterator();
            while (it2.hasNext()) {
                f(map, (a) it2.next(), str, false, false, 24, null);
            }
        }
    }

    public static /* synthetic */ void f(Map map, a aVar, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        e(map, aVar, str, z, z2);
    }

    @NotNull
    public static final List<a> g(@NotNull List<? extends a> list, @NotNull qo0.a aVar) {
        f eVar;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "targetType");
        List<? extends a> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            f fVar = (a) it.next();
            if (fVar instanceof f) {
                fVar = fVar;
                if (Intrinsics.areEqual(fVar.getType(), vo0.e.d) || Intrinsics.areEqual(fVar.getType(), c.w)) {
                    eVar = new f(aVar, fVar.b(), fVar.a());
                    fVar = eVar;
                }
            } else if (fVar instanceof ro0.e) {
                ro0.e eVar2 = (ro0.e) fVar;
                eVar = new ro0.e(eVar2.getType(), g(eVar2.getChildren(), aVar));
                fVar = eVar;
            }
            arrayList.add(fVar);
        }
        return arrayList;
    }

    public static /* synthetic */ List h(List list, qo0.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = qo0.e.b;
        }
        return g(list, aVar);
    }
}
