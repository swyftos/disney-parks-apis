package K8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$style;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.B1;

/* JADX INFO: compiled from: FacilityExplanationItemView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e¢\u0006\u0004\b\b\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LK8/G;", "LK8/E;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleRes", "", "item", "(Landroid/content/Context;ILjava/lang/String;)V", "", "items", "(Landroid/content/Context;ILjava/util/List;)V", "Lt7/B1;", "a", "Lt7/B1;", "getBinding", "()Lt7/B1;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final B1 binding;

    public /* synthetic */ G(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final B1 getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, R$style.ExplanationItemView);
        C4448t.f(context, "context");
        ViewDataBinding viewDataBindingE = androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_facility_explanation_item, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (B1) viewDataBindingE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G(Context context, int i10, String str) {
        this(context, null, 0, 6, null);
        C4448t.f(context, "context");
        this.binding.f51939x.setText(context.getString(i10));
        LinearLayout itemLayout = this.binding.f51938w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, C4423q.o(str), 0, 4, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G(Context context, int i10, List<String> list) {
        this(context, null, 0, 6, null);
        C4448t.f(context, "context");
        this.binding.f51939x.setText(context.getString(i10));
        LinearLayout itemLayout = this.binding.f51938w;
        C4448t.e(itemLayout, "itemLayout");
        E.b(this, itemLayout, list, 0, 4, null);
    }
}
