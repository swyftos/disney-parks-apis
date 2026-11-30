package pu;

import com.disney.wdpro.httpclient.e0;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import su.ClaimableProduct;
import su.DeleteAssignProductResponse;
import su.GetBleTokensResponse;
import su.GuestProductDetails;
import su.Product;
import su.ProductsResponse;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00042\u0006\u0010\u0003\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00042\u0006\u0010\u0003\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00042\u0006\u0010\u0003\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Lpu/m;", "", "Lpu/b;", "request", "Lcom/disney/wdpro/httpclient/e0;", "", "d", "(Lpu/b;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/d;", "Lsu/e;", "g", "(Lpu/d;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/f;", "Lsu/k;", "f", "(Lpu/f;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/h;", "Lsu/o;", "b", "(Lpu/h;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/j;", "Lsu/z;", "e", "(Lpu/j;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/l;", "Lsu/d;", "a", "(Lpu/l;)Lcom/disney/wdpro/httpclient/e0;", "Lpu/p;", "Lsu/x;", "c", "(Lpu/p;)Lcom/disney/wdpro/httpclient/e0;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface m {
    @NotNull
    e0<ClaimableProduct> a(@NotNull LookupProductPayload request);

    @NotNull
    e0<GuestProductDetails> b(@NotNull GetMagicBandPlusProductDetailsPayload request);

    @NotNull
    e0<Product> c(@NotNull UpdateProductStatePayload request);

    @NotNull
    e0<Unit> d(@NotNull AssignProductPayload request);

    @NotNull
    e0<ProductsResponse> e(@NotNull GetProductsPayload request);

    @NotNull
    e0<GetBleTokensResponse> f(@NotNull GetBleTokensPayload request);

    @NotNull
    e0<DeleteAssignProductResponse> g(@NotNull DeleteAssignProductPayload request);
}
