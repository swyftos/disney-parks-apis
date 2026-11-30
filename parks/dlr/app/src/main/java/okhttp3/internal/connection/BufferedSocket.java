package okhttp3.internal.connection;

import kotlin.Metadata;
import okio.BufferedSource;
import okio.f;
import okio.o0;
import okio.p0;
import okio.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lokhttp3/internal/connection/BufferedSocket;", "Lokio/p0;", "Lokio/BufferedSource;", "getSource", "()Lokio/BufferedSource;", "source", "Lokio/f;", "getSink", "()Lokio/f;", "sink", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BufferedSocket extends p0 {
    @Override // okio.p0
    /* synthetic */ void cancel();

    @Override // okio.p0
    @NotNull
    f getSink();

    @Override // okio.p0
    @NotNull
    /* synthetic */ o0 getSink();

    @Override // okio.p0
    @NotNull
    BufferedSource getSource();

    @Override // okio.p0
    @NotNull
    /* synthetic */ q0 getSource();
}
