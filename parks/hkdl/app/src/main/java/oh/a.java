package oh;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import ph.l;
import ug.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements f {
    private final int b;
    private final f c;

    private a(int i, f fVar) {
        this.b = i;
        this.c = fVar;
    }

    public static f c(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        this.c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.b == aVar.b && this.c.equals(aVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ug.f
    public int hashCode() {
        return l.p(this.c, this.b);
    }
}
