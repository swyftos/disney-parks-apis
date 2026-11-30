package z30;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t30.CustomHeader;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0016¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016¨\u0006\u0017"}, d2 = {"Lz30/a;", "Lcom/disney/wdpro/httpclient/w;", "", "Lt30/a;", "customHeadersMap", "<init>", "(Ljava/util/List;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomHeaderInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomHeaderInterceptor.kt\ncom/disney/wdpro/park/httpclient/interceptors/CustomHeaderInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1869#2,2:27\n*S KotlinDebug\n*F\n+ 1 CustomHeaderInterceptor.kt\ncom/disney/wdpro/park/httpclient/interceptors/CustomHeaderInterceptor\n*L\n14#1:27,2\n*E\n"})
public final class a implements w {
    public static final int $stable = 8;

    @NotNull
    private final List<CustomHeader> customHeadersMap;

    public a(@NotNull List<CustomHeader> list) {
        Intrinsics.checkNotNullParameter(list, "customHeadersMap");
        this.customHeadersMap = list;
    }

    public void intercept(@Nullable d0<?> request) {
        for (CustomHeader customHeader : this.customHeadersMap) {
            String key = customHeader.getKey();
            String value = customHeader.getValue();
            if (request != null) {
                request.k(key, value);
            }
        }
    }

    public boolean interceptResponse(int statusCode) {
        return false;
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(@Nullable f0<?> response) {
    }
}
