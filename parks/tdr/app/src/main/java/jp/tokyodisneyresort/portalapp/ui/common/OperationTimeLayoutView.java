package jp.tokyodisneyresort.portalapp.ui.common;

import U7.d1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.F3;

/* JADX INFO: compiled from: OperationTimeLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\fJ5\u0010\u001d\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0003\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OperationTimeLayoutView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "b", "()V", "", "modifier", "setModifierText", "(Ljava/lang/String;)V", "color", "setTextColor", "(I)V", "a", "getBaseline", "()I", "c", "fromTime", "toTime", "", "isSunset", "textColor", "d", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "Lx7/F3;", "Lx7/F3;", "getBinding", "()Lx7/F3;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OperationTimeLayoutView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final F3 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationTimeLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    private final void a() {
        TextView textView = this.binding.w;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        this.binding.x.setTypeface(typeface);
        this.binding.y.setTypeface(typeface);
    }

    private final void b() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.facility_operation_time_leading_zero_width);
        TextView textView = this.binding.w;
        textView.setWidth(dimensionPixelSize);
        textView.setGravity(8388629);
        TextView textView2 = this.binding.y;
        textView2.setWidth(dimensionPixelSize);
        textView2.setGravity(8388627);
    }

    private final void setModifierText(String modifier) {
        this.binding.x.setText(modifier);
    }

    private final void setTextColor(int color) {
        TextView fromTimeText = this.binding.w;
        C1346t.e(fromTimeText, "fromTimeText");
        d1.d(fromTimeText, color);
        TextView modifierText = this.binding.x;
        C1346t.e(modifierText, "modifierText");
        d1.d(modifierText, color);
        TextView toTimeText = this.binding.y;
        C1346t.e(toTimeText, "toTimeText");
        d1.d(toTimeText, color);
    }

    public final void c() {
        this.binding.w.setGravity(17);
        TextView modifierText = this.binding.x;
        C1346t.e(modifierText, "modifierText");
        modifierText.setVisibility(8);
        TextView toTimeText = this.binding.y;
        C1346t.e(toTimeText, "toTimeText");
        toTimeText.setVisibility(8);
    }

    public final void d(String fromTime, String toTime, boolean isSunset, int textColor) {
        TextView fromTimeText = this.binding.w;
        C1346t.e(fromTimeText, "fromTimeText");
        d1.j(fromTimeText, fromTime);
        TextView textView = this.binding.y;
        C1346t.c(textView);
        d1.j(textView, toTime);
        if (isSunset) {
            d1.c(textView, R.style.OperationTimeSunset);
        }
        setTextColor(textColor);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        return this.binding.w.getBaseline();
    }

    public final F3 getBinding() {
        return this.binding;
    }

    public /* synthetic */ OperationTimeLayoutView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationTimeLayoutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        F3 f3E = f.e(LayoutInflater.from(context), R.layout.custom_time_layout, this, true);
        C1346t.e(f3E, "inflate(...)");
        this.binding = f3E;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OperationTimeLayoutView);
        C1346t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.OperationTimeLayoutView_modifier);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.OperationTimeLayoutView_leading_zero, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.OperationTimeLayoutView_bold, false);
        if (z) {
            b();
        }
        setModifierText(text.toString());
        if (z2) {
            a();
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
