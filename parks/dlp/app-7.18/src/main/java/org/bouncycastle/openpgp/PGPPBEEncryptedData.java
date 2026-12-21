package org.bouncycastle.openpgp;

import java.io.EOFException;
import java.io.InputStream;
import org.bouncycastle.bcpg.BCPGInputStream;
import org.bouncycastle.bcpg.InputStreamPacket;
import org.bouncycastle.bcpg.SymmetricEncIntegrityPacket;
import org.bouncycastle.bcpg.SymmetricKeyEncSessionPacket;
import org.bouncycastle.openpgp.operator.PBEDataDecryptorFactory;
import org.bouncycastle.openpgp.operator.PGPDataDecryptor;
import org.bouncycastle.openpgp.operator.SessionKeyDataDecryptorFactory;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.io.TeeInputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class PGPPBEEncryptedData extends PGPEncryptedData {
    SymmetricKeyEncSessionPacket keyData;

    PGPPBEEncryptedData(SymmetricKeyEncSessionPacket symmetricKeyEncSessionPacket, InputStreamPacket inputStreamPacket) {
        super(inputStreamPacket);
        this.keyData = symmetricKeyEncSessionPacket;
    }

    private InputStream getDataStream(boolean z, PGPDataDecryptor pGPDataDecryptor) throws PGPException {
        try {
            BCPGInputStream inputStream = this.encData.getInputStream();
            inputStream.mark(pGPDataDecryptor.getBlockSize() + 2);
            this.encStream = new BCPGInputStream(pGPDataDecryptor.getInputStream(inputStream));
            if (z) {
                this.truncStream = new PGPEncryptedData.TruncatedStream(this.encStream);
                this.integrityCalculator = pGPDataDecryptor.getIntegrityCalculator();
                this.encStream = new TeeInputStream(this.truncStream, this.integrityCalculator.getOutputStream());
            }
            int blockSize = pGPDataDecryptor.getBlockSize();
            byte[] bArr = new byte[blockSize];
            boolean z2 = false;
            for (int i = 0; i != blockSize; i++) {
                int i2 = this.encStream.read();
                if (i2 < 0) {
                    throw new EOFException("unexpected end of stream.");
                }
                bArr[i] = (byte) i2;
            }
            int i3 = this.encStream.read();
            int i4 = this.encStream.read();
            if (i3 < 0 || i4 < 0) {
                throw new EOFException("unexpected end of stream.");
            }
            boolean z3 = bArr[blockSize + (-2)] == ((byte) i3) && bArr[blockSize - 1] == ((byte) i4);
            if (i3 == 0 && i4 == 0) {
                z2 = true;
            }
            if (!z3 && !z2) {
                inputStream.reset();
                throw new PGPDataValidationException("data check failed.");
            }
            return this.encStream;
        } catch (PGPException e) {
            throw e;
        } catch (Exception e2) {
            throw new PGPException("Exception creating cipher", e2);
        }
    }

    public InputStream getDataStream(PBEDataDecryptorFactory pBEDataDecryptorFactory) throws PGPException {
        try {
            PGPSessionKey sessionKey = getSessionKey(pBEDataDecryptorFactory);
            boolean z = this.encData instanceof SymmetricEncIntegrityPacket;
            return getDataStream(z, pBEDataDecryptorFactory.createDataDecryptor(z, sessionKey.getAlgorithm(), sessionKey.getKey()));
        } catch (PGPException e) {
            throw e;
        } catch (Exception e2) {
            throw new PGPException("Exception creating cipher", e2);
        }
    }

    public InputStream getDataStream(SessionKeyDataDecryptorFactory sessionKeyDataDecryptorFactory) throws PGPException {
        try {
            PGPSessionKey sessionKey = sessionKeyDataDecryptorFactory.getSessionKey();
            boolean z = this.encData instanceof SymmetricEncIntegrityPacket;
            return getDataStream(z, sessionKeyDataDecryptorFactory.createDataDecryptor(z, sessionKey.getAlgorithm(), sessionKey.getKey()));
        } catch (PGPException e) {
            throw e;
        } catch (Exception e2) {
            throw new PGPException("Exception creating cipher", e2);
        }
    }

    public PGPSessionKey getSessionKey(PBEDataDecryptorFactory pBEDataDecryptorFactory) throws PGPException {
        byte[] bArrRecoverSessionData = pBEDataDecryptorFactory.recoverSessionData(this.keyData.getEncAlgorithm(), pBEDataDecryptorFactory.makeKeyFromPassPhrase(this.keyData.getEncAlgorithm(), this.keyData.getS2K()), this.keyData.getSecKeyData());
        return new PGPSessionKey(bArrRecoverSessionData[0] & 255, Arrays.copyOfRange(bArrRecoverSessionData, 1, bArrRecoverSessionData.length));
    }

    public int getSymmetricAlgorithm(PBEDataDecryptorFactory pBEDataDecryptorFactory) throws PGPException {
        return pBEDataDecryptorFactory.recoverSessionData(this.keyData.getEncAlgorithm(), pBEDataDecryptorFactory.makeKeyFromPassPhrase(this.keyData.getEncAlgorithm(), this.keyData.getS2K()), this.keyData.getSecKeyData())[0];
    }
}
