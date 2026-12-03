package L8;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: L8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000bJ!\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LL8/a;", "Landroidx/databinding/ViewDataBinding;", "T", "Landroidx/recyclerview/widget/RecyclerView$F;", "binding", "<init>", "(Landroidx/databinding/ViewDataBinding;)V", "Landroid/view/ViewGroup;", "parent", "", "layout", "(Landroid/view/ViewGroup;I)V", "Lkotlin/Function1;", "Lza/G;", "block", "e", "(LKa/l;)V", "a", "Landroidx/databinding/ViewDataBinding;", "f", "()Landroidx/databinding/ViewDataBinding;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0360a<T extends ViewDataBinding> extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final T binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0360a(T binding) {
        super(binding.o());
        C1346t.f(binding, "binding");
        this.binding = binding;
    }

    public final void e(Ka.l<? super T, p079za.G> block) {
        C1346t.f(block, "block");
        block.invoke((T) this.binding);
        this.binding.k();
    }

    public final T f() {
        return this.binding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC0360a(ViewGroup parent, int i) {
        C1346t.f(parent, "parent");
        ViewDataBinding viewDataBindingE = androidx.databinding.f.e(LayoutInflater.from(parent.getContext()), i, parent, false);
        C1346t.e(viewDataBindingE, "inflate(...)");
        this(viewDataBindingE);
    }
}
