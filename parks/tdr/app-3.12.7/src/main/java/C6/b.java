package C6;

import D6.l;
import K4.C0965y;
import K4.C0966z;
import com.google.android.gms.common.internal.C2607l;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f1078d = new EnumMap(E6.a.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f1079e = new EnumMap(E6.a.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E6.a f1081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f1082c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C2607l.a(this.f1080a, bVar.f1080a) && C2607l.a(this.f1081b, bVar.f1081b) && C2607l.a(this.f1082c, bVar.f1082c);
    }

    public int hashCode() {
        return C2607l.b(this.f1080a, this.f1081b, this.f1082c);
    }

    public String toString() {
        C0965y c0965yA = C0966z.a("RemoteModel");
        c0965yA.a("modelName", this.f1080a);
        c0965yA.a("baseModel", this.f1081b);
        c0965yA.a("modelType", this.f1082c);
        return c0965yA.toString();
    }
}
