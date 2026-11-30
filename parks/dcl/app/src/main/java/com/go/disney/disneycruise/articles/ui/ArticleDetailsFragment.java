package com.go.disney.disneycruise.articles.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleDetailsAdapter;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.widget.HeaderLayout;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ArticleDetailsFragment extends DclFragment implements OnHyperlinkClickListener {
    public static final String ARGS_KEY_ARTICLE = "article";
    public static final String COLOR_ATTR = "colorAttr";
    private ArticleDetailsAdapter adapter;
    private ArticleItem article;
    private int colorAttr;

    protected abstract void trackState(ArticleItem articleItem);

    public static Bundle newArguments(ArticleItem articleItem, int i) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARGS_KEY_ARTICLE, articleItem);
        bundle.putInt(COLOR_ATTR, i);
        return bundle;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.article = (ArticleItem) getArguments().getSerializable(ARGS_KEY_ARTICLE);
        this.colorAttr = getArguments().getInt(COLOR_ATTR);
        ArticleDetailsAdapter articleDetailsAdapter = new ArticleDetailsAdapter(this, getContext(), this.colorAttr);
        this.adapter = articleDetailsAdapter;
        articleDetailsAdapter.setArticle(this.article);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        trackState(this.article);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.fragment_article_details, viewGroup, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        HeaderLayout headerLayout = (HeaderLayout) view.findViewById(R$id.headerLayout);
        headerLayout.setHeaderText(this.article.getTitle());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(this.adapter);
        focusOnViewForAccessibility(headerLayout.getHeaderView().getTitleTextView(), 550L);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(final String str) {
        NavigationEntry<?> navigationEntry;
        if (str.startsWith("dcl://")) {
            if (!(getActivity() instanceof NavigationExecutor) || (navigationEntry = this.dclRouter.getNavigationEntry(Uri.parse(str))) == null) {
                return;
            }
            ((NavigationExecutor) getActivity()).navigate(null, navigationEntry);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(com.go.disney.disneycruise.R$string.misc_openInBrowser);
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(com.go.disney.disneycruise.R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onHyperlinkClicked$0(str, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHyperlinkClicked$0(String str, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, true);
        intent.setData(Uri.parse(str));
        getActivity().startActivity(intent);
    }
}
