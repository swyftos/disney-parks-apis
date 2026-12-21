package com.contentsquare.android.sdk;

import android.graphics.Rect;
import com.contentsquare.android.core.communication.compose.ViewNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0314t0 extends Lambda implements Function1<ViewNode, Boolean> {
    public final /* synthetic */ InterfaceC0207i2.a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314t0(InterfaceC0207i2.a aVar) {
        super(1);
        this.a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object invoke(Object obj) {
        boolean z;
        ViewNode viewNode = (ViewNode) obj;
        Intrinsics.checkNotNullParameter(viewNode, "child");
        if (viewNode.getExcludeFromGestureRecognition()) {
            z = false;
        } else {
            Rect bounds = viewNode.getBounds();
            InterfaceC0207i2.a aVar = this.a;
            if (bounds.contains(aVar.b, aVar.c)) {
                z = true;
            } else {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
