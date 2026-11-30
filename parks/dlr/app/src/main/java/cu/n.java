package cu;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import fu.ClaimableProduct;
import fu.DeleteAssignProductResponse;
import fu.GuestProductDetails;
import fu.Product;
import fu.ProductsResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\b2\u0006\u0010\u0007\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\b2\u0006\u0010\u0007\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcu/n;", "Lcu/m;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcu/b;", "request", "Lcom/disney/wdpro/httpclient/f0;", StringUtils.EMPTY, "a", "(Lcu/b;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/d;", "Lfu/e;", "d", "(Lcu/d;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/h;", "Lfu/o;", "b", "(Lcu/h;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/j;", "Lfu/z;", "f", "(Lcu/j;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/l;", "Lfu/d;", "e", "(Lcu/l;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/p;", "Lfu/x;", "c", "(Lcu/p;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/a;", "assignProductController", "Lcu/a;", "Lcu/c;", "deleteAssignProductController", "Lcu/c;", "Lcu/e;", "getBleTokensController", "Lcu/e;", "Lcu/g;", "getMagicBandPlusProductDetailsController", "Lcu/g;", "Lcu/i;", "getProductsController", "Lcu/i;", "Lcu/k;", "lookupProductController", "Lcu/k;", "Lcu/o;", "updateProductStateController", "Lcu/o;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Override // cu.m
    @NotNull
    public f0<Unit> a(@NotNull AssignProductPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.assignProductController.execute(request);
    }

    @Override // cu.m
    @NotNull
    public f0<GuestProductDetails> b(@NotNull GetMagicBandPlusProductDetailsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getMagicBandPlusProductDetailsController.execute(request);
    }

    @Override // cu.m
    @NotNull
    public f0<Product> c(@NotNull UpdateProductStatePayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.updateProductStateController.execute(request);
    }

    @Override // cu.m
    @NotNull
    public f0<DeleteAssignProductResponse> d(@NotNull DeleteAssignProductPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteAssignProductController.execute(request);
    }

    @Override // cu.m
    @NotNull
    public f0<ClaimableProduct> e(@NotNull LookupProductPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.lookupProductController.execute(request);
    }

    @Override // cu.m
    @NotNull
    public f0<ProductsResponse> f(@NotNull GetProductsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductsController.execute(request);
    }
}
