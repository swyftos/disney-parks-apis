package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020*H&¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\t2\u0006\u0010-\u001a\u000202H&¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H&¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0002052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000205H&¢\u0006\u0004\b:\u00107J\u0017\u0010<\u001a\u0002052\u0006\u0010;\u001a\u00020\tH&¢\u0006\u0004\b<\u00109J\u000f\u0010=\u001a\u00020\u0017H&¢\u0006\u0004\b=\u0010\u0019J\u0017\u0010@\u001a\u0002052\u0006\u0010?\u001a\u00020>H&¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020!H&¢\u0006\u0004\bC\u0010DJ'\u0010G\u001a\u00020\t2\u0006\u0010B\u001a\u00020!2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH&¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020!H&¢\u0006\u0004\bJ\u0010DJ\u001f\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\t2\u0006\u0010B\u001a\u00020!H&¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0000H&¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020PH&¢\u0006\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0005\u0082\u0001\u0002\u0003Uø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006VÀ\u0006\u0001"}, d2 = {"Lokio/BufferedSource;", "Lokio/q0;", "Ljava/nio/channels/ReadableByteChannel;", "Lokio/e;", "E0", "()Lokio/e;", _UrlKt.FRAGMENT_ENCODE_SET, "x1", "()Z", _UrlKt.FRAGMENT_ENCODE_SET, "byteCount", _UrlKt.FRAGMENT_ENCODE_SET, "q1", "(J)V", "request", "(J)Z", _UrlKt.FRAGMENT_ENCODE_SET, "readByte", "()B", _UrlKt.FRAGMENT_ENCODE_SET, "readShort", "()S", "I", _UrlKt.FRAGMENT_ENCODE_SET, "readInt", "()I", "P1", "readLong", "()J", "J", "B1", "B0", "skip", "Lokio/g;", "k0", "()Lokio/g;", "O", "(J)Lokio/g;", "Lokio/e0;", "options", "a2", "(Lokio/e0;)I", _UrlKt.FRAGMENT_ENCODE_SET, "S", "()[B", "sink", "readFully", "([B)V", "P0", "(Lokio/e;J)V", "Lokio/o0;", "w0", "(Lokio/o0;)J", _UrlKt.FRAGMENT_ENCODE_SET, "p0", "()Ljava/lang/String;", "N", "(J)Ljava/lang/String;", "i1", "limit", "T0", "g0", "Ljava/nio/charset/Charset;", "charset", "e0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "bytes", "x", "(Lokio/g;)J", "fromIndex", "toIndex", "y1", "(Lokio/g;JJ)J", "targetBytes", "y", "offset", "B", "(JLokio/g;)Z", "peek", "()Lokio/BufferedSource;", "Ljava/io/InputStream;", "Y1", "()Ljava/io/InputStream;", "getBuffer", "buffer", "Lokio/k0;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BufferedSource extends q0, ReadableByteChannel {
    boolean B(long offset, @NotNull g bytes) throws IOException;

    long B0() throws IOException;

    long B1() throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    @NotNull
    e E0();

    short I() throws IOException;

    long J() throws IOException;

    @NotNull
    String N(long byteCount) throws IOException;

    @NotNull
    g O(long byteCount) throws IOException;

    void P0(@NotNull e sink, long byteCount) throws IOException;

    int P1() throws IOException;

    @NotNull
    byte[] S() throws IOException;

    @NotNull
    String T0(long limit) throws IOException;

    @NotNull
    InputStream Y1();

    int a2(@NotNull e0 options) throws IOException;

    @NotNull
    String e0(@NotNull Charset charset) throws IOException;

    int g0() throws IOException;

    @NotNull
    e getBuffer();

    @NotNull
    String i1() throws IOException;

    @NotNull
    g k0() throws IOException;

    @NotNull
    String p0() throws IOException;

    @NotNull
    BufferedSource peek();

    void q1(long byteCount) throws IOException;

    byte readByte() throws IOException;

    void readFully(@NotNull byte[] sink) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long byteCount) throws IOException;

    void skip(long byteCount) throws IOException;

    long w0(@NotNull o0 sink) throws IOException;

    long x(@NotNull g bytes) throws IOException;

    boolean x1() throws IOException;

    long y(@NotNull g targetBytes) throws IOException;

    long y1(@NotNull g bytes, long fromIndex, long toIndex) throws IOException;
}
