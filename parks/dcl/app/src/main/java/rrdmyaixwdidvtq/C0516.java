package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλλπλ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/core/storage/PlaintextStorageContainer;", "Lcom/inmobile/sse/core/storage/StringStorageContainer;", Bookmarks.ELEMENT, "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "contains", "", "key", "", "getString", "putString", "", "value", "remove", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0516 extends AbstractC0550 {

    /* JADX INFO: renamed from: Ѩ04680468ѨѨ04680468, reason: contains not printable characters */
    public static int f37580468046804680468 = 41;

    /* JADX INFO: renamed from: Ѩ0468Ѩ0468Ѩ04680468, reason: contains not printable characters */
    public static int f37590468046804680468 = 1;

    /* JADX INFO: renamed from: ѨѨѨ0468Ѩ04680468, reason: contains not printable characters */
    public static int f3760046804680468 = 0;

    /* JADX INFO: renamed from: ѨѨѨѨ046804680468, reason: contains not printable characters */
    public static int f3761046804680468 = 2;

    /* JADX INFO: renamed from: ММ041C041C041CМ041C, reason: contains not printable characters */
    private final C0536 f3762041C041C041C041C;

    public C0516(C0536 storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f3762041C041C041C041C = storage;
    }

    /* JADX INFO: renamed from: Ѩ046804680468Ѩ04680468, reason: contains not printable characters */
    public static int m1028704680468046804680468() {
        return 40;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨ046804680468, reason: contains not printable characters */
    public static int m102880468046804680468() {
        return 1;
    }

    /* JADX INFO: renamed from: ѨѨ04680468Ѩ04680468, reason: contains not printable characters */
    public static int m102890468046804680468() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧ04670467ѧ0467ѧѧ, reason: contains not printable characters */
    public void mo10290046704670467(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C0536 c0536 = this.f3762041C041C041C041C;
        int i = f37580468046804680468;
        int iM102890468046804680468 = ((f37590468046804680468 + i) * i) % m102890468046804680468();
        int i2 = f3760046804680468;
        if (((m1028704680468046804680468() + f37590468046804680468) * m1028704680468046804680468()) % f3761046804680468 != f3760046804680468) {
            f37580468046804680468 = m1028704680468046804680468();
            f3760046804680468 = 57;
        }
        if (iM102890468046804680468 != i2) {
            f37580468046804680468 = 9;
            f3760046804680468 = m1028704680468046804680468();
        }
        c0536.m1040604670467(key, value);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧ0467ѧѧ0467ѧѧ, reason: contains not printable characters */
    public boolean mo1029104670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C0536 c0536 = this.f3762041C041C041C041C;
        int i = f37580468046804680468;
        int i2 = f37590468046804680468;
        int i3 = (i + i2) * i;
        int i4 = f3761046804680468;
        if (i3 % i4 != f3760046804680468) {
            f37580468046804680468 = 72;
            f3760046804680468 = 96;
            if ((72 * (i2 + 72)) % i4 != 0) {
                f37580468046804680468 = m1028704680468046804680468();
                f3760046804680468 = 79;
            }
        }
        if (C0536.m10389046704670467(c0536, key, null, 2, null) == null) {
            return false;
        }
        if (((f37580468046804680468 + m102880468046804680468()) * f37580468046804680468) % f3761046804680468 != f3760046804680468) {
            f37580468046804680468 = 61;
            f3760046804680468 = 97;
        }
        return true;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧѧ0467ѧ0467ѧѧ, reason: contains not printable characters */
    public String mo1029204670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C0536 c0536 = this.f3762041C041C041C041C;
        int i = f37580468046804680468;
        if ((i * (f37590468046804680468 + i)) % f3761046804680468 != 0) {
            f37580468046804680468 = m1028704680468046804680468();
            f3760046804680468 = 2;
        }
        return C0536.m10389046704670467(c0536, key, null, 2, null);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0541
    /* JADX INFO: renamed from: ѧѧѧ04670467ѧѧ, reason: contains not printable characters */
    public void mo1029304670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = f37580468046804680468;
        if ((i * (f37590468046804680468 + i)) % f3761046804680468 != 0) {
            f37580468046804680468 = 78;
            f3760046804680468 = m1028704680468046804680468();
        }
        C0536 c0536 = this.f3762041C041C041C041C;
        int i2 = f37580468046804680468;
        int i3 = f37590468046804680468;
        int i4 = f3761046804680468;
        if (((i2 + i3) * i2) % i4 != 0) {
            if (((i3 + i2) * i2) % i4 != f3760046804680468) {
                f37580468046804680468 = m1028704680468046804680468();
                f3760046804680468 = m1028704680468046804680468();
            }
            f37580468046804680468 = 94;
            f3760046804680468 = 29;
        }
        c0536.m10405046704670467(key);
    }
}
