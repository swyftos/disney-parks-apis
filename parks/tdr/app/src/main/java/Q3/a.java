package Q3;

import R3.l;
import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p116x3.e;

/* JADX INFO: compiled from: AndroidResourceSignature.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3775c;

    private a(int i5, e eVar) {
        this.f3774b = i5;
        this.f3775c = eVar;
    }

    public static e c(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        this.f3775c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f3774b).array());
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3774b == aVar.f3774b && this.f3775c.equals(aVar.f3775c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        return l.q(this.f3775c, this.f3774b);
    }
}
