package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020*H&¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\t2\u0006\u0010-\u001a\u000202H&¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000205H&¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u0002052\u0006\u0010:\u001a\u00020\tH&¢\u0006\u0004\b;\u00107J\u000f\u0010<\u001a\u00020\u0017H&¢\u0006\u0004\b<\u0010\u0019J\u0017\u0010?\u001a\u0002052\u0006\u0010>\u001a\u00020=H&¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020!H&¢\u0006\u0004\bB\u0010CJ'\u0010F\u001a\u00020\t2\u0006\u0010A\u001a\u00020!2\u0006\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020\tH&¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020!H&¢\u0006\u0004\bI\u0010CJ\u001f\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\t2\u0006\u0010A\u001a\u00020!H&¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0000H&¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH&¢\u0006\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0005\u0082\u0001\u0002\u0003Tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006UÀ\u0006\u0001"}, d2 = {"Lokio/BufferedSource;", "Lokio/q0;", "Ljava/nio/channels/ReadableByteChannel;", "Lokio/e;", "F0", "()Lokio/e;", "", "H1", "()Z", "", "byteCount", "", "t1", "(J)V", "request", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", "D", "", "readInt", "()I", "b2", "readLong", "()J", "E", "L1", "C0", "skip", "Lokio/g;", "g0", "()Lokio/g;", "K", "(J)Lokio/g;", "Lokio/e0;", "options", "j2", "(Lokio/e0;)I", "", "N", "()[B", "sink", "readFully", "([B)V", "Q0", "(Lokio/e;J)V", "Lokio/o0;", "v0", "(Lokio/o0;)J", "", "J", "(J)Ljava/lang/String;", "n1", "()Ljava/lang/String;", "limit", "U0", "d0", "Ljava/nio/charset/Charset;", "charset", "b0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "bytes", "t", "(Lokio/g;)J", "fromIndex", "toIndex", "J1", "(Lokio/g;JJ)J", "targetBytes", "v", MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR, "x", "(JLokio/g;)Z", "peek", "()Lokio/BufferedSource;", "Ljava/io/InputStream;", "i2", "()Ljava/io/InputStream;", "getBuffer", "buffer", "Lokio/k0;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BufferedSource extends q0, ReadableByteChannel {
    long C0() throws IOException;

    short D() throws IOException;

    long E() throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    e F0();

    boolean H1() throws IOException;

    String J(long byteCount) throws IOException;

    long J1(g bytes, long fromIndex, long toIndex) throws IOException;

    g K(long byteCount) throws IOException;

    long L1() throws IOException;

    byte[] N() throws IOException;

    void Q0(e sink, long byteCount) throws IOException;

    String U0(long limit) throws IOException;

    String b0(Charset charset) throws IOException;

    int b2() throws IOException;

    int d0() throws IOException;

    g g0() throws IOException;

    e getBuffer();

    InputStream i2();

    int j2(e0 options) throws IOException;

    String n1() throws IOException;

    BufferedSource peek();

    byte readByte() throws IOException;

    void readFully(byte[] sink) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long byteCount) throws IOException;

    void skip(long byteCount) throws IOException;

    long t(g bytes) throws IOException;

    void t1(long byteCount) throws IOException;

    long v(g targetBytes) throws IOException;

    long v0(o0 sink) throws IOException;

    boolean x(long offset, g bytes) throws IOException;
}
