package com.go.disney.disneycruise.articles.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicsAdapter;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.widget.HeaderLayout;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ArticleTopicsFragment extends DclFragment {
    private ArticleTopicsAdapter adapter;

    protected abstract String getHeaderText();

    protected abstract ArticleViewModel getViewModel();

    protected abstract void onArticleSelected(ArticleItem articleItem);

    protected abstract void trackArticleSelectedAction(ArticleItem articleItem);

    protected abstract void trackState();

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ArticleTopicsAdapter articleTopicsAdapter = new ArticleTopicsAdapter();
        this.adapter = articleTopicsAdapter;
        articleTopicsAdapter.setOnArticleTopicSelectedListener(new ArticleTopicDelegate.OnArticleTopicSelectedListener() { // from class: com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment$$ExternalSyntheticLambda0
            @Override // com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.OnArticleTopicSelectedListener
            public final void onArticleSelected(ArticleItem articleItem) {
                this.f$0.lambda$onCreate$0(articleItem);
            }
        });
        getViewModel().getObservableArticleList().observe(this, new Observer() { // from class: com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(ArticleItem articleItem) {
        onArticleSelected(articleItem);
        trackArticleSelectedAction(articleItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(List list) {
        this.adapter.setArticleTopics(list);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        trackState();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.fragment_article_topics, viewGroup, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        HeaderLayout headerLayout = (HeaderLayout) view.findViewById(R$id.headerLayout);
        headerLayout.setHeaderText(getHeaderText());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(this.adapter);
        focusOnViewForAccessibility(headerLayout.getHeaderView().getTitleTextView(), 550L);
    }
}
