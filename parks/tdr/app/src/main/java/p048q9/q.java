package p048q9;

import Ka.a;
import Ka.l;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p042o9.Y1;
import p066w8.u;
import p079za.G;

/* JADX INFO: compiled from: EatTabScreenDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR(\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lq9/q;", "Lo9/Y1;", "Lw8/u;", "displayType", "Lza/G;", "d", "(Lw8/u;)V", "Lkotlin/Function0;", "a", "()LKa/a;", "setOnRestaurantReservationSelectListener", "(LKa/a;)V", "onRestaurantReservationSelectListener", "e", "setOnShowRestaurantReservationSelectListener", "onShowRestaurantReservationSelectListener", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "l", "()LKa/l;", "setOnClickRecommendFoodsListener", "(LKa/l;)V", "onClickRecommendFoodsListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface q extends Y1 {
    a<G> a();

    void d(u displayType);

    a<G> e();

    l<RecommendFoodsInfo, G> l();
}
