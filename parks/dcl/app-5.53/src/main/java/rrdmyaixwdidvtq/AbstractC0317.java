package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλπλλ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/core/storage/StringStorageContainer;", "Lcom/inmobile/sse/core/storage/StorageContainer;", "()V", "getBoolean", "", "key", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getInt", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "putBoolean", "", "value", "putInt", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class AbstractC0317 implements InterfaceC0308 {

    /* JADX INFO: renamed from: Ц04260426ЦЦ04260426, reason: contains not printable characters */
    public static int f12550426042604260426 = 2;

    /* JADX INFO: renamed from: Ц0426Ц0426Ц04260426, reason: contains not printable characters */
    public static int f12560426042604260426 = 0;

    /* JADX INFO: renamed from: Ц0426ЦЦЦ04260426, reason: contains not printable characters */
    public static int f1257042604260426 = 25;

    /* JADX INFO: renamed from: ЦЦ0426ЦЦ04260426, reason: contains not printable characters */
    public static int f1258042604260426 = 1;

    /* JADX INFO: renamed from: Ц042604260426Ц04260426, reason: contains not printable characters */
    public static int m313304260426042604260426() {
        return 2;
    }

    /* JADX INFO: renamed from: ЦЦ04260426Ц04260426, reason: contains not printable characters */
    public static int m31340426042604260426() {
        return 1;
    }

    /* JADX INFO: renamed from: ЦЦЦ0426Ц04260426, reason: contains not printable characters */
    public static int m3135042604260426() {
        return 14;
    }

    /* JADX INFO: renamed from: ЦЦЦЦ042604260426, reason: contains not printable characters */
    public static int m3136042604260426() {
        return 0;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧ04670467ѧ0467ѧ0467 */
    public void mo31040467046704670467(String str, int i) {
        int i2 = f1257042604260426;
        int i3 = f1258042604260426;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % f12550426042604260426 != 0) {
            f1257042604260426 = 45;
            f12560426042604260426 = m3135042604260426();
        }
        if ((i4 * i2) % f12550426042604260426 != f12560426042604260426) {
            f1257042604260426 = 47;
            f12560426042604260426 = m3135042604260426();
        }
        Intrinsics.checkNotNullParameter(str, "key");
        mo2960046704670467(str, String.valueOf(i));
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧ0467ѧѧ0467ѧ0467 */
    public Integer mo3105046704670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i = f1257042604260426;
        if (((f1258042604260426 + i) * i) % f12550426042604260426 != f12560426042604260426) {
            f1257042604260426 = m3135042604260426();
            f12560426042604260426 = 91;
        }
        String strMo296204670467 = mo296204670467(str);
        if (strMo296204670467 != null) {
            return Integer.valueOf(Integer.parseInt(strMo296204670467));
        }
        return null;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧѧ0467ѧ0467ѧ0467 */
    public void mo3106046704670467(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (((m3135042604260426() + f1258042604260426) * m3135042604260426()) % f12550426042604260426 != f12560426042604260426) {
            f1257042604260426 = m3135042604260426();
            f12560426042604260426 = m3135042604260426();
        }
        int i = f1257042604260426;
        int i2 = f1258042604260426;
        int iM3135042604260426 = m3135042604260426();
        int i3 = iM3135042604260426 * (f1258042604260426 + iM3135042604260426);
        int i4 = f12550426042604260426;
        if (i3 % i4 != 0) {
            f1257042604260426 = 77;
            f12560426042604260426 = 44;
        }
        if ((i * (i2 + i)) % i4 != 0) {
            f1257042604260426 = m3135042604260426();
            f1258042604260426 = m3135042604260426();
        }
        mo2960046704670467(str, String.valueOf(z));
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧѧѧѧ0467ѧ0467 */
    public Boolean mo310704670467(String str) {
        int iM3135042604260426 = m3135042604260426();
        if ((iM3135042604260426 * (f1258042604260426 + iM3135042604260426)) % f12550426042604260426 != 0) {
            f1257042604260426 = m3135042604260426();
            f12560426042604260426 = m3135042604260426();
        }
        Intrinsics.checkNotNullParameter(str, "key");
        if (((f1257042604260426 + m31340426042604260426()) * f1257042604260426) % f12550426042604260426 != m3136042604260426()) {
            f1257042604260426 = m3135042604260426();
            f12560426042604260426 = m3135042604260426();
        }
        String strMo296204670467 = mo296204670467(str);
        if (strMo296204670467 == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(strMo296204670467));
        int i = f1257042604260426;
        if ((i * (m31340426042604260426() + i)) % m313304260426042604260426() != 0) {
            f1257042604260426 = m3135042604260426();
            f12560426042604260426 = 12;
        }
        return boolValueOf;
    }
}
