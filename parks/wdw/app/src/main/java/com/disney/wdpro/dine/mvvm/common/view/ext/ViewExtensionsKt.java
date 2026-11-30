package com.disney.wdpro.dine.mvvm.common.view.ext;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.disney.wdpro.support.widget.l;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0006¢\u0006\u0004\b\n\u0010\u0011\u001a#\u0010\u0015\u001a\u00020\u0006*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001c\u001a\u00020\u001b*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010!\u001a\u00020\u0003*\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"\u001a%\u0010%\u001a\u00020\u0003*\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001f2\b\b\u0001\u0010$\u001a\u00020\u0001¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010'\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b'\u0010\u000e\u001a\u001b\u0010*\u001a\u00020\u0003*\u00020\u00062\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+\u001a#\u0010-\u001a\u00020\u0003*\u00020\u00062\u0006\u0010,\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b-\u0010.\u001aE\u00103\u001a\u00020\u0003*\u00020\u00062\u0006\u0010/\u001a\u00020\t2*\u00102\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001f0100\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001f01¢\u0006\u0004\b3\u00104\u001a<\u00109\u001a\u00020\u0003\"\b\b\u0000\u00105*\u00020\u0006*\u00028\u00002\u0019\b\u0004\u00108\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000306¢\u0006\u0002\b7H\u0086\bø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a\u0011\u0010;\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b;\u0010\u000e\u001a\u0011\u0010<\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b<\u0010\u000e\u001a\u0011\u0010=\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b=\u0010\u000e\u001a#\u0010A\u001a\u00020\u0003*\u00020>2\u0006\u0010?\u001a\u00020\u001f2\b\b\u0002\u0010@\u001a\u00020\t¢\u0006\u0004\bA\u0010B\u001a\u0019\u0010C\u001a\u00020\u0003*\u00020>2\u0006\u0010?\u001a\u00020\u001f¢\u0006\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006E"}, d2 = {"Landroid/widget/TextView;", "", "layoutGravity", "", "changeLinearLayoutGravity", "(Landroid/widget/TextView;I)V", "Landroid/view/View;", "setFrameLayoutGravity", "(Landroid/view/View;I)V", "", "isVisible", "setAsVisibleOrGone", "(Landroid/view/View;Z)V", "setAsVisible", "(Landroid/view/View;)V", "setAsInvisible", "setAsGone", "(Landroid/view/View;)Z", "Landroid/view/ViewGroup;", "layoutId", "attachToRoot", "inflate", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "dpToPx", "(I)I", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/widget/l;", "drawableResourceToRoundedDrawable", "(ILandroid/content/Context;)Lcom/disney/wdpro/support/widget/l;", "Landroid/widget/ImageView;", "", "avatarUrl", "loadAvatarInto", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "url", "placeholderResource", "loadImageInto", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "sendAccessibilityFocus", "", "delay", "sendAccessibilityFocusDelayed", "(Landroid/view/View;J)V", "eventType", "sendAccessibilityEventDelayed", "(Landroid/view/View;IJ)V", "setFocused", "", "Lkotlin/Pair;", "actions", "setAccessibilityDelegateActions", "(Landroid/view/View;Z[Lkotlin/Pair;)V", "T", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "f", "afterMeasured", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "setImportantForAccessibilityYes", "setImportantForAccessibilityNo", "setImportantForAccessibilityNoHideDesc", "Landroid/widget/Button;", "text", "isEnabled", "setTextAndEnable", "(Landroid/widget/Button;Ljava/lang/String;Z)V", "setTextAndDisable", "(Landroid/widget/Button;Ljava/lang/String;)V", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ViewExtensionsKt {
    public static final <T extends View> void afterMeasured(@NotNull final T t, @NotNull final Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(function1, "f");
        t.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt.afterMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (t.getMeasuredWidth() > 0 && t.getMeasuredHeight() > 0) {
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    function1.invoke(t);
                } else {
                    if (ViewExtensionsKt.isVisible(t)) {
                        return;
                    }
                    t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    public static final void changeLinearLayoutGravity(@NotNull TextView textView, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = i;
        textView.setLayoutParams(layoutParams2);
    }

    public static final int dpToPx(int i) {
        return (int) ((i * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    @NotNull
    public static final l drawableResourceToRoundedDrawable(int i, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new l(BitmapFactoryInstrumentation.decodeResource(context.getResources(), i));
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

    public static final void loadAvatarInto(@NotNull ImageView imageView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        int i = R.drawable.default_avatar;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        l lVarDrawableResourceToRoundedDrawable = drawableResourceToRoundedDrawable(i, context);
        if (str == null || str.length() == 0) {
            imageView.setImageDrawable(lVarDrawableResourceToRoundedDrawable);
        } else {
            Picasso.get().load(str).transform(new DineViewUtils.CircleCropTransform()).placeholder(lVarDrawableResourceToRoundedDrawable).error(lVarDrawableResourceToRoundedDrawable).into(imageView);
        }
    }

    public static final void loadImageInto(@NotNull ImageView imageView, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Drawable drawable = androidx.core.content.a.getDrawable(imageView.getContext(), i);
        if (str == null || str.length() == 0) {
            imageView.setImageDrawable(drawable);
            return;
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(str);
        if (drawable != null) {
            requestCreatorLoad.placeholder(drawable);
            requestCreatorLoad.error(drawable);
        }
        requestCreatorLoad.into(imageView);
    }

    public static final void sendAccessibilityEventDelayed(@NotNull final View view, final int i, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.common.view.ext.a
            @Override // java.lang.Runnable
            public final void run() {
                view.sendAccessibilityEvent(i);
            }
        }, j);
    }

    public static /* synthetic */ void sendAccessibilityEventDelayed$default(View view, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 400;
        }
        sendAccessibilityEventDelayed(view, i, j);
    }

    public static final void sendAccessibilityFocus(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
        view.sendAccessibilityEvent(16384);
    }

    public static final void sendAccessibilityFocusDelayed(@NotNull final View view, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.common.view.ext.b
            @Override // java.lang.Runnable
            public final void run() {
                ViewExtensionsKt.sendAccessibilityFocus(view);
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
        r0.n0(view, new androidx.core.view.a() { // from class: com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt.setAccessibilityDelegateActions.1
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

    public static final void setFrameLayoutGravity(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = i;
            view.setLayoutParams(layoutParams2);
        }
    }

    public static final void setImportantForAccessibilityNo(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setImportantForAccessibility(2);
    }

    public static final void setImportantForAccessibilityNoHideDesc(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setImportantForAccessibility(4);
    }

    public static final void setImportantForAccessibilityYes(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setImportantForAccessibility(1);
    }

    public static final void setTextAndDisable(@NotNull Button button, @NotNull String str) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        setTextAndEnable(button, str, false);
    }

    public static final void setTextAndEnable(@NotNull Button button, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        button.setText(str);
        button.setEnabled(z);
    }

    public static /* synthetic */ void setTextAndEnable$default(Button button, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        setTextAndEnable(button, str, z);
    }
}
