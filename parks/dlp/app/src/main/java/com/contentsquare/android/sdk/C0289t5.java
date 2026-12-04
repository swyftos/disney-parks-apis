package com.contentsquare.android.sdk;

import android.view.View;
import android.webkit.WebView;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0289t5 extends Lambda implements Function1<View, Boolean> {
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0299u5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0289t5(ViewTreeObserverOnGlobalLayoutListenerC0299u5 viewTreeObserverOnGlobalLayoutListenerC0299u5) {
        super(1);
        this.a = viewTreeObserverOnGlobalLayoutListenerC0299u5;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "it");
        this.a.getClass();
        boolean z = false;
        if (ViewTreeObserverOnGlobalLayoutListenerC0299u5.c(view)) {
            this.a.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            if (!(view instanceof WebView) && !ExtensionsKt.isDerivedInstanceOf(view, "NavigationMenuView") && !StringsKt.startsWith$default("javaClass", "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                this.a.getClass();
                if (!ViewTreeObserverOnGlobalLayoutListenerC0299u5.b(view)) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
