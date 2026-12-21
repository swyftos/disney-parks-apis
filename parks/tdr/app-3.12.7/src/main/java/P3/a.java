package P3;

import Q3.l;
import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p291w3.e;

/* JADX INFO: compiled from: AndroidResourceSignature.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f9714c;

    private a(int i10, e eVar) {
        this.f9713b = i10;
        this.f9714c = eVar;
    }

    public static e c(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        this.f9714c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f9713b).array());
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f9713b == aVar.f9713b && this.f9714c.equals(aVar.f9714c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        return l.q(this.f9714c, this.f9713b);
    }
}
