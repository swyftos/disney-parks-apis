package K1;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TsPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface K {

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f2308c;

        public a(String str, int i5, byte[] bArr) {
            this.f2306a = str;
            this.f2307b = i5;
            this.f2308c = bArr;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<a> f2312d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f2313e;

        public b(int i5, String str, int i6, List<a> list, byte[] bArr) {
            this.f2309a = i5;
            this.f2310b = str;
            this.f2311c = i6;
            this.f2312d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f2313e = bArr;
        }

        public int a() {
            int i5 = this.f2311c;
            if (i5 != 2) {
                return i5 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public interface c {
        K a(int i5, b bVar);

        SparseArray<K> b();
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f2318e;

        public d(int i5, int i6) {
            this(Integer.MIN_VALUE, i5, i6);
        }

        private void d() {
            if (this.f2317d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i5 = this.f2317d;
            this.f2317d = i5 == Integer.MIN_VALUE ? this.f2315b : i5 + this.f2316c;
            this.f2318e = this.f2314a + this.f2317d;
        }

        public String b() {
            d();
            return this.f2318e;
        }

        public int c() {
            d();
            return this.f2317d;
        }

        public d(int i5, int i6, int i7) {
            String str;
            if (i5 != Integer.MIN_VALUE) {
                str = i5 + "/";
            } else {
                str = "";
            }
            this.f2314a = str;
            this.f2315b = i6;
            this.f2316c = i7;
            this.f2317d = Integer.MIN_VALUE;
            this.f2318e = "";
        }
    }

    void a(N0.B b5, p023e1.r rVar, d dVar);

    void b();

    void c(N0.v vVar, int i5) throws ParserException;
}
