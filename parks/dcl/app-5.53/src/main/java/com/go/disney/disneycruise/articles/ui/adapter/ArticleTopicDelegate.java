package com.go.disney.disneycruise.articles.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.articles.ui.R$id;
import com.go.disney.disneycruise.articles.ui.R$layout;
import com.go.disney.disneycruise.articles.ui.R$string;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ArticleTopicDelegate implements Delegate<ViewHolder, ArticleItem> {
    private OnArticleTopicSelectedListener listener;

    public interface OnArticleTopicSelectedListener {
        void onArticleSelected(ArticleItem articleItem);
    }

    public void setListener(OnArticleTopicSelectedListener onArticleTopicSelectedListener) {
        this.listener = onArticleTopicSelectedListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, ArticleItem articleItem) {
        viewHolder.bind(articleItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private Button titleButton;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_article_topic, viewGroup, false));
            this.titleButton = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.article_title);
        }

        public void bind(final ArticleItem articleItem) {
            this.titleButton.setText(articleItem.getTitle());
            this.titleButton.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_article_topic, articleItem.getTitle(), Integer.valueOf(articleItem.getListIndex()), Integer.valueOf(articleItem.getListSize())));
            this.titleButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ArticleTopicDelegate.this.listener != null) {
                        ArticleTopicDelegate.this.listener.onArticleSelected(articleItem);
                    }
                }
            });
        }
    }
}
