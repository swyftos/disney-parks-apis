package au;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import fu.DeleteProductAssociationResponse;
import fu.GuestProductAssociationResponse;
import fu.GuestProductsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lau/l;", "Lau/k;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lau/d;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lfu/f;", "a", "(Lau/d;)Lcom/disney/wdpro/httpclient/f0;", "Lau/j;", "Lfu/p;", "b", "(Lau/j;)Lcom/disney/wdpro/httpclient/f0;", "Lau/n;", "Lfu/n;", "c", "(Lau/n;)Lcom/disney/wdpro/httpclient/f0;", "Lau/a;", "assignProductV1Controller", "Lau/a;", "Lau/c;", "deleteGuestProductAssociationController", "Lau/c;", "Lau/e;", "getMagicBandPlusProductDetailsV1Controller", "Lau/e;", "Lau/g;", "getMagicbandPlusAssetsV1Controller", "Lau/g;", "Lau/i;", "getProductsV1Controller", "Lau/i;", "Lau/m;", "updateGuestProductAssociationController", "Lau/m;", "Lau/o;", "updatePackageAssetSelectionV1Controller", "Lau/o;", "Lau/q;", "updateProductStateV1Controller", "Lau/q;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l implements k {

    @NotNull
    private final a assignProductV1Controller;

    @NotNull
    private final c deleteGuestProductAssociationController;

    @NotNull
    private final e getMagicBandPlusProductDetailsV1Controller;

    @NotNull
    private final g getMagicbandPlusAssetsV1Controller;

    @NotNull
    private final i getProductsV1Controller;

    @NotNull
    private final m updateGuestProductAssociationController;

    @NotNull
    private final o updatePackageAssetSelectionV1Controller;

    @NotNull
    private final q updateProductStateV1Controller;

    public l(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.assignProductV1Controller = new a(controllerConfiguration);
        this.deleteGuestProductAssociationController = new c(controllerConfiguration);
        this.getMagicBandPlusProductDetailsV1Controller = new e(controllerConfiguration);
        this.getMagicbandPlusAssetsV1Controller = new g(controllerConfiguration);
        this.getProductsV1Controller = new i(controllerConfiguration);
        this.updateGuestProductAssociationController = new m(controllerConfiguration);
        this.updatePackageAssetSelectionV1Controller = new o(controllerConfiguration);
        this.updateProductStateV1Controller = new q(controllerConfiguration);
    }

    @Override // au.k
    @NotNull
    public f0<DeleteProductAssociationResponse> a(@NotNull DeleteGuestProductAssociationPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteGuestProductAssociationController.execute(request);
    }

    @Override // au.k
    @NotNull
    public f0<GuestProductsResponse> b(@NotNull GetProductsV1Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductsV1Controller.execute(request);
    }

    @Override // au.k
    @NotNull
    public f0<GuestProductAssociationResponse> c(@NotNull UpdateGuestProductAssociationPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.updateGuestProductAssociationController.execute(request);
    }
}
