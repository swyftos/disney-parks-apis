package jp.tokyodisneyresort.portalapp.ui.main.buy;

import G7.I;
import Ka.p;
import O7.l;
import O7.n0;
import O7.o0;
import U7.C1936n;
import U7.q1;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.main.buy.a;
import jp.tokyodisneyresort.portalapp.ui.main.my.B3;
import jp.tokyodisneyresort.portalapp.ui.main.my.C3;
import jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p045p9.P;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: BuyRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0018\u001f$\u001cB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R.\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R6\u00103\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\u0002042\u0006\u0010#\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010<\u001a\u0002042\u0006\u0010#\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R*\u0010E\u001a\u00020>2\u0006\u0010#\u001a\u00020>8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR4\u0010W\u001a\u0014\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u00150N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0014\u0010Y\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u00106¨\u0006["}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "Lo9/a;", "contentSelectListener", "<init>", "(Landroid/content/Context;Lo9/a;)V", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "a", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "b", "Lo9/a;", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "inflater", "LG7/I;", "value", "d", "LG7/I;", "getRecommendGoodsInformation", "()LG7/I;", "F", "(LG7/I;)V", "recommendGoodsInformation", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "e", "Ljava/util/List;", "getList", "()Ljava/util/List;", "B", "(Ljava/util/List;)V", "list", "", "f", "Z", "isShowFooter", "()Z", "G", "(Z)V", "g", "isInPark", "A", "Lg8/a;", "h", "Lg8/a;", "getOpenState", "()Lg8/a;", "E", "(Lg8/a;)V", "openState", "Lkotlin/Function0;", "i", "LKa/a;", "getMoreClickListener", "()LKa/a;", "C", "(LKa/a;)V", "moreClickListener", "Lkotlin/Function2;", "LO7/o0;", "LO7/n0;", "j", "LKa/p;", "s", "()LKa/p;", "D", "(LKa/p;)V", "onClickRecommendGoodsListener", "k", "isJapanese", "l", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC1457a contentSelectListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private I recommendGoodsInformation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<? extends Shop> list;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isShowFooter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.a<G> moreClickListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private p<? super o0, ? super n0, G> onClickRecommendGoodsListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean isJapanese;

    /* JADX INFO: compiled from: BuyRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/a$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/buy/a;Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {
        final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.a = aVar;
        }
    }

    /* JADX INFO: compiled from: BuyRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b \u0010!R\u001b\u0010$\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b#\u0010\u001eR\u001b\u0010(\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b*\u0010+R\u001b\u00100\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/a$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/buy/a;Landroid/view/View;)V", "LG7/I;", "recommendGoodsInformation", "Lza/G;", "e", "(LG7/I;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "f", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "buyHeaderContainer", "Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "b", "h", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "horizontalRecycler", "Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "c", "m", "()Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "searchEditText", "Landroid/widget/TextView;", "d", "i", "()Landroid/widget/TextView;", "outParkMessage", "g", "()Landroid/view/View;", "divider", "n", "searchLabel", "Landroid/widget/LinearLayout;", "j", "()Landroid/widget/LinearLayout;", "recommendGoodsLayout", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/RecommendGoodsCardListView;", "k", "()Ljp/tokyodisneyresort/portalapp/ui/main/buy/RecommendGoodsCardListView;", "recommendGoodsList", "Landroid/widget/ImageView;", "l", "()Landroid/widget/ImageView;", "recommendGoodsLoadingView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k buyHeaderContainer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k horizontalRecycler;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k searchEditText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final k outParkMessage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final k divider;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final k searchLabel;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final k recommendGoodsLayout;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final k recommendGoodsList;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final k recommendGoodsLoadingView;
        final /* synthetic */ a j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.j = aVar;
            this.buyHeaderContainer = C1287j.f(this, R.id.buy_header_container);
            this.horizontalRecycler = C1287j.f(this, R.id.horizontal_recycler);
            this.searchEditText = C1287j.f(this, R.id.edit_search);
            this.outParkMessage = C1287j.f(this, R.id.out_park_message);
            this.divider = C1287j.f(this, R.id.header_divider);
            this.searchLabel = C1287j.f(this, R.id.text_label_search);
            this.recommendGoodsLayout = C1287j.f(this, R.id.recommend_goods_layout);
            this.recommendGoodsList = C1287j.f(this, R.id.recommend_good_list_view);
            this.recommendGoodsLoadingView = C1287j.f(this, R.id.recommend_goods_loading_view);
            androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(aVar.getContext());
            bVar.l(0);
            bVar.start();
            l().setImageDrawable(bVar);
            k().setOnClickRecommendGoodsListener(aVar.s());
        }

        private final RecommendGoodsCardListView k() {
            return (RecommendGoodsCardListView) this.recommendGoodsList.getValue();
        }

        private final ImageView l() {
            return (ImageView) this.recommendGoodsLoadingView.getValue();
        }

        public final void e(I recommendGoodsInformation) {
            if (recommendGoodsInformation == null) {
                j().setVisibility(this.j.isJapanese ? 0 : 8);
                k().setVisibility(8);
                q1.H(l(), R.animator.fade_in, 0, 0, null, null, 28, null);
                return;
            }
            k().setListData(recommendGoodsInformation);
            if (l().getVisibility() == 0) {
                q1.H(l(), R.animator.recommend_contents_fade_out, 0, 8, null, null, 24, null);
            }
            q1.H(k(), R.animator.recommend_contents_fade_in, 0, 0, null, null, 28, null);
            j().setVisibility(recommendGoodsInformation.b().isEmpty() ? 8 : 0);
        }

        public final ConstraintLayout f() {
            return (ConstraintLayout) this.buyHeaderContainer.getValue();
        }

        public final View g() {
            return (View) this.divider.getValue();
        }

        public final OlcHorizontalMenuRecyclerView h() {
            return (OlcHorizontalMenuRecyclerView) this.horizontalRecycler.getValue();
        }

        public final TextView i() {
            return (TextView) this.outParkMessage.getValue();
        }

        public final LinearLayout j() {
            return (LinearLayout) this.recommendGoodsLayout.getValue();
        }

        public final ClearEditTextView m() {
            return (ClearEditTextView) this.searchEditText.getValue();
        }

        public final TextView n() {
            return (TextView) this.searchLabel.getValue();
        }
    }

    /* JADX INFO: compiled from: BuyRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/a$d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lp9/P;", "view", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/buy/a;Lp9/P;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "Lg8/a;", "openState", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Lg8/a;)V", "a", "Lp9/P;", "getView", "()Lp9/P;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final P view;
        final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, P view) {
            super(view);
            C1346t.f(view, "view");
            this.b = aVar;
            this.view = view;
        }

        public final void e(Shop shop, g8.a openState) {
            C1346t.f(shop, "shop");
            C1346t.f(openState, "openState");
            this.view.b(shop, openState, R.integer.list_item_category_max_lines_card_and_tab, R.integer.list_item_shop_status_max_lines_card_and_tab, false);
        }
    }

    public a(Context context, InterfaceC1457a contentSelectListener) {
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.context = context;
        this.contentSelectListener = contentSelectListener;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        this.list = C1321q.k();
        this.openState = new g8.a(false, false, false, false, false, false, false, 127, (C1338k) null);
        this.moreClickListener = new Ka.a() { // from class: p9.e
            @Override // Ka.a
            public final Object invoke() {
                return a.t();
            }
        };
        this.onClickRecommendGoodsListener = new p() { // from class: p9.f
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return a.u((o0) obj, (n0) obj2);
            }
        };
        this.isJapanese = C1274c0.a.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(o0 o0Var, n0 n0Var) {
        C1346t.f(o0Var, "<unused var>");
        C1346t.f(n0Var, "<unused var>");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(a aVar) {
        aVar.contentSelectListener.e(l.e);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w(a aVar, c cVar) {
        Intent intentD = TpsWebViewActivity.INSTANCE.d(aVar.context);
        View itemView = ((RecyclerView.F) cVar).itemView;
        C1346t.e(itemView, "itemView");
        q1.v(itemView, intentD);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x(c cVar, a aVar) {
        View itemView = ((RecyclerView.F) cVar).itemView;
        C1346t.e(itemView, "itemView");
        q1.v(itemView, new Intent(GoodsBarcodeScanActivity.INSTANCE.a(aVar.context, true)));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(a aVar, c cVar, View view, MotionEvent motionEvent) {
        Context context = aVar.context;
        IBinder windowToken = view.getWindowToken();
        C1346t.e(windowToken, "getWindowToken(...)");
        C1936n.v(context, windowToken);
        cVar.m().clearFocus();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G z(a aVar, ClearEditTextView clearEditTextView, c cVar, int i) {
        if (i == 3) {
            Context context = aVar.context;
            IBinder windowToken = clearEditTextView.getWindowToken();
            C1346t.e(windowToken, "getWindowToken(...)");
            C1936n.v(context, windowToken);
            cVar.m().clearFocus();
            aVar.context.startActivity(TpsWebViewActivity.INSTANCE.g(aVar.context, clearEditTextView.getText()));
        }
        return G.a;
    }

    public final void A(boolean z) {
        if (this.isInPark == z) {
            return;
        }
        this.isInPark = z;
        notifyDataSetChanged();
    }

    public final void B(List<? extends Shop> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.list, value)) {
            return;
        }
        if (this.list.isEmpty() || value.size() != this.list.size() + 5 || !this.isShowFooter) {
            this.list = value;
            notifyDataSetChanged();
        } else {
            int size = this.list.size();
            this.list = value;
            notifyItemRangeInserted(size + 1, 5);
        }
    }

    public final void C(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.moreClickListener = aVar;
    }

    public final void D(p<? super o0, ? super n0, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickRecommendGoodsListener = pVar;
    }

    public final void E(g8.a value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        notifyDataSetChanged();
    }

    public final void F(I i) {
        if (C1346t.a(this.recommendGoodsInformation, i)) {
            return;
        }
        this.recommendGoodsInformation = i;
        notifyItemChanged(0);
    }

    public final void G(boolean z) {
        if (this.isShowFooter == z) {
            return;
        }
        this.isShowFooter = z;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        if (!this.isInPark) {
            return 1;
        }
        int size = this.list.size();
        return this.isShowFooter ? size + 2 : size + 1;
    }

    public int getItemViewType(int position) {
        if (position < 1) {
            return 0;
        }
        return position <= this.list.size() ? 1 : 3;
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (!(holder instanceof c)) {
            if (holder instanceof d) {
                ((d) holder).e(this.list.get(position - 1), this.openState);
            }
        } else {
            c cVar = (c) holder;
            cVar.g().setVisibility(this.isInPark ? 0 : 8);
            cVar.i().setVisibility(this.isInPark ? 8 : 0);
            cVar.e(this.recommendGoodsInformation);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType != 0) {
            if (viewType == 1) {
                return new d(this, new P(this.context, null, 0, 6, null));
            }
            if (viewType != 3) {
                throw new IllegalArgumentException("not support view_type:" + viewType);
            }
            View viewInflate = this.inflater.inflate(R.layout.list_item_more_footer, parent, false);
            C1346t.e(viewInflate, "inflate(...)");
            b bVar = new b(this, viewInflate);
            View itemView = ((RecyclerView.F) bVar).itemView;
            C1346t.e(itemView, "itemView");
            itemView.setOnClickListener(new X(this.moreClickListener));
            return bVar;
        }
        View viewInflate2 = this.inflater.inflate(R.layout.list_item_shop_header, parent, false);
        C1346t.e(viewInflate2, "inflate(...)");
        final c cVar = new c(this, viewInflate2);
        ArrayList arrayList = new ArrayList();
        if (v8.b.a.m() || !this.isJapanese) {
            cVar.n().setVisibility(8);
            cVar.m().setVisibility(8);
            cVar.j().setVisibility(8);
        } else {
            B3 b3 = new B3();
            b3.g(R.drawable.icon_buy_online_01);
            b3.f(this.context.getString(R.string.label_buy_shopping));
            b3.h(new Ka.a() { // from class: p9.g
                @Override // Ka.a
                public final Object invoke() {
                    return a.w(this.a, cVar);
                }
            });
            arrayList.add(b3);
            B3 b4 = new B3();
            b4.g(R.drawable.icon_barcode_scan_01);
            b4.f(this.context.getString(R.string.label_buy_scan));
            b4.h(new Ka.a() { // from class: p9.h
                @Override // Ka.a
                public final Object invoke() {
                    return a.x(cVar, this);
                }
            });
            arrayList.add(b4);
            cVar.f().setOnTouchListener(new View.OnTouchListener() { // from class: p9.i
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return a.y(this.a, cVar, view, motionEvent);
                }
            });
            final ClearEditTextView clearEditTextViewM = cVar.m();
            clearEditTextViewM.setEditorAction(new Ka.l() { // from class: p9.j
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return a.z(this.a, clearEditTextViewM, cVar, ((Integer) obj).intValue());
                }
            });
        }
        B3 b5 = new B3();
        b5.g(R.drawable.icon_72_sbp_blue);
        b5.f(this.context.getString(R.string.label_my_tab_fast_pass));
        b5.h(new Ka.a() { // from class: p9.k
            @Override // Ka.a
            public final Object invoke() {
                return a.v(this.a);
            }
        });
        arrayList.add(b5);
        OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerViewH = cVar.h();
        C3 c3 = new C3(this.context);
        c3.l(arrayList);
        olcHorizontalMenuRecyclerViewH.setButtonAdapter(c3);
        return cVar;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final p<o0, n0, G> s() {
        return this.onClickRecommendGoodsListener;
    }
}
