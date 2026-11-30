package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/inmobile/sse/core/storage/StringStorageContainer;", "Lcom/inmobile/sse/core/storage/StorageContainer;", "<init>", "()V", "", "key", "", "getBoolean", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", "getInt", "(Ljava/lang/String;)Ljava/lang/Integer;", ServicesConstants.VALUE, "", "putBoolean", "(Ljava/lang/String;Z)V", "putInt", "(Ljava/lang/String;I)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class m0 implements j0 {
    public static int a = 25;
    public static int b = 1;
    public static int c = 2;
    public static int d;

    public static int i() {
        return 2;
    }

    public static int j() {
        return 1;
    }

    public static int k() {
        return 14;
    }

    public static int l() {
        return 0;
    }

    @Override // jq0.j0
    @Nullable
    public Boolean b(@NotNull String str) {
        int iK = k();
        if ((iK * (b + iK)) % c != 0) {
            a = k();
            d = k();
        }
        Intrinsics.checkNotNullParameter(str, "key");
        if (((a + j()) * a) % c != l()) {
            a = k();
            d = k();
        }
        String strF = f(str);
        if (strF == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(strF));
        int i = a;
        if ((i * (j() + i)) % i() != 0) {
            a = k();
            d = 12;
        }
        return boolValueOf;
    }

    @Override // jq0.j0
    public void c(@NotNull String str, int i) {
        int i2 = a;
        int i3 = b;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % c != 0) {
            a = 45;
            d = k();
        }
        if ((i4 * i2) % c != d) {
            a = 47;
            d = k();
        }
        Intrinsics.checkNotNullParameter(str, "key");
        e(str, String.valueOf(i));
    }

    @Override // jq0.j0
    @Nullable
    public Integer d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i = a;
        if (((b + i) * i) % c != d) {
            a = k();
            d = 91;
        }
        String strF = f(str);
        if (strF != null) {
            return Integer.valueOf(Integer.parseInt(strF));
        }
        return null;
    }

    @Override // jq0.j0
    public void h(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (((k() + b) * k()) % c != d) {
            a = k();
            d = k();
        }
        int i = a;
        int i2 = b;
        int iK = k();
        int i3 = iK * (b + iK);
        int i4 = c;
        if (i3 % i4 != 0) {
            a = 77;
            d = 44;
        }
        if ((i * (i2 + i)) % i4 != 0) {
            a = k();
            b = k();
        }
        e(str, String.valueOf(z));
    }
}
