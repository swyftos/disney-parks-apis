package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.main.buy.RecommendGoodsCardView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: CustomRecommendGoodsCardListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ScrollingPagerIndicator f52003w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RecommendGoodsCardView f52004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f52005y;

    protected D2(Object obj, View view, int i10, ScrollingPagerIndicator scrollingPagerIndicator, RecommendGoodsCardView recommendGoodsCardView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f52003w = scrollingPagerIndicator;
        this.f52004x = recommendGoodsCardView;
        this.f52005y = recyclerView;
    }

    public static D2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static D2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (D2) ViewDataBinding.q(layoutInflater, R$layout.custom_recommend_goods_card_list, viewGroup, z10, obj);
    }
}
