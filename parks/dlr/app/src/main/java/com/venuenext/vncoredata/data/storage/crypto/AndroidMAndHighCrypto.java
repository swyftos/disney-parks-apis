package com.venuenext.vncoredata.data.storage.crypto;

import android.app.Application;
import android.util.Base64;
import com.snap.camerakit.internal.n36;
import com.venuenext.exceptions.StorageException;
import com.venuenext.vncoredata.data.storage.crypto.keystore.AndroidMAndHighKeyStore;
import com.venuenext.vncoredata.data.storage.database.SQLiteStorage;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class AndroidMAndHighCrypto extends Crypto {
    public AndroidMAndHighCrypto(Application application, SQLiteStorage sQLiteStorage, Crypto.Listener listener) {
        super(application, sQLiteStorage, listener);
        this.keyStore = new AndroidMAndHighKeyStore(application, sQLiteStorage, this.keyStoreListener, "vn-storage-alias", "GCM", "NoPadding");
    }

    @Override // com.venuenext.vncoredata.data.storage.crypto.Crypto
    public synchronized String decrypt(String str, Object obj) {
        Cipher cipher;
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, this.secretKey, new GCMParameterSpec(n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER, Base64.decode((String) obj, 0)));
        } catch (Exception e) {
            throw new StorageException("Error decrypting " + str, e);
        }
        return new String(cipher.doFinal(Base64.decode(str, 0)), Constants.UTF_8);
    }

    @Override // com.venuenext.vncoredata.data.storage.crypto.Crypto
    public synchronized Object encrypt(String str) {
        Cipher cipher;
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.secretKey);
        } catch (Exception e) {
            throw new StorageException("Error encrypting " + str, e);
        }
        return new Object[]{Base64.encodeToString(cipher.doFinal(str.getBytes(Constants.UTF_8)), 0), Base64.encodeToString(cipher.getIV(), 0)};
    }
}
