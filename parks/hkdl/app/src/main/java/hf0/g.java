package hf0;

import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class g {
    public final String a;
    public final String b;
    public final LDContext c;
    public final LDValue d;

    public g(String str, String str2, LDContext lDContext, LDValue lDValue) {
        this.b = str2;
        this.c = lDContext;
        this.d = lDValue;
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            g gVar = (g) obj;
            if (Objects.equals(this.a, gVar.a) && Objects.equals(this.b, gVar.b) && Objects.equals(this.c, gVar.c) && Objects.equals(this.d, gVar.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
