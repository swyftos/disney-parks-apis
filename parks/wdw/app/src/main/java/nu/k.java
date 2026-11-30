package nu;

import com.disney.wdpro.httpclient.e0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import su.DeleteProductAssociationResponse;
import su.GuestProductAssociationResponse;
import su.GuestProductsResponse;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lnu/k;", "", "Lnu/d;", "request", "Lcom/disney/wdpro/httpclient/e0;", "Lsu/f;", "a", "(Lnu/d;)Lcom/disney/wdpro/httpclient/e0;", "Lnu/j;", "Lsu/p;", "c", "(Lnu/j;)Lcom/disney/wdpro/httpclient/e0;", "Lnu/n;", "Lsu/n;", "b", "(Lnu/n;)Lcom/disney/wdpro/httpclient/e0;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface k {
    @NotNull
    e0<DeleteProductAssociationResponse> a(@NotNull DeleteGuestProductAssociationPayload request);

    @NotNull
    e0<GuestProductAssociationResponse> b(@NotNull UpdateGuestProductAssociationPayload request);

    @NotNull
    e0<GuestProductsResponse> c(@NotNull GetProductsV1Payload request);
}
