package com.disney.wdpro.qr_core.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import c50.n;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 )2\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\"\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/qr_core/ui/ExpandableTextView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "j", "()V", "h", "g", "", "expandLabel", "expandableContent", "k", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function1;", "", "action", "setExpandCallback", "(Lkotlin/jvm/functions/Function1;)V", "expanded", "setState", "(Z)V", "Landroid/widget/TextView;", "expandIcon", "Landroid/widget/TextView;", "expandText", "expandableText", "expandCallback", "Lkotlin/jvm/functions/Function1;", "Z", "expandAnimation", "I", "collapseAnimation", "Companion", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpandableTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandableTextView.kt\ncom/disney/wdpro/qr_core/ui/ExpandableTextView\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n228#2:161\n228#2:163\n228#2:165\n1#3:162\n1#3:164\n1#3:166\n*S KotlinDebug\n*F\n+ 1 ExpandableTextView.kt\ncom/disney/wdpro/qr_core/ui/ExpandableTextView\n*L\n46#1:161\n63#1:163\n67#1:165\n46#1:162\n63#1:164\n67#1:166\n*E\n"})
public final class ExpandableTextView extends LinearLayout {
    private static final int ICON_LEFT = 0;
    private static final int ICON_RIGHT = 1;
    private int collapseAnimation;
    private int expandAnimation;

    @Nullable
    private Function1<? super Boolean, Unit> expandCallback;

    @NotNull
    private TextView expandIcon;

    @NotNull
    private TextView expandText;

    @NotNull
    private TextView expandableText;
    private boolean expanded;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/qr_core/ui/ExpandableTextView$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Function1 function1 = ExpandableTextView.this.expandCallback;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(ExpandableTextView.this.expanded));
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(ExpandableTextView expandableTextView, View view) {
        expandableTextView.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ExpandableTextView expandableTextView, View view) {
        expandableTextView.j();
    }

    private final void g() {
        this.expanded = false;
        this.expandableText.setVisibility(8);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), this.collapseAnimation);
        animationLoadAnimation.setFillAfter(true);
        this.expandIcon.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new b());
    }

    private final void h() {
        this.expanded = true;
        this.expandableText.setVisibility(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), this.expandAnimation);
        animationLoadAnimation.setFillAfter(true);
        this.expandIcon.startAnimation(animationLoadAnimation);
    }

    private final void i(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, n.TextAppearance);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(n.TextAppearance_android_textColor, PhotoPassExtensionsUtils.QR_DEFAULT_FILLED_COLOR);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, n.ExpandableTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        this.expandText.setText(typedArrayObtainStyledAttributes2.getString(n.ExpandableTextView_expandText));
        this.expandableText.setText(typedArrayObtainStyledAttributes2.getString(n.ExpandableTextView_expandableText));
        this.expandText.setContentDescription(typedArrayObtainStyledAttributes2.getString(n.ExpandableTextView_expandAccessibilityText));
        this.expandableText.setContentDescription(typedArrayObtainStyledAttributes2.getString(n.ExpandableTextView_expandableAccessibilityText));
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes2.peekValue(n.ExpandableTextView_expandTextStyle);
        if (typedValuePeekValue != null) {
            this.expandText.setTextAppearance(typedValuePeekValue.resourceId);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes2.peekValue(n.ExpandableTextView_expandableTextStyle);
        if (typedValuePeekValue2 != null) {
            this.expandableText.setTextAppearance(typedValuePeekValue2.resourceId);
        }
        TypedValue typedValuePeekValue3 = typedArrayObtainStyledAttributes2.peekValue(n.ExpandableTextView_expandTextColor);
        int color2 = typedValuePeekValue3 != null ? getResources().getColor(typedValuePeekValue3.resourceId, null) : color;
        this.expandIcon.setTextColor(color2);
        this.expandText.setTextColor(color2);
        TextView textView = this.expandableText;
        TypedValue typedValuePeekValue4 = typedArrayObtainStyledAttributes2.peekValue(n.ExpandableTextView_expandableTextColor);
        if (typedValuePeekValue4 != null) {
            color = Integer.valueOf(getResources().getColor(typedValuePeekValue4.resourceId, null)).intValue();
        }
        textView.setTextColor(color);
        TypedValue typedValuePeekValue5 = typedArrayObtainStyledAttributes2.peekValue(n.ExpandableTextView_expandableTextMarginTop);
        if (typedValuePeekValue5 != null) {
            ViewGroup.LayoutParams layoutParams = this.expandableText.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(typedValuePeekValue5.resourceId);
            Unit unit = Unit.INSTANCE;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    private final void j() {
        if (this.expanded) {
            g();
        } else {
            h();
        }
    }

    public final void k(@NotNull String expandLabel, @NotNull String expandableContent) {
        Intrinsics.checkNotNullParameter(expandLabel, "expandLabel");
        Intrinsics.checkNotNullParameter(expandableContent, "expandableContent");
        this.expandText.setText(expandLabel);
        this.expandableText.setText(expandableContent);
    }

    public final void setExpandCallback(@NotNull Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.expandCallback = action;
    }

    public final void setState(boolean expanded) {
        this.expanded = expanded;
        j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.expandAnimation = c50.f.left_expand_textview;
        this.collapseAnimation = c50.f.left_collapse_textview;
        e50.c cVarC = e50.c.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        TextView textView = cVarC.expandIconLeft;
        Intrinsics.checkNotNullExpressionValue(textView, "expandIconLeft");
        this.expandIcon = textView;
        TextView textView2 = cVarC.expandText;
        Intrinsics.checkNotNullExpressionValue(textView2, "expandText");
        this.expandText = textView2;
        TextView textView3 = cVarC.expandableText;
        Intrinsics.checkNotNullExpressionValue(textView3, "expandableText");
        this.expandableText = textView3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.ExpandableTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getInt(n.ExpandableTextView_expandIcon, 0) == 1) {
            this.expandIcon.setVisibility(8);
            TextView textView4 = cVarC.expandIconRight;
            Intrinsics.checkNotNullExpressionValue(textView4, "expandIconRight");
            this.expandIcon = textView4;
            textView4.setVisibility(0);
            this.expandAnimation = c50.f.right_expand_textview;
            this.collapseAnimation = c50.f.right_collapse_textview;
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        i(context, attributeSet);
        this.expandIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpandableTextView.c(this.a, view);
            }
        });
        this.expandText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpandableTextView.d(this.a, view);
            }
        });
    }

    public /* synthetic */ ExpandableTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
