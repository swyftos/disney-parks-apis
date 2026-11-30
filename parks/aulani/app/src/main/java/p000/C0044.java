package p000;

import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράρράά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0044 extends CipherInputStream {

    /* JADX INFO: renamed from: ѝ045D045Dѝѝѝѝ, reason: contains not printable characters */
    public static int f284045D045D = 1;

    /* JADX INFO: renamed from: ѝѝ045D045Dѝѝѝ, reason: contains not printable characters */
    public static int f285045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝѝѝ, reason: contains not printable characters */
    public static int f286045D = 81;

    /* JADX INFO: renamed from: ѝѝѝ045Dѝѝѝ, reason: contains not printable characters */
    public static int f287045D = 2;

    public C0044(InputStream inputStream, Cipher cipher) {
        super(inputStream, cipher);
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝѝѝ, reason: contains not printable characters */
    public static int m414045D045D() {
        return 60;
    }

    @Override // javax.crypto.CipherInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws Throwable {
        int i = 1;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                InputStream inputStream = this.in;
                int i2 = f286045D;
                if ((i2 * (f284045D045D + i2)) % f287045D != 0) {
                    try {
                        f286045D = ((Integer) Class.forName(C0441.m1559040F040F040F("́̚ʦχ֓բ܁ēÞӍЮ֤ՔӠǊeŶ˺ʮ³\u008a̤ѷ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079749)), (char) (C0419.m1520046D046D046D() ^ 402053587))).getMethod(C0441.m1559040F040F040F("Σsvv\u0005Ξnqq\u007fΙΘΗ", (char) (C0420.m1522046D046D() ^ 831683002), (char) (C0419.m1520046D046D046D() ^ 402053596)), new Class[0]).invoke(null, new Object[0])).intValue();
                        try {
                            f284045D045D = ((Integer) Class.forName(C0441.m1557040F040F040F040F("ϏиӢՓؗڂܱޠØşǪɶ̐Άг,ԭ׳ًܑކ¡Ď", (char) (C0419.m1520046D046D046D() ^ 402053577), (char) (C0420.m1522046D046D() ^ 831682961), (char) (C0418.m1516046D046D046D() ^ 1672317491))).getMethod(C0441.m1559040F040F040F("ח.35Eל38:Jסעף", (char) (C0421.m1523046D046D046D046D() ^ (-2116079781)), (char) (C0420.m1522046D046D() ^ 831682825)), new Class[0]).invoke(null, new Object[0])).intValue();
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
                return inputStream.available();
            }
        }
    }
}
