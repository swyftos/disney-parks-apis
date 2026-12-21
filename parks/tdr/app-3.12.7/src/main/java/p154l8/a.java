package p154l8;

import D7.RecommendGoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.recommendgoods.RecommendGoodsService;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RecommendGoodsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Ll8/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService;", "recommendGoodsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService;)V", "LD7/I;", "a", "()LD7/I;", "Ljp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final RecommendGoodsService recommendGoodsService;

    @p139k7.a
    public a(RecommendGoodsService recommendGoodsService) {
        C4448t.f(recommendGoodsService, "recommendGoodsService");
        this.recommendGoodsService = recommendGoodsService;
    }

    public final RecommendGoodsResponse a() throws ServerErrorException {
        RecommendGoodsResponse recommendGoodsResponseBody = this.recommendGoodsService.requestRecommendGoods().execute().body();
        if (recommendGoodsResponseBody != null) {
            return recommendGoodsResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }
}
