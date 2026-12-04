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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class C0304v0 implements Function2<View, InterfaceC0153f8, AbstractC0119c4> {

    @NotNull
    public final InterfaceC0139e4<ComposeInterface> a;

    public C0304v0(@NotNull InterfaceC0139e4<ComposeInterface> interfaceC0139e4) {
        Intrinsics.checkNotNullParameter(interfaceC0139e4, "composeInterfaceProvider");
        this.a = interfaceC0139e4;
    }

    public void a(@NotNull ViewNode viewNode) {
        Intrinsics.checkNotNullParameter(viewNode, "rootNode");
    }

    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        InterfaceC0153f8 interfaceC0153f8 = (InterfaceC0153f8) obj2;
        Intrinsics.checkNotNullParameter(view, "group");
        Intrinsics.checkNotNullParameter(interfaceC0153f8, "viewBitmapProviderResult");
        ComposeInterface composeInterface = this.a.get();
        if (composeInterface != null && composeInterface.isComposeRootView(view)) {
            ViewNode viewNodeProcessComposeTree = composeInterface.processComposeTree(view, false, (Function1<? super Rect, String>) new C0294u0(interfaceC0153f8));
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
                    listEmptyList = CollectionsKt.listOf(C0272r8.a(viewNodeProcessComposeTree, i3.a(viewGroup)));
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new AbstractC0119c4.b(listEmptyList);
        }
        return AbstractC0119c4.a.a;
    }
}
