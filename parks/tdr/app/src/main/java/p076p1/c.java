package p076p1;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: EventMessageEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f19284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f19285b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f19284a = byteArrayOutputStream;
        this.f19285b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(a aVar) {
        this.f19284a.reset();
        try {
            b(this.f19285b, aVar.f19278a);
            String str = aVar.f19279b;
            if (str == null) {
                str = "";
            }
            b(this.f19285b, str);
            this.f19285b.writeLong(aVar.f19280c);
            this.f19285b.writeLong(aVar.f19281d);
            this.f19285b.write(aVar.f19282e);
            this.f19285b.flush();
            return this.f19284a.toByteArray();
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }
}
