package nu;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.DeleteProductAssociationResponse;
import su.GuestProductAssociationResponse;
import su.GuestProductsResponse;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lnu/l;", "Lnu/k;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lnu/d;", "request", "Lcom/disney/wdpro/httpclient/e0;", "Lsu/f;", "a", "(Lnu/d;)Lcom/disney/wdpro/httpclient/e0;", "Lnu/j;", "Lsu/p;", "c", "(Lnu/j;)Lcom/disney/wdpro/httpclient/e0;", "Lnu/n;", "Lsu/n;", "b", "(Lnu/n;)Lcom/disney/wdpro/httpclient/e0;", "Lnu/a;", "assignProductV1Controller", "Lnu/a;", "Lnu/c;", "deleteGuestProductAssociationController", "Lnu/c;", "Lnu/e;", "getMagicBandPlusProductDetailsV1Controller", "Lnu/e;", "Lnu/g;", "getMagicbandPlusAssetsV1Controller", "Lnu/g;", "Lnu/i;", "getProductsV1Controller", "Lnu/i;", "Lnu/m;", "updateGuestProductAssociationController", "Lnu/m;", "Lnu/o;", "updatePackageAssetSelectionV1Controller", "Lnu/o;", "Lnu/q;", "updateProductStateV1Controller", "Lnu/q;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Override // nu.k
    @NotNull
    public e0<DeleteProductAssociationResponse> a(@NotNull DeleteGuestProductAssociationPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteGuestProductAssociationController.execute(request);
    }

    @Override // nu.k
    @NotNull
    public e0<GuestProductAssociationResponse> b(@NotNull UpdateGuestProductAssociationPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.updateGuestProductAssociationController.execute(request);
    }

    @Override // nu.k
    @NotNull
    public e0<GuestProductsResponse> c(@NotNull GetProductsV1Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductsV1Controller.execute(request);
    }
}
