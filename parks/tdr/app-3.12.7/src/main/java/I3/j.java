package I3;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: StreamGifDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements p291w3.j<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f2773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p291w3.j<ByteBuffer, c> f2774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p330z3.b f2775c;

    public j(List<ImageHeaderParser> list, p291w3.j<ByteBuffer, c> jVar, p330z3.b bVar) {
        this.f2773a = list;
        this.f2774b = jVar;
        this.f2775c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e10) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            return null;
        }
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p317y3.c<c> a(InputStream inputStream, int i10, int i11, p291w3.h hVar) throws IOException {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f2774b.a(ByteBuffer.wrap(bArrE), i10, i11, hVar);
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, p291w3.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.f2772b)).booleanValue() && com.bumptech.glide.load.a.f(this.f2773a, inputStream, this.f2775c) == ImageHeaderParser.ImageType.GIF;
    }
}
