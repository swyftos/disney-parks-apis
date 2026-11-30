package p000;

import com.assaabloy.mobilekeys.api.internal.util.ApiException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕόϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public interface InterfaceC0530 {

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕόϕϕ$όόϕϕόϕϕ, reason: contains not printable characters */
    public enum EnumC0531 {
        f2484041E041E041E,
        f2486041E041E041E,
        f2483041E041E041E041E;


        /* JADX INFO: renamed from: ОООО041EО041E, reason: contains not printable characters */
        private static final EnumC0531[] f2487041E041E;

        static {
            int iM206304090409040904090409 = m206304090409040904090409();
            int iM20660458 = (iM206304090409040904090409 * (m20660458() + iM206304090409040904090409)) % m20670458();
            f2487041E041E = valuesCustom();
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC0531[] valuesCustom() {
            int iM206304090409040904090409 = m206304090409040904090409();
            int iM20660458 = (iM206304090409040904090409 * (m20660458() + iM206304090409040904090409)) % m20670458();
            return (EnumC0531[]) values().clone();
        }

        /* JADX INFO: renamed from: ЉЉ04090409040904090409, reason: contains not printable characters */
        public static int m206304090409040904090409() {
            return 42;
        }

        /* JADX INFO: renamed from: ззз0437043704370437, reason: contains not printable characters */
        public static EnumC0531 m20640437043704370437() {
            return f2484041E041E041E;
        }

        /* JADX INFO: renamed from: ј04580458јјјј, reason: contains not printable characters */
        public static int m206504580458() {
            return 0;
        }

        /* JADX INFO: renamed from: ј0458јјјјј, reason: contains not printable characters */
        public static int m20660458() {
            return 1;
        }

        /* JADX INFO: renamed from: јј0458јјјј, reason: contains not printable characters */
        public static int m20670458() {
            return 2;
        }

        /* JADX INFO: renamed from: ѱ0471ѱѱѱѱѱ, reason: contains not printable characters */
        public static EnumC0531 m20680471(String str, EnumC0531 enumC0531) {
            for (EnumC0531 enumC0532 : f2487041E041E) {
                String string = enumC0532.toString();
                int iM206304090409040904090409 = ((m206304090409040904090409() + m20660458()) * m206304090409040904090409()) % m20670458();
                m206504580458();
                if (string.equalsIgnoreCase(str)) {
                    return enumC0532;
                }
            }
            return enumC0531;
        }

        /* JADX INFO: renamed from: з0437з0437043704370437, reason: contains not printable characters */
        public EnumC0531 m207004370437043704370437() {
            EnumC0531[] enumC0531Arr = f2487041E041E;
            int iOrdinal = (ordinal() + 1) % enumC0531Arr.length;
            int iM206304090409040904090409 = ((m206304090409040904090409() + m20660458()) * m206304090409040904090409()) % m20670458();
            m206504580458();
            return enumC0531Arr[iOrdinal];
        }

        /* JADX INFO: renamed from: зз04370437043704370437, reason: contains not printable characters */
        public EnumC0531 m207104370437043704370437() {
            int iM206304090409040904090409 = m206304090409040904090409();
            int iM20660458 = (iM206304090409040904090409 * (m20660458() + iM206304090409040904090409)) % m20670458();
            int iOrdinal = ordinal();
            if (iOrdinal <= 0) {
                iOrdinal = f2487041E041E.length;
            }
            return f2487041E041E[iOrdinal - 1];
        }
    }

    /* JADX INFO: renamed from: з04370437043704370437з */
    String mo202004370437043704370437(String str) throws ApiException;

    /* JADX INFO: renamed from: з043704370437з0437з */
    boolean mo20210437043704370437();

    /* JADX INFO: renamed from: зз0437з04370437з */
    void mo2026043704370437() throws ApiException;

    /* JADX INFO: renamed from: ззз043704370437з */
    C0508 mo2027043704370437(byte[] bArr, String str) throws ApiException;

    /* JADX INFO: renamed from: зззз04370437з */
    byte[] mo202904370437(C0508 c0508) throws ApiException;
}
