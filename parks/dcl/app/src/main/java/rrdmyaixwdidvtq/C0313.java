package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνΰΰΰνν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/PermissionDenied;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "permission", "", "(Ljava/lang/String;)V", "getPermission", "()Ljava/lang/String;", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0313 implements InterfaceC0297 {

    /* JADX INFO: renamed from: Ѫ046A046A046AѪѪѪ, reason: contains not printable characters */
    public static int f2831046A046A046A = 0;

    /* JADX INFO: renamed from: Ѫ046AѪѪ046AѪѪ, reason: contains not printable characters */
    public static int f2832046A046A = 2;

    /* JADX INFO: renamed from: ѪѪ046A046AѪѪѪ, reason: contains not printable characters */
    public static int f2833046A046A = 46;

    /* JADX INFO: renamed from: ѪѪѪѪ046AѪѪ, reason: contains not printable characters */
    public static int f2834046A = 1;

    /* JADX INFO: renamed from: СС0421СС04210421, reason: contains not printable characters */
    private final String f2835042104210421;

    public C0313(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.f2835042104210421 = permission;
    }

    /* JADX INFO: renamed from: Ѫ046A046AѪ046AѪѪ, reason: contains not printable characters */
    public static int m9376046A046A046A() {
        return 2;
    }

    /* JADX INFO: renamed from: ѪѪ046AѪ046AѪѪ, reason: contains not printable characters */
    public static int m9377046A046A() {
        return 39;
    }

    public String toString() {
        if (((m9377046A046A() + f2834046A) * m9377046A046A()) % f2832046A046A != f2831046A046A046A) {
            int i = f2833046A046A;
            if (((f2834046A + i) * i) % m9376046A046A046A() != f2831046A046A046A) {
                f2833046A046A = m9377046A046A();
                f2831046A046A046A = 93;
            }
            f2833046A046A = m9377046A046A();
            f2831046A046A046A = m9377046A046A();
        }
        return "Permission denied: " + this.f2835042104210421;
    }

    /* JADX INFO: renamed from: УУ04230423У04230423, reason: contains not printable characters */
    public final String m93780423042304230423() {
        String str = this.f2835042104210421;
        int i = f2833046A046A;
        if (((f2834046A + i) * i) % f2832046A046A != f2831046A046A046A) {
            f2833046A046A = 19;
            f2831046A046A046A = m9377046A046A();
        }
        return str;
    }
}
