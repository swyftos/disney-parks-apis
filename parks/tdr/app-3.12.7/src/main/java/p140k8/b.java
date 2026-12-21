package p140k8;

import io.realm.M;
import java.io.IOException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: RecommendFoodsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lk8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;", "recommendFoodsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;", "recommendFoodsResponse", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RecommendFoodsResponse;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "c", "()Ljava/util/List;", "", "menuId", "b", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "a", "Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final RecommendFoodsService recommendFoodsService;

    @a
    public b(RecommendFoodsService recommendFoodsService) {
        C4448t.f(recommendFoodsService, "recommendFoodsService");
        this.recommendFoodsService = recommendFoodsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(M m10, RecommendFoodsResponse recommendFoodsResponse, M m11) {
        m10.x1(RecommendFoodsInfo.class).w().a();
        m10.x1(RecommendFoodsSalesFacility.class).w().a();
        m10.x1(RecommendFoodsPrice.class).w().a();
        m10.x1(RecommendFoodsPriceRange.class).w().a();
        m10.x1(RecommendFoodsPriceInfo.class).w().a();
        m10.x1(RecommendFoodsResponse.class).w().a();
        m10.r1(recommendFoodsResponse);
    }

    public final RecommendFoodsInfo b(String menuId) throws IOException {
        C4448t.f(menuId, "menuId");
        M mC = B0.f46809a.c();
        try {
            RecommendFoodsInfo recommendFoodsInfo = (RecommendFoodsInfo) mC.x1(RecommendFoodsInfo.class).t("menuId", menuId).x();
            RecommendFoodsInfo recommendFoodsInfo2 = recommendFoodsInfo != null ? (RecommendFoodsInfo) mC.N0(recommendFoodsInfo) : null;
            Ia.b.a(mC, null);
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

    public final List<RecommendFoodsInfo> c() throws IOException {
        M mC = B0.f46809a.c();
        try {
            List<RecommendFoodsInfo> listW0 = mC.W0(mC.x1(RecommendFoodsInfo.class).w());
            Ia.b.a(mC, null);
            C4448t.e(listW0, "use(...)");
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
        return this.recommendFoodsService.requestRecommendFoods().execute().body();
    }

    public final void e(final RecommendFoodsResponse recommendFoodsResponse) throws IOException {
        C4448t.f(recommendFoodsResponse, "recommendFoodsResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: k8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.f(mC, recommendFoodsResponse, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
