package bb;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016BQ\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00102\u001a\u00020-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b\u001d\u00100\"\u0004\b)\u00101¨\u00063"}, d2 = {"Lbb/q;", "T", "", "Lbb/n;", "method", "Ljava/net/URL;", "url", "Lbb/j;", "headers", "Lbb/r;", "requestBody", "Lbb/u;", "responseReader", "", "tag", "userData", "<init>", "(Lbb/n;Ljava/net/URL;Lbb/j;Lbb/r;Lbb/u;Ljava/lang/String;Ljava/lang/Object;)V", "Lbb/p;", "response", "f", "(Lbb/p;)Ljava/lang/Object;", "a", "Lbb/n;", "b", "()Lbb/n;", "Ljava/net/URL;", "e", "()Ljava/net/URL;", "c", "Lbb/j;", "()Lbb/j;", "d", "Lbb/r;", "()Lbb/r;", "Lbb/u;", "getResponseReader", "()Lbb/u;", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "g", "Ljava/lang/Object;", "getUserData", "()Ljava/lang/Object;", "", "h", "I", "()I", "(I)V", "numRetries", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class q<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final n method;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final URL url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final j headers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final r requestBody;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final u<T> responseReader;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final String tag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final Object userData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int numRetries;

    public /* synthetic */ q(n nVar, URL url, j jVar, r rVar, u uVar, String str, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, url, jVar, rVar, uVar, str, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getHeaders() {
        return this.headers;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final n getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getNumRetries() {
        return this.numRetries;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final r getRequestBody() {
        return this.requestBody;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final URL getUrl() {
        return this.url;
    }

    public final T f(@NotNull HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return this.responseReader.read(response);
    }

    public final void g(int i) {
        this.numRetries = i;
    }

    private q(n nVar, URL url, j jVar, r rVar, u<T> uVar, String str, Object obj) {
        this.method = nVar;
        this.url = url;
        this.headers = jVar;
        this.requestBody = rVar;
        this.responseReader = uVar;
        this.tag = str;
        this.userData = obj;
    }

    /* JADX INFO: renamed from: bb.q$a, reason: from toString */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u001b\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00102R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u00103R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00105R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00109¨\u0006;"}, d2 = {"Lbb/q$a;", "T", "", "Ljava/net/URL;", "url", "<init>", "(Ljava/net/URL;)V", "", "(Ljava/lang/String;)V", "Lbb/n;", "method", "", NotificationUtils.BODY_DEFAULT, "contentType", "f", "(Lbb/n;[BLjava/lang/String;)Lbb/q$a;", "e", "(Lbb/n;Ljava/lang/Object;)Lbb/q$a;", "Lbb/r;", "requestBody", "d", "(Lbb/n;Lbb/r;)Lbb/q$a;", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lbb/q$a;", "Lbb/j;", "headers", "c", "(Lbb/j;)Lbb/q$a;", "Lbb/u;", "responseReader", "g", "(Lbb/u;)Lbb/q$a;", "Lbb/q;", "a", "()Lbb/q;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "Lbb/v;", "Lbb/v;", "Lbb/u;", "reader", "Lbb/n;", "Lbb/r;", "Ljava/lang/String;", "tag", "Ljava/lang/Object;", "userData", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Builder<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final URL url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final v headers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private u<T> reader;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private n method;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private r requestBody;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private String tag;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private Object userData;

        public Builder(@NotNull URL url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.headers = new v();
            this.method = n.GET;
        }

        @NotNull
        public final q<T> a() {
            u<T> uVar = this.reader;
            if (uVar == null) {
                throw new IllegalStateException("Builder is missing a response reader");
            }
            n nVar = this.method;
            URL url = this.url;
            if (uVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reader");
                uVar = null;
            }
            r rVar = this.requestBody;
            return new q<>(nVar, url, this.headers, rVar, uVar, this.tag, this.userData, null);
        }

        @NotNull
        public final Builder<T> b(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.h(name, value);
            return this;
        }

        @NotNull
        public final Builder<T> c(@NotNull j headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers.clear();
            this.headers.g(headers);
            return this;
        }

        @NotNull
        public final Builder<T> d(@NotNull n method, @Nullable r requestBody) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (requestBody == null || method == n.POST || method == n.PUT || method == n.PATCH || method == n.DELETE) {
                this.method = method;
                this.requestBody = requestBody;
                return this;
            }
            throw new IllegalArgumentException("Request requestBody cannot be used with " + method + " method");
        }

        @NotNull
        public final Builder<T> e(@NotNull n method, @Nullable Object body) {
            Intrinsics.checkNotNullParameter(method, "method");
            return d(method, body != null ? new k(body) : null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Builder) && Intrinsics.areEqual(this.url, ((Builder) other).url);
        }

        @NotNull
        public final Builder<T> f(@NotNull n method, @NotNull byte[] body, @NotNull String contentType) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(body, NotificationUtils.BODY_DEFAULT);
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return d(method, new a(body, contentType));
        }

        @NotNull
        public final Builder<T> g(@NotNull u<T> responseReader) {
            Intrinsics.checkNotNullParameter(responseReader, "responseReader");
            this.reader = responseReader;
            return this;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Builder(url=" + this.url + ')';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull String str) {
            this(new URL(str));
            Intrinsics.checkNotNullParameter(str, "url");
        }
    }
}
