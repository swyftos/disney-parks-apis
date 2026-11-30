package xp0;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import vp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b implements a {
    @Override // xp0.a
    public byte[] decompress(byte[] bArr) throws g {
        Inflater inflater = new Inflater(true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr), inflater);
                try {
                    byte[] bArr2 = new byte[256];
                    while (true) {
                        int i = inflaterInputStream.read(bArr2);
                        if (i == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inflaterInputStream.close();
                            inflater.end();
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            inflaterInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                inflater.end();
                throw th4;
            }
        } catch (IOException e) {
            throw new g("Problem decompressing data.", e);
        }
    }

    @Override // lp0.a
    public String f() {
        return "DEF";
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return true;
    }
}
