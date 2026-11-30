package okhttp3.internal.connection;

import java.net.Socket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import okio.a0;
import okio.f;
import okio.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljava/net/Socket;", "Lokhttp3/internal/connection/BufferedSocket;", "asBufferedSocket", "(Ljava/net/Socket;)Lokhttp3/internal/connection/BufferedSocket;", "Lokio/p0;", "(Lokio/p0;)Lokhttp3/internal/connection/BufferedSocket;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BufferedSocketKt {
    @NotNull
    public static final BufferedSocket asBufferedSocket(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        return asBufferedSocket(a0.h(socket));
    }

    @NotNull
    public static final BufferedSocket asBufferedSocket(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        return new BufferedSocket(p0Var) { // from class: okhttp3.internal.connection.BufferedSocketKt.asBufferedSocket.1
            private final p0 delegate;
            private final f sink;
            private final BufferedSource source;

            {
                this.delegate = p0Var;
                this.source = a0.c(p0Var.getSource());
                this.sink = a0.b(p0Var.getSink());
            }

            @Override // okhttp3.internal.connection.BufferedSocket, okio.p0
            public void cancel() {
                this.delegate.cancel();
            }

            @Override // okhttp3.internal.connection.BufferedSocket, okio.p0
            public f getSink() {
                return this.sink;
            }

            @Override // okhttp3.internal.connection.BufferedSocket, okio.p0
            public BufferedSource getSource() {
                return this.source;
            }
        };
    }
}
