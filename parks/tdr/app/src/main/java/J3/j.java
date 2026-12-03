package J3;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: StreamGifDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements p116x3.j<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f1470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p116x3.j<ByteBuffer, c> f1471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A3.b f1472c;

    public j(List<ImageHeaderParser> list, p116x3.j<ByteBuffer, c> jVar, A3.b bVar) {
        this.f1470a = list;
        this.f1471b = jVar;
        this.f1472c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i5 = inputStream.read(bArr);
                if (i5 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i5);
            }
        } catch (IOException e5) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e5);
            return null;
        }
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<c> a(InputStream inputStream, int i5, int i6, p116x3.h hVar) throws IOException {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f1471b.a(ByteBuffer.wrap(bArrE), i5, i6, hVar);
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, p116x3.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.f1469b)).booleanValue() && com.bumptech.glide.load.a.f(this.f1470a, inputStream, this.f1472c) == ImageHeaderParser.ImageType.GIF;
    }
}
