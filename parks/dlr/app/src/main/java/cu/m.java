package cu;

import com.disney.wdpro.httpclient.f0;
import fu.ClaimableProduct;
import fu.DeleteAssignProductResponse;
import fu.GuestProductDetails;
import fu.Product;
import fu.ProductsResponse;
import kotlin.Metadata;
import kotlin.Unit;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00042\u0006\u0010\u0003\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00042\u0006\u0010\u0003\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcu/m;", StringUtils.EMPTY, "Lcu/b;", "request", "Lcom/disney/wdpro/httpclient/f0;", StringUtils.EMPTY, "a", "(Lcu/b;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/d;", "Lfu/e;", "d", "(Lcu/d;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/h;", "Lfu/o;", "b", "(Lcu/h;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/j;", "Lfu/z;", "f", "(Lcu/j;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/l;", "Lfu/d;", "e", "(Lcu/l;)Lcom/disney/wdpro/httpclient/f0;", "Lcu/p;", "Lfu/x;", "c", "(Lcu/p;)Lcom/disney/wdpro/httpclient/f0;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface m {
    @NotNull
    f0<Unit> a(@NotNull AssignProductPayload request);

    @NotNull
    f0<GuestProductDetails> b(@NotNull GetMagicBandPlusProductDetailsPayload request);

    @NotNull
    f0<Product> c(@NotNull UpdateProductStatePayload request);

    @NotNull
    f0<DeleteAssignProductResponse> d(@NotNull DeleteAssignProductPayload request);

    @NotNull
    f0<ClaimableProduct> e(@NotNull LookupProductPayload request);

    @NotNull
    f0<ProductsResponse> f(@NotNull GetProductsPayload request);
}
