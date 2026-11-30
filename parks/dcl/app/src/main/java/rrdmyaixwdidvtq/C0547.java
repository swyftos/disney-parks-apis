package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλλπλ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/core/storage/ColorboxStorageContainer;", "Lcom/inmobile/sse/core/storage/StringStorageContainer;", Bookmarks.ELEMENT, "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "colorbox", "Lcom/inmobile/sse/core/storage/ColorBoxes;", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/core/storage/ColorBoxes;)V", "contains", "", "key", "", "getString", "putString", "", "value", "remove", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0547 extends AbstractC0550 {

    /* JADX INFO: renamed from: Ѩ04680468Ѩ0468Ѩ0468, reason: contains not printable characters */
    public static int f39060468046804680468 = 58;

    /* JADX INFO: renamed from: Ѩ0468Ѩ04680468Ѩ0468, reason: contains not printable characters */
    public static int f39070468046804680468 = 1;

    /* JADX INFO: renamed from: ѨѨ046804680468Ѩ0468, reason: contains not printable characters */
    public static int f39080468046804680468 = 2;

    /* JADX INFO: renamed from: ѨѨѨ04680468Ѩ0468, reason: contains not printable characters */
    public static int f3909046804680468;

    /* JADX INFO: renamed from: М041CМ041C041CМ041C, reason: contains not printable characters */
    private final EnumC0512 f3910041C041C041C041C;

    /* JADX INFO: renamed from: МММ041C041CМ041C, reason: contains not printable characters */
    private final C0536 f3911041C041C041C;

    public C0547(C0536 storage, EnumC0512 colorbox) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(colorbox, "colorbox");
        this.f3911041C041C041C = storage;
        this.f3910041C041C041C041C = colorbox;
    }

    /* JADX INFO: renamed from: Ѩ0468046804680468Ѩ0468, reason: contains not printable characters */
    public static int m1045504680468046804680468() {
        return 6;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨѨ04680468, reason: contains not printable characters */
    public static int m10456046804680468() {
        return 2;
    }

    /* JADX INFO: renamed from: ѨѨѨѨѨ04680468, reason: contains not printable characters */
    public static int m1045704680468() {
        return 1;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧ04670467ѧ0467ѧѧ */
    public void mo10290046704670467(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = f39060468046804680468;
        int i2 = f39070468046804680468;
        int i3 = i + i2;
        if (((i2 + i) * i) % f39080468046804680468 != f3909046804680468) {
            f39060468046804680468 = 35;
            f3909046804680468 = m1045504680468046804680468();
        }
        int i4 = i3 * i;
        int i5 = f39060468046804680468;
        if (((f39070468046804680468 + i5) * i5) % f39080468046804680468 != f3909046804680468) {
            f39060468046804680468 = 74;
            f3909046804680468 = m1045504680468046804680468();
        }
        if (i4 % f39080468046804680468 != f3909046804680468) {
            f39060468046804680468 = m1045504680468046804680468();
            f3909046804680468 = 17;
        }
        this.f3911041C041C041C.m1040804670467(this.f3910041C041C041C041C, key, value);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧ0467ѧѧ0467ѧѧ */
    public boolean mo1029104670467(String key) {
        int i = f39060468046804680468;
        int i2 = f39070468046804680468;
        int i3 = f39080468046804680468;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f3909046804680468;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f39060468046804680468 = m1045504680468046804680468();
                f3909046804680468 = 81;
            }
            f39060468046804680468 = 65;
            int iM1045504680468046804680468 = m1045504680468046804680468();
            int i6 = f39060468046804680468;
            if ((i6 * (f39070468046804680468 + i6)) % m10456046804680468() != 0) {
                f39060468046804680468 = 12;
                f3909046804680468 = m1045504680468046804680468();
            }
            f3909046804680468 = iM1045504680468046804680468;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f3911041C041C041C.m104090467(this.f3910041C041C041C041C, key);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧѧ0467ѧ0467ѧѧ */
    public String mo1029204670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = f39060468046804680468;
        int i2 = f39070468046804680468;
        int i3 = f39080468046804680468;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f3909046804680468;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f39060468046804680468 = m1045504680468046804680468();
                f3909046804680468 = m1045504680468046804680468();
            }
            f39060468046804680468 = 50;
            f3909046804680468 = m1045504680468046804680468();
        }
        C0536 c0536 = this.f3911041C041C041C;
        EnumC0512 enumC0512 = this.f3910041C041C041C041C;
        int i6 = f39060468046804680468;
        if ((i6 * (m1045704680468() + i6)) % m10456046804680468() != 0) {
            f39060468046804680468 = 22;
            f3909046804680468 = 45;
        }
        return C0536.m103870467046704670467(c0536, enumC0512, key, null, 4, null);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧѧѧ04670467ѧѧ */
    public void mo1029304670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f3911041C041C041C.m10402046704670467(this.f3910041C041C041C041C, key);
    }
}
