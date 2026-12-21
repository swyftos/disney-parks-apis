package jp.tokyodisneyresort.portalapp.ui.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.R$styleable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.D3;
import p311xa.f1;

/* JADX INFO: compiled from: OperationTimeLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\fJ5\u0010\u001d\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0003\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OperationTimeLayoutView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "b", "()V", "", "modifier", "setModifierText", "(Ljava/lang/String;)V", "color", "setTextColor", "(I)V", "a", "getBaseline", "()I", "c", "fromTime", "toTime", "", "isSunset", "textColor", "d", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "Lt7/D3;", "Lt7/D3;", "getBinding", "()Lt7/D3;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperationTimeLayoutView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final D3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationTimeLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final void a() {
        TextView textView = this.binding.f52006w;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        this.binding.f52007x.setTypeface(typeface);
        this.binding.f52008y.setTypeface(typeface);
    }

    private final void b() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.facility_operation_time_leading_zero_width);
        TextView textView = this.binding.f52006w;
        textView.setWidth(dimensionPixelSize);
        textView.setGravity(8388629);
        TextView textView2 = this.binding.f52008y;
        textView2.setWidth(dimensionPixelSize);
        textView2.setGravity(8388627);
    }

    private final void setModifierText(String modifier) {
        this.binding.f52007x.setText(modifier);
    }

    private final void setTextColor(int color) {
        TextView fromTimeText = this.binding.f52006w;
        C4448t.e(fromTimeText, "fromTimeText");
        f1.d(fromTimeText, color);
        TextView modifierText = this.binding.f52007x;
        C4448t.e(modifierText, "modifierText");
        f1.d(modifierText, color);
        TextView toTimeText = this.binding.f52008y;
        C4448t.e(toTimeText, "toTimeText");
        f1.d(toTimeText, color);
    }

    public final void c() {
        this.binding.f52006w.setGravity(17);
        TextView modifierText = this.binding.f52007x;
        C4448t.e(modifierText, "modifierText");
        modifierText.setVisibility(8);
        TextView toTimeText = this.binding.f52008y;
        C4448t.e(toTimeText, "toTimeText");
        toTimeText.setVisibility(8);
    }

    public final void d(String fromTime, String toTime, boolean isSunset, int textColor) {
        TextView fromTimeText = this.binding.f52006w;
        C4448t.e(fromTimeText, "fromTimeText");
        f1.j(fromTimeText, fromTime);
        TextView textView = this.binding.f52008y;
        C4448t.c(textView);
        f1.j(textView, toTime);
        if (isSunset) {
            f1.c(textView, R$style.OperationTimeSunset);
        }
        setTextColor(textColor);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        return this.binding.f52006w.getBaseline();
    }

    public final D3 getBinding() {
        return this.binding;
    }

    public /* synthetic */ OperationTimeLayoutView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationTimeLayoutView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        ViewDataBinding viewDataBindingE = f.e(LayoutInflater.from(context), R$layout.custom_time_layout, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (D3) viewDataBindingE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OperationTimeLayoutView);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.OperationTimeLayoutView_modifier);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.OperationTimeLayoutView_leading_zero, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.OperationTimeLayoutView_bold, false);
        if (z10) {
            b();
        }
        setModifierText(text.toString());
        if (z11) {
            a();
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
