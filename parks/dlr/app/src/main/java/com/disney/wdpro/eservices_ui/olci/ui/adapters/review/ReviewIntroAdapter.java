package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewIntroBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\t\b\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J)\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u00102\u0006\u0010\u0011\u001a\u0002H\u000f2\u0006\u0010\u0012\u001a\u0002H\u0010H\u0016¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewIntroAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewIntroAdapter$IntroViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "<init>", "()V", BuildConfig.FLAVOR, "", "getKey", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "IntroViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewIntroAdapter implements ReviewDelegateAdapter<IntroViewHolder, ReviewViewModel> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewIntroAdapter$IntroViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewIntroBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewIntroAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewIntroBinding;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewIntroBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewIntroBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class IntroViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewIntroBinding binding;
        final /* synthetic */ ReviewIntroAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntroViewHolder(@NotNull ReviewIntroAdapter reviewIntroAdapter, ReviewIntroBinding reviewIntroBinding) {
            super(reviewIntroBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewIntroBinding, "binding");
            this.this$0 = reviewIntroAdapter;
            this.binding = reviewIntroBinding;
        }

        @NotNull
        public final ReviewIntroBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public ReviewIntroAdapter() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewIntroAdapter.IntroViewHolder");
        TextView textView = ((IntroViewHolder) holder).getBinding().txtReviewIntro;
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel");
        textView.setText(((ReviewViewModel) item).getReviewIntro());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public IntroViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewIntroBinding reviewIntroBindingInflate = ReviewIntroBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewIntroBindingInflate, "inflate(...)");
        return new IntroViewHolder(this, reviewIntroBindingInflate);
    }
}
