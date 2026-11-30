package com.disney.wdpro.commons.monitor;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.a;
import androidx.core.view.r0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\t\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a\u001c\u0010\u0012\u001a\u00020\u0002*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u001aC\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00042*\u0010\u0019\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a\"\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0002\u0010\u001d\u001a:\u0010\u001e\u001a\u00020\u0001\"\b\b\u0000\u0010\u001f*\u00020\u0002*\u0002H\u001f2\u0019\b\u0004\u0010 \u001a\u0013\u0012\u0004\u0012\u0002H\u001f\u0012\u0004\u0012\u00020\u00010!¢\u0006\u0002\b\"H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010#\u001a\n\u0010$\u001a\u00020\u0015*\u00020\u0015\"\u000e\u0010%\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'"}, d2 = {"setAsVisibleOrGone", "", "Landroid/view/View;", "isVisible", "", "setAsVisible", "setAsInvisible", "setAsGone", "enableAccessibility", "disableAccessibility", "enableFocus", "disableFocus", "enableFocusAndAccessibility", "disableFocusAndAccessibility", "sendAccessibilityFocus", "sendAccessibilityFocusDelayed", "delay", "", "inflate", "Landroid/view/ViewGroup;", "layoutId", "", "attachToRoot", "setAccessibilityDelegateActions", "setFocused", "actions", "", "Lkotlin/Pair;", "", "(Landroid/view/View;Z[Lkotlin/Pair;)V", "afterMeasured", "T", "f", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "dpToPx", "ROUND_UP_VALUE", "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewExtKt {
    public static final float ROUND_UP_VALUE = 0.5f;

    public static final <T extends View> void afterMeasured(@NotNull final T t, @NotNull final Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(function1, "f");
        t.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.dinecheckin.ext.ViewExtKt.afterMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (t.getMeasuredWidth() > 0 && t.getMeasuredHeight() > 0) {
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    function1.invoke(t);
                } else {
                    if (ViewExtKt.isVisible(t)) {
                        return;
                    }
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    public static final void disableAccessibility(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setImportantForAccessibility(2);
    }

    public static final void disableFocus(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
    }

    public static final void disableFocusAndAccessibility(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        disableFocus(view);
        disableAccessibility(view);
    }

    public static final int dpToPx(int i) {
        return (int) ((i * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final void enableAccessibility(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setImportantForAccessibility(1);
    }

    public static final void enableFocus(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    public static final void enableFocusAndAccessibility(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        enableFocus(view);
        enableAccessibility(view);
    }

    @NotNull
    public static final View inflate(@NotNull ViewGroup viewGroup, int i, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* synthetic */ View inflate$default(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return inflate(viewGroup, i, z);
    }

    public static final boolean isVisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final void sendAccessibilityFocus(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
        view.sendAccessibilityEvent(16384);
    }

    public static final void sendAccessibilityFocusDelayed(@NotNull final View view, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.dinecheckin.ext.f
            @Override // java.lang.Runnable
            public final void run() {
                ViewExtKt.sendAccessibilityFocus(view);
            }
        }, j);
    }

    public static /* synthetic */ void sendAccessibilityFocusDelayed$default(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 400;
        }
        sendAccessibilityFocusDelayed(view, j);
    }

    public static final void setAccessibilityDelegateActions(@NotNull View view, final boolean z, @NotNull final Pair<Integer, String>... pairArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "actions");
        r0.n0(view, new a() { // from class: com.disney.wdpro.dinecheckin.ext.ViewExtKt.setAccessibilityDelegateActions.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (z) {
                    info.B0(true);
                }
                for (Pair<Integer, String> pair : pairArr) {
                    info.b(new j.a(((Number) pair.component1()).intValue(), (String) pair.component2()));
                }
            }
        });
    }

    public static final void setAsGone(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void setAsInvisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void setAsVisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void setAsVisibleOrGone(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z ? 0 : 8);
    }
}
