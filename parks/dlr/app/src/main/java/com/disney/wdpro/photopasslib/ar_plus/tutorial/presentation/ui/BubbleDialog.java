package com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.databinding.TutorialBubbleTextBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/BubbleDialog;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "viewBinding", "Lcom/disney/wdpro/photopasslib/databinding/TutorialBubbleTextBinding;", "container", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setUpAccessibility", "", "isUp", "isDown", "isLeft", "isRight", "isRightAndLeft", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BubbleDialog extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private TutorialBubbleTextBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BubbleDialog(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void isDown() {
        float dimension = getResources().getDimension(R.dimen.ar_plus_bubble_shadow_margin) * (-1);
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.cl_main_layout_bubble);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        cVar.n(R.id.iv_bubble_triangle, 4);
        cVar.t(R.id.iv_bubble_triangle, 3, R.id.cl_bubble_container, 4, (int) dimension);
        cVar.i(constraintLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void isLeft() {
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.cl_main_layout_bubble);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        cVar.n(R.id.iv_bubble_triangle, 2);
        cVar.s(R.id.iv_bubble_triangle, 1, constraintLayout.getId(), 1);
        cVar.i(constraintLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void isRight() {
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.cl_main_layout_bubble);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        cVar.n(R.id.iv_bubble_triangle, 1);
        cVar.s(R.id.iv_bubble_triangle, 2, constraintLayout.getId(), 2);
        cVar.i(constraintLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void isRightAndLeft() {
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.cl_main_layout_bubble);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        cVar.s(R.id.iv_bubble_triangle, 2, constraintLayout.getId(), 2);
        cVar.s(R.id.iv_bubble_triangle, 1, constraintLayout.getId(), 1);
        cVar.i(constraintLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void isUp() {
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.cl_main_layout_bubble);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        cVar.n(R.id.iv_bubble_triangle, 3);
        cVar.s(R.id.iv_bubble_triangle, 4, R.id.cl_bubble_container, 3);
        cVar.i(constraintLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onVisibilityChanged$lambda$0(BubbleDialog bubbleDialog) {
        bubbleDialog.sendAccessibilityEvent(8);
        bubbleDialog.requestFocus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpAccessibility() {
        View root = this.viewBinding.getRoot();
        CharSequence contentDescription = getContentDescription();
        root.setContentDescription(((Object) contentDescription) + ",  " + getContext().getString(R.string.cb_accessibility_double_tap_to_activate));
        setImportantForAccessibility(1);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    @NotNull
    public final ConstraintLayout getContainer() {
        ConstraintLayout constraintLayout = this.viewBinding.clBubbleContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clBubbleContainer");
        return constraintLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super/*android.view.View*/.onVisibilityChanged(changedView, visibility);
        if (Intrinsics.areEqual(changedView, this) && visibility == 0) {
            post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.e
                @Override // java.lang.Runnable
                public final void run() {
                    BubbleDialog.onVisibilityChanged$lambda$0(this.a);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BubbleDialog(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BubbleDialog(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BubbleDialog(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        TutorialBubbleTextBinding tutorialBubbleTextBindingInflate = TutorialBubbleTextBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(tutorialBubbleTextBindingInflate, "inflate(...)");
        this.viewBinding = tutorialBubbleTextBindingInflate;
        setUpAccessibility();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.bubble_dialog_attributes, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Resources resources = getResources();
            CharSequence text = resources.getText(typedArrayObtainStyledAttributes.getResourceId(R.styleable.bubble_dialog_attributes_bubble_dialog_title, R.string.ar_onboarding_toggleflash));
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            float f = resources.getFloat(typedArrayObtainStyledAttributes.getResourceId(R.styleable.bubble_dialog_attributes_bubble_triangle_rotation, R.dimen.ar_plus_tutorial_no_rotation));
            boolean z = resources.getBoolean(typedArrayObtainStyledAttributes.getResourceId(R.styleable.bubble_dialog_attributes_bubble_triangle_isup, R.bool.workmanager_test_configuration));
            boolean z2 = resources.getBoolean(typedArrayObtainStyledAttributes.getResourceId(R.styleable.bubble_dialog_attributes_bubble_triangle_isDown, R.bool.workmanager_test_configuration));
            boolean z3 = resources.getBoolean(typedArrayObtainStyledAttributes.getResourceId(R.styleable.bubble_dialog_attributes_bubble_triangle_isLeft, R.bool.workmanager_test_configuration));
            boolean z4 = resources.getBoolean(typedArrayObtainStyledAttributes.getResourceId(R.styleable.bubble_dialog_attributes_bubble_triangle_isRight, R.bool.workmanager_test_configuration));
            this.viewBinding.tvBubbleText.setText(text);
            this.viewBinding.ivBubbleTriangle.setRotation(f);
            if (z) {
                isUp();
            }
            if (z2) {
                isDown();
            }
            if (z4 && z3) {
                isRightAndLeft();
                return;
            }
            if (z4) {
                isRight();
            }
            if (z3) {
                isLeft();
            }
        }
    }

    public /* synthetic */ BubbleDialog(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
