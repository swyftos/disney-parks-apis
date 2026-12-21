package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλλπλ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/core/storage/ColorboxStorageContainer;", "Lcom/inmobile/sse/core/storage/StringStorageContainer;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "colorbox", "Lcom/inmobile/sse/core/storage/ColorBoxes;", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/core/storage/ColorBoxes;)V", "contains", "", "key", "", "getString", "putString", "", "value", ProductAction.ACTION_REMOVE, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0314 extends AbstractC0317 {

    /* JADX INFO: renamed from: Ѩ04680468Ѩ0468Ѩ0468, reason: contains not printable characters */
    public static int f12430468046804680468 = 58;

    /* JADX INFO: renamed from: Ѩ0468Ѩ04680468Ѩ0468, reason: contains not printable characters */
    public static int f12440468046804680468 = 1;

    /* JADX INFO: renamed from: ѨѨ046804680468Ѩ0468, reason: contains not printable characters */
    public static int f12450468046804680468 = 2;

    /* JADX INFO: renamed from: ѨѨѨ04680468Ѩ0468, reason: contains not printable characters */
    public static int f1246046804680468;

    /* JADX INFO: renamed from: М041CМ041C041CМ041C, reason: contains not printable characters */
    private final EnumC0279 f1247041C041C041C041C;

    /* JADX INFO: renamed from: МММ041C041CМ041C, reason: contains not printable characters */
    private final C0303 f1248041C041C041C;

    public C0314(C0303 c0303, EnumC0279 enumC0279) {
        Intrinsics.checkNotNullParameter(c0303, "storage");
        Intrinsics.checkNotNullParameter(enumC0279, "colorbox");
        this.f1248041C041C041C = c0303;
        this.f1247041C041C041C041C = enumC0279;
    }

    /* JADX INFO: renamed from: Ѩ0468046804680468Ѩ0468, reason: contains not printable characters */
    public static int m312504680468046804680468() {
        return 6;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨѨ04680468, reason: contains not printable characters */
    public static int m3126046804680468() {
        return 2;
    }

    /* JADX INFO: renamed from: ѨѨѨѨѨ04680468, reason: contains not printable characters */
    public static int m312704680468() {
        return 1;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧ04670467ѧ0467ѧѧ */
    public void mo2960046704670467(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        int i = f12430468046804680468;
        int i2 = f12440468046804680468;
        int i3 = i + i2;
        if (((i2 + i) * i) % f12450468046804680468 != f1246046804680468) {
            f12430468046804680468 = 35;
            f1246046804680468 = m312504680468046804680468();
        }
        int i4 = i3 * i;
        int i5 = f12430468046804680468;
        if (((f12440468046804680468 + i5) * i5) % f12450468046804680468 != f1246046804680468) {
            f12430468046804680468 = 74;
            f1246046804680468 = m312504680468046804680468();
        }
        if (i4 % f12450468046804680468 != f1246046804680468) {
            f12430468046804680468 = m312504680468046804680468();
            f1246046804680468 = 17;
        }
        this.f1248041C041C041C.m307804670467(this.f1247041C041C041C041C, str, str2);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧ0467ѧѧ0467ѧѧ */
    public boolean mo296104670467(String str) {
        int i = f12430468046804680468;
        int i2 = f12440468046804680468;
        int i3 = f12450468046804680468;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1246046804680468;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f12430468046804680468 = m312504680468046804680468();
                f1246046804680468 = 81;
            }
            f12430468046804680468 = 65;
            int iM312504680468046804680468 = m312504680468046804680468();
            int i6 = f12430468046804680468;
            if ((i6 * (f12440468046804680468 + i6)) % m3126046804680468() != 0) {
                f12430468046804680468 = 12;
                f1246046804680468 = m312504680468046804680468();
            }
            f1246046804680468 = iM312504680468046804680468;
        }
        Intrinsics.checkNotNullParameter(str, "key");
        return this.f1248041C041C041C.m30790467(this.f1247041C041C041C041C, str);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧѧ0467ѧ0467ѧѧ */
    public String mo296204670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i = f12430468046804680468;
        int i2 = f12440468046804680468;
        int i3 = f12450468046804680468;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1246046804680468;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f12430468046804680468 = m312504680468046804680468();
                f1246046804680468 = m312504680468046804680468();
            }
            f12430468046804680468 = 50;
            f1246046804680468 = m312504680468046804680468();
        }
        C0303 c0303 = this.f1248041C041C041C;
        EnumC0279 enumC0279 = this.f1247041C041C041C041C;
        int i6 = f12430468046804680468;
        if ((i6 * (m312704680468() + i6)) % m3126046804680468() != 0) {
            f12430468046804680468 = 22;
            f1246046804680468 = 45;
        }
        return C0303.m30570467046704670467(c0303, enumC0279, str, null, 4, null);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0308
    /* JADX INFO: renamed from: ѧѧѧ04670467ѧѧ */
    public void mo296304670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f1248041C041C041C.m3072046704670467(this.f1247041C041C041C041C, str);
    }
}
