package apptentive.com.android.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/ui/k;", "Lapptentive/com/android/ui/p;", "", "layoutId", "Lkotlin/Function1;", "Landroid/view/View;", "Lapptentive/com/android/ui/g;", "viewHolderCreator", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "createItemView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "itemView", "createViewHolder", "(Landroid/view/View;)Lapptentive/com/android/ui/g;", "a", "I", "b", "Lkotlin/jvm/functions/Function1;", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class k implements p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int layoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function1<View, g<?>> viewHolderCreator;

    /* JADX WARN: Multi-variable type inference failed */
    public k(int i, @NotNull Function1<? super View, ? extends g<?>> function1) {
        Intrinsics.checkNotNullParameter(function1, "viewHolderCreator");
        this.layoutId = i;
        this.viewHolderCreator = function1;
    }

    @Override // apptentive.com.android.ui.p
    @NotNull
    public View createItemView(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.layoutId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…(layoutId, parent, false)");
        return viewInflate;
    }

    @Override // apptentive.com.android.ui.p
    @NotNull
    public g<?> createViewHolder(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (g) this.viewHolderCreator.invoke(itemView);
    }
}
