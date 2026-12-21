package p032c4;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.z;

/* JADX INFO: compiled from: SemanticVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u001d\u0010\u0005\u001a\u00020\u00028&X¦\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001d\u0010\u0007\u001a\u00020\u00028&X¦\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u001d\u0010\t\u001a\u00020\u00028&X¦\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Lc4/b;", "", "Lza/z;", "z", "()I", "major", "L", "minor", "E", "patch", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface b extends Comparable<b> {

    /* JADX INFO: compiled from: SemanticVersion.kt */
    @Metadata(k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class a {
        public static int a(b bVar, b other) {
            C4448t.f(other, "other");
            if (bVar.z() != other.z()) {
                return Integer.compareUnsigned(bVar.z(), other.z()) > 0 ? 1 : -1;
            }
            if (bVar.L() != other.L()) {
                return Integer.compareUnsigned(bVar.L(), other.L()) > 0 ? 1 : -1;
            }
            if (bVar.E() != other.E()) {
                return Integer.compareUnsigned(bVar.E(), other.E()) > 0 ? 1 : -1;
            }
            return 0;
        }

        public static String b(b bVar) {
            return z.j(bVar.z()) + "." + z.j(bVar.L()) + "." + z.j(bVar.E());
        }
    }

    int E();

    int L();

    int z();
}
