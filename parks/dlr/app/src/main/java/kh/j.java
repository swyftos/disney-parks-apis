package kh;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class j implements xg.j<InputStream, c> {
    private final List<ImageHeaderParser> a;
    private final xg.j<ByteBuffer, c> b;
    private final ah.b c;

    public j(List<ImageHeaderParser> list, xg.j<ByteBuffer, c> jVar, ah.b bVar) {
        this.a = list;
        this.b = jVar;
        this.c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            LogInstrumentation.w("StreamGifDecoder", "Error reading data from stream", e);
            return null;
        }
    }

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v<c> a(InputStream inputStream, int i, int i2, xg.h hVar) throws IOException {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(bArrE), i, i2, hVar);
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, xg.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.b)).booleanValue() && com.bumptech.glide.load.a.f(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF;
    }
}
