package wi;

import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c\u0012\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0000¢\u0006\u0004\b,\u0010-J¸\u0003\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00101R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u00106\u001a\u0004\b8\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010+R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u00104R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\b?\u00104R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bG\u0010A\u001a\u0004\bH\u0010CR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010FR%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bO\u0010L\u001a\u0004\bP\u0010NR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bQ\u0010A\u001a\u0004\b9\u0010CR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bR\u0010A\u001a\u0004\b<\u0010CR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bS\u0010A\u001a\u0004\bS\u0010CR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bB\u0010A\u001a\u0004\bG\u0010CR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bT\u0010A\u001a\u0004\b>\u0010CR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010U\u001a\u0004\b@\u0010VR%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bW\u0010L\u001a\u0004\bW\u0010NR%\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010L\u001a\u0004\bX\u0010NR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u00106\u001a\u0004\bY\u00101R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bI\u0010\\R%\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bJ\u0010L\u001a\u0004\bQ\u0010NR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bX\u0010A\u001a\u0004\bT\u0010CR%\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b?\u0010L\u001a\u0004\bR\u0010NR\u0019\u0010!\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bY\u0010A\u001a\u0004\bZ\u0010CR%\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bM\u0010L\u001a\u0004\bK\u0010NR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bP\u0010L\u001a\u0004\bO\u0010N¨\u0006]"}, d2 = {"Lwi/b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "timestampMs", ResidentOffersDataFactory.EMPTY_STRING, "httpMethod", "url", ResidentOffersDataFactory.EMPTY_STRING, "statusCode", "requestTime", "responseTime", ResidentOffersDataFactory.EMPTY_STRING, "requestBody", "requestBodySize", "responseBody", "responseBodySize", ResidentOffersDataFactory.EMPTY_STRING, "standardRequestHeaders", "standardResponseHeaders", "customRequestHeaders", "customResponseHeaders", "queryParameters", "initializationVector", "encryptedSymmetricKey", "encryptionPublicKeyId", "requestHeaders", "responseHeaders", "source", ResidentOffersDataFactory.EMPTY_STRING, "matchingBodyContents", "plainRequestBodyAttributes", "requestBodyAttributes", "plainResponseBodyAttributes", "responseBodyAttributes", "plainCustomRequestHeaders", "plainCustomResponseHeaders", "<init>", "(JLjava/lang/String;Ljava/lang/String;IJJ[BLjava/lang/Integer;[BLjava/lang/Integer;Ljava/util/Map;Ljava/util/Map;[B[B[B[B[BLjava/lang/Long;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;[BLjava/util/Map;[BLjava/util/Map;Ljava/util/Map;)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "c", "()Lwi/b;", "a", "(JLjava/lang/String;Ljava/lang/String;IJJ[BLjava/lang/Integer;[BLjava/lang/Integer;Ljava/util/Map;Ljava/util/Map;[B[B[B[B[BLjava/lang/Long;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;[BLjava/util/Map;[BLjava/util/Map;Ljava/util/Map;)Lwi/b;", "toString", "()Ljava/lang/String;", "J", "D", "()J", "b", "Ljava/lang/String;", "h", "E", "d", "I", "C", "e", "t", "f", "y", "g", "[B", "p", "()[B", "Ljava/lang/Integer;", "r", "()Ljava/lang/Integer;", "i", "u", "j", "w", "k", "Ljava/util/Map;", "A", "()Ljava/util/Map;", "l", "B", "m", "n", "o", "q", "Ljava/lang/Long;", "()Ljava/lang/Long;", "s", "x", "z", "v", "Ljava/util/List;", "()Ljava/util/List;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> plainCustomRequestHeaders;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> plainCustomResponseHeaders;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long timestampMs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String httpMethod;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int statusCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long requestTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long responseTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final byte[] requestBody;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final Integer requestBodySize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final byte[] responseBody;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private final Integer responseBodySize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> standardRequestHeaders;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> standardResponseHeaders;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private final byte[] customRequestHeaders;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private final byte[] customResponseHeaders;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private final byte[] queryParameters;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private final byte[] initializationVector;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private final byte[] encryptedSymmetricKey;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private final Long encryptionPublicKeyId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> requestHeaders;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> responseHeaders;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final String source;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    private final List<String> matchingBodyContents;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> plainRequestBodyAttributes;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    private final byte[] requestBodyAttributes;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> plainResponseBodyAttributes;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @Nullable
    private final byte[] responseBodyAttributes;

    public b(long j, String str, String str2, int i, long j2, long j3, byte[] bArr, Integer num, byte[] bArr2, Integer num2, Map<String, String> map, Map<String, String> map2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, Long l, Map<String, String> map3, Map<String, String> map4, String str3, List<String> list, Map<String, String> map5, byte[] bArr8, Map<String, String> map6, byte[] bArr9, Map<String, String> map7, Map<String, String> map8) {
        Intrinsics.checkNotNullParameter(str, "httpMethod");
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(str3, "source");
        this.timestampMs = j;
        this.httpMethod = str;
        this.url = str2;
        this.statusCode = i;
        this.requestTime = j2;
        this.responseTime = j3;
        this.requestBody = bArr;
        this.requestBodySize = num;
        this.responseBody = bArr2;
        this.responseBodySize = num2;
        this.standardRequestHeaders = map;
        this.standardResponseHeaders = map2;
        this.customRequestHeaders = bArr3;
        this.customResponseHeaders = bArr4;
        this.queryParameters = bArr5;
        this.initializationVector = bArr6;
        this.encryptedSymmetricKey = bArr7;
        this.encryptionPublicKeyId = l;
        this.requestHeaders = map3;
        this.responseHeaders = map4;
        this.source = str3;
        this.matchingBodyContents = list;
        this.plainRequestBodyAttributes = map5;
        this.requestBodyAttributes = bArr8;
        this.plainResponseBodyAttributes = map6;
        this.responseBodyAttributes = bArr9;
        this.plainCustomRequestHeaders = map7;
        this.plainCustomResponseHeaders = map8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b b(b bVar, long j, String str, String str2, int i, long j2, long j3, byte[] bArr, Integer num, byte[] bArr2, Integer num2, Map map, Map map2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, Long l, Map map3, Map map4, String str3, List list, Map map5, byte[] bArr8, Map map6, byte[] bArr9, Map map7, Map map8, int i2, Object obj) {
        Map map9;
        Map map10;
        long j4 = (i2 & 1) != 0 ? bVar.timestampMs : j;
        String str4 = (i2 & 2) != 0 ? bVar.httpMethod : str;
        String str5 = (i2 & 4) != 0 ? bVar.url : str2;
        int i3 = (i2 & 8) != 0 ? bVar.statusCode : i;
        long j5 = (i2 & 16) != 0 ? bVar.requestTime : j2;
        long j10 = (i2 & 32) != 0 ? bVar.responseTime : j3;
        byte[] bArr10 = (i2 & 64) != 0 ? bVar.requestBody : bArr;
        Integer num3 = (i2 & 128) != 0 ? bVar.requestBodySize : num;
        byte[] bArr11 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? bVar.responseBody : bArr2;
        Integer num4 = (i2 & 512) != 0 ? bVar.responseBodySize : num2;
        Map map11 = (i2 & 1024) != 0 ? bVar.standardRequestHeaders : map;
        long j11 = j4;
        Map map12 = (i2 & RecyclerView.n.FLAG_MOVED) != 0 ? bVar.standardResponseHeaders : map2;
        byte[] bArr12 = (i2 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? bVar.customRequestHeaders : bArr3;
        Map map13 = map12;
        byte[] bArr13 = (i2 & 8192) != 0 ? bVar.customResponseHeaders : bArr4;
        byte[] bArr14 = (i2 & 16384) != 0 ? bVar.queryParameters : bArr5;
        byte[] bArr15 = (i2 & 32768) != 0 ? bVar.initializationVector : bArr6;
        byte[] bArr16 = (i2 & 65536) != 0 ? bVar.encryptedSymmetricKey : bArr7;
        Long l2 = (i2 & 131072) != 0 ? bVar.encryptionPublicKeyId : l;
        Map map14 = (i2 & 262144) != 0 ? bVar.requestHeaders : map3;
        Map map15 = (i2 & 524288) != 0 ? bVar.responseHeaders : map4;
        String str6 = (i2 & 1048576) != 0 ? bVar.source : str3;
        List list2 = (i2 & 2097152) != 0 ? bVar.matchingBodyContents : list;
        Map map16 = (i2 & 4194304) != 0 ? bVar.plainRequestBodyAttributes : map5;
        byte[] bArr17 = (i2 & 8388608) != 0 ? bVar.requestBodyAttributes : bArr8;
        Map map17 = (i2 & 16777216) != 0 ? bVar.plainResponseBodyAttributes : map6;
        byte[] bArr18 = (i2 & 33554432) != 0 ? bVar.responseBodyAttributes : bArr9;
        Map map18 = (i2 & 67108864) != 0 ? bVar.plainCustomRequestHeaders : map7;
        if ((i2 & 134217728) != 0) {
            map10 = map18;
            map9 = bVar.plainCustomResponseHeaders;
        } else {
            map9 = map8;
            map10 = map18;
        }
        return bVar.a(j11, str4, str5, i3, j5, j10, bArr10, num3, bArr11, num4, map11, map13, bArr12, bArr13, bArr14, bArr15, bArr16, l2, map14, map15, str6, list2, map16, bArr17, map17, bArr18, map10, map9);
    }

    @Nullable
    public final Map<String, String> A() {
        return this.standardRequestHeaders;
    }

    @Nullable
    public final Map<String, String> B() {
        return this.standardResponseHeaders;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    @NotNull
    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final b a(long timestampMs, String httpMethod, String url, int statusCode, long requestTime, long responseTime, byte[] requestBody, Integer requestBodySize, byte[] responseBody, Integer responseBodySize, Map<String, String> standardRequestHeaders, Map<String, String> standardResponseHeaders, byte[] customRequestHeaders, byte[] customResponseHeaders, byte[] queryParameters, byte[] initializationVector, byte[] encryptedSymmetricKey, Long encryptionPublicKeyId, Map<String, String> requestHeaders, Map<String, String> responseHeaders, String source, List<String> matchingBodyContents, Map<String, String> plainRequestBodyAttributes, byte[] requestBodyAttributes, Map<String, String> plainResponseBodyAttributes, byte[] responseBodyAttributes, Map<String, String> plainCustomRequestHeaders, Map<String, String> plainCustomResponseHeaders) {
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(source, "source");
        return new b(timestampMs, httpMethod, url, statusCode, requestTime, responseTime, requestBody, requestBodySize, responseBody, responseBodySize, standardRequestHeaders, standardResponseHeaders, customRequestHeaders, customResponseHeaders, queryParameters, initializationVector, encryptedSymmetricKey, encryptionPublicKeyId, requestHeaders, responseHeaders, source, matchingBodyContents, plainRequestBodyAttributes, requestBodyAttributes, plainResponseBodyAttributes, responseBodyAttributes, plainCustomRequestHeaders, plainCustomResponseHeaders);
    }

    @NotNull
    public final b c() {
        return b(this, 0L, null, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 267386943, null);
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getCustomRequestHeaders() {
        return this.customRequestHeaders;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final byte[] getCustomResponseHeaders() {
        return this.customResponseHeaders;
    }

    public boolean equals(Object other) {
        byte[] bArr;
        byte[] bArr2;
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(b.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.contentsquare.android.core.communication.error.analysis.NetworkEvent");
        b bVar = (b) other;
        if (this.timestampMs != bVar.timestampMs || !Intrinsics.areEqual(this.httpMethod, bVar.httpMethod) || !Intrinsics.areEqual(this.url, bVar.url) || this.statusCode != bVar.statusCode || this.requestTime != bVar.requestTime || this.responseTime != bVar.responseTime || !Intrinsics.areEqual(this.responseBodySize, bVar.responseBodySize) || !Intrinsics.areEqual(this.requestBodySize, bVar.requestBodySize)) {
            return false;
        }
        byte[] bArr3 = this.requestBody;
        if (bArr3 != null) {
            byte[] bArr4 = bVar.requestBody;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (bVar.requestBody != null) {
            return false;
        }
        byte[] bArr5 = this.responseBody;
        if (bArr5 != null) {
            byte[] bArr6 = bVar.responseBody;
            if (bArr6 == null || !Arrays.equals(bArr5, bArr6)) {
                return false;
            }
        } else if (bVar.responseBody != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.standardRequestHeaders, bVar.standardRequestHeaders) || !Intrinsics.areEqual(this.standardResponseHeaders, bVar.standardResponseHeaders)) {
            return false;
        }
        byte[] bArr7 = this.customRequestHeaders;
        if (bArr7 != null) {
            byte[] bArr8 = bVar.customRequestHeaders;
            if (bArr8 == null || !Arrays.equals(bArr7, bArr8)) {
                return false;
            }
        } else if (bVar.customRequestHeaders != null) {
            return false;
        }
        byte[] bArr9 = this.customResponseHeaders;
        if (bArr9 != null) {
            byte[] bArr10 = bVar.customResponseHeaders;
            if (bArr10 == null || !Arrays.equals(bArr9, bArr10)) {
                return false;
            }
        } else if (bVar.customResponseHeaders != null) {
            return false;
        }
        byte[] bArr11 = this.queryParameters;
        if (bArr11 != null) {
            byte[] bArr12 = bVar.queryParameters;
            if (bArr12 == null || !Arrays.equals(bArr11, bArr12)) {
                return false;
            }
        } else if (bVar.queryParameters != null) {
            return false;
        }
        byte[] bArr13 = this.initializationVector;
        if (bArr13 != null) {
            byte[] bArr14 = bVar.initializationVector;
            if (bArr14 == null || !Arrays.equals(bArr13, bArr14)) {
                return false;
            }
        } else if (bVar.initializationVector != null) {
            return false;
        }
        byte[] bArr15 = this.encryptedSymmetricKey;
        if (bArr15 != null) {
            byte[] bArr16 = bVar.encryptedSymmetricKey;
            if (bArr16 == null || !Arrays.equals(bArr15, bArr16)) {
                return false;
            }
        } else if (bVar.encryptedSymmetricKey != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.encryptionPublicKeyId, bVar.encryptionPublicKeyId) || !Intrinsics.areEqual(this.requestHeaders, bVar.requestHeaders) || !Intrinsics.areEqual(this.responseHeaders, bVar.responseHeaders) || !Intrinsics.areEqual(this.source, bVar.source) || !Intrinsics.areEqual(this.matchingBodyContents, bVar.matchingBodyContents) || !Intrinsics.areEqual(this.plainRequestBodyAttributes, bVar.plainRequestBodyAttributes)) {
            return false;
        }
        byte[] bArr17 = this.requestBodyAttributes;
        if ((bArr17 != null && ((bArr2 = bVar.requestBodyAttributes) == null || !Arrays.equals(bArr17, bArr2))) || !Intrinsics.areEqual(this.plainResponseBodyAttributes, bVar.plainResponseBodyAttributes)) {
            return false;
        }
        byte[] bArr18 = this.responseBodyAttributes;
        return (bArr18 == null || ((bArr = bVar.responseBodyAttributes) != null && Arrays.equals(bArr18, bArr))) && Intrinsics.areEqual(this.plainCustomRequestHeaders, bVar.plainCustomRequestHeaders) && Intrinsics.areEqual(this.plainCustomResponseHeaders, bVar.plainCustomResponseHeaders);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final byte[] getEncryptedSymmetricKey() {
        return this.encryptedSymmetricKey;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getEncryptionPublicKeyId() {
        return this.encryptionPublicKeyId;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.responseTime) + ((Long.hashCode(this.requestTime) + ((((this.url.hashCode() + ((this.httpMethod.hashCode() + (Long.hashCode(this.timestampMs) * 31)) * 31)) * 31) + this.statusCode) * 31)) * 31)) * 31;
        byte[] bArr = this.requestBody;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        Integer num = this.requestBodySize;
        int iIntValue = (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
        byte[] bArr2 = this.responseBody;
        int iHashCode3 = (iIntValue + (bArr2 != null ? Arrays.hashCode(bArr2) : 0)) * 31;
        Integer num2 = this.responseBodySize;
        int iIntValue2 = (iHashCode3 + (num2 != null ? num2.intValue() : 0)) * 31;
        Map<String, String> map = this.standardRequestHeaders;
        int iHashCode4 = (iIntValue2 + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, String> map2 = this.standardResponseHeaders;
        int iHashCode5 = (iHashCode4 + (map2 != null ? map2.hashCode() : 0)) * 31;
        byte[] bArr3 = this.customRequestHeaders;
        int iHashCode6 = (iHashCode5 + (bArr3 != null ? Arrays.hashCode(bArr3) : 0)) * 31;
        byte[] bArr4 = this.customResponseHeaders;
        int iHashCode7 = (iHashCode6 + (bArr4 != null ? Arrays.hashCode(bArr4) : 0)) * 31;
        byte[] bArr5 = this.queryParameters;
        int iHashCode8 = (iHashCode7 + (bArr5 != null ? Arrays.hashCode(bArr5) : 0)) * 31;
        byte[] bArr6 = this.initializationVector;
        int iHashCode9 = (iHashCode8 + (bArr6 != null ? Arrays.hashCode(bArr6) : 0)) * 31;
        byte[] bArr7 = this.encryptedSymmetricKey;
        int iHashCode10 = (iHashCode9 + (bArr7 != null ? Arrays.hashCode(bArr7) : 0)) * 31;
        Long l = this.encryptionPublicKeyId;
        int iHashCode11 = (iHashCode10 + (l != null ? l.hashCode() : 0)) * 31;
        Map<String, String> map3 = this.requestHeaders;
        int iHashCode12 = (iHashCode11 + (map3 != null ? map3.hashCode() : 0)) * 31;
        Map<String, String> map4 = this.responseHeaders;
        int iHashCode13 = (this.source.hashCode() + ((iHashCode12 + (map4 != null ? map4.hashCode() : 0)) * 31)) * 31;
        List<String> list = this.matchingBodyContents;
        int iHashCode14 = (iHashCode13 + (list != null ? list.hashCode() : 0)) * 31;
        Map<String, String> map5 = this.plainRequestBodyAttributes;
        int iHashCode15 = (iHashCode14 + (map5 != null ? map5.hashCode() : 0)) * 31;
        byte[] bArr8 = this.requestBodyAttributes;
        int iHashCode16 = (iHashCode15 + (bArr8 != null ? Arrays.hashCode(bArr8) : 0)) * 31;
        Map<String, String> map6 = this.plainResponseBodyAttributes;
        int iHashCode17 = (iHashCode16 + (map6 != null ? map6.hashCode() : 0)) * 31;
        byte[] bArr9 = this.responseBodyAttributes;
        int iHashCode18 = (iHashCode17 + (bArr9 != null ? Arrays.hashCode(bArr9) : 0)) * 31;
        Map<String, String> map7 = this.plainCustomRequestHeaders;
        int iHashCode19 = (iHashCode18 + (map7 != null ? map7.hashCode() : 0)) * 31;
        Map<String, String> map8 = this.plainCustomResponseHeaders;
        return iHashCode19 + (map8 != null ? map8.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final byte[] getInitializationVector() {
        return this.initializationVector;
    }

    @Nullable
    public final List<String> j() {
        return this.matchingBodyContents;
    }

    @Nullable
    public final Map<String, String> k() {
        return this.plainCustomRequestHeaders;
    }

    @Nullable
    public final Map<String, String> l() {
        return this.plainCustomResponseHeaders;
    }

    @Nullable
    public final Map<String, String> m() {
        return this.plainRequestBodyAttributes;
    }

    @Nullable
    public final Map<String, String> n() {
        return this.plainResponseBodyAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final byte[] getQueryParameters() {
        return this.queryParameters;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final byte[] getRequestBody() {
        return this.requestBody;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final byte[] getRequestBodyAttributes() {
        return this.requestBodyAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final Integer getRequestBodySize() {
        return this.requestBodySize;
    }

    @Nullable
    public final Map<String, String> s() {
        return this.requestHeaders;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getRequestTime() {
        return this.requestTime;
    }

    @NotNull
    public String toString() {
        return "NetworkEvent(timestampMs=" + this.timestampMs + ", httpMethod=" + this.httpMethod + ", url=" + this.url + ", statusCode=" + this.statusCode + ", requestTime=" + this.requestTime + ", responseTime=" + this.responseTime + ", requestBody=" + Arrays.toString(this.requestBody) + ", requestBodySize=" + this.requestBodySize + ", responseBody=" + Arrays.toString(this.responseBody) + ", responseBodySize=" + this.responseBodySize + ", standardRequestHeaders=" + this.standardRequestHeaders + ", standardResponseHeaders=" + this.standardResponseHeaders + ", customRequestHeaders=" + Arrays.toString(this.customRequestHeaders) + ", customResponseHeaders=" + Arrays.toString(this.customResponseHeaders) + ", queryParameters=" + Arrays.toString(this.queryParameters) + ", initializationVector=" + Arrays.toString(this.initializationVector) + ", encryptedSymmetricKey=" + Arrays.toString(this.encryptedSymmetricKey) + ", encryptionPublicKeyId=" + this.encryptionPublicKeyId + ", requestHeaders=" + this.requestHeaders + ", responseHeaders=" + this.responseHeaders + ", source=" + this.source + ", matchingBodyContents=" + this.matchingBodyContents + ", plainRequestBodyAttributes=" + this.plainRequestBodyAttributes + ", requestBodyAttributes=" + Arrays.toString(this.requestBodyAttributes) + ", plainResponseBodyAttributes=" + this.plainResponseBodyAttributes + ", responseBodyAttributes=" + Arrays.toString(this.responseBodyAttributes) + ", plainCustomRequestHeaders=" + this.plainCustomRequestHeaders + ", plainCustomResponseHeaders=" + this.plainCustomResponseHeaders + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final byte[] getResponseBody() {
        return this.responseBody;
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: from getter */
    public final byte[] getResponseBodyAttributes() {
        return this.responseBodyAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: w, reason: from getter */
    public final Integer getResponseBodySize() {
        return this.responseBodySize;
    }

    @Nullable
    public final Map<String, String> x() {
        return this.responseHeaders;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public /* synthetic */ b(long j, String str, String str2, int i, long j2, long j3, byte[] bArr, Integer num, byte[] bArr2, Integer num2, Map map, Map map2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, Long l, Map map3, Map map4, String str3, List list, Map map5, byte[] bArr8, Map map6, byte[] bArr9, Map map7, Map map8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, i, j2, j3, (i2 & 64) != 0 ? null : bArr, (i2 & 128) != 0 ? null : num, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : bArr2, (i2 & 512) != 0 ? null : num2, (i2 & 1024) != 0 ? null : map, (i2 & RecyclerView.n.FLAG_MOVED) != 0 ? null : map2, (i2 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? null : bArr3, (i2 & 8192) != 0 ? null : bArr4, (i2 & 16384) != 0 ? null : bArr5, (32768 & i2) != 0 ? null : bArr6, (65536 & i2) != 0 ? null : bArr7, (131072 & i2) != 0 ? null : l, (262144 & i2) != 0 ? null : map3, (524288 & i2) != 0 ? null : map4, str3, (2097152 & i2) != 0 ? null : list, (4194304 & i2) != 0 ? null : map5, (8388608 & i2) != 0 ? null : bArr8, (16777216 & i2) != 0 ? null : map6, (33554432 & i2) != 0 ? null : bArr9, (67108864 & i2) != 0 ? null : map7, (i2 & 134217728) != 0 ? null : map8);
    }
}
