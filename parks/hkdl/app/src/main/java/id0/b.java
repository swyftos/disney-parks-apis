package id0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzq;
import com.google.android.gms.internal.mlkit_common.zzr;
import com.google.mlkit.common.sdkinternal.l;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b {
    private static final Map e = new EnumMap(jd0.a.class);
    public static final Map f = new EnumMap(jd0.a.class);
    private final String a;
    private final jd0.a b;
    private final l c;
    private String d;

    @KeepForSdk
    public String a() {
        return this.d;
    }

    @KeepForSdk
    public String b() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        return (String) f.get(this.b);
    }

    @KeepForSdk
    public l c() {
        return this.c;
    }

    @KeepForSdk
    public String d() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        return "COM.GOOGLE.BASE_".concat(String.valueOf((String) f.get(this.b)));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equal(this.a, bVar.a) && Objects.equal(this.b, bVar.b) && Objects.equal(this.c, bVar.c);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public String toString() {
        zzq zzqVarZzb = zzr.zzb("RemoteModel");
        zzqVarZzb.zza("modelName", this.a);
        zzqVarZzb.zza("baseModel", this.b);
        zzqVarZzb.zza("modelType", this.c);
        return zzqVarZzb.toString();
    }
}
