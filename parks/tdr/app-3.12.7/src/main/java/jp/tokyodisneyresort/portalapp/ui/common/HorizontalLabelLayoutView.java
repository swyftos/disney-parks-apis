package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$styleable;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.Z;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.K;
import p311xa.f1;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: HorizontalLabelLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001b\u0010'\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u001b¨\u0006("}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/HorizontalLabelLayoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "Lza/G;", "onClick", "setLeftClickListener", "(LKa/a;)V", "setRightClickListener", "H", "()V", "Landroid/widget/ImageView;", "y", "Lza/k;", "getLeftIconView", "()Landroid/widget/ImageView;", "leftIconView", "Landroid/widget/TextView;", "z", "getLeftTextView", "()Landroid/widget/TextView;", "leftTextView", "Landroid/view/View;", "A", "getCenterBorder", "()Landroid/view/View;", "centerBorder", "B", "getRightIconView", "rightIconView", "C", "getRightTextView", "rightTextView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HorizontalLabelLayoutView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final k centerBorder;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final k rightIconView;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final k rightTextView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final k leftIconView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final k leftTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalLabelLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final View getCenterBorder() {
        return (View) this.centerBorder.getValue();
    }

    private final ImageView getLeftIconView() {
        return (ImageView) this.leftIconView.getValue();
    }

    private final TextView getLeftTextView() {
        return (TextView) this.leftTextView.getValue();
    }

    private final ImageView getRightIconView() {
        return (ImageView) this.rightIconView.getValue();
    }

    private final TextView getRightTextView() {
        return (TextView) this.rightTextView.getValue();
    }

    public final void H() {
        getRightIconView().setVisibility(8);
        getRightTextView().setVisibility(8);
        getCenterBorder().setVisibility(8);
    }

    public final void setLeftClickListener(a<G> onClick) {
        C4448t.f(onClick, "onClick");
        getLeftIconView().setOnClickListener(new Z(onClick));
        getLeftTextView().setOnClickListener(new Z(onClick));
    }

    public final void setRightClickListener(a<G> onClick) {
        C4448t.f(onClick, "onClick");
        getRightIconView().setOnClickListener(new Z(onClick));
        getRightTextView().setOnClickListener(new Z(onClick));
    }

    public /* synthetic */ HorizontalLabelLayoutView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalLabelLayoutView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.leftIconView = C4382l.e(this, R$id.image_left_icon);
        this.leftTextView = C4382l.e(this, R$id.text_left);
        this.centerBorder = C4382l.e(this, R$id.border);
        this.rightIconView = C4382l.e(this, R$id.image_right_icon);
        this.rightTextView = C4382l.e(this, R$id.text_right);
        View.inflate(context, R$layout.custom_horizontal_label, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.HorizontalLabelLayoutView);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.HorizontalLabelLayoutView_left_icon);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.HorizontalLabelLayoutView_left_text);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.HorizontalLabelLayoutView_right_icon);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.HorizontalLabelLayoutView_right_text);
        typedArrayObtainStyledAttributes.recycle();
        K.f(getLeftIconView(), drawable);
        f1.j(getLeftTextView(), text);
        K.f(getRightIconView(), drawable2);
        f1.j(getRightTextView(), text2);
    }
}
