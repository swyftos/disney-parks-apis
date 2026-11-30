package okhttp3.sse.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.url._UrlKt;
import okio.BufferedSource;
import okio.e;
import okio.e0;
import okio.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lokhttp3/sse/internal/ServerSentEventReader;", _UrlKt.FRAGMENT_ENCODE_SET, "Lokio/BufferedSource;", "source", "Lokhttp3/sse/internal/ServerSentEventReader$Callback;", "callback", "<init>", "(Lokio/BufferedSource;Lokhttp3/sse/internal/ServerSentEventReader$Callback;)V", _UrlKt.FRAGMENT_ENCODE_SET, "id", "type", "Lokio/e;", "data", _UrlKt.FRAGMENT_ENCODE_SET, "completeEvent", "(Ljava/lang/String;Ljava/lang/String;Lokio/e;)V", _UrlKt.FRAGMENT_ENCODE_SET, "processNextEvent", "()Z", "Lokio/BufferedSource;", "Lokhttp3/sse/internal/ServerSentEventReader$Callback;", "lastId", "Ljava/lang/String;", "Companion", "Callback", "okhttp-sse"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServerSentEventReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSentEventReader.kt\nokhttp3/sse/internal/ServerSentEventReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class ServerSentEventReader {

    @NotNull
    private static final g CRLF;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final e0 options;

    @NotNull
    private final Callback callback;

    @Nullable
    private String lastId;

    @NotNull
    private final BufferedSource source;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lokhttp3/sse/internal/ServerSentEventReader$Callback;", _UrlKt.FRAGMENT_ENCODE_SET, "onEvent", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "type", "data", "onRetryChange", "timeMs", _UrlKt.FRAGMENT_ENCODE_SET, "okhttp-sse"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Callback {
        void onEvent(@Nullable String id, @Nullable String type, @NotNull String data);

        void onRetryChange(long timeMs);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lokhttp3/sse/internal/ServerSentEventReader$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Lokio/BufferedSource;", "Lokio/e;", "data", _UrlKt.FRAGMENT_ENCODE_SET, "readData", "(Lokio/BufferedSource;Lokio/e;)V", _UrlKt.FRAGMENT_ENCODE_SET, "readRetryMs", "(Lokio/BufferedSource;)J", "Lokio/e0;", "options", "Lokio/e0;", "getOptions", "()Lokio/e0;", "Lokio/g;", "CRLF", "Lokio/g;", "okhttp-sse"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void readData(BufferedSource bufferedSource, e eVar) throws IOException {
            eVar.writeByte(10);
            bufferedSource.P0(eVar, bufferedSource.y(ServerSentEventReader.CRLF));
            bufferedSource.a2(getOptions());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long readRetryMs(BufferedSource bufferedSource) throws IOException {
            return _UtilCommonKt.toLongOrDefault(bufferedSource.i1(), -1L);
        }

        @NotNull
        public final e0 getOptions() {
            return ServerSentEventReader.options;
        }

        private Companion() {
        }
    }

    static {
        e0.Companion companion = e0.INSTANCE;
        g.Companion companion2 = g.INSTANCE;
        options = companion.d(companion2.d("\r\n"), companion2.d("\r"), companion2.d("\n"), companion2.d("data: "), companion2.d("data:"), companion2.d("data\r\n"), companion2.d("data\r"), companion2.d("data\n"), companion2.d("id: "), companion2.d("id:"), companion2.d("id\r\n"), companion2.d("id\r"), companion2.d("id\n"), companion2.d("event: "), companion2.d("event:"), companion2.d("event\r\n"), companion2.d("event\r"), companion2.d("event\n"), companion2.d("retry: "), companion2.d("retry:"));
        CRLF = companion2.d("\r\n");
    }

    public ServerSentEventReader(@NotNull BufferedSource bufferedSource, @NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(bufferedSource, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.source = bufferedSource;
        this.callback = callback;
    }

    private final void completeEvent(String id, String type, e data) throws IOException {
        if (data.getSize() != 0) {
            this.lastId = id;
            data.skip(1L);
            this.callback.onEvent(id, type, data.p0());
        }
    }

    public final boolean processNextEvent() throws IOException {
        String strI1 = this.lastId;
        e eVar = new e();
        while (true) {
            String strI2 = null;
            while (true) {
                BufferedSource bufferedSource = this.source;
                e0 e0Var = options;
                int iA2 = bufferedSource.a2(e0Var);
                if (iA2 >= 0 && iA2 < 3) {
                    completeEvent(strI1, strI2, eVar);
                    return true;
                }
                if (3 <= iA2 && iA2 < 5) {
                    INSTANCE.readData(this.source, eVar);
                } else if (5 <= iA2 && iA2 < 8) {
                    eVar.writeByte(10);
                } else if (8 <= iA2 && iA2 < 10) {
                    strI1 = this.source.i1();
                    if (strI1.length() <= 0) {
                        strI1 = null;
                    }
                } else if (10 <= iA2 && iA2 < 13) {
                    strI1 = null;
                } else if (13 <= iA2 && iA2 < 15) {
                    strI2 = this.source.i1();
                    if (strI2.length() <= 0) {
                        break;
                    }
                } else {
                    if (15 <= iA2 && iA2 < 18) {
                        break;
                    }
                    if (18 <= iA2 && iA2 < 20) {
                        long retryMs = INSTANCE.readRetryMs(this.source);
                        if (retryMs != -1) {
                            this.callback.onRetryChange(retryMs);
                        }
                    } else {
                        if (iA2 != -1) {
                            throw new AssertionError();
                        }
                        long jY = this.source.y(CRLF);
                        if (jY == -1) {
                            return false;
                        }
                        this.source.skip(jY);
                        this.source.a2(e0Var);
                    }
                }
            }
        }
    }
}
