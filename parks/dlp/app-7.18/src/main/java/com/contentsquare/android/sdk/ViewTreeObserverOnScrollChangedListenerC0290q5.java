package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewTreeObserver;
import com.contentsquare.android.core.utils.Debouncer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ViewTreeObserverOnScrollChangedListenerC0290q5 extends AbstractC0154d<View> implements ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.q5$a */
    public static final class a extends Lambda implements Function1<View, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "$this$forView");
            view.getViewTreeObserver().removeOnScrollChangedListener(ViewTreeObserverOnScrollChangedListenerC0290q5.this);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.q5$b */
    public static final class b extends Lambda implements Function1<View, Integer> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "$this$forView");
            return Integer.valueOf(view.getScrollX());
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.q5$c */
    public static final class c extends Lambda implements Function1<View, Integer> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "$this$forView");
            return Integer.valueOf(view.getScrollY());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTreeObserverOnScrollChangedListenerC0290q5(@NotNull final View view, @NotNull Debouncer debouncer) {
        super(view, debouncer);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(debouncer, "debouncer");
        view.post(new Runnable() { // from class: com.contentsquare.android.sdk.q5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewTreeObserverOnScrollChangedListenerC0290q5.a(view, this);
            }
        });
    }

    public static final void a(View view, ViewTreeObserverOnScrollChangedListenerC0290q5 viewTreeObserverOnScrollChangedListenerC0290q5) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(viewTreeObserverOnScrollChangedListenerC0290q5, "this$0");
        view.getViewTreeObserver().addOnScrollChangedListener(viewTreeObserverOnScrollChangedListenerC0290q5);
        viewTreeObserverOnScrollChangedListenerC0290q5.getClass();
        viewTreeObserverOnScrollChangedListenerC0290q5.a(new C0144c(viewTreeObserverOnScrollChangedListenerC0290q5));
    }

    @Override // com.contentsquare.android.sdk.AbstractC0154d
    public final int b() {
        Integer num = (Integer) a(c.a);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0299r5
    public final void clear() {
        a(new a());
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        a(new C0144c(this));
    }

    @Override // com.contentsquare.android.sdk.AbstractC0154d
    public final int a() {
        Integer num = (Integer) a(b.a);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
