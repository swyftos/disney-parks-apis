package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνΰΰΰνν, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/PermissionDenied;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "permission", "", "(Ljava/lang/String;)V", "getPermission", "()Ljava/lang/String;", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0080 implements InterfaceC0064 {

    /* JADX INFO: renamed from: Ѫ046A046A046AѪѪѪ, reason: contains not printable characters */
    public static int f168046A046A046A = 0;

    /* JADX INFO: renamed from: Ѫ046AѪѪ046AѪѪ, reason: contains not printable characters */
    public static int f169046A046A = 2;

    /* JADX INFO: renamed from: ѪѪ046A046AѪѪѪ, reason: contains not printable characters */
    public static int f170046A046A = 46;

    /* JADX INFO: renamed from: ѪѪѪѪ046AѪѪ, reason: contains not printable characters */
    public static int f171046A = 1;

    /* JADX INFO: renamed from: СС0421СС04210421, reason: contains not printable characters */
    private final String f172042104210421;

    public C0080(String str) {
        Intrinsics.checkNotNullParameter(str, "permission");
        this.f172042104210421 = str;
    }

    /* JADX INFO: renamed from: Ѫ046A046AѪ046AѪѪ, reason: contains not printable characters */
    public static int m2046046A046A046A() {
        return 2;
    }

    /* JADX INFO: renamed from: ѪѪ046AѪ046AѪѪ, reason: contains not printable characters */
    public static int m2047046A046A() {
        return 39;
    }

    public String toString() {
        if (((m2047046A046A() + f171046A) * m2047046A046A()) % f169046A046A != f168046A046A046A) {
            int i = f170046A046A;
            if (((f171046A + i) * i) % m2046046A046A046A() != f168046A046A046A) {
                f170046A046A = m2047046A046A();
                f168046A046A046A = 93;
            }
            f170046A046A = m2047046A046A();
            f168046A046A046A = m2047046A046A();
        }
        return "Permission denied: " + this.f172042104210421;
    }

    /* JADX INFO: renamed from: УУ04230423У04230423, reason: contains not printable characters */
    public final String m20480423042304230423() {
        String str = this.f172042104210421;
        int i = f170046A046A;
        if (((f171046A + i) * i) % f169046A046A != f168046A046A046A) {
            f170046A046A = 19;
            f168046A046A046A = m2047046A046A();
        }
        return str;
    }
}
