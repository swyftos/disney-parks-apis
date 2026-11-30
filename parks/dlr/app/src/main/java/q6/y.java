package q6;

import android.media.MediaDrmException;
import androidx.media3.common.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class y implements a0 {
    @Override // q6.a0
    public void b(a0.b bVar) {
    }

    @Override // q6.a0
    public void closeSession(byte[] bArr) {
    }

    @Override // q6.a0
    public k6.b createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public int getCryptoType() {
        return 1;
    }

    @Override // q6.a0
    public a0.a getKeyRequest(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public a0.d getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // q6.a0
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public void release() {
    }

    @Override // q6.a0
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // q6.a0
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }
}
