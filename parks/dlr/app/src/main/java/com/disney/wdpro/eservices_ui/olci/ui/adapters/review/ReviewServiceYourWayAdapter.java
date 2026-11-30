package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ServiceYourWayConditionsDescriptionSectionBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.ServiceYourWayReviewSectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import com.disney.wdpro.support.widget.ExpandableView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001a\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u00102\u0006\u0010\u0013\u001a\u0002H\u0011H\u0016¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$AddReviewServiceYourWayViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$ReviewServiceYourWayListener;", BuildConfig.FLAVOR, "", "getKey", "()I", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "setListener", "listenerReview", "ReviewServiceYourWayListener", "AddReviewServiceYourWayViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReviewServiceYourWayAdapter implements ReviewDelegateAdapter<AddReviewServiceYourWayViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Nullable
    private ReviewServiceYourWayListener listener;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$AddReviewServiceYourWayViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayReviewSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayReviewSectionBinding;)V", "Landroid/widget/TextView;", "sywHeader", "Landroid/widget/TextView;", "getSywHeader", "()Landroid/widget/TextView;", "sywEdit", "getSywEdit", "txtSelectedServices", "getTxtSelectedServices", "txtSelectedServicesDescription", "getTxtSelectedServicesDescription", "Lcom/disney/wdpro/support/widget/ExpandableView;", "additionalDetailsHeader", "Lcom/disney/wdpro/support/widget/ExpandableView;", "getAdditionalDetailsHeader", "()Lcom/disney/wdpro/support/widget/ExpandableView;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "additionalDetailsView", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "getAdditionalDetailsView", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "setAdditionalDetailsView", "(Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AddReviewServiceYourWayViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ExpandableView additionalDetailsHeader;
        public ServiceYourWayConditionsDescriptionSectionBinding additionalDetailsView;

        @NotNull
        private final TextView sywEdit;

        @NotNull
        private final TextView sywHeader;
        final /* synthetic */ ReviewServiceYourWayAdapter this$0;

        @NotNull
        private final TextView txtSelectedServices;

        @NotNull
        private final TextView txtSelectedServicesDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddReviewServiceYourWayViewHolder(@NotNull final ReviewServiceYourWayAdapter reviewServiceYourWayAdapter, ServiceYourWayReviewSectionBinding serviceYourWayReviewSectionBinding) {
            super(serviceYourWayReviewSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(serviceYourWayReviewSectionBinding, "binding");
            this.this$0 = reviewServiceYourWayAdapter;
            TextView textView = serviceYourWayReviewSectionBinding.txtServiceYourWayHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "txtServiceYourWayHeader");
            this.sywHeader = textView;
            Button button = serviceYourWayReviewSectionBinding.btnEditServiceYourWay;
            Intrinsics.checkNotNullExpressionValue(button, "btnEditServiceYourWay");
            this.sywEdit = button;
            TextView textView2 = serviceYourWayReviewSectionBinding.txtSelectedServiceTitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "txtSelectedServiceTitle");
            this.txtSelectedServices = textView2;
            TextView textView3 = serviceYourWayReviewSectionBinding.txtSelectedServiceDescription;
            Intrinsics.checkNotNullExpressionValue(textView3, "txtSelectedServiceDescription");
            this.txtSelectedServicesDescription = textView3;
            ExpandableView expandableView = serviceYourWayReviewSectionBinding.additionalDetailsHeader;
            Intrinsics.checkNotNullExpressionValue(expandableView, "additionalDetailsHeader");
            this.additionalDetailsHeader = expandableView;
            Context context = serviceYourWayReviewSectionBinding.getRoot().getContext();
            if (context != null) {
                ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBindingInflate = ServiceYourWayConditionsDescriptionSectionBinding.inflate(LayoutInflater.from(context), serviceYourWayReviewSectionBinding.getRoot(), false);
                Intrinsics.checkNotNullExpressionValue(serviceYourWayConditionsDescriptionSectionBindingInflate, "inflate(...)");
                setAdditionalDetailsView(serviceYourWayConditionsDescriptionSectionBindingInflate);
                expandableView.e();
                button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ReviewServiceYourWayAdapter.AddReviewServiceYourWayViewHolder.c(reviewServiceYourWayAdapter, view);
                    }
                });
                button.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewServiceYourWayAdapter$AddReviewServiceYourWayViewHolder$1$2
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        this.this$0.getSywEdit().getViewTreeObserver().removeOnPreDrawListener(this);
                        Object parent = this.this$0.getSywEdit().getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        Rect rect = new Rect();
                        this.this$0.getSywEdit().getHitRect(rect);
                        rect.left = 0;
                        rect.top = rect.top;
                        int i = rect.bottom;
                        rect.bottom = i + i;
                        ((View) parent).setTouchDelegate(new TouchDelegate(rect, this.this$0.getSywEdit()));
                        return true;
                    }
                });
            }
        }

        public static void c(ReviewServiceYourWayAdapter reviewServiceYourWayAdapter, View view) {
            ReviewServiceYourWayListener reviewServiceYourWayListener = reviewServiceYourWayAdapter.listener;
            if (reviewServiceYourWayListener != null) {
                reviewServiceYourWayListener.onEditServiceYourWayTap();
            }
        }

        @NotNull
        public final ExpandableView getAdditionalDetailsHeader() {
            return this.additionalDetailsHeader;
        }

        @NotNull
        public final ServiceYourWayConditionsDescriptionSectionBinding getAdditionalDetailsView() {
            ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBinding = this.additionalDetailsView;
            if (serviceYourWayConditionsDescriptionSectionBinding != null) {
                return serviceYourWayConditionsDescriptionSectionBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("additionalDetailsView");
            return null;
        }

        @NotNull
        public final TextView getSywEdit() {
            return this.sywEdit;
        }

        @NotNull
        public final TextView getSywHeader() {
            return this.sywHeader;
        }

        @NotNull
        public final TextView getTxtSelectedServices() {
            return this.txtSelectedServices;
        }

        @NotNull
        public final TextView getTxtSelectedServicesDescription() {
            return this.txtSelectedServicesDescription;
        }

        public final void setAdditionalDetailsView(@NotNull ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBinding) {
            Intrinsics.checkNotNullParameter(serviceYourWayConditionsDescriptionSectionBinding, "<set-?>");
            this.additionalDetailsView = serviceYourWayConditionsDescriptionSectionBinding;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$ReviewServiceYourWayListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/ServiceYourWayListener;", "onEditServiceYourWayTap", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ReviewServiceYourWayListener extends ServiceYourWayListener {
        void onEditServiceYourWayTap();
    }

    @Inject
    public ReviewServiceYourWayAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 9;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
    }

    public void setListener(@Nullable ReviewServiceYourWayListener listenerReview) {
        this.listener = listenerReview;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public AddReviewServiceYourWayViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ServiceYourWayReviewSectionBinding serviceYourWayReviewSectionBindingInflate = ServiceYourWayReviewSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(serviceYourWayReviewSectionBindingInflate, "inflate(...)");
        return new AddReviewServiceYourWayViewHolder(this, serviceYourWayReviewSectionBindingInflate);
    }
}
