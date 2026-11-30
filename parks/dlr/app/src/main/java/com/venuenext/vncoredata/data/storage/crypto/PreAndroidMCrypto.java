package com.venuenext.vncoredata.data.storage.crypto;

import android.app.Application;
import android.util.Base64;
import com.snap.camerakit.internal.n36;
import com.venuenext.exceptions.StorageException;
import com.venuenext.vncoredata.data.storage.crypto.keystore.PreAndroidMKeyStore;
import com.venuenext.vncoredata.data.storage.database.SQLiteStorage;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class PreAndroidMCrypto extends Crypto {
    private static final int GCM_TAG_LENGTH = 16;

    public PreAndroidMCrypto(Application application, SQLiteStorage sQLiteStorage, Crypto.Listener listener) {
        super(application, sQLiteStorage, listener);
        this.keyStore = new PreAndroidMKeyStore(application, sQLiteStorage, this.keyStoreListener, "vn-storage-alias-pre", SQLiteStorage.DataTypes.SQLITE_STORAGE_ENC_KEY, false, "RSA/ECB/PKCS1Padding");
    }

    @Override // com.venuenext.vncoredata.data.storage.crypto.Crypto
    public synchronized String decrypt(String str, Object obj) {
        Cipher cipher;
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, this.secretKey, new GCMParameterSpec(n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER, (byte[]) cipher.getIV().clone()));
        } catch (Exception e) {
            throw new StorageException("Error decrypting " + str, e);
        }
        return new String(cipher.doFinal(Base64.decode(str, 0)), StandardCharsets.UTF_8);
    }

    @Override // com.venuenext.vncoredata.data.storage.crypto.Crypto
    public synchronized Object encrypt(String str) {
        Cipher cipher;
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.secretKey, new GCMParameterSpec(n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER, (byte[]) cipher.getIV().clone()));
        } catch (Exception e) {
            throw new StorageException("Error encrypting " + str, e);
        }
        return new Object[]{Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0), null};
    }
}
