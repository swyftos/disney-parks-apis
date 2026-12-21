package p185o1;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: EventMessageEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f49223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f49224b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f49223a = byteArrayOutputStream;
        this.f49224b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(a aVar) {
        this.f49223a.reset();
        try {
            b(this.f49224b, aVar.f49217a);
            String str = aVar.f49218b;
            if (str == null) {
                str = "";
            }
            b(this.f49224b, str);
            this.f49224b.writeLong(aVar.f49219c);
            this.f49224b.writeLong(aVar.f49220d);
            this.f49224b.write(aVar.f49221e);
            this.f49224b.flush();
            return this.f49223a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
