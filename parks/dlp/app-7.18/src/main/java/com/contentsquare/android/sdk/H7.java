package com.contentsquare.android.sdk;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.core.util.Predicate;
import androidx.core.view.ViewGroupKt;
import com.contentsquare.android.api.bridge.flutter.ExternalViewGraphListener;
import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTreeTraverser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeTraverser.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/TreeTraverser\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n179#2,2:262\n1#3:264\n*S KotlinDebug\n*F\n+ 1 TreeTraverser.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/TreeTraverser\n*L\n180#1:262,2\n*E\n"})
public final class H7 {

    @NotNull
    public final Predicate<View> a;

    @NotNull
    public final InterfaceC0169e4<ComposeInterface> b;

    public H7(@NotNull InterfaceC0169e4 interfaceC0169e4) {
        Predicate<View> predicate = Q1.e;
        Intrinsics.checkNotNullParameter(predicate, "filterOutViews");
        Intrinsics.checkNotNullParameter(interfaceC0169e4, "composeInterfaceProvider");
        this.a = predicate;
        this.b = interfaceC0169e4;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x00a3  */
    @NotNull
    public final U4 a(@NotNull ViewGroup viewGroup, @NotNull CustomVar[] customVarArr, @NotNull K1 k1, @NotNull InterfaceC0183f8 interfaceC0183f8, @NotNull W4 w4, @NotNull Function2<? super View, ? super InterfaceC0183f8, ? extends AbstractC0149c4> function2, @NotNull Function2<? super View, ? super G2, Unit> function3) {
        List<G2> listA;
        Object next;
        AbstractC0149c4 abstractC0149c4;
        G2 g2;
        H7 h7 = this;
        Intrinsics.checkNotNullParameter(viewGroup, "view");
        Intrinsics.checkNotNullParameter(customVarArr, "cVars");
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "viewBitmapProviderResult");
        Intrinsics.checkNotNullParameter(w4, "screenGraphParameters");
        Intrinsics.checkNotNullParameter(function2, "composeScreenGraphGenerator");
        Intrinsics.checkNotNullParameter(function3, "itemProcessCallback");
        U4 u4 = new U4();
        Intrinsics.checkNotNullParameter(customVarArr, "<set-?>");
        u4.c = customVarArr;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "viewBitmapProviderResult");
        Intrinsics.checkNotNullParameter(w4, "screenGraphParameters");
        Intrinsics.checkNotNullParameter(function3, "itemProcessCallback");
        Intrinsics.checkNotNullParameter(function2, "composeScreenGraphGenerator");
        G2 g2A = H2.a(viewGroup, interfaceC0183f8, w4, h7.b.get());
        LinkedList linkedList = new LinkedList();
        linkedList.add(new Pair(viewGroup, g2A));
        while (!linkedList.isEmpty()) {
            Pair pair = (Pair) linkedList.remove();
            G2 g3 = (G2) pair.second;
            ViewGroup viewGroup2 = (ViewGroup) pair.first;
            Intrinsics.checkNotNullExpressionValue(viewGroup2, "group");
            AbstractC0149c4 abstractC0149c5 = (AbstractC0149c4) function2.invoke(viewGroup2, interfaceC0183f8);
            if (abstractC0149c5 instanceof AbstractC0149c4.b) {
                Sequence children = ViewGroupKt.getChildren(viewGroup2);
                ComposeInterface composeInterface = h7.b.get();
                if (composeInterface == null) {
                    abstractC0149c4 = abstractC0149c5;
                    g2 = null;
                } else {
                    Iterator it = children.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!composeInterface.isAndroidViewsHandler((View) next));
                    View view = (View) next;
                    if (view == null) {
                        abstractC0149c4 = abstractC0149c5;
                        g2 = null;
                    } else {
                        ViewGroup viewGroup3 = view instanceof ViewGroup ? (ViewGroup) view : null;
                        if (viewGroup3 != null) {
                            G2 g2A2 = H2.a(viewGroup3, interfaceC0183f8, w4, h7.b.get());
                            g2A2.f.remove("bitmap");
                            g2A2.f.remove("background");
                            g2A2.f.put("viewAlpha", Float.valueOf(0.0f));
                            abstractC0149c4 = abstractC0149c5;
                            g2A2.c = a(linkedList, viewGroup3, k1, interfaceC0183f8, w4);
                            g2 = g2A2;
                        } else {
                            abstractC0149c4 = abstractC0149c5;
                            g2 = null;
                        }
                    }
                }
                listA = g2 == null ? ((AbstractC0149c4.b) abstractC0149c4).a : CollectionsKt.plus(((AbstractC0149c4.b) abstractC0149c4).a, g2);
            } else {
                viewGroup2 = viewGroup2;
                g3 = g3;
                listA = a(linkedList, viewGroup2, k1, interfaceC0183f8, w4);
            }
            if (!listA.isEmpty()) {
                g3.c = listA;
            }
            Intrinsics.checkNotNullExpressionValue(g3, "groupJsonObj");
            function3.invoke(viewGroup2, g3);
            h7 = this;
        }
        List<G2> listListOf = CollectionsKt.listOf(g2A);
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        u4.d = listListOf;
        return u4;
    }

    public final List a(LinkedList linkedList, ViewGroup viewGroup, K1 k1, InterfaceC0183f8 interfaceC0183f8, W4 w4) {
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!this.a.test(childAt)) {
                Intrinsics.checkNotNullExpressionValue(childAt, "child");
                G2 g2A = H2.a(childAt, interfaceC0183f8, w4, this.b.get());
                arrayList.add(g2A);
                if (childAt instanceof ViewGroup) {
                    linkedList.add(new Pair(childAt, g2A));
                }
                k1.getClass();
                Intrinsics.checkNotNullParameter(childAt, "view");
                Intrinsics.checkNotNullParameter(g2A, "jsonView");
                if (childAt instanceof WebView) {
                    k1.e.put((WebView) childAt, g2A);
                } else {
                    ExternalViewGraphListener externalViewGraphListener = K1.g.get(childAt);
                    if (externalViewGraphListener != null) {
                        k1.f.put(childAt, new K1.b(g2A, externalViewGraphListener));
                    }
                }
            }
        }
        return arrayList;
    }
}
