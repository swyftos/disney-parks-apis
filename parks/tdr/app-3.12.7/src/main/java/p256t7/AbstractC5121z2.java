package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.main.eat.RecommendFoodsCardView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: renamed from: t7.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomRecommendFoodsCardListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5121z2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ScrollingPagerIndicator f54419w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RecommendFoodsCardView f54420x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f54421y;

    protected AbstractC5121z2(Object obj, View view, int i10, ScrollingPagerIndicator scrollingPagerIndicator, RecommendFoodsCardView recommendFoodsCardView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f54419w = scrollingPagerIndicator;
        this.f54420x = recommendFoodsCardView;
        this.f54421y = recyclerView;
    }

    public static AbstractC5121z2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5121z2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5121z2) ViewDataBinding.q(layoutInflater, R$layout.custom_recommend_foods_card_list, viewGroup, z10, obj);
    }
}
