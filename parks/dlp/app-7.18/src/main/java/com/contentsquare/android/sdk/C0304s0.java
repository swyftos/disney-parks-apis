package com.contentsquare.android.sdk;

import android.graphics.Rect;
import android.view.View;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.communication.compose.ViewNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nComposeGestureTargetResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeGestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/ComposeGestureTargetResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n533#2,6:93\n533#2,6:99\n1855#2,2:105\n*S KotlinDebug\n*F\n+ 1 ComposeGestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/ComposeGestureTargetResolver\n*L\n70#1:93,6\n71#1:99,6\n86#1:105,2\n*E\n"})
public final class C0304s0 implements InterfaceC0207i2 {

    @NotNull
    public static final a b = a.a;

    @NotNull
    public final InterfaceC0169e4<ComposeInterface> a;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.s0$a */
    public static final class a extends Lambda implements Function1<Rect, String> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((Rect) obj, "it");
            return "";
        }
    }

    public C0304s0(@NotNull InterfaceC0169e4<ComposeInterface> interfaceC0169e4) {
        Intrinsics.checkNotNullParameter(interfaceC0169e4, "composeInterfaceProvider");
        this.a = interfaceC0169e4;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0207i2
    @Nullable
    public final C0197h2 a(@NotNull InterfaceC0207i2.a aVar) {
        View view;
        Object objPrevious;
        Intrinsics.checkNotNullParameter(aVar, "request");
        ComposeInterface composeInterface = this.a.get();
        Object obj = null;
        if (composeInterface == null) {
            return null;
        }
        x8<View> x8Var = aVar.a;
        x8Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (x8.a aVar2 = x8Var.b; aVar2 != null; aVar2 = aVar2.c) {
            Object obj2 = aVar2.a.get();
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        boolean z = false;
        View view2 = (View) CollectionsKt.getOrNull(arrayList, 0);
        if (view2 == null || (view = (View) CollectionsKt.getOrNull(arrayList, 1)) == null) {
            return null;
        }
        if (!composeInterface.isComposeRootView(view2)) {
            view2 = (composeInterface.isAndroidViewsHandler(view2) && composeInterface.isComposeRootView(view)) ? view : null;
        }
        if (view2 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ViewNode viewNodeProcessComposeTree = composeInterface.processComposeTree(view2, true, (Function1<? super Rect, String>) b);
        if (viewNodeProcessComposeTree != null) {
            a(viewNodeProcessComposeTree, arrayList2, new C0314t0(aVar));
        }
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((ViewNode) objPrevious).isClickable());
        ViewNode viewNode = (ViewNode) objPrevious;
        if (viewNode == null) {
            ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
            while (listIterator2.hasPrevious()) {
                Object objPrevious2 = listIterator2.previous();
                if (!((ViewNode) objPrevious2).isEmptyOverlay()) {
                    obj = objPrevious2;
                    break;
                }
            }
            viewNode = (ViewNode) obj;
        }
        C0197h2.b c0294r0 = viewNode == null ? C0197h2.d : new C0294r0(viewNode);
        if ((c0294r0 instanceof C0294r0) && ((C0294r0) c0294r0).a.isClickable()) {
            z = true;
        }
        return new C0197h2(view2, c0294r0, !z);
    }

    public static void a(ViewNode viewNode, ArrayList arrayList, C0314t0 c0314t0) {
        if (((Boolean) c0314t0.invoke(viewNode)).booleanValue()) {
            arrayList.add(viewNode);
            Iterator<T> it = viewNode.getChildren().iterator();
            while (it.hasNext()) {
                a((ViewNode) it.next(), arrayList, c0314t0);
            }
        }
    }
}
