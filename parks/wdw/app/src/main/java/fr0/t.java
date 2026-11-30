package fr0;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.SecretKeySpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes10.dex */
public abstract class t extends er0.f implements p {
    private AlgorithmParameterSpec g;
    protected final Logger f = LoggerFactory.getLogger(getClass());
    protected boolean h = true;

    public t(String str, String str2) {
        k(str);
        j(str2);
    }

    @Override // fr0.p
    public Key e(Key key, byte[] bArr, i iVar, lr0.b bVar, ar0.a aVar) throws or0.g {
        Cipher cipherA = f.a(i(), aVar.b().a());
        try {
            n(cipherA, 4, key);
            String strA = iVar.a();
            try {
                return cipherA.unwrap(bArr, strA, 3);
            } catch (Exception e) {
                if (this.f.isDebugEnabled()) {
                    this.f.debug("Key unwrap failed. Substituting a randomly generated CEK and proceeding. {}", or0.b.b(e, o.class));
                }
                return new SecretKeySpec(or0.a.j(iVar.b()), strA);
            }
        } catch (InvalidAlgorithmParameterException e2) {
            throw new or0.g("Unable to initialize cipher (" + cipherA.getAlgorithm() + ") for key decryption", e2);
        } catch (InvalidKeyException e3) {
            throw new or0.f("Unable to initialize cipher (" + cipherA.getAlgorithm() + ") for key decryption", e3);
        }
    }

    void n(Cipher cipher, int i, Key key) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec = this.g;
        if (algorithmParameterSpec == null) {
            cipher.init(i, key);
        } else {
            cipher.init(i, key, algorithmParameterSpec);
        }
    }

    protected j o(Key key, i iVar, byte[] bArr, ar0.a aVar) throws or0.g {
        Cipher cipherA = f.a(i(), (this.h ? aVar.b() : aVar.a()).a());
        try {
            n(cipherA, 3, key);
            return new j(bArr, cipherA.wrap(new SecretKeySpec(bArr, iVar.a())));
        } catch (InvalidAlgorithmParameterException | IllegalBlockSizeException e) {
            throw new or0.g("Unable to encrypt (" + cipherA.getAlgorithm() + ") the Content Encryption Key: " + e, e);
        } catch (InvalidKeyException e2) {
            throw new or0.f("Unable to encrypt (" + cipherA.getAlgorithm() + ") the Content Encryption Key: " + e2, e2);
        }
    }

    public j p(Key key, i iVar, lr0.b bVar, byte[] bArr, ar0.a aVar) throws or0.g {
        if (bArr == null) {
            bArr = or0.a.j(iVar.b());
        }
        return o(key, iVar, bArr, aVar);
    }

    public void q(AlgorithmParameterSpec algorithmParameterSpec) {
        this.g = algorithmParameterSpec;
    }
}
