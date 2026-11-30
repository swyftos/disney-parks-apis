package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άρράάρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public enum EnumC0049 {
    f313046A046A(0),
    f312046A046A046A(1);


    /* JADX INFO: renamed from: ѪѪ046AѪ046A046AѪ, reason: contains not printable characters */
    private final int f314046A046A046A;

    static {
        int iM433045D045D045D045D = ((m433045D045D045D045D() + m432045D045D045D045D045D()) * m433045D045D045D045D()) % m435045D045D();
        m434045D045D045D045D();
        int iM433045D045D045D045D2 = m433045D045D045D045D();
        int iM432045D045D045D045D045D = (iM433045D045D045D045D2 * (m432045D045D045D045D045D() + iM433045D045D045D045D2)) % m435045D045D();
    }

    EnumC0049(int i) {
        this.f314046A046A046A = i;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC0049[] valuesCustom() {
        EnumC0049[] enumC0049Arr = (EnumC0049[]) values().clone();
        int iM433045D045D045D045D = m433045D045D045D045D();
        int iM432045D045D045D045D045D = (iM433045D045D045D045D * (m432045D045D045D045D045D() + iM433045D045D045D045D)) % m435045D045D();
        int iM433045D045D045D045D2 = ((m433045D045D045D045D() + m432045D045D045D045D045D()) * m433045D045D045D045D()) % m435045D045D();
        m434045D045D045D045D();
        return enumC0049Arr;
    }

    /* JADX INFO: renamed from: ѝ045D045D045D045Dѝ045D, reason: contains not printable characters */
    public static int m432045D045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045D045Dѝ045D, reason: contains not printable characters */
    public static int m433045D045D045D045D() {
        return 8;
    }

    /* JADX INFO: renamed from: ѝѝ045D045D045Dѝ045D, reason: contains not printable characters */
    public static int m434045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝѝѝ045D045D, reason: contains not printable characters */
    public static int m435045D045D() {
        return 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (((m433045D045D045D045D() + m432045D045D045D045D045D()) * m433045D045D045D045D()) % m435045D045D() != m434045D045D045D045D()) {
            int iM433045D045D045D045D = ((m433045D045D045D045D() + m432045D045D045D045D045D()) * m433045D045D045D045D()) % m435045D045D();
            m434045D045D045D045D();
        }
        return Integer.toString(this.f314046A046A046A);
    }
}
