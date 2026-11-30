package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewAndPurchaseTermsAndConditionsDA implements com.disney.wdpro.commons.adapter.c<ReviewAndPurchaseFooterViewHolder, com.disney.wdpro.commons.adapter.g> {
    static final com.disney.wdpro.fnb.commons.adapter.b REVIEW_FOOTER_VIEW_TYPE = new com.disney.wdpro.fnb.commons.adapter.b() { // from class: com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseTermsAndConditionsDA.1
        public int getViewType() {
            return ReviewAndPurchaseTermsAndConditionsDA.VIEW_TYPE;
        }
    };
    private static final String TNC_STRING_LINK_TEXT = "terms and conditions";
    public static final int VIEW_TYPE = 2003;
    private Context context;
    private Listener listener;
    private Typeface typefaceB2;

    public interface Listener {
        void onTermsAndConditionsClicked();
    }

    class ReviewAndPurchaseFooterViewHolder extends RecyclerView.g0 {
        private TextView tncTextView;

        ReviewAndPurchaseFooterViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(ReviewAndPurchaseTermsAndConditionsDA.this.context).inflate(R.layout.opp_review_footer_view, viewGroup, false));
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_footer_tnc_tv);
            this.tncTextView = textView;
            textView.setTypeface(com.disney.wdpro.support.font.a.e(ReviewAndPurchaseTermsAndConditionsDA.this.context));
            String string = ReviewAndPurchaseTermsAndConditionsDA.this.context.getString(R.string.opp_dine_review_payment_purchase_info_text);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new TnCURLSpan(), string.indexOf(ReviewAndPurchaseTermsAndConditionsDA.TNC_STRING_LINK_TEXT), string.length() - 1, 33);
            if (this.tncTextView.getLinksClickable()) {
                this.tncTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.tncTextView.setText(spannableString);
        }

        public void setAccessibilityTermsAndConditions(CharSequence charSequence) {
            this.tncTextView.setContentDescription(charSequence);
        }
    }

    private class TnCURLSpan extends ClickableSpan {
        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ReviewAndPurchaseTermsAndConditionsDA.this.listener.onTermsAndConditionsClicked();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
            textPaint.setTypeface(ReviewAndPurchaseTermsAndConditionsDA.this.typefaceB2);
            textPaint.setTextSize(ReviewAndPurchaseTermsAndConditionsDA.this.context.getResources().getDimension(R.dimen.font_size_B2));
            textPaint.setColor(androidx.core.content.a.getColor(ReviewAndPurchaseTermsAndConditionsDA.this.context, R.color.sb_AB));
        }

        private TnCURLSpan() {
        }
    }

    ReviewAndPurchaseTermsAndConditionsDA(Context context, Listener listener) {
        this.context = context;
        this.listener = listener;
        this.typefaceB2 = com.disney.wdpro.support.font.a.e(context);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(ReviewAndPurchaseFooterViewHolder reviewAndPurchaseFooterViewHolder, com.disney.wdpro.commons.adapter.g gVar) {
    }

    public ReviewAndPurchaseFooterViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ReviewAndPurchaseFooterViewHolder(viewGroup);
    }
}
