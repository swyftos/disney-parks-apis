package apptentive.com.android.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewHolderFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0014\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/ui/LayoutViewHolderFactory;", "Lapptentive/com/android/ui/ViewHolderFactory;", "layoutId", "", "viewHolderCreator", "Lkotlin/Function1;", "Landroid/view/View;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "(ILkotlin/jvm/functions/Function1;)V", "createItemView", "parent", "Landroid/view/ViewGroup;", "createViewHolder", "itemView", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LayoutViewHolderFactory implements ViewHolderFactory {
    private final int layoutId;
    private final Function1<View, ApptentiveViewHolder<?>> viewHolderCreator;

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutViewHolderFactory(int i, Function1<? super View, ? extends ApptentiveViewHolder<?>> function1) {
        Intrinsics.checkNotNullParameter(function1, "viewHolderCreator");
        this.layoutId = i;
        this.viewHolderCreator = function1;
    }

    @Override // apptentive.com.android.ui.ViewHolderFactory
    public View createItemView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.layoutId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…(layoutId, parent, false)");
        return viewInflate;
    }

    @Override // apptentive.com.android.ui.ViewHolderFactory
    public ApptentiveViewHolder<?> createViewHolder(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (ApptentiveViewHolder) this.viewHolderCreator.invoke(itemView);
    }
}
