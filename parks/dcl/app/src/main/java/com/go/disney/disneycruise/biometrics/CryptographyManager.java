package com.go.disney.disneycruise.biometrics;

import javax.crypto.Cipher;
import kotlin.Metadata;

/* JADX INFO: compiled from: CryptographyManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/biometrics/CryptographyManager;", "", "", "keyName", "Ljavax/crypto/Cipher;", "getInitializedCipherForEncryption", "(Ljava/lang/String;)Ljavax/crypto/Cipher;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CryptographyManager {
    Cipher getInitializedCipherForEncryption(String keyName);
}
