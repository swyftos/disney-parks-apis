package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewRoomNotificationsBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.ExpandedCollapsedAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.views.NorgieBodyTextView;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.widget.ExpandableView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001b\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J)\u0010\u0013\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u00162\u0006\u0010\u0017\u001a\u0002H\u00152\u0006\u0010\u0018\u001a\u0002H\u0016H\u0016¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$RoomNotificationsViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$NotificationsListener;", "expandedCollapsedAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/ExpandedCollapsedAccessibilityDelegate;", "key", "", "getKey", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "setNotificationsListener", "NotificationsListener", "RoomNotificationsViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewNotificationsAdapter implements ReviewDelegateAdapter<RoomNotificationsViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate;

    @Nullable
    private NotificationsListener listener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$NotificationsListener;", "", "onEditNotificationsTap", "", "onPrivacyPolicyTap", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NotificationsListener {
        void onEditNotificationsTap();

        void onPrivacyPolicyTap();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$RoomNotificationsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomNotificationsBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomNotificationsBinding;)V", "", "notificationsTermsAndConditions", "", "setNotificationsTermsAndConditions", "(Ljava/lang/CharSequence;)V", "title", "setNotificationsTitle", ResortConfigurationModel.MB_DESC_KEY, "setNotificationsDescription", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomNotificationsBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewRoomNotificationsBinding;", "Landroid/widget/TextView;", "contentView", "Landroid/widget/TextView;", "getContentView", "()Landroid/widget/TextView;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RoomNotificationsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewRoomNotificationsBinding binding;

        @NotNull
        private final TextView contentView;
        final /* synthetic */ ReviewNotificationsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoomNotificationsViewHolder(@NotNull final ReviewNotificationsAdapter reviewNotificationsAdapter, ReviewRoomNotificationsBinding reviewRoomNotificationsBinding) {
            super(reviewRoomNotificationsBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewRoomNotificationsBinding, "binding");
            this.this$0 = reviewNotificationsAdapter;
            this.binding = reviewRoomNotificationsBinding;
            AppCompatTextView norgieBodyTextView = new NorgieBodyTextView(((RecyclerView.g0) this).itemView.getContext());
            this.contentView = norgieBodyTextView;
            norgieBodyTextView.setId(R.id.txt_notification_details);
            reviewRoomNotificationsBinding.rrnBtnEditNotifications.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewNotificationsAdapter.RoomNotificationsViewHolder._init_$lambda$0(reviewNotificationsAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ReviewNotificationsAdapter reviewNotificationsAdapter, View view) {
            NotificationsListener notificationsListener;
            if (reviewNotificationsAdapter.listener == null || (notificationsListener = reviewNotificationsAdapter.listener) == null) {
                return;
            }
            notificationsListener.onEditNotificationsTap();
        }

        @NotNull
        public final ReviewRoomNotificationsBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final TextView getContentView() {
            return this.contentView;
        }

        public final void setNotificationsDescription(@Nullable CharSequence description) {
            TextView textView = this.binding.rrnTxtRoomNotificationsIntro;
            textView.setText(description);
            textView.setContentDescription(description);
        }

        public final void setNotificationsTermsAndConditions(@Nullable CharSequence notificationsTermsAndConditions) {
            TextView textView = this.contentView;
            textView.setText(notificationsTermsAndConditions);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            this.binding.rrnFooter.rnfRoomNotificationExpandable.g();
        }

        public final void setNotificationsTitle(@Nullable CharSequence title) {
            TextView textView = this.binding.rrnTxtRoomNotificationsTitle;
            textView.setText(title);
            textView.setContentDescription("");
            this.binding.rrnBtnEditNotifications.setContentDescription("");
        }
    }

    @Inject
    public ReviewNotificationsAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.expandedCollapsedAccessibilityDelegate = new ExpandedCollapsedAccessibilityDelegate(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1$1$0(ReviewNotificationsAdapter reviewNotificationsAdapter, ExpandableView expandableView, boolean z) {
        reviewNotificationsAdapter.expandedCollapsedAccessibilityDelegate.setExpanded(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1$2$0(ReviewNotificationsAdapter reviewNotificationsAdapter, View view) {
        NotificationsListener notificationsListener = reviewNotificationsAdapter.listener;
        if (notificationsListener == null || notificationsListener == null) {
            return;
        }
        notificationsListener.onPrivacyPolicyTap();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel");
        ReviewViewModel reviewViewModel = (ReviewViewModel) item;
        ResortCommunicationSection resortCommunicationSection = reviewViewModel.getResortCommunicationSection();
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewNotificationsAdapter.RoomNotificationsViewHolder");
        RoomNotificationsViewHolder roomNotificationsViewHolder = (RoomNotificationsViewHolder) holder;
        roomNotificationsViewHolder.setNotificationsTermsAndConditions(reviewViewModel.getNotificationsTermsConditions());
        roomNotificationsViewHolder.setNotificationsTitle(reviewViewModel.getNotificationsTitle());
        roomNotificationsViewHolder.setNotificationsDescription(reviewViewModel.getNotificationsDescription());
        this.expandedCollapsedAccessibilityDelegate.setTitleTv(resortCommunicationSection != null ? resortCommunicationSection.getAdditionalInformation() : null);
        ReviewRoomNotificationsBinding binding = roomNotificationsViewHolder.getBinding();
        OlciViewModel olciViewModel = (OlciViewModel) item;
        String emailNotification = olciViewModel.getEmailNotification();
        if (emailNotification == null || emailNotification.length() == 0) {
            binding.rrnTxtEmailNotifDesc.setVisibility(8);
            binding.rrnTxtEmailNotifLabel.setText(resortCommunicationSection != null ? resortCommunicationSection.getReviewNoEmailTitle() : null);
        } else {
            binding.rrnTxtEmailNotifLabel.setText(resortCommunicationSection != null ? resortCommunicationSection.getReviewEmailTitle() : null);
            binding.rrnTxtEmailNotifDesc.setText(olciViewModel.getEmailNotification());
        }
        String mobileNotification = olciViewModel.getMobileNotification();
        if (mobileNotification == null || mobileNotification.length() == 0) {
            binding.rrnTxtMobileNotifDesc.setVisibility(8);
            binding.rrnTxtMobileNotifLabel.setText(resortCommunicationSection != null ? resortCommunicationSection.getReviewNoPhoneTitle() : null);
        } else {
            binding.rrnTxtMobileNotifLabel.setText(resortCommunicationSection != null ? resortCommunicationSection.getReviewPhoneTitle() : null);
            binding.rrnTxtMobileNotifDesc.setText(olciViewModel.getMobileNotification());
        }
        ExpandableView expandableView = roomNotificationsViewHolder.getBinding().rrnFooter.rnfRoomNotificationExpandable;
        expandableView.p(resortCommunicationSection != null ? resortCommunicationSection.getAdditionalInformation() : null, R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(expandableView.getContext(), R.color.disney_blue), roomNotificationsViewHolder.getContentView(), this.expandedCollapsedAccessibilityDelegate);
        expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.c
            public final void a(ExpandableView expandableView2, boolean z) {
                ReviewNotificationsAdapter.onBindViewHolder$lambda$1$1$0(this.a, expandableView2, z);
            }
        });
        TextView textView = roomNotificationsViewHolder.getBinding().rrnFooter.rnfTxtPrivacyPolicy;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewNotificationsAdapter.onBindViewHolder$lambda$1$2$0(this.a, view);
            }
        });
        textView.setText(resortCommunicationSection != null ? resortCommunicationSection.getPrivacyPolicy() : null);
        textView.setContentDescription("");
    }

    public final void setNotificationsListener(@Nullable NotificationsListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public RoomNotificationsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewRoomNotificationsBinding reviewRoomNotificationsBindingInflate = ReviewRoomNotificationsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewRoomNotificationsBindingInflate, "inflate(...)");
        return new RoomNotificationsViewHolder(this, reviewRoomNotificationsBindingInflate);
    }
}
