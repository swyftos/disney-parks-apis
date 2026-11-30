package zt;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lzt/b;", "Lzt/a;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lzt/d;", "request", "Lcom/disney/wdpro/httpclient/f0;", StringUtils.EMPTY, "a", "(Lzt/d;)Lcom/disney/wdpro/httpclient/f0;", "Lzt/c;", "updateGuestPinController", "Lzt/c;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final c updateGuestPinController;

    public b(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.updateGuestPinController = new c(controllerConfiguration);
    }

    @Override // zt.a
    @NotNull
    public f0<Unit> a(@NotNull UpdateGuestPinPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.updateGuestPinController.execute(request);
    }
}
