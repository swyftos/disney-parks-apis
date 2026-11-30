package hf0;

import com.launchdarkly.sdk.LDContext;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class m {
    public final LDContext a;
    public final Integer b;

    public m(LDContext lDContext, Integer num) {
        this.a = lDContext;
        this.b = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            m mVar = (m) obj;
            if (Objects.equals(this.a, mVar.a) && Objects.equals(this.b, mVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
