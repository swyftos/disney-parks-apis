package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάράάά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public enum EnumC0008 {
    f53044C044C044C044C(0),
    f56044C044C044C044C(1),
    f51044C044C044C044C044C(2),
    f61044C(3),
    f55044C044C(4),
    f58044C044C(5),
    f52044C044C044C(6),
    f59044C044C(10),
    f54044C044C044C(11),
    f57044C044C044C(12);


    /* JADX INFO: renamed from: ь044C044C044Cьь044C, reason: contains not printable characters */
    private int f62044C044C044C044C;

    static {
        int iM10304420442 = m10304420442();
        int iM101044204420442 = (iM10304420442 * (m101044204420442() + iM10304420442)) % m102044204420442();
        int iM10304420443 = ((m10304420442() + m101044204420442()) * m10304420442()) % m102044204420442();
        m1000442044204420442();
    }

    EnumC0008(int i) {
        this.f62044C044C044C044C = i;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC0008[] valuesCustom() throws CloneNotSupportedException {
        Object objClone = values().clone();
        int iM10304420442 = m10304420442();
        int iM101044204420442 = (iM10304420442 * (m101044204420442() + iM10304420442)) % m102044204420442();
        return (EnumC0008[]) objClone;
    }

    /* JADX INFO: renamed from: т0442044204420442тт, reason: contains not printable characters */
    public static int m1000442044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: т0442т04420442тт, reason: contains not printable characters */
    public static int m101044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: тт044204420442тт, reason: contains not printable characters */
    public static int m102044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: ттт04420442тт, reason: contains not printable characters */
    public static int m10304420442() {
        return 71;
    }

    /* JADX INFO: renamed from: ц0446044604460446ц0446, reason: contains not printable characters */
    public static EnumC0008 m10404460446044604460446(long j) throws CloneNotSupportedException {
        EnumC0008[] enumC0008ArrValuesCustom = valuesCustom();
        int length = enumC0008ArrValuesCustom.length;
        int i = 0;
        while (i < length) {
            EnumC0008 enumC0008 = enumC0008ArrValuesCustom[i];
            if (enumC0008.m10604460446() == j) {
                int iM10304420442 = ((m10304420442() + m101044204420442()) * m10304420442()) % m102044204420442();
                m1000442044204420442();
                return enumC0008;
            }
            i++;
            int iM10304420443 = ((m10304420442() + m101044204420442()) * m10304420442()) % m102044204420442();
            m1000442044204420442();
        }
        return f53044C044C044C044C;
    }

    /* JADX INFO: renamed from: ццццц04460446, reason: contains not printable characters */
    public int m10604460446() {
        int iM10304420442 = m10304420442();
        if ((iM10304420442 * (m101044204420442() + iM10304420442)) % m102044204420442() != 0) {
            int iM10304420443 = ((m10304420442() + m101044204420442()) * m10304420442()) % m102044204420442();
            m1000442044204420442();
        }
        return this.f62044C044C044C044C;
    }
}
