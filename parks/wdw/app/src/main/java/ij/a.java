package ij;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0005\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\f\u0010\u001a¨\u0006\u001c"}, d2 = {"Lij/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "b", "[B", "d", "()[B", "SUPPRESSED_MESSAGE_MARKER", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "c", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "TRUNCATED_MAP", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "a", "()Lkotlin/text/Regex;", "EMAIL_REGEX", "FAST_LOOKUP_EMAIL_REGEX", ResidentOffersDataFactory.EMPTY_STRING, "f", "[Ljava/lang/String;", "()[Ljava/lang/String;", "STANDARD_HEADERS_MAP", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final byte[] SUPPRESSED_MESSAGE_MARKER;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Map<String, String> TRUNCATED_MAP;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Regex EMAIL_REGEX;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final Regex FAST_LOOKUP_EMAIL_REGEX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final String[] STANDARD_HEADERS_MAP;

    static {
        byte[] bytes = "…".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        SUPPRESSED_MESSAGE_MARKER = bytes;
        TRUNCATED_MAP = MapsKt.mapOf(TuplesKt.to("…", "…"));
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        EMAIL_REGEX = new Regex("[a-zA-Z0-9._%+-]+(?:@|%40)[a-zA-Z0-9.%+-]+", regexOption);
        FAST_LOOKUP_EMAIL_REGEX = new Regex("[a-zA-Z0-9+_-](?:@|%40)", regexOption);
        STANDARD_HEADERS_MAP = new String[]{"Age", "Cache-Control", "Clear-Site-Data", "Expires", "Pragma", "Warning", "Downlink", "ECT", "RTT", "Last-Modified", "Connection", "Keep-Alive", "Accept", "Accept-Encoding", "Accept-Language", "Expect", "Access-Control-Allow-Origin", "Access-Control-Allow-Credentials", "Access-Control-Allow-Headers", "Access-Control-Allow-Methods", "Access-Control-Expose-Headers", "Access-Control-Max-Age", "Access-Control-Request-Headers", "Access-Control-Request-Method", "Origin", "Timing-Allow-Origin", "Content-Length", "Content-Type", "Content-Encoding", "Content-Language", "Via", "Host", "Referrer-Policy", "User-Agent", "Allow", "Server", "Accept-Ranges", "Range", "If-Range", "Content-Range", "Cross-Origin-Embedder-Policy", "Cross-Origin-Opener-Policy", "Cross-Origin-Resource-Policy", "Content-Security-Policy", "Content-Security-Policy-Report-Only", "Expect-CT", "Feature-Policy", "Strict-Transport-Policy", "Upgrade-Insecure-Requests", "X-Content-Type-Options", "X-Download-Options", "X-Frame-Options", "X-Permitted-Cross-Domain-Policies", "X-Powered-By", "X-XSS-Protection", "Sec_Fetch-Site", "Sec-Fetch-Mode", "Sec-Fetch-User", "Sec-Fetch-Dest"};
    }

    private a() {
    }

    @NotNull
    public final Regex a() {
        return EMAIL_REGEX;
    }

    @NotNull
    public final Regex b() {
        return FAST_LOOKUP_EMAIL_REGEX;
    }

    @NotNull
    public final String[] c() {
        return STANDARD_HEADERS_MAP;
    }

    @NotNull
    public final byte[] d() {
        return SUPPRESSED_MESSAGE_MARKER;
    }

    @NotNull
    public final Map<String, String> e() {
        return TRUNCATED_MAP;
    }
}
