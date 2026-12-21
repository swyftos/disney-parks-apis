package com.contentsquare.android.sdk;

import android.view.View;
import android.webkit.WebView;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0319t5 extends Lambda implements Function1<View, Boolean> {
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0329u5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0319t5(ViewTreeObserverOnGlobalLayoutListenerC0329u5 viewTreeObserverOnGlobalLayoutListenerC0329u5) {
        super(1);
        this.a = viewTreeObserverOnGlobalLayoutListenerC0329u5;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "it");
        this.a.getClass();
        boolean z = false;
        if (ViewTreeObserverOnGlobalLayoutListenerC0329u5.c(view)) {
            this.a.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            if (!(view instanceof WebView) && !ExtensionsKt.isDerivedInstanceOf(view, "NavigationMenuView") && !StringsKt.startsWith$default("javaClass", "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                this.a.getClass();
                if (!ViewTreeObserverOnGlobalLayoutListenerC0329u5.b(view)) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
