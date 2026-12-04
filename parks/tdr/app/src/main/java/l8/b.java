package l8;

import io.realm.M;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: RecommendFoodsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ll8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;", "recommendFoodsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "recommendFoodsResponse", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "c", "()Ljava/util/List;", "", "menuId", "b", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "a", "Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RecommendFoodsService recommendFoodsService;

    @p042o7.a
    public b(RecommendFoodsService recommendFoodsService) {
        t.f(recommendFoodsService, "recommendFoodsService");
        this.recommendFoodsService = recommendFoodsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(M m, RecommendFoodsResponse recommendFoodsResponse, M m2) {
        m.x1(RecommendFoodsInfo.class).w().a();
        m.x1(RecommendFoodsSalesFacility.class).w().a();
        m.x1(RecommendFoodsPrice.class).w().a();
        m.x1(RecommendFoodsPriceRange.class).w().a();
        m.x1(RecommendFoodsPriceInfo.class).w().a();
        m.x1(RecommendFoodsResponse.class).w().a();
        m.r1(recommendFoodsResponse);
    }

    public final RecommendFoodsInfo b(String menuId) {
        t.f(menuId, "menuId");
        M mC = z0.a.c();
        try {
            RecommendFoodsInfo recommendFoodsInfo = (RecommendFoodsInfo) mC.x1(RecommendFoodsInfo.class).t("menuId", menuId).x();
            RecommendFoodsInfo recommendFoodsInfo2 = recommendFoodsInfo != null ? (RecommendFoodsInfo) mC.U0(recommendFoodsInfo) : null;
            Ia.b.a(mC, (Throwable) null);
            return recommendFoodsInfo2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<RecommendFoodsInfo> c() {
        M mC = z0.a.c();
        try {
            List<RecommendFoodsInfo> listW0 = mC.W0(mC.x1(RecommendFoodsInfo.class).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final RecommendFoodsResponse d() {
        return (RecommendFoodsResponse) this.recommendFoodsService.requestRecommendFoods().execute().body();
    }

    public final void e(final RecommendFoodsResponse recommendFoodsResponse) {
        t.f(recommendFoodsResponse, "recommendFoodsResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: l8.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.f(mC, recommendFoodsResponse, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
