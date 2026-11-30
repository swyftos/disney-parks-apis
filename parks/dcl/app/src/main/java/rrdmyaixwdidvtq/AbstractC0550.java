package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλπλλ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/core/storage/StringStorageContainer;", "Lcom/inmobile/sse/core/storage/StorageContainer;", "()V", "getBoolean", "", "key", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getInt", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "putBoolean", "", "value", "putInt", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractC0550 implements InterfaceC0541 {

    /* JADX INFO: renamed from: Ц04260426ЦЦ04260426, reason: contains not printable characters */
    public static int f39180426042604260426 = 2;

    /* JADX INFO: renamed from: Ц0426Ц0426Ц04260426, reason: contains not printable characters */
    public static int f39190426042604260426 = 0;

    /* JADX INFO: renamed from: Ц0426ЦЦЦ04260426, reason: contains not printable characters */
    public static int f3920042604260426 = 25;

    /* JADX INFO: renamed from: ЦЦ0426ЦЦ04260426, reason: contains not printable characters */
    public static int f3921042604260426 = 1;

    /* JADX INFO: renamed from: Ц042604260426Ц04260426, reason: contains not printable characters */
    public static int m1046304260426042604260426() {
        return 2;
    }

    /* JADX INFO: renamed from: ЦЦ04260426Ц04260426, reason: contains not printable characters */
    public static int m104640426042604260426() {
        return 1;
    }

    /* JADX INFO: renamed from: ЦЦЦ0426Ц04260426, reason: contains not printable characters */
    public static int m10465042604260426() {
        return 14;
    }

    /* JADX INFO: renamed from: ЦЦЦЦ042604260426, reason: contains not printable characters */
    public static int m10466042604260426() {
        return 0;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧ04670467ѧ0467ѧ0467 */
    public void mo104340467046704670467(String key, int i) {
        int i2 = f3920042604260426;
        int i3 = f3921042604260426;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % f39180426042604260426 != 0) {
            f3920042604260426 = 45;
            f39190426042604260426 = m10465042604260426();
        }
        if ((i4 * i2) % f39180426042604260426 != f39190426042604260426) {
            f3920042604260426 = 47;
            f39190426042604260426 = m10465042604260426();
        }
        Intrinsics.checkNotNullParameter(key, "key");
        mo10290046704670467(key, String.valueOf(i));
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧ0467ѧѧ0467ѧ0467 */
    public Integer mo10435046704670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = f3920042604260426;
        if (((f3921042604260426 + i) * i) % f39180426042604260426 != f39190426042604260426) {
            f3920042604260426 = m10465042604260426();
            f39190426042604260426 = 91;
        }
        String strMo1029204670467 = mo1029204670467(key);
        if (strMo1029204670467 != null) {
            return Integer.valueOf(Integer.parseInt(strMo1029204670467));
        }
        return null;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧѧ0467ѧ0467ѧ0467 */
    public void mo10436046704670467(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (((m10465042604260426() + f3921042604260426) * m10465042604260426()) % f39180426042604260426 != f39190426042604260426) {
            f3920042604260426 = m10465042604260426();
            f39190426042604260426 = m10465042604260426();
        }
        int i = f3920042604260426;
        int i2 = f3921042604260426;
        int iM10465042604260426 = m10465042604260426();
        int i3 = iM10465042604260426 * (f3921042604260426 + iM10465042604260426);
        int i4 = f39180426042604260426;
        if (i3 % i4 != 0) {
            f3920042604260426 = 77;
            f39190426042604260426 = 44;
        }
        if ((i * (i2 + i)) % i4 != 0) {
            f3920042604260426 = m10465042604260426();
            f3921042604260426 = m10465042604260426();
        }
        mo10290046704670467(key, String.valueOf(z));
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧѧѧѧ0467ѧ0467 */
    public Boolean mo1043704670467(String key) {
        int iM10465042604260426 = m10465042604260426();
        if ((iM10465042604260426 * (f3921042604260426 + iM10465042604260426)) % f39180426042604260426 != 0) {
            f3920042604260426 = m10465042604260426();
            f39190426042604260426 = m10465042604260426();
        }
        Intrinsics.checkNotNullParameter(key, "key");
        if (((f3920042604260426 + m104640426042604260426()) * f3920042604260426) % f39180426042604260426 != m10466042604260426()) {
            f3920042604260426 = m10465042604260426();
            f39190426042604260426 = m10465042604260426();
        }
        String strMo1029204670467 = mo1029204670467(key);
        if (strMo1029204670467 == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(strMo1029204670467));
        int i = f3920042604260426;
        if ((i * (m104640426042604260426() + i)) % m1046304260426042604260426() != 0) {
            f3920042604260426 = m10465042604260426();
            f39190426042604260426 = 12;
        }
        return boolValueOf;
    }
}
