package lt;

import com.disney.wdpro.hawkeye.headless.agt.c;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.d;
import java.util.UUID;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import zm0.h0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Llt/a;", StringUtils.EMPTY, StringUtils.EMPTY, "c", "()Ljava/lang/String;", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "Lzm0/h0;", "Lys/c;", "e", "()Lzm0/h0;", "gestures", "Lot/a;", "b", "connectionStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "a", "handshakeStage", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/d;", "d", "()Lkotlinx/coroutines/flow/StateFlow;", "assetOtaState", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    h0<c> a();

    @NotNull
    h0<ot.a> b();

    @NotNull
    String c();

    @NotNull
    StateFlow<d> d();

    @NotNull
    h0<ys.c> e();

    @NotNull
    UUID getId();
}
