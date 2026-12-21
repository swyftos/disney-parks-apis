package com.disney.cruise.disneycruise.crypto;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$raw;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import java.io.InputStream;
import java.security.Key;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CryptoHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tJ\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/crypto/CryptoHelper;", "", "context", "Landroid/content/Context;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Landroid/content/Context;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "encryptWithRSA", "", Guest.DATA, "publicKey", "Ljava/security/Key;", "getInternalCertificate", "Ljava/security/cert/X509Certificate;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CryptoHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AppMetricsHelper appMetricsHelper;
    private final Context context;

    public CryptoHelper(Context context, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.context = context;
        this.appMetricsHelper = appMetricsHelper;
    }

    public final String encryptWithRSA(String data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        X509Certificate internalCertificate = getInternalCertificate();
        if (internalCertificate == null) {
            return null;
        }
        PublicKey publicKey = internalCertificate.getPublicKey();
        Intrinsics.checkNotNullExpressionValue(publicKey, "getPublicKey(...)");
        return encryptWithRSA(data, publicKey);
    }

    private final String encryptWithRSA(String data, Key publicKey) {
        Companion companion = INSTANCE;
        try {
            return new Crypto(Transformation.RSA_ECB_PKCS1, companion.calculateRSAEncryptionBlockSize(companion.calculateKeySize(publicKey))).encrypt(data, publicKey);
        } catch (Exception e) {
            this.appMetricsHelper.recordHandledException(e);
            return null;
        }
    }

    private final X509Certificate getInternalCertificate() {
        InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(R$raw.certificate);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(inputStreamOpenRawResource);
            Intrinsics.checkNotNull(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return (X509Certificate) certificateGenerateCertificate;
        } catch (CertificateException e) {
            this.appMetricsHelper.recordHandledException(e);
            return null;
        }
    }

    /* JADX INFO: compiled from: CryptoHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/crypto/CryptoHelper$Companion;", "", "<init>", "()V", "X_509", "", "calculateKeySize", "", "key", "Ljava/security/Key;", "calculateRSAEncryptionBlockSize", "keySize", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int calculateKeySize(Key key) {
            if (key instanceof RSAPublicKey) {
                return ((RSAPublicKey) key).getModulus().bitLength();
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int calculateRSAEncryptionBlockSize(int keySize) {
            return (keySize / 8) - 11;
        }
    }
}
