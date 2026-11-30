package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχϖχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0582 {

    /* JADX INFO: renamed from: п043Fп043F043F043F043F, reason: contains not printable characters */
    private final String f2668043F043F043F043F043F;

    /* JADX INFO: renamed from: пп043F043F043F043F043F, reason: contains not printable characters */
    private final InterfaceC0605.EnumC0606 f2669043F043F043F043F043F;

    /* JADX INFO: renamed from: ппп043F043F043F043F, reason: contains not printable characters */
    private final String f2670043F043F043F043F;

    public C0582(String str, String str2, InterfaceC0605.EnumC0606 enumC0606) {
        this.f2670043F043F043F043F = str;
        this.f2668043F043F043F043F043F = str2;
        this.f2669043F043F043F043F043F = enumC0606;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0582.class != obj.getClass()) {
            return false;
        }
        C0582 c0582 = (C0582) obj;
        String str = this.f2670043F043F043F043F;
        if (str == null ? c0582.f2670043F043F043F043F != null : !str.equals(c0582.f2670043F043F043F043F)) {
            return false;
        }
        if (this.f2669043F043F043F043F043F != c0582.f2669043F043F043F043F043F) {
            return false;
        }
        String str2 = this.f2668043F043F043F043F043F;
        return str2 == null ? c0582.f2668043F043F043F043F043F == null : str2.equals(c0582.f2668043F043F043F043F043F);
    }

    public int hashCode() {
        String str = this.f2670043F043F043F043F;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f2668043F043F043F043F043F;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        InterfaceC0605.EnumC0606 enumC0606 = this.f2669043F043F043F043F043F;
        return iHashCode2 + (enumC0606 != null ? enumC0606.hashCode() : 0);
    }

    /* JADX INFO: renamed from: Ѭ046C046C046CѬѬѬ, reason: contains not printable characters */
    public String m2254046C046C046C() {
        return this.f2670043F043F043F043F;
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬ046CѬѬ, reason: contains not printable characters */
    public String m2255046C046C() {
        return this.f2668043F043F043F043F043F;
    }

    /* JADX INFO: renamed from: ѬѬѬѬ046CѬѬ, reason: contains not printable characters */
    public InterfaceC0605.EnumC0606 m2256046C() {
        return this.f2669043F043F043F043F043F;
    }
}
