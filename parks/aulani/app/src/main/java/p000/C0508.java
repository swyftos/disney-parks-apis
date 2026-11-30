package p000;

import com.assaabloy.mobilekeys.common.tools.HexUtils;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόϕϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0508 {

    /* JADX INFO: renamed from: Ї040704070407ЇЇ0407, reason: contains not printable characters */
    public static int f23590407040704070407 = 56;

    /* JADX INFO: renamed from: Ї04070407Ї0407Ї0407, reason: contains not printable characters */
    public static int f23600407040704070407 = 0;

    /* JADX INFO: renamed from: Ї0407ЇЇ0407Ї0407, reason: contains not printable characters */
    public static int f2361040704070407 = 2;

    /* JADX INFO: renamed from: ЇЇЇЇ0407Ї0407, reason: contains not printable characters */
    public static int f236204070407 = 1;

    /* JADX INFO: renamed from: ю044Eюю044Eюю, reason: contains not printable characters */
    private final byte[] f2363044E044E;

    /* JADX INFO: renamed from: юю044Eю044Eюю, reason: contains not printable characters */
    private final String f2364044E044E;

    /* JADX INFO: renamed from: юююю044Eюю, reason: contains not printable characters */
    private final byte[] f2365044E;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόϕϕό$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: Ї0407040704070407Ї0407, reason: contains not printable characters */
        public static int f236604070407040704070407 = 0;

        /* JADX INFO: renamed from: ЇЇ040704070407Ї0407, reason: contains not printable characters */
        public static int f23670407040704070407 = 5;

        /* JADX INFO: renamed from: ЇЇЇЇЇ04070407, reason: contains not printable characters */
        public static int f236804070407 = 1;

        /* JADX INFO: renamed from: ю044E044Eю044Eюю, reason: contains not printable characters */
        public static final /* synthetic */ int[] f2369044E044E044E;

        static {
            EnumC0509[] enumC0509ArrValuesCustom = EnumC0509.valuesCustom();
            int i = f23670407040704070407;
            if (((f236804070407 + i) * i) % m1950040704070407() != f236604070407040704070407) {
                f23670407040704070407 = m1951040704070407();
                f236604070407040704070407 = m1951040704070407();
            }
            int[] iArr = new int[enumC0509ArrValuesCustom.length];
            f2369044E044E044E = iArr;
            try {
                iArr[EnumC0509.f2370044E044E044E.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2369044E044E044E[EnumC0509.f2372044E044E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }

        /* JADX INFO: renamed from: Ї0407ЇЇЇ04070407, reason: contains not printable characters */
        public static int m1950040704070407() {
            return 2;
        }

        /* JADX INFO: renamed from: ЇЇ0407ЇЇ04070407, reason: contains not printable characters */
        public static int m1951040704070407() {
            return 59;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόϕϕό$όόόϕϕϕό, reason: contains not printable characters */
    public enum EnumC0509 {
        f2372044E044E,
        f2370044E044E044E;

        static {
            int iM19520407040704070407 = m19520407040704070407();
            int iM19530407040704070407 = (iM19520407040704070407 * (m19530407040704070407() + iM19520407040704070407)) % m19540407040704070407();
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC0509[] valuesCustom() {
            EnumC0509[] enumC0509Arr = (EnumC0509[]) values().clone();
            int iM19520407040704070407 = ((m19520407040704070407() + m19530407040704070407()) * m19520407040704070407()) % m19540407040704070407();
            m1955040704070407();
            return enumC0509Arr;
        }

        /* JADX INFO: renamed from: Ї04070407ЇЇ04070407, reason: contains not printable characters */
        public static int m19520407040704070407() {
            return 72;
        }

        /* JADX INFO: renamed from: Ї0407Ї0407Ї04070407, reason: contains not printable characters */
        public static int m19530407040704070407() {
            return 1;
        }

        /* JADX INFO: renamed from: ЇЇ04070407Ї04070407, reason: contains not printable characters */
        public static int m19540407040704070407() {
            return 2;
        }

        /* JADX INFO: renamed from: ЇЇЇ0407Ї04070407, reason: contains not printable characters */
        public static int m1955040704070407() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѩ046804680468Ѩ0468Ѩ, reason: contains not printable characters */
        public static EnumC0509 m19560468046804680468(String str) {
            Enum enumValueOf = Enum.valueOf(EnumC0509.class, str);
            int iM19520407040704070407 = ((m19520407040704070407() + m19530407040704070407()) * m19520407040704070407()) % m19540407040704070407();
            m1955040704070407();
            return (EnumC0509) enumValueOf;
        }
    }

    public C0508(String str, EnumC0509 enumC0509, String str2, EnumC0509 enumC05010, String str3) {
        if (enumC0509.ordinal() != 1) {
            this.f2365044E = HexUtils.toBytes(str);
        } else {
            this.f2365044E = Base64.decode(str);
        }
        if (enumC05010.ordinal() != 1) {
            this.f2363044E044E = HexUtils.toBytes(str2);
        } else {
            this.f2363044E044E = Base64.decode(str2);
        }
        this.f2364044E044E = str3;
    }

    public C0508(byte[] bArr, byte[] bArr2, String str) {
        this.f2365044E = bArr;
        this.f2363044E044E = bArr2;
        this.f2364044E044E = str;
    }

    /* JADX INFO: renamed from: Ї0407Ї04070407Ї0407, reason: contains not printable characters */
    public static int m19370407040704070407() {
        return 0;
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї0407Ї0407, reason: contains not printable characters */
    public static int m1938040704070407() {
        return 7;
    }

    /* JADX INFO: renamed from: ЇЇЇ04070407Ї0407, reason: contains not printable characters */
    public static int m1939040704070407() {
        return 1;
    }

    /* JADX INFO: renamed from: ѨѨѨѨ04680468Ѩ, reason: contains not printable characters */
    private boolean m194004680468(Object obj, Object obj2) {
        if ((obj == null || !obj.equals(obj2)) && !(obj == null && obj2 == null)) {
            return false;
        }
        int i = f23590407040704070407;
        if ((i * (f236204070407 + i)) % f2361040704070407 != 0) {
            f23590407040704070407 = 69;
            f236204070407 = m1938040704070407();
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0508)) {
            return false;
        }
        C0508 c0508 = (C0508) obj;
        return m194004680468(HexUtils.toHex(this.f2365044E), HexUtils.toHex(c0508.m1944046804680468())) & m194004680468(this.f2364044E044E, c0508.m194504680468()) & m194004680468(HexUtils.toHex(this.f2363044E044E), HexUtils.toHex(c0508.m19430468046804680468()));
    }

    /* JADX INFO: renamed from: Ѩ04680468046804680468Ѩ, reason: contains not printable characters */
    public String m194104680468046804680468() {
        byte[] bArr = this.f2363044E044E;
        if (bArr == null) {
            return null;
        }
        String hex = HexUtils.toHex(bArr);
        int i = f23590407040704070407;
        if (((f236204070407 + i) * i) % f2361040704070407 != f23600407040704070407) {
            f23590407040704070407 = m1938040704070407();
            f23600407040704070407 = 94;
        }
        return hex;
    }

    /* JADX INFO: renamed from: Ѩ04680468Ѩ04680468Ѩ, reason: contains not printable characters */
    public String m19420468046804680468() {
        byte[] bArr = this.f2365044E;
        int i = f23590407040704070407;
        if (((f236204070407 + i) * i) % f2361040704070407 != f23600407040704070407) {
            f23590407040704070407 = m1938040704070407();
            f23600407040704070407 = m1938040704070407();
        }
        if (bArr != null) {
            return HexUtils.toHex(bArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ѩ0468Ѩ046804680468Ѩ, reason: contains not printable characters */
    public byte[] m19430468046804680468() {
        int i = f23590407040704070407;
        if ((i * (m1939040704070407() + i)) % f2361040704070407 != 0) {
            f23590407040704070407 = 77;
            f23600407040704070407 = m1938040704070407();
        }
        return this.f2363044E044E;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨ04680468Ѩ, reason: contains not printable characters */
    public byte[] m1944046804680468() {
        if (((f23590407040704070407 + m1939040704070407()) * f23590407040704070407) % f2361040704070407 != f23600407040704070407) {
            f23590407040704070407 = 59;
            f23600407040704070407 = m1938040704070407();
        }
        return this.f2365044E;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨѨѨ0468, reason: contains not printable characters */
    public String m194504680468() {
        String str = this.f2364044E044E;
        int i = f23590407040704070407;
        if (((f236204070407 + i) * i) % f2361040704070407 != f23600407040704070407) {
            f23590407040704070407 = m1938040704070407();
            f23600407040704070407 = m1938040704070407();
        }
        return str;
    }

    /* JADX INFO: renamed from: ѨѨ0468046804680468Ѩ, reason: contains not printable characters */
    public String m19460468046804680468() {
        int i = f23590407040704070407;
        if ((i * (f236204070407 + i)) % f2361040704070407 != 0) {
            f23590407040704070407 = m1938040704070407();
            f23600407040704070407 = m1938040704070407();
        }
        byte[] bArr = this.f2363044E044E;
        if (bArr != null) {
            return Base64.toBase64String(bArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: ѨѨ0468Ѩ04680468Ѩ, reason: contains not printable characters */
    public String m1947046804680468() {
        byte[] bArr = this.f2365044E;
        if (bArr == null) {
            return null;
        }
        String base64String = Base64.toBase64String(bArr);
        int i = f23590407040704070407;
        if (((f236204070407 + i) * i) % f2361040704070407 != m19370407040704070407()) {
            f23590407040704070407 = m1938040704070407();
            f23600407040704070407 = m1938040704070407();
        }
        return base64String;
    }

    /* JADX INFO: renamed from: ѨѨѨ046804680468Ѩ, reason: contains not printable characters */
    public String m1948046804680468(EnumC0509 enumC0509) {
        if (enumC0509.ordinal() == 1) {
            return m1947046804680468();
        }
        int i = f23590407040704070407;
        if ((i * (f236204070407 + i)) % f2361040704070407 != 0) {
            f23590407040704070407 = m1938040704070407();
            f23600407040704070407 = m1938040704070407();
        }
        return m19420468046804680468();
    }

    /* JADX INFO: renamed from: ѨѨѨѨѨѨ0468, reason: contains not printable characters */
    public String m19490468(EnumC0509 enumC0509) {
        if (enumC0509.ordinal() != 1) {
            return m194104680468046804680468();
        }
        int i = f23590407040704070407;
        if (((f236204070407 + i) * i) % f2361040704070407 != f23600407040704070407) {
            f23590407040704070407 = 45;
            f23600407040704070407 = 33;
        }
        return m19460468046804680468();
    }
}
