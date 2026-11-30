package lu;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.AssignableGuestResponse;
import su.GuestResponse;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Llu/f;", "Llu/e;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Llu/b;", "request", "Lcom/disney/wdpro/httpclient/e0;", "Lsu/c;", "b", "(Llu/b;)Lcom/disney/wdpro/httpclient/e0;", "Llu/d;", "Lsu/q;", "a", "(Llu/d;)Lcom/disney/wdpro/httpclient/e0;", "Llu/a;", "getAssignableGuestsController", "Llu/a;", "Llu/c;", "getGuestsController", "Llu/c;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements e {

    @NotNull
    private final a getAssignableGuestsController;

    @NotNull
    private final c getGuestsController;

    public f(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getAssignableGuestsController = new a(controllerConfiguration);
        this.getGuestsController = new c(controllerConfiguration);
    }

    @Override // lu.e
    @NotNull
    public e0<GuestResponse> a(@NotNull GetGuestsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getGuestsController.execute(request);
    }

    @Override // lu.e
    @NotNull
    public e0<AssignableGuestResponse> b(@NotNull GetAssignableGuestsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getAssignableGuestsController.execute(request);
    }
}
