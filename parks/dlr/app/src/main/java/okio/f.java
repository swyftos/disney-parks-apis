package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u000bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000bH&¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u000bH&¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u000bH&¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0010H&¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0010H&¢\u0006\u0004\b'\u0010&J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0000H&¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H&¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\u0082\u0001\u000204ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00065À\u0006\u0001"}, d2 = {"Lokio/f;", "Lokio/o0;", "Ljava/nio/channels/WritableByteChannel;", "Lokio/g;", "byteString", "u0", "(Lokio/g;)Lokio/f;", "", "source", "write", "([B)Lokio/f;", "", "offset", "byteCount", "([BII)Lokio/f;", "Lokio/q0;", "", "k1", "(Lokio/q0;)J", "", "string", "e1", "(Ljava/lang/String;)Lokio/f;", "beginIndex", "endIndex", "C", "(Ljava/lang/String;II)Lokio/f;", "codePoint", "H0", "(I)Lokio/f;", "b", "writeByte", "s", "writeShort", "i", "writeInt", "v", "J", "(J)Lokio/f;", "i0", "", "flush", "()V", "T0", "()Lokio/f;", "Ljava/io/OutputStream;", "d2", "()Ljava/io/OutputStream;", "Lokio/e;", "getBuffer", "()Lokio/e;", "buffer", "Lokio/j0;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface f extends o0, WritableByteChannel {
    @NotNull
    f C(@NotNull String string, int beginIndex, int endIndex) throws IOException;

    @NotNull
    f H0(int codePoint) throws IOException;

    @NotNull
    f J(long v) throws IOException;

    @NotNull
    f T0() throws IOException;

    @NotNull
    OutputStream d2();

    @NotNull
    f e1(@NotNull String string) throws IOException;

    @Override // okio.o0, java.io.Flushable
    void flush() throws IOException;

    @NotNull
    e getBuffer();

    @NotNull
    f i0(long v) throws IOException;

    long k1(@NotNull q0 source) throws IOException;

    @NotNull
    f u0(@NotNull g byteString) throws IOException;

    @NotNull
    f write(@NotNull byte[] source) throws IOException;

    @NotNull
    f write(@NotNull byte[] source, int offset, int byteCount) throws IOException;

    @NotNull
    f writeByte(int b) throws IOException;

    @NotNull
    f writeInt(int i) throws IOException;

    @NotNull
    f writeShort(int s) throws IOException;
}
