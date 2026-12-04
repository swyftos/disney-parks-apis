package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.main.eat.RecommendFoodsCardView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: CustomRecommendFoodsCardListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B2 extends ViewDataBinding {
    public final ScrollingPagerIndicator w;
    public final RecommendFoodsCardView x;
    public final RecyclerView y;

    protected B2(Object obj, View view, int i, ScrollingPagerIndicator scrollingPagerIndicator, RecommendFoodsCardView recommendFoodsCardView, RecyclerView recyclerView) {
        super(obj, view, i);
        this.w = scrollingPagerIndicator;
        this.x = recommendFoodsCardView;
        this.y = recyclerView;
    }

    public static B2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static B2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (B2) ViewDataBinding.q(layoutInflater, R$layout.custom_recommend_foods_card_list, viewGroup, z, obj);
    }
}
