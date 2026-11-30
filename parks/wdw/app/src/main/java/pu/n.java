package pu;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.ClaimableProduct;
import su.DeleteAssignProductResponse;
import su.GetBleTokensResponse;
import su.GuestProductDetails;
import su.Product;
import su.ProductsResponse;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\b2\u0006\u0010\u0007\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\b2\u0006\u0010\u0007\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\b2\u0006\u0010\u0007\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lpu/n;", "Lpu/m;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lpu/b;", "request", "Lcom/disney/wdpro/httpclient/e0;", "", "d", "(Lpu/b;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/d;", "Lsu/e;", "g", "(Lpu/d;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/f;", "Lsu/k;", "f", "(Lpu/f;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/h;", "Lsu/o;", "b", "(Lpu/h;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/j;", "Lsu/z;", "e", "(Lpu/j;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/l;", "Lsu/d;", "a", "(Lpu/l;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/p;", "Lsu/x;", "c", "(Lpu/p;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/a;", "assignProductController", "Lpu/a;", "Lpu/c;", "deleteAssignProductController", "Lpu/c;", "Lpu/e;", "getBleTokensController", "Lpu/e;", "Lpu/g;", "getMagicBandPlusProductDetailsController", "Lpu/g;", "Lpu/i;", "getProductsController", "Lpu/i;", "Lpu/k;", "lookupProductController", "Lpu/k;", "Lpu/o;", "updateProductStateController", "Lpu/o;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n implements m {

    @NotNull
    private final a assignProductController;

    @NotNull
    private final c deleteAssignProductController;

    @NotNull
    private final e getBleTokensController;

    @NotNull
    private final g getMagicBandPlusProductDetailsController;

    @NotNull
    private final i getProductsController;

    @NotNull
    private final k lookupProductController;

    @NotNull
    private final o updateProductStateController;

    public n(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.assignProductController = new a(controllerConfiguration);
        this.deleteAssignProductController = new c(controllerConfiguration);
        this.getBleTokensController = new e(controllerConfiguration);
        this.getMagicBandPlusProductDetailsController = new g(controllerConfiguration);
        this.getProductsController = new i(controllerConfiguration);
        this.lookupProductController = new k(controllerConfiguration);
        this.updateProductStateController = new o(controllerConfiguration);
    }

    @Override // pu.m
    @NotNull
    public e0<ClaimableProduct> a(@NotNull LookupProductPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.lookupProductController.execute(request);
    }

    @Override // pu.m
    @NotNull
    public e0<GuestProductDetails> b(@NotNull GetMagicBandPlusProductDetailsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getMagicBandPlusProductDetailsController.execute(request);
    }

    @Override // pu.m
    @NotNull
    public e0<Product> c(@NotNull UpdateProductStatePayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.updateProductStateController.execute(request);
    }

    @Override // pu.m
    @NotNull
    public e0<Unit> d(@NotNull AssignProductPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.assignProductController.execute(request);
    }

    @Override // pu.m
    @NotNull
    public e0<ProductsResponse> e(@NotNull GetProductsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductsController.execute(request);
    }

    @Override // pu.m
    @NotNull
    public e0<GetBleTokensResponse> f(@NotNull GetBleTokensPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getBleTokensController.execute(request);
    }

    @Override // pu.m
    @NotNull
    public e0<DeleteAssignProductResponse> g(@NotNull DeleteAssignProductPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteAssignProductController.execute(request);
    }
}
