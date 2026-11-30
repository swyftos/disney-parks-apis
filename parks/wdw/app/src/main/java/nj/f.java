package nj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010*\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-¨\u00063"}, d2 = {"Lnj/f;", ResidentOffersDataFactory.EMPTY_STRING, "Ljj/b;", "symmetricCryptor", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "plainHeaders", "headersToEncrypt", "standardHeaders", "Lmj/e;", "type", "<init>", "(Ljj/b;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lmj/e;)V", "Lnj/d;", "b", "()Lnj/d;", "Lmj/d;", "telemetrySender", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lmj/d;)V", "Ljj/b;", "getSymmetricCryptor", "()Ljj/b;", "Ljava/util/Map;", "getPlainHeaders", "()Ljava/util/Map;", "c", "getHeadersToEncrypt", "d", "getStandardHeaders", "e", "Lmj/e;", "getType", "()Lmj/e;", ResidentOffersDataFactory.EMPTY_STRING, "f", "J", "standardSize", "g", "encryptedSize", "h", "plainSize", ResidentOffersDataFactory.EMPTY_STRING, "i", "Z", "shouldCollectPlainHeaders", "j", "shouldCollectEncryptedHeaders", "k", "shouldCollectStandardHeaders", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/Truncator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,201:1\n1#2:202\n483#3,7:203\n*S KotlinDebug\n*F\n+ 1 HeaderCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/Truncator\n*L\n99#1:203,7\n*E\n"})
final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final jj.b symmetricCryptor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> plainHeaders;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> headersToEncrypt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> standardHeaders;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final mj.e type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long standardSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long encryptedSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long plainSize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean shouldCollectPlainHeaders;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean shouldCollectEncryptedHeaders;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean shouldCollectStandardHeaders;

    public f(jj.b bVar, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, mj.e eVar) {
        Intrinsics.checkNotNullParameter(bVar, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(map, "plainHeaders");
        Intrinsics.checkNotNullParameter(map2, "headersToEncrypt");
        Intrinsics.checkNotNullParameter(map3, "standardHeaders");
        Intrinsics.checkNotNullParameter(eVar, "type");
        this.symmetricCryptor = bVar;
        this.plainHeaders = map;
        this.headersToEncrypt = map2;
        this.standardHeaders = map3;
        this.type = eVar;
        long jH = b.h(map3);
        this.standardSize = jH;
        long jH2 = b.h(map2);
        this.encryptedSize = jH2;
        long jH3 = b.h(map);
        this.plainSize = jH3;
        this.shouldCollectPlainHeaders = jH3 < 8000;
        long j = jH3 + jH2;
        this.shouldCollectEncryptedHeaders = j < 8000;
        this.shouldCollectStandardHeaders = j + jH < 8000;
    }

    public final void a(mj.d telemetrySender) {
        mj.d dVar;
        Intrinsics.checkNotNullParameter(telemetrySender, "telemetrySender");
        if (this.shouldCollectPlainHeaders) {
            dVar = telemetrySender;
        } else {
            dVar = telemetrySender;
            dVar.c(this.type == mj.e.REQUEST ? "plain_request_headers_max_size_exceeded" : "plain_response_headers_max_size_exceeded", this.plainSize, 8000L);
        }
        if (this.shouldCollectEncryptedHeaders) {
            return;
        }
        dVar.c(this.type == mj.e.REQUEST ? "encrypted_request_headers_max_size_exceeded" : "encrypted_response_headers_max_size_exceeded", this.encryptedSize, 8000 - this.plainSize);
    }

    @NotNull
    public final d b() {
        Map<String, String> mapE;
        Map<String, String> mapE2 = null;
        if (this.shouldCollectPlainHeaders) {
            mapE = this.plainHeaders;
            if (mapE.isEmpty()) {
                mapE = null;
            }
        } else {
            mapE = ij.a.a.e();
        }
        Map<String, String> map = this.headersToEncrypt;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!StringsKt.isBlank(entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        byte[] bArrF = this.shouldCollectEncryptedHeaders ? linkedHashMap.isEmpty() ? null : b.f(this.symmetricCryptor, linkedHashMap) : ij.a.a.d();
        if (this.shouldCollectStandardHeaders) {
            Map<String, String> map2 = this.standardHeaders;
            if (!map2.isEmpty()) {
                mapE2 = map2;
            }
        } else {
            mapE2 = ij.a.a.e();
        }
        return new d(mapE, bArrF, mapE2);
    }
}
