package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/core/storage/PlaintextStorageContainer;", "Lcom/inmobile/sse/core/storage/StringStorageContainer;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "", "key", "", "contains", "(Ljava/lang/String;)Z", "getString", "(Ljava/lang/String;)Ljava/lang/String;", ServicesConstants.VALUE, "", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "remove", "(Ljava/lang/String;)V", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f0 extends m0 {
    public static int f = 41;
    public static int g = 0;
    public static int h = 1;
    public static int i = 2;

    @NotNull
    private final h0 e;

    public f0(@NotNull h0 h0Var) {
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        this.e = h0Var;
    }

    public static int m() {
        return 40;
    }

    public static int n() {
        return 1;
    }

    public static int o() {
        return 2;
    }

    @Override // jq0.j0
    public void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i2 = f;
        if ((i2 * (h + i2)) % i != 0) {
            f = 78;
            g = m();
        }
        h0 h0Var = this.e;
        int i3 = f;
        int i4 = h;
        int i5 = i;
        if (((i3 + i4) * i3) % i5 != 0) {
            if (((i4 + i3) * i3) % i5 != g) {
                f = m();
                g = m();
            }
            f = 94;
            g = 29;
        }
        h0Var.o(str);
    }

    @Override // jq0.j0
    public void e(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.VALUE);
        h0 h0Var = this.e;
        int i2 = f;
        int iO = ((h + i2) * i2) % o();
        int i3 = g;
        if (((m() + h) * m()) % i != g) {
            f = m();
            g = 57;
        }
        if (iO != i3) {
            f = 9;
            g = m();
        }
        h0Var.r(str, str2);
    }

    @Override // jq0.j0
    @Nullable
    public String f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        h0 h0Var = this.e;
        int i2 = f;
        if ((i2 * (h + i2)) % i != 0) {
            f = m();
            g = 2;
        }
        return h0.n(h0Var, str, null, 2, null);
    }

    @Override // jq0.j0
    public boolean g(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        h0 h0Var = this.e;
        int i2 = f;
        int i3 = h;
        int i4 = (i2 + i3) * i2;
        int i5 = i;
        if (i4 % i5 != g) {
            f = 72;
            g = 96;
            if ((72 * (i3 + 72)) % i5 != 0) {
                f = m();
                g = 79;
            }
        }
        if (h0.n(h0Var, str, null, 2, null) == null) {
            return false;
        }
        if (((f + n()) * f) % i != g) {
            f = 61;
            g = 97;
        }
        return true;
    }
}
