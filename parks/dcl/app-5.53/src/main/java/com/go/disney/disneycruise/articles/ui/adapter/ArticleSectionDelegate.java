package com.go.disney.disneycruise.articles.ui.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.BulletSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.articles.ui.R$id;
import com.go.disney.disneycruise.articles.ui.R$layout;
import com.go.disney.disneycruise.articles.ui.R$string;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.vo.TextSection;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ArticleSectionDelegate implements Delegate<ArticleSectionViewHolder, TextSection>, DelegateAdapter<ArticleSectionViewHolder, TextSection> {
    private int backgroundColor;
    private OnHyperlinkClickListener listener;

    public ArticleSectionDelegate(int i, OnHyperlinkClickListener onHyperlinkClickListener) {
        this.backgroundColor = i;
        this.listener = onHyperlinkClickListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ArticleSectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ArticleSectionViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ArticleSectionViewHolder articleSectionViewHolder, TextSection textSection) {
        textSection.setBackgroundColor(this.backgroundColor);
        articleSectionViewHolder.bind(textSection);
    }

    public class ArticleSectionViewHolder extends RecyclerView.ViewHolder {
        private TextView textView;

        public ArticleSectionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_article_section, viewGroup, false));
            this.textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.article_label);
        }

        public void bind(TextSection textSection) {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            this.textView.setBackgroundResource(textSection.getBackgroundColor());
            CharSequence charSequenceConcat = textSection.getContent().concat(!textSection.isTitle() ? "\n" : "");
            if (StringUtils.hasHyperlink(textSection.getContent())) {
                this.textView.setMovementMethod(LinkMovementMethod.getInstance());
                charSequenceConcat = StringUtils.parseMarkups(charSequenceConcat.toString(), ArticleSectionDelegate.this.listener);
            }
            if (textSection.isTitle()) {
                this.textView.setTextColor(context.getResources().getColor(R$color.snowball_blue_native));
                this.textView.setTypeface(ResourcesCompat.getFont(context, R.font.twdc_font_medium));
                this.textView.setText(charSequenceConcat);
                this.textView.setContentDescription(charSequenceConcat);
                layoutParams.setMargins(20, 16, 16, 8);
                this.textView.setLayoutParams(layoutParams);
                return;
            }
            this.textView.setTextColor(context.getResources().getColor(com.disney.wdpro.R.color.snowball_selected_grey));
            this.textView.setTypeface(ResourcesCompat.getFont(context, R.font.twdc_font_light));
            if (textSection.isBullet()) {
                SpannableString spannableString = new SpannableString(charSequenceConcat);
                spannableString.setSpan(new BulletSpan(20, context.getColor(R$color.snowball_blue_native), 7), 0, charSequenceConcat.length(), 33);
                layoutParams.setMargins(20, -20, 16, -45);
                this.textView.setLayoutParams(layoutParams);
                this.textView.setText(spannableString);
                this.textView.setContentDescription(context.getString(R$string.accessibility_article_bullet, spannableString.toString()));
                return;
            }
            layoutParams.setMargins(20, 0, 16, -25);
            this.textView.setLayoutParams(layoutParams);
            this.textView.setText(charSequenceConcat);
            this.textView.setContentDescription(charSequenceConcat);
        }
    }
}
