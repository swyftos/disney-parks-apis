package Eb;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020%2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020.2\u0006\u00101\u001a\u00020\tH&¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020.2\u0006\u00105\u001a\u000204H&¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\u001cH&¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u001cH&¢\u0006\u0004\b<\u0010:J\u000f\u0010=\u001a\u00020\u0000H&¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H&¢\u0006\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0005\u0082\u0001\u0002\u0003Dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006EÀ\u0006\u0001"}, d2 = {"LEb/f;", "LEb/A;", "Ljava/nio/channels/ReadableByteChannel;", "LEb/d;", "p", "()LEb/d;", "", "r0", "()Z", "", "byteCount", "Lza/G;", "d0", "(J)V", "f", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", "", "readInt", "()I", "S0", "()J", "l", "LEb/g;", "H0", "()LEb/g;", "i0", "(J)LEb/g;", "LEb/q;", "options", "A", "(LEb/q;)I", "", "p0", "()[B", "V", "(J)[B", "LEb/y;", "sink", "u", "(LEb/y;)J", "", "S", "()Ljava/lang/String;", "limit", "B", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "B0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "bytes", "z", "(LEb/g;)J", "targetBytes", "s", "peek", "()LEb/f;", "Ljava/io/InputStream;", "T0", "()Ljava/io/InputStream;", "b", "buffer", "LEb/u;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface f extends A, ReadableByteChannel {
    int A(q options) throws IOException;

    String B(long limit) throws IOException;

    String B0(Charset charset) throws IOException;

    g H0() throws IOException;

    String S() throws IOException;

    long S0() throws IOException;

    InputStream T0();

    byte[] V(long byteCount) throws IOException;

    C0325d b();

    void d0(long byteCount) throws IOException;

    boolean f(long byteCount) throws IOException;

    g i0(long byteCount) throws IOException;

    void l(long byteCount) throws IOException;

    C0325d p();

    byte[] p0() throws IOException;

    f peek();

    boolean r0() throws IOException;

    byte readByte() throws IOException;

    int readInt() throws IOException;

    short readShort() throws IOException;

    long s(g targetBytes) throws IOException;

    long u(y sink) throws IOException;

    long z(g bytes) throws IOException;
}
