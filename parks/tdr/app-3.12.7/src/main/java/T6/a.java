package T6;

import R6.n;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.F;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: AbstractItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\fH&¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LT6/a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "VH", "LT6/b;", "LR6/n;", "", "<init>", "()V", "Landroid/content/Context;", "ctx", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "k", "(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "i", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$F;", "v", "m", "(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$F;", "", "l", "()I", "layoutRes", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class a<VH extends RecyclerView.F> extends b<VH> implements n<VH> {
    @Override // R6.n
    public VH i(ViewGroup parent) {
        C4448t.f(parent, "parent");
        Context context = parent.getContext();
        C4448t.e(context, "parent.context");
        return (VH) m(k(context, parent));
    }

    public View k(Context ctx, ViewGroup parent) {
        C4448t.f(ctx, "ctx");
        View viewInflate = LayoutInflater.from(ctx).inflate(l(), parent, false);
        C4448t.e(viewInflate, "LayoutInflater.from(ctx)…layoutRes, parent, false)");
        return viewInflate;
    }

    public abstract int l();

    public abstract VH m(View v10);
}
