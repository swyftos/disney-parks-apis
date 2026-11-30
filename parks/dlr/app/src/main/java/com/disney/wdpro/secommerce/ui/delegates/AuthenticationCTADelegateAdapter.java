package com.disney.wdpro.secommerce.ui.delegates;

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
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.linkhelper.RichTextView;
import com.disney.wdpro.secommerce.ui.model.AuthenticationCTAItem;
import com.google.common.base.s;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class AuthenticationCTADelegateAdapter implements com.disney.wdpro.commons.adapter.c<AffiliationViewHolder, AuthenticationCTAItem> {
    private AuthenticationListener authenticationListener;
    private ClickableSpan clickableSpan;

    private class AffiliationCTAClickableSpan extends ClickableSpan {
        private Context context;

        public AffiliationCTAClickableSpan(Context context) {
            this.context = context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            AuthenticationCTADelegateAdapter.this.authenticationListener.navigateToAuthentication();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(this.context.getResources().getColor(R.color.disney_blue));
        }
    }

    public class AffiliationViewHolder extends RecyclerView.g0 {
        public ImageView authenticationIcon;
        public RichTextView authenticationMessage;

        public AffiliationViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_authentication_cta, viewGroup, false));
            this.authenticationIcon = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.authentication_affiliation_icon);
            this.authenticationMessage = (RichTextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.authentication_affiliation_message);
        }
    }

    public interface AuthenticationListener {
        void navigateToAuthentication();
    }

    public AuthenticationCTADelegateAdapter(AuthenticationListener authenticationListener) {
        this.authenticationListener = authenticationListener;
    }

    private Spannable createSpannableString(String str, String str2) {
        s.t(str, "resident message cannot be null");
        s.t(str2, "cta message cannot be null");
        SpannableString spannableString = new SpannableString(String.format(str, str2));
        int length = spannableString.length() - str2.length();
        if (length < 0) {
            length = 0;
        }
        spannableString.setSpan(this.clickableSpan, length, spannableString.length(), 33);
        return spannableString;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public AffiliationViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        this.clickableSpan = new AffiliationCTAClickableSpan(viewGroup.getContext());
        return new AffiliationViewHolder(viewGroup);
    }

    public void onBindViewHolder(AffiliationViewHolder affiliationViewHolder, AuthenticationCTAItem authenticationCTAItem) {
        affiliationViewHolder.authenticationIcon.setImageResource(authenticationCTAItem.getAffiliationIcon());
        affiliationViewHolder.authenticationMessage.setText(createSpannableString(authenticationCTAItem.getAffiliationResidence(), authenticationCTAItem.getAuthenticationCTA()), TextView.BufferType.SPANNABLE);
        if (com.disney.wdpro.facility.flex.b.r(((RecyclerView.g0) affiliationViewHolder).itemView.getContext()).u()) {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) affiliationViewHolder).itemView.getContext());
            dVar.c(createSpannableString(authenticationCTAItem.getAffiliationResidence(), ""));
            affiliationViewHolder.authenticationMessage.setContentDescription(dVar.toString());
            return;
        }
        affiliationViewHolder.authenticationMessage.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
