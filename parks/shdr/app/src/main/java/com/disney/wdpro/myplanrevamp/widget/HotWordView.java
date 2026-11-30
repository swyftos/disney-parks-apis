package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.HotWordLayoutBinding;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018J\b\u0010\u001a\u001a\u00020\u0015H\u0002R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/HotWordView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "subTitleTv", "Landroid/widget/TextView;", "getSubTitleTv", "()Landroid/widget/TextView;", "textFlowLayout", "Lcom/disney/wdpro/support/widget/TextFlowLayout;", "getTextFlowLayout", "()Lcom/disney/wdpro/support/widget/TextFlowLayout;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/HotWordLayoutBinding;", "onHotWordViewCallBackListener", "Lcom/disney/wdpro/myplanrevamp/widget/HotWordView$OnHotWordViewCallBackListener;", "setOnHotWordViewCallBackListener", "", "loadHotWords", "hotWords", "", "", "initView", "OnHotWordViewCallBackListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotWordView extends FrameLayout {
    private HotWordLayoutBinding bindingView;
    private OnHotWordViewCallBackListener onHotWordViewCallBackListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/HotWordView$OnHotWordViewCallBackListener;", "", "onItemClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "hotWordStr", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnHotWordViewCallBackListener {
        void onItemClick(int position, String hotWordStr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotWordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bindingView = HotWordLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        initView();
    }

    private final void initView() {
        this.bindingView.textFlowLayout.setSubTextBackgroundRe(R.drawable.add_myplan_search_hot_word_tag_bg);
        this.bindingView.textFlowLayout.setSubTextColor(com.disney.wdpro.support.R.color.white);
        this.bindingView.textFlowLayout.setSubTextSize(12.0f);
        this.bindingView.textFlowLayout.setViewBeanMarginParams(new TextFlowLayout.ViewBeanMarginParams(0.0f, 8.0f, 8.0f, 0.0f));
        this.bindingView.popularRecommendTitleTv.setVisibility(8);
        this.bindingView.textFlowLayout.setOnTabClickListener(new TextFlowLayout.OnTabClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.HotWordView.initView.1
            @Override // com.disney.wdpro.support.widget.TextFlowLayout.OnTabClickListener
            public void onTabClick(int position, TextView textView) {
                String string;
                OnHotWordViewCallBackListener onHotWordViewCallBackListener;
                CharSequence text;
                String string2;
                if (textView == null || (text = textView.getText()) == null || (string2 = text.toString()) == null || (string = StringsKt.trim(string2).toString()) == null) {
                    string = "";
                }
                if (string.length() == 0 || (onHotWordViewCallBackListener = HotWordView.this.onHotWordViewCallBackListener) == null) {
                    return;
                }
                onHotWordViewCallBackListener.onItemClick(position, string);
            }
        });
    }

    public final TextView getSubTitleTv() {
        MaterialTextView popularRecommendTitleTv = this.bindingView.popularRecommendTitleTv;
        Intrinsics.checkNotNullExpressionValue(popularRecommendTitleTv, "popularRecommendTitleTv");
        return popularRecommendTitleTv;
    }

    public final TextFlowLayout getTextFlowLayout() {
        TextFlowLayout textFlowLayout = this.bindingView.textFlowLayout;
        Intrinsics.checkNotNullExpressionValue(textFlowLayout, "textFlowLayout");
        return textFlowLayout;
    }

    public final void loadHotWords(List<String> hotWords) {
        List<String> list = hotWords;
        if (list == null || list.isEmpty()) {
            this.bindingView.popularRecommendTitleTv.setVisibility(8);
            this.bindingView.textFlowLayout.initData(CollectionsKt.emptyList());
        } else {
            this.bindingView.popularRecommendTitleTv.setVisibility(0);
            this.bindingView.textFlowLayout.initData(hotWords);
        }
    }

    public final void setOnHotWordViewCallBackListener(OnHotWordViewCallBackListener onHotWordViewCallBackListener) {
        Intrinsics.checkNotNullParameter(onHotWordViewCallBackListener, "onHotWordViewCallBackListener");
        this.onHotWordViewCallBackListener = onHotWordViewCallBackListener;
    }
}
