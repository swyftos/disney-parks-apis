package p032c4;

import Ua.J;
import Ua.s;
import java.io.IOException;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.z;

/* JADX INFO: compiled from: LibraryVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0013B&\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR#\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR#\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\rR(\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\n\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Lc4/a;", "Lc4/b;", "Lza/z;", "major", "minor", "patch", "<init>", "(IIILkotlin/jvm/internal/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "z", "b", "L", "c", "E", "<set-?>", "d", "Ljava/lang/String;", "getRawVersion", "rawVersion", "e", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class a implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int major;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int minor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int patch;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String rawVersion;

    /* JADX INFO: renamed from: c4.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: LibraryVersion.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lc4/a$a;", "", "<init>", "()V", "", "stringVersion", "Lc4/a;", "a", "(Ljava/lang/String;)Lc4/a;", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final a a(String stringVersion) throws IOException {
            C4448t.f(stringVersion, "stringVersion");
            StringBuilder sb2 = new StringBuilder();
            int length = stringVersion.length();
            int iD = 0;
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = stringVersion.charAt(i10);
                if (Character.isDigit(cCharAt) || cCharAt == '.') {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            C4448t.e(string, "filterTo(StringBuilder(), predicate).toString()");
            C4440k c4440k = null;
            if (string.length() == 0) {
                return null;
            }
            List listI0 = s.I0(string, new String[]{"."}, false, 0, 6, null);
            if (listI0.isEmpty() || ((CharSequence) listI0.get(0)).length() == 0) {
                return null;
            }
            int iD2 = J.d((String) listI0.get(0));
            int iD3 = (listI0.size() <= 1 || ((CharSequence) listI0.get(1)).length() <= 0) ? 0 : J.d((String) listI0.get(1));
            if (listI0.size() > 2 && ((CharSequence) listI0.get(2)).length() > 0) {
                iD = J.d((String) listI0.get(2));
            }
            a aVar = new a(iD2, iD3, iD, c4440k);
            aVar.rawVersion = stringVersion;
            return aVar;
        }

        private Companion() {
        }
    }

    public /* synthetic */ a(int i10, int i11, int i12, C4440k c4440k) {
        this(i10, i11, i12);
    }

    @Override // p032c4.b
    /* JADX INFO: renamed from: E, reason: from getter */
    public int getPatch() {
        return this.patch;
    }

    @Override // p032c4.b
    /* JADX INFO: renamed from: L, reason: from getter */
    public int getMinor() {
        return this.minor;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        return b.a.a(this, bVar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return getMajor() == aVar.getMajor() && getMinor() == aVar.getMinor() && getPatch() == aVar.getPatch();
    }

    public String g() {
        return b.a.b(this);
    }

    public int hashCode() {
        return (((z.i(getMajor()) * 31) + z.i(getMinor())) * 31) + z.i(getPatch());
    }

    public String toString() {
        return g();
    }

    @Override // p032c4.b
    /* JADX INFO: renamed from: z, reason: from getter */
    public int getMajor() {
        return this.major;
    }

    private a(int i10, int i11, int i12) {
        this.major = i10;
        this.minor = i11;
        this.patch = i12;
    }
}
