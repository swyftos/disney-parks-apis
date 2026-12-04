package G6;

import H6.l;
import L4.C0215y;
import L4.C0216z;
import com.google.android.gms.common.internal.C0818l;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class b {
    private static final Map d = new EnumMap(I6.a.class);
    public static final Map e = new EnumMap(I6.a.class);
    private final String a;
    private final I6.a b;
    private final l c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C0818l.a(this.a, bVar.a) && C0818l.a(this.b, bVar.b) && C0818l.a(this.c, bVar.c);
    }

    public int hashCode() {
        return C0818l.b(this.a, this.b, this.c);
    }

    public String toString() {
        C0215y c0215yA = C0216z.a("RemoteModel");
        c0215yA.a("modelName", this.a);
        c0215yA.a("baseModel", this.b);
        c0215yA.a("modelType", this.c);
        return c0215yA.toString();
    }
}
