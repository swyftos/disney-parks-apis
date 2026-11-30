package p000;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import com.android.tools.r8.GeneratedOutlineSupport;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήςςςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0072 {

    /* JADX INFO: renamed from: ч044704470447ччч, reason: contains not printable characters */
    public static final String f382044704470447 = C0441.m1559040F040F040F("y(\u001f.,'#\u000b\u0016+\u0006($(\u001c", (char) (C0420.m1522046D046D() ^ 831682872), (char) (C0419.m1520046D046D046D() ^ 402053594));

    private C0072() {
    }

    /* JADX INFO: renamed from: Ъ042A042AЪЪ042AЪ, reason: contains not printable characters */
    public static byte[] m571042A042A042A(Context context, String str) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore.getInstance(C0441.m1559040F040F040F("gg9&\u00015J_&-ng3B\u0017", (char) (C0420.m1522046D046D() ^ 831682854), (char) (C0418.m1516046D046D046D() ^ 1672317489))).load(null);
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias(str).setSubject(new X500Principal(GeneratedOutlineSupport.outline0(C0441.m1559040F040F040F("WcS", (char) (C0421.m1523046D046D046D046D() ^ (-2116079794)), (char) (C0420.m1522046D046D() ^ 831682816)), str))).build();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C0441.m1559040F040F040F("\\\\I", (char) (C0420.m1522046D046D() ^ 831683065), (char) (C0419.m1520046D046D046D() ^ 402053592)), C0441.m1559040F040F040F("T\u0003y\t\u0007\u0002}e\u0001\u0016p\u0013\u000f\u0013\u0007", (char) (C0421.m1523046D046D046D046D() ^ (-2116079746)), (char) (C0420.m1522046D046D() ^ 831682825)));
        keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
        return keyPairGenerator.generateKeyPair().getPublic().getEncoded();
    }
}
