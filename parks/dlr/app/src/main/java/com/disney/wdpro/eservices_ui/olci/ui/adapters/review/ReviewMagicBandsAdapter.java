package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewMagicBandsBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B\t\b\u0001¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u000f2\u0006\u0010\u0010\u001a\u0002H\u000e2\u0006\u0010\u0011\u001a\u0002H\u000fH\u0016¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$ReviewMagicBandsAdapterViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "<init>", "()V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$EditMagicBandsListener;", BuildConfig.FLAVOR, "", "getKey", "()I", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "setEditMagicBandsListener", "EditMagicBandsListener", "ReviewMagicBandsAdapterViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewMagicBandsAdapter implements ReviewDelegateAdapter<ReviewMagicBandsAdapterViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @Nullable
    private EditMagicBandsListener listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$EditMagicBandsListener;", "", "onEditMagicBandsTap", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EditMagicBandsListener {
        void onEditMagicBandsTap();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$ReviewMagicBandsAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewMagicBandsBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewMagicBandsBinding;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewMagicBandsBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewMagicBandsBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ReviewMagicBandsAdapterViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewMagicBandsBinding binding;
        final /* synthetic */ ReviewMagicBandsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewMagicBandsAdapterViewHolder(@NotNull final ReviewMagicBandsAdapter reviewMagicBandsAdapter, ReviewMagicBandsBinding reviewMagicBandsBinding) {
            super(reviewMagicBandsBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewMagicBandsBinding, "binding");
            this.this$0 = reviewMagicBandsAdapter;
            this.binding = reviewMagicBandsBinding;
            reviewMagicBandsBinding.btnEditMagicBandsOptOut.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewMagicBandsAdapter.ReviewMagicBandsAdapterViewHolder._init_$lambda$0(reviewMagicBandsAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ReviewMagicBandsAdapter reviewMagicBandsAdapter, View view) {
            EditMagicBandsListener editMagicBandsListener;
            if (reviewMagicBandsAdapter.listener == null || (editMagicBandsListener = reviewMagicBandsAdapter.listener) == null) {
                return;
            }
            editMagicBandsListener.onEditMagicBandsTap();
        }

        @NotNull
        public final ReviewMagicBandsBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public ReviewMagicBandsAdapter() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 8;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
    }

    public final void setEditMagicBandsListener(@Nullable EditMagicBandsListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public ReviewMagicBandsAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewMagicBandsBinding reviewMagicBandsBindingInflate = ReviewMagicBandsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewMagicBandsBindingInflate, "inflate(...)");
        return new ReviewMagicBandsAdapterViewHolder(this, reviewMagicBandsBindingInflate);
    }
}
