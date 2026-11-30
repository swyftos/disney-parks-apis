package df0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class w extends Exception {
    protected w(String str) {
        super(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            w wVar = (w) obj;
            if (Objects.equals(getMessage(), wVar.getMessage()) && Objects.equals(getCause(), wVar.getCause())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getMessage(), getCause());
    }

    protected w(Exception exc) {
        super(exc);
    }
}
