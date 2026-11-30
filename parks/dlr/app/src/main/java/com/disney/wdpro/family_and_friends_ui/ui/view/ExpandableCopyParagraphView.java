package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0014J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u00162\b\b\u0001\u0010#\u001a\u00020\tJ\u000e\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u001eR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableContainerWithHeader;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$BeforeStartAnimationListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$OnExpandableViewToggleListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "txtViewTitle", "Landroid/widget/TextView;", "clickableArrowImg", "Landroid/widget/ImageView;", "paragraphContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "resourceTitleId", "resourceCopyId", "accessibilityTextId", "extractArgs", "", "init", "setOnExpandableViewToggleListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addPropertiesToAnimate", "", "Landroid/animation/Animator;", "expand", "", "onExpanded", "firstTime", "onCollapsed", "setTxtViewTitle", "resourceId", "setExpandedContentDescription", "expanded", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandableCopyParagraphView extends ExpandableContainerWithHeader implements ExpandableLayout.BeforeStartAnimationListener, ExpandableLayout.OnExpandableViewToggleListener {
    private int accessibilityTextId;
    private ImageView clickableArrowImg;
    private ConstraintLayout paragraphContainer;
    private int resourceCopyId;
    private int resourceTitleId;
    private TextView txtViewTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableCopyParagraphView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExpanded$lambda$0(ExpandableCopyParagraphView expandableCopyParagraphView) {
        View view = expandableCopyParagraphView.paragraphContainer;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paragraphContainer");
            view = null;
        }
        view.requestFocus();
        View view3 = expandableCopyParagraphView.paragraphContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paragraphContainer");
        } else {
            view2 = view3;
        }
        view2.sendAccessibilityEvent(8);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.BeforeStartAnimationListener
    @NotNull
    public List<Animator> addPropertiesToAnimate(boolean expand) {
        ArrayList arrayList = new ArrayList();
        ImageView imageView = this.clickableArrowImg;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickableArrowImg");
            imageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", expand ? 0.0f : 90.0f, expand ? 90.0f : 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        arrayList.add(objectAnimatorOfFloat);
        return arrayList;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableContainerWithHeader, com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout
    protected void extractArgs(@Nullable AttributeSet attrs) {
        super.extractArgs(attrs);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ExpandableCopyParagraphView, 0, 0);
        this.resourceTitleId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableCopyParagraphView_titleString, ExpandableContainerWithHeader.getNO_RESOURCE_FOUND());
        this.resourceCopyId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableCopyParagraphView_copyParagraphs, ExpandableContainerWithHeader.getNO_RESOURCE_FOUND());
        this.accessibilityTextId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableCopyParagraphView_expandableAccessibilityText, ExpandableContainerWithHeader.getNO_RESOURCE_FOUND());
        typedArrayObtainStyledAttributes.recycle();
        if (getExpandableContentResourceId() == ExpandableContainerWithHeader.getNO_RESOURCE_FOUND()) {
            setExpandableContentResourceId(R.layout.custom_expandable_content_paragraph);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableContainerWithHeader, com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout
    protected void init() {
        super.init();
        View viewFindViewById = findViewById(R.id.expandable_copy_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.txtViewTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.expandable_copy_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clickableArrowImg = (ImageView) viewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.expandable_copy_txt);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.paragraphContainer = constraintLayoutFindViewById;
        setTxtViewTitle(this.resourceTitleId);
        if (this.accessibilityTextId != ExpandableContainerWithHeader.getNO_RESOURCE_FOUND()) {
            View view = this.paragraphContainer;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paragraphContainer");
                view = null;
            }
            view.setContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), this.accessibilityTextId, new String[0]));
        }
        getExpandableLayout().setBeforeStartAnimationListener(this);
        getExpandableLayout().setOnExpandableViewToggleListener(this);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
    public void onCollapsed(boolean firstTime) {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
    public void onExpanded(boolean firstTime) {
        if (firstTime) {
            return;
        }
        View view = this.paragraphContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paragraphContainer");
            view = null;
        }
        view.post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.f
            @Override // java.lang.Runnable
            public final void run() {
                ExpandableCopyParagraphView.onExpanded$lambda$0(this.a);
            }
        });
    }

    public final void setExpandedContentDescription(boolean expanded) {
        TextView textView = this.txtViewTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtViewTitle");
            textView = null;
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        TextView textView3 = this.txtViewTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtViewTitle");
        } else {
            textView2 = textView3;
        }
        dVar.f(textView2.getText().toString());
        if (!expanded) {
            dVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accessibility_norgie_learn_more, new String[0]));
        }
        dVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.accessibility_button_suffix, new String[0]));
        textView.setContentDescription(dVar.toString());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout
    public void setOnExpandableViewToggleListener(@NotNull ExpandableLayout.OnExpandableViewToggleListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        getExpandableLayout().setOnExpandableViewToggleListener(listener);
    }

    public final void setTxtViewTitle(int resourceId) {
        if (resourceId != ExpandableContainerWithHeader.getNO_RESOURCE_FOUND()) {
            TextView textView = this.txtViewTitle;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txtViewTitle");
                textView = null;
            }
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), resourceId, new String[0]));
            TextView textView3 = this.txtViewTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txtViewTitle");
            } else {
                textView2 = textView3;
            }
            textView2.setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), resourceId, new String[0])).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.accessibility_button_suffix, new String[0])).toString());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableCopyParagraphView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ExpandableCopyParagraphView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableCopyParagraphView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, R.layout.custom_expandable_copy_paragraph);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
