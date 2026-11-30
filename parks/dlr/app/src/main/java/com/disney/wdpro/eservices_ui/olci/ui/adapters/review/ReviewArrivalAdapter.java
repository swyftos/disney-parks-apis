package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewResortArrivalBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0014\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J)\u0010\u0013\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0014\"\u0004\b\u0001\u0010\u00152\u0006\u0010\u0016\u001a\u0002H\u00142\u0006\u0010\u0017\u001a\u0002H\u0015H\u0016¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalAdapterListener;", BuildConfig.FLAVOR, "", "getKey", "()I", "setListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "ResortArrivalAdapterListener", "ResortArrivalViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReviewArrivalAdapter implements ReviewDelegateAdapter<ResortArrivalViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Nullable
    private ResortArrivalAdapterListener listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalAdapterListener;", "", "onEditArrivalTimeSelected", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ResortArrivalAdapterListener {
        void onEditArrivalTimeSelected();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewResortArrivalBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewResortArrivalBinding;)V", "", "hideEditButton", "()V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewResortArrivalBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewResortArrivalBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ResortArrivalViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewResortArrivalBinding binding;
        final /* synthetic */ ReviewArrivalAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResortArrivalViewHolder(@NotNull final ReviewArrivalAdapter reviewArrivalAdapter, ReviewResortArrivalBinding reviewResortArrivalBinding) {
            super(reviewResortArrivalBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewResortArrivalBinding, "binding");
            this.this$0 = reviewArrivalAdapter;
            this.binding = reviewResortArrivalBinding;
            reviewResortArrivalBinding.btnEditArrivalTime.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewArrivalAdapter.ResortArrivalViewHolder._init_$lambda$0(reviewArrivalAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ReviewArrivalAdapter reviewArrivalAdapter, View view) {
            ResortArrivalAdapterListener resortArrivalAdapterListener = reviewArrivalAdapter.listener;
            if (resortArrivalAdapterListener != null) {
                resortArrivalAdapterListener.onEditArrivalTimeSelected();
            }
        }

        @NotNull
        public final ReviewResortArrivalBinding getBinding() {
            return this.binding;
        }

        public final void hideEditButton() {
            this.binding.btnEditArrivalTime.setVisibility(8);
        }
    }

    @Inject
    public ReviewArrivalAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 2;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
    }

    public void setListener(@Nullable ResortArrivalAdapterListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public ResortArrivalViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewResortArrivalBinding reviewResortArrivalBindingInflate = ReviewResortArrivalBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewResortArrivalBindingInflate, "inflate(...)");
        return new ResortArrivalViewHolder(this, reviewResortArrivalBindingInflate);
    }
}
