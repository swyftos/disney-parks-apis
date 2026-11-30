package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.model.ReviewImportantDetailsCheckboxItem;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ReviewImportantDetailsCheckboxDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ReviewImportantDetailsViewHolder, ReviewImportantDetailsCheckboxItem> {
    private final ReviewImportantDetailsCheckboxListener listener;

    public interface ReviewImportantDetailsCheckboxListener {
        void onCheckboxChanged(boolean z);

        void onLinkClick();
    }

    public static class ReviewImportantDetailsViewHolder extends RecyclerView.g0 {
        public final CheckBox checkBox;
        public final TextView labelTextView;

        public ReviewImportantDetailsViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_review_important_details_checkbox, viewGroup, false));
            this.checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_review_important_details);
            this.labelTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_review_important_details);
        }
    }

    public ReviewImportantDetailsCheckboxDelegateAdapter(ReviewImportantDetailsCheckboxListener reviewImportantDetailsCheckboxListener) {
        this.listener = reviewImportantDetailsCheckboxListener;
    }

    private SpannableString buildCheckboxText(ReviewImportantDetailsViewHolder reviewImportantDetailsViewHolder, ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem) {
        String checkboxText = reviewImportantDetailsCheckboxItem.getCheckboxText();
        String linkRange = reviewImportantDetailsCheckboxItem.getLinkRange();
        SpannableString spannableString = new SpannableString(checkboxText);
        int iIndexOf = checkboxText.indexOf(linkRange);
        if (iIndexOf != -1) {
            spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(((RecyclerView.g0) reviewImportantDetailsViewHolder).itemView.getContext(), R.color.hyperion_blue_700)), iIndexOf, linkRange.length() + iIndexOf, 33);
        }
        return spannableString;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ReviewImportantDetailsViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ReviewImportantDetailsViewHolder(viewGroup);
    }

    public void onBindViewHolder(ReviewImportantDetailsViewHolder reviewImportantDetailsViewHolder, final ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem) {
        reviewImportantDetailsViewHolder.checkBox.setOnCheckedChangeListener(null);
        reviewImportantDetailsViewHolder.checkBox.setChecked(reviewImportantDetailsCheckboxItem.isChecked());
        reviewImportantDetailsViewHolder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.ReviewImportantDetailsCheckboxDelegateAdapter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                reviewImportantDetailsCheckboxItem.setChecked(z);
                if (ReviewImportantDetailsCheckboxDelegateAdapter.this.listener != null) {
                    ReviewImportantDetailsCheckboxDelegateAdapter.this.listener.onCheckboxChanged(z);
                }
            }
        });
        reviewImportantDetailsViewHolder.labelTextView.setText(buildCheckboxText(reviewImportantDetailsViewHolder, reviewImportantDetailsCheckboxItem));
        reviewImportantDetailsViewHolder.labelTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.ReviewImportantDetailsCheckboxDelegateAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ReviewImportantDetailsCheckboxDelegateAdapter.this.listener != null) {
                    ReviewImportantDetailsCheckboxDelegateAdapter.this.listener.onLinkClick();
                }
            }
        });
        AccessibilityUtils.addButtonSuffix(reviewImportantDetailsViewHolder.labelTextView, reviewImportantDetailsCheckboxItem.getCheckboxText());
    }
}
