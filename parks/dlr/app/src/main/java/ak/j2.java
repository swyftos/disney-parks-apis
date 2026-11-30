package ak;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTreeTraverser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeTraverser.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/TreeTraverser\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n179#2,2:262\n1#3:264\n*S KotlinDebug\n*F\n+ 1 TreeTraverser.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/TreeTraverser\n*L\n180#1:262,2\n*E\n"})
public final class j2 {

    @NotNull
    public final x4.k<View> a;

    @NotNull
    public final f2<ui.a> b;

    public j2(@NotNull x4.k<View> kVar, @NotNull f2<ui.a> f2Var) {
        Intrinsics.checkNotNullParameter(kVar, "filterOutViews");
        Intrinsics.checkNotNullParameter(f2Var, "composeInterfaceProvider");
        this.a = kVar;
        this.b = f2Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x00a2  */
    @NotNull
    public final g a(@NotNull ViewGroup viewGroup, @NotNull ei.a[] aVarArr, @NotNull y9 y9Var, @NotNull sg sgVar, @NotNull a0 a0Var, @NotNull Function2<? super View, ? super sg, ? extends h1> function2, @NotNull Function2<? super View, ? super q8, Unit> function3) {
        LinkedList linkedList;
        ViewGroup viewGroup2;
        List<q8> listB;
        Object next;
        q8 q8VarA;
        j2 j2Var = this;
        y9 y9Var2 = y9Var;
        sg sgVar2 = sgVar;
        a0 a0Var2 = a0Var;
        Intrinsics.checkNotNullParameter(viewGroup, "view");
        Intrinsics.checkNotNullParameter(aVarArr, "cVars");
        Intrinsics.checkNotNullParameter(y9Var2, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(sgVar2, "viewBitmapProviderResult");
        Intrinsics.checkNotNullParameter(a0Var2, "screenGraphParameters");
        Intrinsics.checkNotNullParameter(function2, "composeScreenGraphGenerator");
        Intrinsics.checkNotNullParameter(function3, "itemProcessCallback");
        g gVar = new g();
        Intrinsics.checkNotNullParameter(aVarArr, "<set-?>");
        gVar.c = aVarArr;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(y9Var2, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(sgVar2, "viewBitmapProviderResult");
        Intrinsics.checkNotNullParameter(a0Var2, "screenGraphParameters");
        Intrinsics.checkNotNullParameter(function3, "itemProcessCallback");
        Intrinsics.checkNotNullParameter(function2, "composeScreenGraphGenerator");
        q8 q8VarA2 = b9.a(viewGroup, sgVar2, a0Var2, j2Var.b.get());
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(new Pair(viewGroup, q8VarA2));
        while (!linkedList2.isEmpty()) {
            Pair pair = (Pair) linkedList2.remove();
            q8 q8Var = (q8) pair.second;
            ViewGroup viewGroup3 = (ViewGroup) pair.first;
            Intrinsics.checkNotNullExpressionValue(viewGroup3, "group");
            h1 h1Var = (h1) function2.invoke(viewGroup3, sgVar2);
            if (h1Var instanceof h1.b) {
                Sequence sequenceA = androidx.core.view.x0.a(viewGroup3);
                ui.a aVar = j2Var.b.get();
                if (aVar == null) {
                    linkedList = linkedList2;
                    q8VarA = null;
                } else {
                    Iterator it = sequenceA.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!aVar.g((View) next));
                    View view = (View) next;
                    if (view == null) {
                        linkedList = linkedList2;
                        q8VarA = null;
                    } else {
                        ViewGroup viewGroup4 = view instanceof ViewGroup ? (ViewGroup) view : null;
                        if (viewGroup4 != null) {
                            q8VarA = b9.a(viewGroup4, sgVar2, a0Var2, j2Var.b.get());
                            q8VarA.g.remove("bitmap");
                            q8VarA.g.remove("background");
                            ViewGroup viewGroup5 = viewGroup4;
                            q8VarA.g.put("viewAlpha", Float.valueOf(0.0f));
                            linkedList = linkedList2;
                            q8VarA.d = b(linkedList, viewGroup5, y9Var2, sgVar2, a0Var2);
                        } else {
                            linkedList = linkedList2;
                            q8VarA = null;
                        }
                    }
                }
                listB = q8VarA == null ? ((h1.b) h1Var).a : CollectionsKt.plus(((h1.b) h1Var).a, q8VarA);
                viewGroup2 = viewGroup3;
            } else {
                linkedList = linkedList2;
                viewGroup2 = viewGroup3;
                listB = j2Var.b(linkedList, viewGroup2, y9Var2, sgVar2, a0Var2);
            }
            if (!listB.isEmpty()) {
                q8Var.d = listB;
            }
            Intrinsics.checkNotNullExpressionValue(q8Var, "groupJsonObj");
            function3.invoke(viewGroup2, q8Var);
            j2Var = this;
            y9Var2 = y9Var;
            sgVar2 = sgVar;
            a0Var2 = a0Var;
            linkedList2 = linkedList;
        }
        List<q8> listListOf = CollectionsKt.listOf(q8VarA2);
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        gVar.d = listListOf;
        return gVar;
    }

    public final List b(LinkedList linkedList, ViewGroup viewGroup, y9 y9Var, sg sgVar, a0 a0Var) {
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!this.a.test(childAt)) {
                Intrinsics.checkNotNullExpressionValue(childAt, "child");
                q8 q8VarA = b9.a(childAt, sgVar, a0Var, this.b.get());
                arrayList.add(q8VarA);
                if (childAt instanceof ViewGroup) {
                    linkedList.add(new Pair(childAt, q8VarA));
                }
                y9Var.getClass();
                Intrinsics.checkNotNullParameter(childAt, "view");
                Intrinsics.checkNotNullParameter(q8VarA, "jsonView");
                if (childAt instanceof WebView) {
                    y9Var.f.put((WebView) childAt, q8VarA);
                } else {
                    com.contentsquare.android.api.bridge.flutter.a aVar = y9.h.get(childAt);
                    if (aVar != null) {
                        y9Var.g.put(childAt, new y9.b(q8VarA, aVar));
                    }
                }
            }
        }
        return arrayList;
    }
}
