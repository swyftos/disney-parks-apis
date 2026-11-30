package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.AffiliationsCTAItem;
import com.google.common.base.s;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class AffiliationsCTADelegate implements com.disney.wdpro.commons.adapter.c<AffiliatedProductsViewHolder, AffiliationsCTAItem> {
    private AffiliationsCTAListener affiliationsCTAListener;
    private ClickableSpan clickableSpanListener;

    public static class AffiliatedProductsViewHolder extends RecyclerView.g0 {
        private ImageView affiliationCTAIcon;
        private TextView affiliationCTAText;

        public AffiliatedProductsViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_cta_affiliation_products, viewGroup, false));
            this.affiliationCTAIcon = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.affiliation_cta_icon);
            this.affiliationCTAText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.affiliation_cta_text);
        }
    }

    private class AffiliationCTAClickableSpan extends ClickableSpan {
        private Context context;

        public AffiliationCTAClickableSpan(Context context) {
            this.context = context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            AffiliationsCTADelegate.this.affiliationsCTAListener.onTapAffiliationCTA();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(this.context.getResources().getColor(R.color.disney_blue));
        }
    }

    public interface AffiliationsCTAListener {
        void onTapAffiliationCTA();
    }

    public AffiliationsCTADelegate(AffiliationsCTAListener affiliationsCTAListener) {
        this.affiliationsCTAListener = affiliationsCTAListener;
    }

    private Spannable createSpannableString(String str, String str2) {
        s.t(str, "resident text cannot be null");
        s.t(str2, "additional products text cannot be null");
        SpannableString spannableString = new SpannableString(String.format(str, str2));
        int length = spannableString.length() - str2.length();
        if (length < 0) {
            length = 0;
        }
        spannableString.setSpan(this.clickableSpanListener, length, spannableString.length(), 33);
        return spannableString;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public AffiliatedProductsViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        this.clickableSpanListener = new AffiliationCTAClickableSpan(viewGroup.getContext());
        return new AffiliatedProductsViewHolder(viewGroup);
    }

    public void onBindViewHolder(AffiliatedProductsViewHolder affiliatedProductsViewHolder, AffiliationsCTAItem affiliationsCTAItem) {
        affiliatedProductsViewHolder.affiliationCTAIcon.setImageResource(affiliationsCTAItem.getAffiliationCTAIcon());
        affiliatedProductsViewHolder.affiliationCTAText.setText(createSpannableString(affiliationsCTAItem.getAffiliationCTAResidence(), affiliationsCTAItem.getAffiliationCTADetail()));
        affiliatedProductsViewHolder.affiliationCTAText.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
