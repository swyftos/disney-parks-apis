package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewRoomLocationRequestBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0014\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J)\u0010\u0013\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0014\"\u0004\b\u0001\u0010\u00152\u0006\u0010\u0016\u001a\u0002H\u00142\u0006\u0010\u0017\u001a\u0002H\u0015H\u0016¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RoomLocationRequestHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RequestsListener;", BuildConfig.FLAVOR, "", "getKey", "()I", "setRequestsListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "RequestsListener", "RoomLocationRequestHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewRequestsAdapter implements ReviewDelegateAdapter<RoomLocationRequestHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Nullable
    private RequestsListener listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RequestsListener;", "", "onEditRequestSelected", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RequestsListener {
        void onEditRequestSelected();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RoomLocationRequestHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomLocationRequestBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomLocationRequestBinding;)V", "", "hideRequestTwo", "()V", "hideRequestOne", "", "visible", "setRoomReadyOverLocationVisibility", "(Z)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomLocationRequestBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomLocationRequestBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RoomLocationRequestHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewRoomLocationRequestBinding binding;
        final /* synthetic */ ReviewRequestsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoomLocationRequestHolder(@NotNull final ReviewRequestsAdapter reviewRequestsAdapter, ReviewRoomLocationRequestBinding reviewRoomLocationRequestBinding) {
            super(reviewRoomLocationRequestBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewRoomLocationRequestBinding, "binding");
            this.this$0 = reviewRequestsAdapter;
            this.binding = reviewRoomLocationRequestBinding;
            reviewRoomLocationRequestBinding.btnEditRoomLocation.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewRequestsAdapter.RoomLocationRequestHolder._init_$lambda$0(reviewRequestsAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ReviewRequestsAdapter reviewRequestsAdapter, View view) {
            RequestsListener requestsListener = reviewRequestsAdapter.listener;
            if (requestsListener != null) {
                requestsListener.onEditRequestSelected();
            }
        }

        @NotNull
        public final ReviewRoomLocationRequestBinding getBinding() {
            return this.binding;
        }

        public final void hideRequestOne() {
            this.binding.txtRoomLocationRequestOne.setVisibility(8);
        }

        public final void hideRequestTwo() {
            this.binding.txtRoomLocationRequestTwo.setVisibility(8);
        }

        public final void setRoomReadyOverLocationVisibility(boolean visible) {
            this.binding.txtRoomReadyOverLocation.setVisibility(visible ? 0 : 8);
        }
    }

    @Inject
    public ReviewRequestsAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel");
        ReviewViewModel reviewViewModel = (ReviewViewModel) item;
        RoomRequestSection roomRequestSection = reviewViewModel.getRoomRequestSection();
        if (roomRequestSection != null) {
            roomRequestSection.getDescription();
        }
        String firstRequest = reviewViewModel.getFirstRequest();
        String secondRequest = reviewViewModel.getSecondRequest();
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewRequestsAdapter.RoomLocationRequestHolder");
        RoomLocationRequestHolder roomLocationRequestHolder = (RoomLocationRequestHolder) holder;
        ReviewRoomLocationRequestBinding binding = roomLocationRequestHolder.getBinding();
        if ((firstRequest == null || firstRequest.length() == 0) && (secondRequest == null || secondRequest.length() == 0)) {
            roomLocationRequestHolder.hideRequestTwo();
            if (reviewViewModel.getIsRoomReadyOverLocation()) {
                roomLocationRequestHolder.hideRequestOne();
            } else {
                binding.txtRoomLocationRequestOne.setText("");
            }
        } else if (firstRequest == null || firstRequest.length() == 0 || secondRequest == null || secondRequest.length() == 0) {
            roomLocationRequestHolder.hideRequestTwo();
            binding.txtRoomLocationRequestOne.setText("");
        } else {
            binding.txtRoomLocationRequestOne.setText("");
            binding.txtRoomLocationRequestTwo.setText("");
        }
        binding.txtRoomReadyOverLocation.setText("");
        roomLocationRequestHolder.setRoomReadyOverLocationVisibility(reviewViewModel.getIsRoomReadyOverLocation());
        binding.roomLocationRequestTitle.setText(roomRequestSection != null ? roomRequestSection.getTitle() : null);
        binding.roomLocationRequestTitle.setContentDescription(roomRequestSection != null ? roomRequestSection.getTitleAccessibility() : null);
        binding.btnEditRoomLocation.setContentDescription("");
    }

    public final void setRequestsListener(@Nullable RequestsListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public RoomLocationRequestHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewRoomLocationRequestBinding reviewRoomLocationRequestBindingInflate = ReviewRoomLocationRequestBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewRoomLocationRequestBindingInflate, "inflate(...)");
        return new RoomLocationRequestHolder(this, reviewRoomLocationRequestBindingInflate);
    }
}
