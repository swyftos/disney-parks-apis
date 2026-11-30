package com.disney.wdpro.photopasslib.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u001cJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0018J\b\u0010#\u001a\u00020\u001cH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/AnimatedAlertWithFabView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animatedAlertWithFabFloatingActionButton", "Landroid/widget/ImageView;", "fabImageDrawable", "Landroid/graphics/drawable/Drawable;", "isAlertViewVisible", "", "()Z", "setAlertViewVisible", "(Z)V", "isFloatingFABCollapsed", "setFloatingFABCollapsed", "animatedAlertWithFabContentOnClickListener", "Landroid/view/View$OnClickListener;", "floatingFABClickListener", "closeImageClickListener", "init", "", "concealAnimatedAlertWithFabView", "showFABButton", "setAlertContentOnClickListener", "listener", "setCloseImageOnClickListener", "setFloatingFABOnClickListener", "setupClickListeners", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedAlertWithFabView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedAlertWithFabView.kt\ncom/disney/wdpro/photopasslib/ui/view/AnimatedAlertWithFabView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,144:1\n327#2,4:145\n*S KotlinDebug\n*F\n+ 1 AnimatedAlertWithFabView.kt\ncom/disney/wdpro/photopasslib/ui/view/AnimatedAlertWithFabView\n*L\n102#1:145,4\n*E\n"})
public final class AnimatedAlertWithFabView extends RelativeLayout {
    private static final long ANIMATE_ALERT_VIEW_DURATION_MILLISECONDS = 200;
    private static final long ANIMATE_FLOATING_ACTION_BUTTON_BOUNCE_DURATION_MILLISECONDS = 1000;

    @Nullable
    private View.OnClickListener animatedAlertWithFabContentOnClickListener;

    @NotNull
    private ImageView animatedAlertWithFabFloatingActionButton;

    @Nullable
    private View.OnClickListener closeImageClickListener;

    @NotNull
    private Drawable fabImageDrawable;

    @Nullable
    private View.OnClickListener floatingFABClickListener;
    private boolean isAlertViewVisible;
    private boolean isFloatingFABCollapsed;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedAlertWithFabView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewFindViewById = View.inflate(getContext(), R.layout.animated_alert_with_fab, this).findViewById(R.id.animated_alert_with_fab_floating_action_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.animatedAlertWithFabFloatingActionButton = (ImageView) viewFindViewById;
        Drawable drawable = getContext().getDrawable(R.drawable.notification_collapsed);
        Intrinsics.checkNotNull(drawable);
        this.fabImageDrawable = drawable;
        setupClickListeners();
        init(null, 0);
    }

    private final void init(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.AnimatedAlertWithFabView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        if (indexCount >= 0) {
            int i = 0;
            while (true) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.AnimatedAlertWithFabView_fabImage) {
                    Drawable drawable = getContext().getDrawable(typedArrayObtainStyledAttributes.getResourceId(index, R.drawable.notification_collapsed));
                    Intrinsics.checkNotNull(drawable);
                    this.fabImageDrawable = drawable;
                    this.animatedAlertWithFabFloatingActionButton.setImageDrawable(drawable);
                }
                if (i == indexCount) {
                    break;
                } else {
                    i++;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setupClickListeners() {
        this.animatedAlertWithFabFloatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnimatedAlertWithFabView.setupClickListeners$lambda$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$0(AnimatedAlertWithFabView animatedAlertWithFabView, View view) {
        View.OnClickListener onClickListener = animatedAlertWithFabView.floatingFABClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(animatedAlertWithFabView.animatedAlertWithFabFloatingActionButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFABButton$lambda$0(AnimatedAlertWithFabView animatedAlertWithFabView) {
        float dimension = animatedAlertWithFabView.getResources().getDimension(R.dimen.pp_gallery_storybook_banner_height);
        ImageView imageView = animatedAlertWithFabView.animatedAlertWithFabFloatingActionButton;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = ((int) dimension) + animatedAlertWithFabView.animatedAlertWithFabFloatingActionButton.getHeight();
        imageView.setLayoutParams(layoutParams2);
        animatedAlertWithFabView.animatedAlertWithFabFloatingActionButton.setVisibility(0);
        animatedAlertWithFabView.animatedAlertWithFabFloatingActionButton.requestFocus();
    }

    public final void concealAnimatedAlertWithFabView() {
        this.isAlertViewVisible = false;
    }

    /* JADX INFO: renamed from: isAlertViewVisible, reason: from getter */
    public final boolean getIsAlertViewVisible() {
        return this.isAlertViewVisible;
    }

    /* JADX INFO: renamed from: isFloatingFABCollapsed, reason: from getter */
    public final boolean getIsFloatingFABCollapsed() {
        return this.isFloatingFABCollapsed;
    }

    public final void setAlertContentOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.animatedAlertWithFabContentOnClickListener = listener;
    }

    public final void setAlertViewVisible(boolean z) {
        this.isAlertViewVisible = z;
    }

    public final void setCloseImageOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.closeImageClickListener = listener;
    }

    public final void setFloatingFABCollapsed(boolean z) {
        this.isFloatingFABCollapsed = z;
    }

    public final void setFloatingFABOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.floatingFABClickListener = listener;
    }

    public final void showFABButton() {
        this.animatedAlertWithFabFloatingActionButton.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.view.b
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedAlertWithFabView.showFABButton$lambda$0(this.a);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedAlertWithFabView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        View viewFindViewById = View.inflate(getContext(), R.layout.animated_alert_with_fab, this).findViewById(R.id.animated_alert_with_fab_floating_action_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.animatedAlertWithFabFloatingActionButton = (ImageView) viewFindViewById;
        Drawable drawable = getContext().getDrawable(R.drawable.notification_collapsed);
        Intrinsics.checkNotNull(drawable);
        this.fabImageDrawable = drawable;
        setupClickListeners();
        init(attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedAlertWithFabView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        View viewFindViewById = View.inflate(getContext(), R.layout.animated_alert_with_fab, this).findViewById(R.id.animated_alert_with_fab_floating_action_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.animatedAlertWithFabFloatingActionButton = (ImageView) viewFindViewById;
        Drawable drawable = getContext().getDrawable(R.drawable.notification_collapsed);
        Intrinsics.checkNotNull(drawable);
        this.fabImageDrawable = drawable;
        setupClickListeners();
        init(attributeSet, i);
    }
}
