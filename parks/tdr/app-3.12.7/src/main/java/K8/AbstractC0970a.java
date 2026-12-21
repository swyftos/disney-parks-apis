package K8;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: K8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000bJ!\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LK8/a;", "Landroidx/databinding/ViewDataBinding;", "T", "Landroidx/recyclerview/widget/RecyclerView$F;", "binding", "<init>", "(Landroidx/databinding/ViewDataBinding;)V", "Landroid/view/ViewGroup;", "parent", "", "layout", "(Landroid/view/ViewGroup;I)V", "Lkotlin/Function1;", "Lza/G;", "block", "e", "(LKa/l;)V", "a", "Landroidx/databinding/ViewDataBinding;", "f", "()Landroidx/databinding/ViewDataBinding;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0970a<T extends ViewDataBinding> extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0970a(T binding) {
        super(binding.o());
        C4448t.f(binding, "binding");
        this.binding = binding;
    }

    public final void e(Ka.l<? super T, p337za.G> block) {
        C4448t.f(block, "block");
        block.invoke(this.binding);
        this.binding.k();
    }

    public final T f() {
        return this.binding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC0970a(ViewGroup parent, int i10) {
        C4448t.f(parent, "parent");
        ViewDataBinding viewDataBindingE = androidx.databinding.f.e(LayoutInflater.from(parent.getContext()), i10, parent, false);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this(viewDataBindingE);
    }
}
