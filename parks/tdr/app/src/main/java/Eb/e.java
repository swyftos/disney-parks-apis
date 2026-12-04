package Eb;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u000bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000bH&¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u000bH&¢\u0006\u0004\b\"\u0010\u001eJ\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0011H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0011H&¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010*\u0082\u0001\u0002),ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"LEb/e;", "LEb/y;", "Ljava/nio/channels/WritableByteChannel;", "LEb/g;", "byteString", "x", "(LEb/g;)LEb/e;", "", "source", "X", "([B)LEb/e;", "", "offset", "byteCount", "D0", "([BII)LEb/e;", "LEb/A;", "", "h0", "(LEb/A;)J", "", "string", "I", "(Ljava/lang/String;)LEb/e;", "beginIndex", "endIndex", "M", "(Ljava/lang/String;II)LEb/e;", "b", "s0", "(I)LEb/e;", "s", "m0", "i", "v", "e0", "(J)LEb/e;", "G0", "Lza/G;", "flush", "()V", "LEb/d;", "()LEb/d;", "buffer", "LEb/t;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface e extends y, WritableByteChannel {
    e D0(byte[] source, int offset, int byteCount) throws IOException;

    e G0(long v) throws IOException;

    e I(String string) throws IOException;

    e M(String string, int beginIndex, int endIndex) throws IOException;

    e X(byte[] source) throws IOException;

    C0325d b();

    e e0(long v) throws IOException;

    @Override // Eb.y, java.io.Flushable
    void flush() throws IOException;

    long h0(A source) throws IOException;

    e m0(int s) throws IOException;

    e s0(int b) throws IOException;

    e v(int i) throws IOException;

    e x(g byteString) throws IOException;
}
