package p000;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψψϕψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0445 {

    /* JADX INFO: renamed from: Ѹ0478ѸѸѸ0478Ѹ, reason: contains not printable characters */
    private final C0461.EnumC0462 f207504780478;

    /* JADX INFO: renamed from: ѸѸ0478ѸѸ0478Ѹ, reason: contains not printable characters */
    private final byte[] f207604780478;

    public C0445(C0461.EnumC0462 enumC0462, byte[] bArr) {
        this.f207504780478 = enumC0462;
        this.f207604780478 = ArrayUtils.copy(bArr);
    }

    /* JADX INFO: renamed from: о043Eооо043Eо, reason: contains not printable characters */
    public static C0445 m1633043E043E(C0461.EnumC0462 enumC0462) {
        return new C0445(enumC0462, new byte[0]);
    }

    /* JADX INFO: renamed from: оо043Eоо043Eо, reason: contains not printable characters */
    public static C0445 m1634043E043E(C0461.EnumC0462 enumC0462, byte[] bArr) {
        return new C0445(enumC0462, bArr);
    }

    public String toString() {
        return this.f207504780478.name() + ' ' + HexUtils.toHex(this.f207604780478);
    }

    /* JADX INFO: renamed from: о043E043Eоо043Eо, reason: contains not printable characters */
    public byte[] m1635043E043E043E() {
        return ArrayUtils.copy(this.f207604780478);
    }

    /* JADX INFO: renamed from: о043Eо043Eо043Eо, reason: contains not printable characters */
    public int m1636043E043E043E() {
        return m1637043E043E043E().length;
    }

    /* JADX INFO: renamed from: оо043E043Eо043Eо, reason: contains not printable characters */
    public byte[] m1637043E043E043E() {
        return new FluentOutputStream().write(this.f207504780478.m1715043E()).writeLength(this.f207604780478.length).write(this.f207604780478).toByteArray();
    }

    /* JADX INFO: renamed from: ооо043Eо043Eо, reason: contains not printable characters */
    public C0461.EnumC0462 m1638043E043E() {
        return this.f207504780478;
    }
}
