package gq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/core/storage/ColorboxStorageContainer;", "Lcom/inmobile/sse/core/storage/StringStorageContainer;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/core/storage/ColorBoxes;", "colorbox", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/core/storage/ColorBoxes;)V", "", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "", "contains", "(Ljava/lang/String;)Z", "getString", "(Ljava/lang/String;)Ljava/lang/String;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "remove", "(Ljava/lang/String;)V", "Lcom/inmobile/sse/core/storage/ColorBoxes;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l0 extends m0 {
    public static int g = 58;
    public static int h = 0;
    public static int i = 1;
    public static int j = 2;
    private final h0 e;
    private final d0 f;

    public l0(h0 storage, d0 colorbox) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(colorbox, "colorbox");
        this.e = storage;
        this.f = colorbox;
    }

    public static int m() {
        return 6;
    }

    public static int n() {
        return 2;
    }

    public static int o() {
        return 1;
    }

    @Override // gq0.j0
    public void a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.e.j(this.f, key);
    }

    @Override // gq0.j0
    public void e(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        int i2 = g;
        int i3 = i;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % j != h) {
            g = 35;
            h = m();
        }
        int i5 = i4 * i2;
        int i6 = g;
        if (((i + i6) * i6) % j != h) {
            g = 74;
            h = m();
        }
        if (i5 % j != h) {
            g = m();
            h = 17;
        }
        this.e.u(this.f, key, value);
    }

    @Override // gq0.j0
    public String f(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i2 = g;
        int i3 = i;
        int i4 = j;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = h;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                g = m();
                h = m();
            }
            g = 50;
            h = m();
        }
        h0 h0Var = this.e;
        d0 d0Var = this.f;
        int i7 = g;
        if ((i7 * (o() + i7)) % n() != 0) {
            g = 22;
            h = 45;
        }
        return h0.h(h0Var, d0Var, key, null, 4, null);
    }

    @Override // gq0.j0
    public boolean g(String key) {
        int i2 = g;
        int i3 = i;
        int i4 = j;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = h;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                g = m();
                h = 81;
            }
            g = 65;
            int iM = m();
            int i7 = g;
            if ((i7 * (i + i7)) % n() != 0) {
                g = 12;
                h = m();
            }
            h = iM;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.e.v(this.f, key);
    }
}
