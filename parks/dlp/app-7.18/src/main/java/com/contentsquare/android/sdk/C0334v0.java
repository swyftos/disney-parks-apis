package com.contentsquare.android.sdk;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.communication.compose.ViewNode;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class C0334v0 implements Function2<View, InterfaceC0183f8, AbstractC0149c4> {

    @NotNull
    public final InterfaceC0169e4<ComposeInterface> a;

    public C0334v0(@NotNull InterfaceC0169e4<ComposeInterface> interfaceC0169e4) {
        Intrinsics.checkNotNullParameter(interfaceC0169e4, "composeInterfaceProvider");
        this.a = interfaceC0169e4;
    }

    public void a(@NotNull ViewNode viewNode) {
        Intrinsics.checkNotNullParameter(viewNode, "rootNode");
    }

    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        InterfaceC0183f8 interfaceC0183f8 = (InterfaceC0183f8) obj2;
        Intrinsics.checkNotNullParameter(view, "group");
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "viewBitmapProviderResult");
        ComposeInterface composeInterface = this.a.get();
        if (composeInterface != null && composeInterface.isComposeRootView(view)) {
            ViewNode viewNodeProcessComposeTree = composeInterface.processComposeTree(view, false, (Function1<? super Rect, String>) new C0324u0(interfaceC0183f8));
            if (viewNodeProcessComposeTree != null) {
                a(viewNodeProcessComposeTree);
            }
            List listEmptyList = null;
            if (viewNodeProcessComposeTree != null) {
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    I3 i3 = new I3(new J3());
                    Intrinsics.checkNotNullParameter(viewGroup, "group");
                    Intrinsics.checkNotNullParameter(viewNodeProcessComposeTree, "rootNode");
                    Intrinsics.checkNotNullParameter(i3, "pathDescriptor");
                    listEmptyList = CollectionsKt.listOf(C0302r8.a(viewNodeProcessComposeTree, i3.a(viewGroup)));
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new AbstractC0149c4.b(listEmptyList);
        }
        return AbstractC0149c4.a.a;
    }
}
