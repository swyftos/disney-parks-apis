package p048q9;

import Ka.l;
import O7.N;
import U7.R0;
import U7.q1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import g8.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.ui.main.eat.RecommendFoodsCardListView;
import jp.tokyodisneyresort.portalapp.ui.main.my.B3;
import jp.tokyodisneyresort.portalapp.ui.main.my.C3;
import jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: EatTabRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 s2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006%)7;1,B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R6\u00106\u001a\b\u0012\u0004\u0012\u00020/0\t2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u000eR6\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u0010\u000eR\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00102R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00102R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00140?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00102R\u0016\u0010D\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR*\u0010N\u001a\u00020G2\u0006\u00100\u001a\u00020G8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010V\u001a\u00020O2\u0006\u00100\u001a\u00020O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010^\u001a\u00020W2\u0006\u00100\u001a\u00020W8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010f\u001a\b\u0012\u0004\u0012\u00020\f0_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR(\u0010j\u001a\b\u0012\u0004\u0012\u00020\f0_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010a\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR.\u0010r\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\f0k8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lq9/p;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "Lo9/a;", "contentSelectListener", "<init>", "(Landroid/content/Context;Lo9/a;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "facilityList", "Lza/G;", "w", "(Ljava/util/List;)V", "", "viewType", "position", "t", "(II)V", "Lq9/p$c;", "u", "(Ljava/util/List;)Ljava/util/List;", "v", "A", "()I", "B", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemCount", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "x", "()Landroid/content/Context;", "b", "Lo9/a;", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "inflater", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "value", "d", "Ljava/util/List;", "getRecommendFoodsInfoList", "()Ljava/util/List;", "R", "recommendFoodsInfoList", "e", "getList", "L", "list", "f", "restaurantList", "g", "wagonList", "", "h", "eatList", "i", "I", "displayedRestaurantCount", "j", "displayedWagonCount", "Lg8/a;", "k", "Lg8/a;", "z", "()Lg8/a;", "P", "(Lg8/a;)V", "openState", "", "l", "Z", "C", "()Z", "K", "(Z)V", "isInPark", "LO7/N;", "m", "LO7/N;", "getParkType", "()LO7/N;", "Q", "(LO7/N;)V", "parkType", "Lkotlin/Function0;", "n", "LKa/a;", "getOnRestaurantReservationSelectListener", "()LKa/a;", "N", "(LKa/a;)V", "onRestaurantReservationSelectListener", "o", "getOnShowRestaurantReservationSelectListener", "O", "onShowRestaurantReservationSelectListener", "Lkotlin/Function1;", "p", "LKa/l;", "y", "()LKa/l;", "M", "(LKa/l;)V", "onClickRecommendFoodsListener", "q", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC1457a contentSelectListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends RecommendFoodsInfo> recommendFoodsInfoList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<? extends Restaurant> list;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private List<ListData> restaurantList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List<ListData> wagonList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List<ListData> eatList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int displayedRestaurantCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int displayedWagonCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private a openState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Ka.a<G> onRestaurantReservationSelectListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Ka.a<G> onShowRestaurantReservationSelectListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private l<? super RecommendFoodsInfo, G> onClickRecommendFoodsListener;

    /* JADX INFO: compiled from: EatTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lq9/p$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lq9/p;Landroid/view/View;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfoList", "Lza/G;", "e", "(Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "a", "Lza/k;", "f", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "horizontalRecycler", "Landroid/widget/LinearLayout;", "b", "h", "()Landroid/widget/LinearLayout;", "recommendFoodsLayout", "Ljp/tokyodisneyresort/portalapp/ui/main/eat/RecommendFoodsCardListView;", "c", "g", "()Ljp/tokyodisneyresort/portalapp/ui/main/eat/RecommendFoodsCardListView;", "recommendFoodsCardListView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k horizontalRecycler;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k recommendFoodsLayout;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k recommendFoodsCardListView;
        final /* synthetic */ p d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p pVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.d = pVar;
            this.horizontalRecycler = C1287j.f(this, R.id.horizontal_recycler);
            this.recommendFoodsLayout = C1287j.f(this, R.id.recommend_foods_layout);
            this.recommendFoodsCardListView = C1287j.f(this, R.id.recommend_foods_list_view);
            g().setOnClickRecommendFoodsListener(pVar.y());
        }

        private final RecommendFoodsCardListView g() {
            return (RecommendFoodsCardListView) this.recommendFoodsCardListView.getValue();
        }

        public final void e(List<? extends RecommendFoodsInfo> recommendFoodsInfoList) {
            C1346t.f(recommendFoodsInfoList, "recommendFoodsInfoList");
            if (recommendFoodsInfoList.isEmpty()) {
                q1.H(g(), R.animator.recommend_contents_fade_out, 0, 8, null, null, 24, null);
            } else {
                g().setListData(recommendFoodsInfoList);
                q1.H(g(), R.animator.recommend_contents_fade_in, 0, 0, null, null, 28, null);
            }
            h().setVisibility(!recommendFoodsInfoList.isEmpty() ? 0 : 8);
            g().setVisibility(recommendFoodsInfoList.isEmpty() ? 8 : 0);
        }

        public final OlcHorizontalMenuRecyclerView f() {
            return (OlcHorizontalMenuRecyclerView) this.horizontalRecycler.getValue();
        }

        public final LinearLayout h() {
            return (LinearLayout) this.recommendFoodsLayout.getValue();
        }
    }

    /* JADX INFO: renamed from: q9.p$c, reason: from toString */
    /* JADX INFO: compiled from: EatTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lq9/p$c;", "", "", "viewType", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "facility", "<init>", "(ILjp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ListData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int viewType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Restaurant facility;

        public ListData(int i, Restaurant restaurant) {
            this.viewType = i;
            this.facility = restaurant;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Restaurant getFacility() {
            return this.facility;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getViewType() {
            return this.viewType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListData)) {
                return false;
            }
            ListData listData = (ListData) other;
            return this.viewType == listData.viewType && C1346t.a(this.facility, listData.facility);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.viewType) * 31;
            Restaurant restaurant = this.facility;
            return iHashCode + (restaurant == null ? 0 : restaurant.hashCode());
        }

        public String toString() {
            return "ListData(viewType=" + this.viewType + ", facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: compiled from: EatTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lq9/p$d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lq9/p;Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d extends RecyclerView.F {
        final /* synthetic */ p a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p pVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.a = pVar;
        }
    }

    /* JADX INFO: compiled from: EatTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0017\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lq9/p$e;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lq9/p;Landroid/view/View;)V", "Lq9/p$c;", "data", "Lza/G;", "e", "(Lq9/p$c;)V", "Landroid/widget/TextView;", "a", "Lza/k;", "g", "()Landroid/widget/TextView;", "labelTextView", "b", "h", "outParkMessage", "c", "f", "()Landroid/view/View;", "divider", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class e extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k labelTextView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k outParkMessage;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k divider;
        final /* synthetic */ p d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p pVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.d = pVar;
            this.labelTextView = C1287j.f(this, R.id.text_label);
            this.outParkMessage = C1287j.f(this, R.id.out_park_message);
            this.divider = C1287j.f(this, R.id.header_divider);
        }

        private final View f() {
            return (View) this.divider.getValue();
        }

        private final TextView g() {
            return (TextView) this.labelTextView.getValue();
        }

        private final TextView h() {
            return (TextView) this.outParkMessage.getValue();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0041 A[PHI: r6
  0x0041: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v10 java.lang.String), (r6v10 java.lang.String) binds: [B:11:0x0068, B:13:0x0074, B:5:0x0032, B:7:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        public final void e(ListData data) {
            String string;
            C1346t.f(data, "data");
            boolean z = true;
            if (data.getViewType() == 1) {
                string = this.d.getContext().getString(R.string.label_eat_restaurant);
                h().setText(this.d.getContext().getString(R.string.label_eat_restaurant_park_out));
                if (!this.d.getIsInPark() || this.d.restaurantList.isEmpty()) {
                    z = false;
                }
            } else {
                string = this.d.getContext().getString(R.string.label_eat_wagon);
                h().setText(this.d.getContext().getString(R.string.label_eat_wagon_park_out));
                if (!this.d.getIsInPark() || this.d.wagonList.isEmpty()) {
                    z = false;
                }
            }
            g().setText(string);
            f().setVisibility(z ? 0 : 8);
            h().setVisibility(z ? 8 : 0);
        }
    }

    /* JADX INFO: compiled from: EatTabRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lq9/p$f;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lq9/O;", "view", "<init>", "(Lq9/p;Lq9/O;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "a", "Lq9/O;", "getView", "()Lq9/O;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class f extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final O view;
        final /* synthetic */ p b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p pVar, O view) {
            super(view);
            C1346t.f(view, "view");
            this.b = pVar;
            this.view = view;
        }

        public final void e(Restaurant restaurant) {
            if (restaurant != null) {
                this.view.b(restaurant, this.b.getOpenState(), R.integer.list_item_menu_max_lines_card_and_tab, R.integer.list_item_restaurant_status_max_lines_card_and_tab);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ int b;
        final /* synthetic */ d c;

        public g(int i, d dVar) {
            this.b = i;
            this.c = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p.this.t(this.b, this.c.getAdapterPosition());
        }
    }

    public p(Context context, InterfaceC1457a contentSelectListener) {
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.context = context;
        this.contentSelectListener = contentSelectListener;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        this.recommendFoodsInfoList = C1321q.k();
        this.list = C1321q.k();
        this.restaurantList = C1321q.k();
        this.wagonList = C1321q.k();
        this.eatList = new ArrayList();
        this.openState = new a(false, false, false, false, false, false, false, 127, (C1338k) null);
        this.parkType = N.b;
        this.onRestaurantReservationSelectListener = new Ka.a() { // from class: q9.i
            @Override // Ka.a
            public final Object invoke() {
                return p.I();
            }
        };
        this.onShowRestaurantReservationSelectListener = new Ka.a() { // from class: q9.j
            @Override // Ka.a
            public final Object invoke() {
                return p.J();
            }
        };
        this.onClickRecommendFoodsListener = new l() { // from class: q9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return p.D((RecommendFoodsInfo) obj);
            }
        };
        w(C1321q.k());
    }

    private final int A() {
        int size = this.restaurantList.size();
        int i = this.displayedRestaurantCount + 5;
        if (i <= size) {
            size = i;
        }
        this.displayedRestaurantCount = size;
        return size;
    }

    private final int B() {
        int size = this.wagonList.size();
        int i = this.displayedWagonCount + 5;
        if (i <= size) {
            size = i;
        }
        this.displayedWagonCount = size;
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(RecommendFoodsInfo recommendFoodsInfo) {
        C1346t.f(recommendFoodsInfo, "<unused var>");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(p pVar) {
        pVar.contentSelectListener.e(O7.l.f);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(p pVar) {
        InterfaceC1457a.C0172a.b(pVar.contentSelectListener, null, 1, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(p pVar) {
        pVar.onRestaurantReservationSelectListener.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(p pVar) {
        pVar.onShowRestaurantReservationSelectListener.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int viewType, int position) {
        this.eatList.remove(position);
        if (viewType != 3) {
            this.eatList.addAll(position, this.wagonList.subList(this.displayedWagonCount, B()));
            if (this.displayedWagonCount >= this.wagonList.size()) {
                notifyDataSetChanged();
                return;
            } else {
                this.eatList.add(new ListData(6, null));
                notifyItemRangeInserted(position, 5);
                return;
            }
        }
        this.eatList.addAll(position, this.restaurantList.subList(this.displayedRestaurantCount, A()));
        if (this.displayedRestaurantCount >= this.restaurantList.size()) {
            notifyDataSetChanged();
            return;
        }
        this.eatList.add(position + 5, new ListData(3, null));
        notifyItemRangeInserted(position, 5);
    }

    private final List<ListData> u(List<? extends Restaurant> facilityList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : facilityList) {
            if (!R0.D((Restaurant) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ListData(2, (Restaurant) it.next()));
        }
        this.restaurantList = arrayList2;
        return arrayList2;
    }

    private final List<ListData> v(List<? extends Restaurant> facilityList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : facilityList) {
            if (R0.D((Restaurant) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ListData(5, (Restaurant) it.next()));
        }
        this.wagonList = arrayList2;
        return arrayList2;
    }

    private final void w(List<? extends Restaurant> facilityList) {
        this.eatList.clear();
        this.eatList.add(new ListData(0, null));
        this.eatList.add(new ListData(1, null));
        if (this.isInPark) {
            List<ListData> listSubList = u(facilityList).subList(0, A());
            this.eatList.addAll(listSubList);
            if (listSubList.size() < this.restaurantList.size()) {
                this.eatList.add(new ListData(3, null));
            }
        }
        this.eatList.add(new ListData(4, null));
        if (this.isInPark) {
            List<ListData> listSubList2 = v(facilityList).subList(0, B());
            this.eatList.addAll(listSubList2);
            if (listSubList2.size() < this.wagonList.size()) {
                this.eatList.add(new ListData(6, null));
            }
        }
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getIsInPark() {
        return this.isInPark;
    }

    public final void K(boolean z) {
        if (this.isInPark == z) {
            return;
        }
        this.isInPark = z;
        w(this.list);
        notifyDataSetChanged();
    }

    public final void L(List<? extends Restaurant> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.list, value)) {
            return;
        }
        this.list = value;
        w(value);
        notifyDataSetChanged();
    }

    public final void M(l<? super RecommendFoodsInfo, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickRecommendFoodsListener = lVar;
    }

    public final void N(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRestaurantReservationSelectListener = aVar;
    }

    public final void O(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onShowRestaurantReservationSelectListener = aVar;
    }

    public final void P(a value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        notifyDataSetChanged();
    }

    public final void Q(N value) {
        C1346t.f(value, "value");
        if (this.parkType == value) {
            return;
        }
        this.parkType = value;
        w(this.list);
        notifyDataSetChanged();
    }

    public final void R(List<? extends RecommendFoodsInfo> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.recommendFoodsInfoList, value)) {
            return;
        }
        this.recommendFoodsInfoList = value;
        notifyItemChanged(0);
    }

    public int getItemCount() {
        return this.eatList.size();
    }

    public int getItemViewType(int position) {
        return this.eatList.get(position).getViewType();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (holder instanceof b) {
            ((b) holder).e(this.recommendFoodsInfoList);
        } else if (holder instanceof e) {
            ((e) holder).e(this.eatList.get(position));
        } else if (holder instanceof f) {
            ((f) holder).e(this.eatList.get(position).getFacility());
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        switch (viewType) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
                View viewInflate = this.inflater.inflate(R.layout.list_item_eat_header, parent, false);
                C1346t.e(viewInflate, "inflate(...)");
                b bVar = new b(this, viewInflate);
                ArrayList arrayList = new ArrayList();
                if (v8.b.a.d()) {
                    B3 b3 = new B3();
                    b3.g(R.drawable.icon_72_mo_blue);
                    b3.f(this.context.getString(R.string.label_mobile_order));
                    b3.h(new Ka.a() { // from class: q9.l
                        @Override // Ka.a
                        public final Object invoke() {
                            return p.F(this.a);
                        }
                    });
                    arrayList.add(b3);
                }
                B3 b4 = new B3();
                b4.g(R.drawable.icon_restaurant_reserve_01);
                b4.f(this.context.getString(R.string.label_eat_label_reservation));
                b4.h(new Ka.a() { // from class: q9.m
                    @Override // Ka.a
                    public final Object invoke() {
                        return p.G(this.a);
                    }
                });
                arrayList.add(b4);
                B3 b5 = new B3();
                b5.g(R.drawable.icon_show_restaurant_reserve_01);
                b5.f(this.context.getString(R.string.label_eat_label_show_reservation));
                b5.h(new Ka.a() { // from class: q9.n
                    @Override // Ka.a
                    public final Object invoke() {
                        return p.H(this.a);
                    }
                });
                arrayList.add(b5);
                B3 b6 = new B3();
                b6.g(R.drawable.icon_72_sbp_blue);
                b6.f(this.context.getString(R.string.label_my_tab_fast_pass));
                b6.h(new Ka.a() { // from class: q9.o
                    @Override // Ka.a
                    public final Object invoke() {
                        return p.E(this.a);
                    }
                });
                arrayList.add(b6);
                OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerViewF = bVar.f();
                C3 c3 = new C3(this.context);
                c3.l(arrayList);
                olcHorizontalMenuRecyclerViewF.setButtonAdapter(c3);
                return bVar;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case 4:
                View viewInflate2 = this.inflater.inflate(R.layout.list_item_eat_label, parent, false);
                C1346t.e(viewInflate2, "inflate(...)");
                return new e(this, viewInflate2);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 5:
                return new f(this, new O(this.context, null, 0, 6, null));
            case 3:
            case 6:
                View viewInflate3 = this.inflater.inflate(R.layout.list_item_more_footer, parent, false);
                C1346t.e(viewInflate3, "inflate(...)");
                d dVar = new d(this, viewInflate3);
                View itemView = ((RecyclerView.F) dVar).itemView;
                C1346t.e(itemView, "itemView");
                itemView.setOnClickListener(new g(viewType, dVar));
                return dVar;
            default:
                throw new IllegalArgumentException("not support view_type:" + viewType);
        }
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final l<RecommendFoodsInfo, G> y() {
        return this.onClickRecommendFoodsListener;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final a getOpenState() {
        return this.openState;
    }
}
