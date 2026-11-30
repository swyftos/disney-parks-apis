package com.disney.wdpro.recommender.services.model;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import androidx.lifecycle.y1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a#\u0010\r\u001a\u00020\u0000*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0006\u001a<\u0010\u0015\u001a\u00020\u0004\"\b\b\u0000\u0010\u0011*\u00020\u0000*\u00028\u00002\u0019\b\u0004\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0013H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\u001f\u001a\u00020\u0004*\u00020\t2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u001d¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010$\u001a\u00020!*\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010&\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b&\u0010'\u001a3\u0010,\u001a\u0004\u0018\u00010+*\u00020\u00002\u0006\u0010(\u001a\u00020\u00172\b\b\u0002\u0010*\u001a\u00020)2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019¢\u0006\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006."}, d2 = {"Landroid/view/View;", "", "isVisible", "(Landroid/view/View;)Z", "", "setAsVisible", "(Landroid/view/View;)V", "setAsGone", "setAsInvisible", "Landroid/view/ViewGroup;", "", "layoutId", "attachToRoot", "inflate", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "scaleUp", "scaleDown", "T", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "f", "afterMeasured", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "", "duration", "Lkotlin/Function0;", "action", "postDelayed", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "block", "forEachView", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V", "Landroid/widget/TextView;", "", RecommenderThemerConstants.TEXT, "setTextAndChangeVisbility", "(Landroid/widget/TextView;Ljava/lang/String;)Landroid/widget/TextView;", "accessibilityFocus", "(Landroid/view/View;)Landroid/view/View;", "durationInMillis", "Lkotlinx/coroutines/l0;", "dispatcher", "Lkotlinx/coroutines/f2;", "delayOnLifecycle", "(Landroid/view/View;JLkotlinx/coroutines/l0;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/f2;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "ViewUtils")
public final class ViewUtils {
    @NotNull
    public static final View accessibilityFocus(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
        return view;
    }

    public static final <T extends View> void afterMeasured(@NotNull final T t, @NotNull final Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(function1, "f");
        t.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.core.utils.ViewUtils.afterMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (t.getMeasuredWidth() > 0 && t.getMeasuredHeight() > 0) {
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    function1.invoke(t);
                } else {
                    if (ViewUtils.isVisible(t)) {
                        return;
                    }
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    @Nullable
    public static final f2 delayOnLifecycle(@NotNull View view, long j, @NotNull l0 l0Var, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        Intrinsics.checkNotNullParameter(function0, "block");
        e0 e0VarA = y1.a(view);
        if (e0VarA != null) {
            return i.d(c0.a(e0VarA.getLifecycle()), l0Var, (r0) null, new ViewUtils$delayOnLifecycle$1$1(j, function0, null), 2, (Object) null);
        }
        return null;
    }

    public static /* synthetic */ f2 delayOnLifecycle$default(View view, long j, l0 l0Var, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            l0Var = g1.c();
        }
        return delayOnLifecycle(view, j, l0Var, function0);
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

    public static final void postDelayed(@NotNull View view, long j, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function0, "action");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.core.utils.o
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

    @NotNull
    public static final TextView setTextAndChangeVisbility(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setVisibility(y.b(str) ? 8 : 0);
        textView.setText(str);
        return textView;
    }
}
