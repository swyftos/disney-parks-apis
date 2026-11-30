package p001lh0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.v1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g2.g;
import g3.j2;
import g3.z2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.i0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.u;
import n3.e;
import no0.c;
import oo0.a;
import oo0.f;
import oo0.g2;
import r3.h;
import r3.k;
import r3.q;
import r3.s;

/* JADX INFO: renamed from: lh0.c, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\b\u0012\u0004\u0012\u00020\u00000\u00052\b\b\u0002\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u001b\u0010 \u001a\u00020\u001b*\u00020\u001a8G¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Loo0/a;", "Lno0/a;", "type", "a", "(Loo0/a;Lno0/a;)Loo0/a;", MMEConstants.EMPTY, "d", "(Ljava/util/List;)Ljava/util/List;", MMEConstants.EMPTY, "allFileText", MMEConstants.EMPTY, "c", "(Loo0/a;Ljava/lang/CharSequence;)Ljava/lang/String;", "targetType", "g", "(Ljava/util/List;Lno0/a;)Ljava/util/List;", MMEConstants.EMPTY, "store", "node", "content", MMEConstants.EMPTY, "recursive", "onlyDefinitions", MMEConstants.EMPTY, "e", "(Ljava/util/Map;Loo0/a;Ljava/lang/String;ZZ)V", "Lkh0/i0;", "Lg3/j2;", "b", "(Lkh0/i0;Landroidx/compose/runtime/Composer;I)Lg3/j2;", "getCodeSpanStyle$annotations", "(Lkh0/i0;)V", "codeSpanStyle", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/mikepenz/markdown/utils/ExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,147:1\n1869#2,2:148\n1563#2:150\n1634#2,3:151\n295#2,2:154\n1869#2,2:156\n75#3:158\n75#3:159\n75#3:160\n75#3:161\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/mikepenz/markdown/utils/ExtensionsKt\n*L\n27#1:148,2\n76#1:150\n76#1:151,3\n108#1:154,2\n123#1:156,2\n137#1:158\n139#1:159\n140#1:160\n144#1:161\n*E\n"})
public final class C0087c {
    public static final a a(a aVar, no0.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, "type");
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
    public static final j2 b(i0 i0Var, Composer composer, int i) {
        z2 z2VarC;
        Intrinsics.checkNotNullParameter(i0Var, "<this>");
        composer.v(456429260);
        if (d.P()) {
            d.Y(456429260, i, -1, "com.mikepenz.markdown.utils.<get-codeSpanStyle> (Extensions.kt:136)");
        }
        if (androidx.compose.ui.graphics.i0.r(((u) composer.p(g2.I())).getInlineCodeText(), androidx.compose.ui.graphics.i0.b.i())) {
            composer.v(-382094110);
            z2VarC = z2.c(i0Var.getInlineCode(), 0L, 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, ((u) composer.p(g2.I())).getInlineCodeBackground(), (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (g3.i0) null, (h) null, 0, 0, (r3.u) null, 16775167, (Object) null);
            composer.t();
        } else {
            composer.v(-382276638);
            z2VarC = z2.c(i0Var.getInlineCode(), ((u) composer.p(g2.I())).getInlineCodeText(), 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, ((u) composer.p(g2.I())).getInlineCodeBackground(), (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (g3.i0) null, (h) null, 0, 0, (r3.u) null, 16775166, (Object) null);
            composer.t();
        }
        j2 j2VarP = z2VarC.P();
        if (d.P()) {
            d.X();
        }
        composer.t();
        return j2VarP;
    }

    public static final String c(a aVar, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(charSequence, "allFileText");
        return b.a.b(oo0.d.b(aVar, charSequence).toString(), false, true);
    }

    public static final List<a> d(List<? extends a> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.subList(1, list.size() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    public static final void e(Map<String, String> map, a aVar, String str, boolean z, boolean z2) {
        Object next;
        String strC;
        Intrinsics.checkNotNullParameter(map, "store");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(str, "content");
        String strC2 = null;
        boolean z3 = false;
        if (Intrinsics.areEqual(aVar.getType(), c.n)) {
            a aVarA = oo0.d.a(aVar, c.o);
            if (aVarA != null) {
                strC = c(aVarA, str);
            } else {
                strC = null;
            }
        } else if (!z2 && Intrinsics.areEqual(aVar.getType(), c.s)) {
            a aVarA2 = oo0.d.a(aVar, c.r);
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
                a aVarA3 = oo0.d.a(aVar, c.p);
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

    public static final List<a> g(List<? extends a> list, no0.a aVar) {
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
                if (Intrinsics.areEqual(fVar.getType(), so0.e.d) || Intrinsics.areEqual(fVar.getType(), c.w)) {
                    eVar = new f(aVar, fVar.b(), fVar.a());
                    fVar = eVar;
                }
            } else if (fVar instanceof oo0.e) {
                oo0.e eVar2 = (oo0.e) fVar;
                eVar = new oo0.e(eVar2.getType(), g(eVar2.getChildren(), aVar));
                fVar = eVar;
            }
            arrayList.add(fVar);
        }
        return arrayList;
    }

    public static /* synthetic */ List h(List list, no0.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = no0.e.b;
        }
        return g(list, aVar);
    }
}
