package J1;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TsPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface K {

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f3863c;

        public a(String str, int i10, byte[] bArr) {
            this.f3861a = str;
            this.f3862b = i10;
            this.f3863c = bArr;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<a> f3867d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f3868e;

        public b(int i10, String str, int i11, List<a> list, byte[] bArr) {
            this.f3864a = i10;
            this.f3865b = str;
            this.f3866c = i11;
            this.f3867d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f3868e = bArr;
        }

        public int a() {
            int i10 = this.f3866c;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public interface c {
        SparseArray<K> a();

        K b(int i10, b bVar);
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3873e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        private void d() {
            if (this.f3872d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i10 = this.f3872d;
            this.f3872d = i10 == Integer.MIN_VALUE ? this.f3870b : i10 + this.f3871c;
            this.f3873e = this.f3869a + this.f3872d;
        }

        public String b() {
            d();
            return this.f3873e;
        }

        public int c() {
            d();
            return this.f3872d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f3869a = str;
            this.f3870b = i11;
            this.f3871c = i12;
            this.f3872d = Integer.MIN_VALUE;
            this.f3873e = "";
        }
    }

    void a(M0.v vVar, int i10) throws ParserException;

    void b(M0.B b10, p042d1.r rVar, d dVar);

    void c();
}
