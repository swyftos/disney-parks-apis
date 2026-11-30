package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 -2\u00020\u0001:\u0003-./B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0018H\u0016J\u000e\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001aJ\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0015H\u0003J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0015H\u0003J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0015H\u0002R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0001X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "layoutResId", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "inflaterService", "Landroid/view/LayoutInflater;", "getInflaterService", "()Landroid/view/LayoutInflater;", "expandableContainer", "getExpandableContainer", "()Landroid/widget/FrameLayout;", "setExpandableContainer", "(Landroid/widget/FrameLayout;)V", "expandedState", "", "expandableViewToggleListeners", "", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$OnExpandableViewToggleListener;", "beforeStartAnimationListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$BeforeStartAnimationListener;", "animatorSet", "Landroid/animation/AnimatorSet;", "init", "", "extractArgs", "setOnExpandableViewToggleListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBeforeStartAnimationListener", "setViewToFireExpandCollapseActions", "view", "Landroid/view/View;", "toggleExpandedView", "expanded", "firstTime", "expandExpandableView", "collapseExpandableView", "whenAnimationExpand", "whenAnimationCollapse", "Companion", "BeforeStartAnimationListener", "OnExpandableViewToggleListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpandableLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandableLayout.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1869#2,2:189\n1869#2,2:191\n*S KotlinDebug\n*F\n+ 1 ExpandableLayout.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout\n*L\n143#1:189,2\n148#1:191,2\n*E\n"})
public class ExpandableLayout extends FrameLayout {
    public static final int DEFAULT_ANIMATION_DURATION = 600;

    @NotNull
    private AnimatorSet animatorSet;

    @Nullable
    private BeforeStartAnimationListener beforeStartAnimationListener;
    protected FrameLayout expandableContainer;

    @NotNull
    private final List<OnExpandableViewToggleListener> expandableViewToggleListeners;
    private boolean expandedState;

    @NotNull
    private final LayoutInflater inflaterService;
    private final int layoutResId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$BeforeStartAnimationListener;", "", "addPropertiesToAnimate", "", "Landroid/animation/Animator;", "expand", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface BeforeStartAnimationListener {
        @NotNull
        List<Animator> addPropertiesToAnimate(boolean expand);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$OnExpandableViewToggleListener;", "", "onExpanded", "", "firstTime", "", "onCollapsed", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnExpandableViewToggleListener {
        void onCollapsed(boolean firstTime);

        void onExpanded(boolean firstTime);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableLayout(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @SuppressLint({"Recycle"})
    private final void collapseExpandableView(final boolean firstTime) {
        if (firstTime) {
            whenAnimationCollapse(firstTime);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getExpandableContainer(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout$collapseExpandableView$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.whenAnimationCollapse(firstTime);
            }
        });
        BeforeStartAnimationListener beforeStartAnimationListener = this.beforeStartAnimationListener;
        if (beforeStartAnimationListener != null) {
            AnimatorSet animatorSet = this.animatorSet;
            List<Animator> listAddPropertiesToAnimate = beforeStartAnimationListener.addPropertiesToAnimate(false);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            listAddPropertiesToAnimate.add(objectAnimatorOfFloat);
            animatorSet.playTogether(listAddPropertiesToAnimate);
        } else {
            this.animatorSet.play(objectAnimatorOfFloat);
        }
        this.animatorSet.start();
    }

    @SuppressLint({"Recycle"})
    private final void expandExpandableView(final boolean firstTime) {
        if (firstTime) {
            whenAnimationExpand(firstTime);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getExpandableContainer(), "alpha", 0.0f, 1.0f);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout$expandExpandableView$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.this$0.whenAnimationExpand(firstTime);
                }
            });
            BeforeStartAnimationListener beforeStartAnimationListener = this.beforeStartAnimationListener;
            if (beforeStartAnimationListener != null) {
                AnimatorSet animatorSet = this.animatorSet;
                List<Animator> listAddPropertiesToAnimate = beforeStartAnimationListener.addPropertiesToAnimate(true);
                listAddPropertiesToAnimate.add(objectAnimatorOfFloat);
                animatorSet.playTogether(listAddPropertiesToAnimate);
            } else {
                this.animatorSet.play(objectAnimatorOfFloat);
            }
        }
        this.animatorSet.start();
    }

    private final void init(AttributeSet attrs) {
        this.inflaterService.inflate(this.layoutResId, (ViewGroup) this, true);
        extractArgs(attrs);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewToFireExpandCollapseActions$lambda$0(ExpandableLayout expandableLayout, View view) {
        expandableLayout.toggleExpandedView(expandableLayout.expandedState, false);
        expandableLayout.expandedState = !expandableLayout.expandedState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void whenAnimationCollapse(boolean firstTime) {
        getExpandableContainer().setVisibility(8);
        Iterator<T> it = this.expandableViewToggleListeners.iterator();
        while (it.hasNext()) {
            ((OnExpandableViewToggleListener) it.next()).onCollapsed(firstTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void whenAnimationExpand(boolean firstTime) {
        getExpandableContainer().setVisibility(0);
        Iterator<T> it = this.expandableViewToggleListeners.iterator();
        while (it.hasNext()) {
            ((OnExpandableViewToggleListener) it.next()).onExpanded(firstTime);
        }
    }

    protected void extractArgs(@Nullable AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ExpandableLayout, 0, 0);
        this.expandedState = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableLayout_expandedInInitialState, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @NotNull
    protected final FrameLayout getExpandableContainer() {
        FrameLayout frameLayout = this.expandableContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expandableContainer");
        return null;
    }

    @NotNull
    protected final LayoutInflater getInflaterService() {
        return this.inflaterService;
    }

    public final void setBeforeStartAnimationListener(@NotNull BeforeStartAnimationListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.beforeStartAnimationListener = listener;
    }

    protected final void setExpandableContainer(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.expandableContainer = frameLayout;
    }

    public void setOnExpandableViewToggleListener(@NotNull OnExpandableViewToggleListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.expandableViewToggleListeners.add(listener);
    }

    public final void setViewToFireExpandCollapseActions(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExpandableLayout.setViewToFireExpandCollapseActions$lambda$0(this.a, view2);
            }
        });
    }

    public final void toggleExpandedView(boolean expanded, boolean firstTime) {
        this.animatorSet.cancel();
        if (expanded) {
            collapseExpandableView(firstTime);
        } else {
            expandExpandableView(firstTime);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.layoutResId = i2;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.inflaterService = (LayoutInflater) systemService;
        this.expandableViewToggleListeners = new ArrayList();
        this.animatorSet = new AnimatorSet();
        init(attributeSet);
    }

    protected void init() {
        View viewFindViewById = findViewById(R.id.expandable_layout_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setExpandableContainer((FrameLayout) viewFindViewById);
        this.animatorSet.setDuration(600L);
        toggleExpandedView(!this.expandedState, true);
    }

    public /* synthetic */ ExpandableLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.layout.custom_expandable_layout : i2);
    }
}
