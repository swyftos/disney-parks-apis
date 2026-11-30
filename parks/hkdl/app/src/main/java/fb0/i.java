package fb0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public final class i {
    private final com.google.android.play.core.splitcompat.g a;
    private final d b;
    private final Context c;
    private final h d;
    private PackageInfo e;

    public i(Context context, com.google.android.play.core.splitcompat.g gVar, d dVar) {
        h hVar = new h(new com.google.android.play.core.splitcompat.c(gVar));
        this.a = gVar;
        this.b = dVar;
        this.c = context;
        this.d = hVar;
    }

    private final PackageInfo d() {
        if (this.e == null) {
            try {
                this.e = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return this.e;
    }

    private static X509Certificate e(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException e) {
            LogInstrumentation.e("SplitCompat", "Cannot decode certificate.", e);
            return null;
        }
    }

    public final boolean a(File[] fileArr) throws XmlPullParserException, IOException {
        long longVersionCode = d().getLongVersionCode();
        AssetManager assetManager = (AssetManager) z.c(AssetManager.class);
        int length = fileArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
            this.d.b(assetManager, fileArr[length]);
        } while (longVersionCode == this.d.a());
        return false;
    }

    public final boolean b(List list) throws IOException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!this.a.g(((Intent) it.next()).getStringExtra("split_id")).exists()) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(File[] fileArr) {
        PackageInfo packageInfoD = d();
        ArrayList<X509Certificate> arrayList = null;
        if (packageInfoD != null && packageInfoD.signatures != null) {
            arrayList = new ArrayList();
            for (Signature signature : packageInfoD.signatures) {
                X509Certificate x509CertificateE = e(signature);
                if (x509CertificateE != null) {
                    arrayList.add(x509CertificateE);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            LogInstrumentation.e("SplitCompat", "No app certificates found.");
            return false;
        }
        int length = fileArr.length;
        loop1: while (true) {
            length--;
            if (length < 0) {
                return true;
            }
            try {
                String absolutePath = fileArr[length].getAbsolutePath();
                try {
                    X509Certificate[][] x509CertificateArrA = q0.a(absolutePath);
                    if (x509CertificateArrA != null && x509CertificateArrA.length != 0 && x509CertificateArrA[0].length != 0) {
                        if (arrayList.isEmpty()) {
                            LogInstrumentation.e("SplitCompat", "No certificates found for app.");
                            break;
                        }
                        for (X509Certificate x509Certificate : arrayList) {
                            int length2 = x509CertificateArrA.length;
                            int i = 0;
                            while (true) {
                                if (i >= length2) {
                                    LogInstrumentation.i("SplitCompat", "There's an app certificate that doesn't sign the split.");
                                    break loop1;
                                }
                                if (!x509CertificateArrA[i][0].equals(x509Certificate)) {
                                    i++;
                                }
                            }
                        }
                    } else {
                        LogInstrumentation.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.");
                        break;
                    }
                } catch (Exception e) {
                    LogInstrumentation.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.", e);
                }
            } catch (Exception e2) {
                LogInstrumentation.e("SplitCompat", "Split verification error.", e2);
                return false;
            }
        }
        LogInstrumentation.e("SplitCompat", "Split verification failure.");
        return false;
    }
}
