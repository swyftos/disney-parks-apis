package xt;

import au.l;
import bu.d;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import cu.n;
import fp.Breadcrumb;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yt.f;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lxt/b;", "Lxt/a;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", Breadcrumb.ENVIRONMENT, "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "interceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "maHeaderProvider", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lyt/f;", "g", "()Lyt/f;", "Lzt/b;", "e", "()Lzt/b;", "Lau/l;", "f", "()Lau/l;", "Lbu/d;", "h", "()Lbu/d;", "Lcu/n;", "i", "()Lcu/n;", "guestResource", "Lyt/f;", "guestPinResource", "Lzt/b;", "guestProductResource", "Lau/l;", "magicBandPlusResource", "Lbu/d;", "productsResource", "Lcu/n;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final zt.b guestPinResource;

    @NotNull
    private final l guestProductResource;

    @NotNull
    private final f guestResource;

    @NotNull
    private final d magicBandPlusResource;

    @NotNull
    private final n productsResource;

    @Inject
    public b(@NotNull com.disney.wdpro.httpclient.l lVar, @NotNull MAServicesEnvironment mAServicesEnvironment, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @NotNull MAHeaderProvider mAHeaderProvider, @NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(mAServicesEnvironment, Breadcrumb.ENVIRONMENT);
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(jVar, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptorProvider, "interceptorProvider");
        Intrinsics.checkNotNullParameter(mAHeaderProvider, "maHeaderProvider");
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.guestResource = new f(controllerConfiguration);
        this.guestPinResource = new zt.b(controllerConfiguration);
        this.guestProductResource = new l(controllerConfiguration);
        this.magicBandPlusResource = new d(controllerConfiguration);
        this.productsResource = new n(controllerConfiguration);
    }

    @Override // xt.a
    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
    public zt.b b() {
        return this.guestPinResource;
    }

    @Override // xt.a
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public l c() {
        return this.guestProductResource;
    }

    @Override // xt.a
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter and merged with bridge method [inline-methods] */
    public f guestResource() {
        return this.guestResource;
    }

    @Override // xt.a
    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
    public d d() {
        return this.magicBandPlusResource;
    }

    @Override // xt.a
    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter and merged with bridge method [inline-methods] */
    public n a() {
        return this.productsResource;
    }

    public /* synthetic */ b(com.disney.wdpro.httpclient.l lVar, MAServicesEnvironment mAServicesEnvironment, h hVar, j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, ControllerConfiguration controllerConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, mAServicesEnvironment, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, (i & 128) != 0 ? new ControllerConfiguration(mAServicesEnvironment, lVar, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, false, 128, (DefaultConstructorMarker) null) : controllerConfiguration);
    }
}
