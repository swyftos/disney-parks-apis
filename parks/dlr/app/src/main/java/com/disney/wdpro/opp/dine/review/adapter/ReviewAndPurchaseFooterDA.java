package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseFooterRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewAndPurchaseFooterDA implements com.disney.wdpro.commons.adapter.c<ReviewAndPurchaseFooterViewHolder, ReviewAndPurchaseFooterRecyclerModel> {
    public static final int VIEW_TYPE = 2011;
    private Listener listener;

    public interface Listener {
        void onPlaceOrderButtonClicked();
    }

    public class ReviewAndPurchaseFooterViewHolder extends RecyclerView.g0 {
        protected View placeOrderBtn;
        protected TextView placeOrderTextView;

        ReviewAndPurchaseFooterViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_review_footer_purchase_view, viewGroup, false));
            this.placeOrderBtn = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_place_order_btn);
            this.placeOrderTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_place_order_text);
            ViewExtKt.k(this.placeOrderBtn, new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.review.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            if (ReviewAndPurchaseFooterDA.this.listener != null) {
                ReviewAndPurchaseFooterDA.this.listener.onPlaceOrderButtonClicked();
            }
        }

        public void bind(ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel) {
            this.placeOrderTextView.setText(reviewAndPurchaseFooterRecyclerModel.getCtaText());
            this.placeOrderBtn.setVisibility(0);
            this.placeOrderBtn.setEnabled(reviewAndPurchaseFooterRecyclerModel.isEnabled());
        }
    }

    ReviewAndPurchaseFooterDA(Listener listener) {
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ReviewAndPurchaseFooterViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ReviewAndPurchaseFooterViewHolder(viewGroup);
    }

    public void onBindViewHolder(ReviewAndPurchaseFooterViewHolder reviewAndPurchaseFooterViewHolder, ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel) {
        reviewAndPurchaseFooterViewHolder.bind(reviewAndPurchaseFooterRecyclerModel);
    }
}
