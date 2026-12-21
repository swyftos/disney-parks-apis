package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλλπλ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/core/storage/PlaintextStorageContainer;", "Lcom/inmobile/sse/core/storage/StringStorageContainer;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "contains", "", "key", "", "getString", "putString", "", "value", ProductAction.ACTION_REMOVE, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0283 extends AbstractC0317 {

    /* JADX INFO: renamed from: Ѩ04680468ѨѨ04680468, reason: contains not printable characters */
    public static int f10950468046804680468 = 41;

    /* JADX INFO: renamed from: Ѩ0468Ѩ0468Ѩ04680468, reason: contains not printable characters */
    public static int f10960468046804680468 = 1;

    /* JADX INFO: renamed from: ѨѨѨ0468Ѩ04680468, reason: contains not printable characters */
    public static int f1097046804680468 = 0;

    /* JADX INFO: renamed from: ѨѨѨѨ046804680468, reason: contains not printable characters */
    public static int f1098046804680468 = 2;

    /* JADX INFO: renamed from: ММ041C041C041CМ041C, reason: contains not printable characters */
    private final C0303 f1099041C041C041C041C;

    public C0283(C0303 c0303) {
        Intrinsics.checkNotNullParameter(c0303, "storage");
        this.f1099041C041C041C041C = c0303;
    }

    /* JADX INFO: renamed from: Ѩ046804680468Ѩ04680468, reason: contains not printable characters */
    public static int m295704680468046804680468() {
        return 40;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨ046804680468, reason: contains not printable characters */
    public static int m29580468046804680468() {
        return 1;
    }

    /* JADX INFO: renamed from: ѨѨ04680468Ѩ04680468, reason: contains not printable characters */
    public static int m29590468046804680468() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧ04670467ѧ0467ѧѧ, reason: contains not printable characters */
    public void mo2960046704670467(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        C0303 c0303 = this.f1099041C041C041C041C;
        int i = f10950468046804680468;
        int iM29590468046804680468 = ((f10960468046804680468 + i) * i) % m29590468046804680468();
        int i2 = f1097046804680468;
        if (((m295704680468046804680468() + f10960468046804680468) * m295704680468046804680468()) % f1098046804680468 != f1097046804680468) {
            f10950468046804680468 = m295704680468046804680468();
            f1097046804680468 = 57;
        }
        if (iM29590468046804680468 != i2) {
            f10950468046804680468 = 9;
            f1097046804680468 = m295704680468046804680468();
        }
        c0303.m307604670467(str, str2);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧ0467ѧѧ0467ѧѧ, reason: contains not printable characters */
    public boolean mo296104670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        C0303 c0303 = this.f1099041C041C041C041C;
        int i = f10950468046804680468;
        int i2 = f10960468046804680468;
        int i3 = (i + i2) * i;
        int i4 = f1098046804680468;
        if (i3 % i4 != f1097046804680468) {
            f10950468046804680468 = 72;
            f1097046804680468 = 96;
            if ((72 * (i2 + 72)) % i4 != 0) {
                f10950468046804680468 = m295704680468046804680468();
                f1097046804680468 = 79;
            }
        }
        if (C0303.m3059046704670467(c0303, str, null, 2, null) == null) {
            return false;
        }
        if (((f10950468046804680468 + m29580468046804680468()) * f10950468046804680468) % f1098046804680468 != f1097046804680468) {
            f10950468046804680468 = 61;
            f1097046804680468 = 97;
        }
        return true;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧѧ0467ѧ0467ѧѧ, reason: contains not printable characters */
    public String mo296204670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        C0303 c0303 = this.f1099041C041C041C041C;
        int i = f10950468046804680468;
        if ((i * (f10960468046804680468 + i)) % f1098046804680468 != 0) {
            f10950468046804680468 = m295704680468046804680468();
            f1097046804680468 = 2;
        }
        return C0303.m3059046704670467(c0303, str, null, 2, null);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧѧѧ04670467ѧѧ, reason: contains not printable characters */
    public void mo296304670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i = f10950468046804680468;
        if ((i * (f10960468046804680468 + i)) % f1098046804680468 != 0) {
            f10950468046804680468 = 78;
            f1097046804680468 = m295704680468046804680468();
        }
        C0303 c0303 = this.f1099041C041C041C041C;
        int i2 = f10950468046804680468;
        int i3 = f10960468046804680468;
        int i4 = f1098046804680468;
        if (((i2 + i3) * i2) % i4 != 0) {
            if (((i3 + i2) * i2) % i4 != f1097046804680468) {
                f10950468046804680468 = m295704680468046804680468();
                f1097046804680468 = m295704680468046804680468();
            }
            f10950468046804680468 = 94;
            f1097046804680468 = 29;
        }
        c0303.m3075046704670467(str);
    }
}
