package lj;

import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00062\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"Llj/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "value", "b", "([B)[B", ResidentOffersDataFactory.EMPTY_STRING, "maxSize", ResidentOffersDataFactory.EMPTY_STRING, "defaultValue", "c", "([BJLjava/lang/String;)[B", "Lwi/b;", "event", "a", "(Lwi/b;)Lwi/b;", "Ljava/io/ByteArrayOutputStream;", "Ljava/io/ByteArrayOutputStream;", "os", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkEventCompressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkEventCompressor.kt\ncom/contentsquare/android/error/analysis/apierror/v1/processors/NetworkEventCompressor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ByteArrayOutputStream os = new ByteArrayOutputStream();

    private final byte[] b(byte[] value) {
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "…".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        if (!Arrays.equals(value, bytes)) {
            byte[] bytes2 = ResidentOffersDataFactory.EMPTY_STRING.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            if (!Arrays.equals(value, bytes2)) {
                try {
                    return value != null ? i.a.a(value, this.os) : null;
                } catch (IOException e) {
                    new cj.c("NetworkEventCompressor").h("Error while gzipping api error details : " + e);
                    return null;
                } finally {
                    this.os.reset();
                }
            }
        }
        return value;
    }

    private final byte[] c(byte[] value, long maxSize, String defaultValue) {
        if (value == null) {
            return null;
        }
        if (value.length <= maxSize) {
            return value;
        }
        byte[] bytes = defaultValue.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @NotNull
    public final wi.b a(wi.b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        byte[] bArrB = b(c(event.getRequestBody(), 64000L, "…"));
        byte[] responseBody = event.getResponseBody();
        return wi.b.b(event, 0L, null, null, 0, 0L, 0L, bArrB, null, b(c(responseBody != null ? rj.a.d(responseBody) : null, 5000L, "…")), null, null, null, c(event.getCustomRequestHeaders(), 8000L, ResidentOffersDataFactory.EMPTY_STRING), c(event.getCustomResponseHeaders(), 8000L, ResidentOffersDataFactory.EMPTY_STRING), b(c(event.getQueryParameters(), AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, "…")), null, null, null, null, null, null, null, null, null, null, null, null, null, 268406463, null);
    }
}
