package com.disney.wdpro.opp.dine.ui.util;

import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.common.SafeClickListener;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\n\u0010\u0006\u001a\u00020\u0004*\u00020\u0002\u001a\u001c\u0010\u0007\u001a\u00020\u0002*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0001\u001a\n\u0010\f\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0004*\u00020\u0002\u001a:\u0010\u000e\u001a\u00020\u0004\"\b\b\u0000\u0010\u000f*\u00020\u0002*\u0002H\u000f2\u0019\b\u0004\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u0012H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018\u001a$\u0010\u0019\u001a\u00020\u0004*\u00020\b2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u001b\u001a\u0014\u0010\u001c\u001a\u00020\u001d*\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u001a\n\u0010 \u001a\u00020\u0004*\u00020!\u001a\u0014\u0010\"\u001a\u00020\u0004*\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010$\u001a\u0014\u0010%\u001a\u00020\u0004*\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010$\u001a\u001c\u0010&\u001a\u00020\u0004*\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020(\u001a\u001e\u0010)\u001a\u00020\u0004*\u00020\u00022\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006+"}, d2 = {"isVisible", OppStringUtils.EMPTY_STRING, "Landroid/view/View;", "setAsVisible", OppStringUtils.EMPTY_STRING, "setAsGone", "setAsInvisible", "inflate", "Landroid/view/ViewGroup;", "layoutId", OppStringUtils.EMPTY_STRING, "attachToRoot", "scaleUp", "scaleDown", "afterMeasured", "T", "f", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "postDelayed", "duration", OppStringUtils.EMPTY_STRING, "action", "Lkotlin/Function0;", "forEachView", "block", "Lkotlin/Function2;", "setTextAndChangeVisbility", "Landroid/widget/TextView;", "text", OppStringUtils.EMPTY_STRING, "clear", "Landroidx/recyclerview/widget/RecyclerView;", "performOrderIsReadyVibration", "vibrator", "Landroid/os/Vibrator;", "performOrderDetailsPullToRefreshVibration", "performHapticVibration", "pattern", OppStringUtils.EMPTY_STRING, "setSafeOnClickListener", "onSafeClick", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewExtensionKt {
    public static final <T extends View> void afterMeasured(@NotNull final T t, @NotNull final Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(function1, "f");
        t.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt.afterMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (t.getMeasuredWidth() > 0 && t.getMeasuredHeight() > 0) {
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    function1.invoke(t);
                } else {
                    if (ViewExtensionKt.isVisible(t)) {
                        return;
                    }
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    public static final void clear(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.setAdapter((RecyclerView.h) null);
        recyclerView.setLayoutManager((RecyclerView.q) null);
    }

    public static final void forEachView(@NotNull ViewGroup viewGroup, @NotNull Function2<? super Integer, ? super View, Unit> function2) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(function2, "block");
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Integer numValueOf = Integer.valueOf(i);
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            function2.invoke(numValueOf, childAt);
        }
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

    public static final void performHapticVibration(@NotNull View view, @Nullable Vibrator vibrator, @NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(jArr, "pattern");
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
        }
    }

    public static final void performOrderDetailsPullToRefreshVibration(@NotNull View view, @Nullable Vibrator vibrator) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        performHapticVibration(view, vibrator, new long[]{0, 100});
    }

    public static final void performOrderIsReadyVibration(@NotNull View view, @Nullable Vibrator vibrator) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        performHapticVibration(view, vibrator, new long[]{0, 400, 500, 400});
    }

    public static final void postDelayed(@NotNull View view, long j, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function0, "action");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.ui.util.b
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        }, j);
    }

    public static final void scaleDown(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setScaleX(AnimUtils.SCALE_DOWN);
        view.setScaleY(AnimUtils.SCALE_DOWN);
    }

    public static final void scaleUp(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public static final void setAsGone(@Nullable View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void setAsInvisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void setAsVisible(@Nullable View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static final void setSafeOnClickListener(@NotNull View view, @NotNull final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "onSafeClick");
        view.setOnClickListener(new SafeClickListener(0, new Function1() { // from class: com.disney.wdpro.opp.dine.ui.util.c
            public final Object invoke(Object obj) {
                return ViewExtensionKt.setSafeOnClickListener$lambda$0(function1, (View) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSafeOnClickListener$lambda$0(Function1 function1, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        function1.invoke(view);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final TextView setTextAndChangeVisbility(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setVisibility(y.b(str) ? 8 : 0);
        textView.setText(str);
        return textView;
    }
}
