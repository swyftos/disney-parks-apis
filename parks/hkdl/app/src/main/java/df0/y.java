package df0;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class y extends w {
    private final IOException a;

    public y(IOException iOException) {
        super(iOException);
        this.a = iOException;
    }

    @Override // df0.w
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((y) obj).a);
    }

    @Override // df0.w
    public int hashCode() {
        return Objects.hash(this.a);
    }
}
