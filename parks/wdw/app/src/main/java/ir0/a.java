package ir0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a extends er0.f implements e {
    private final Logger f = LoggerFactory.getLogger(getClass());
    private AlgorithmParameterSpec g;

    public a(String str, String str2, String str3) {
        j(str);
        k(str2);
        l(mr0.g.ASYMMETRIC);
        m(str3);
    }

    private void n(Key key) throws or0.f {
        if (key == null) {
            throw new or0.f("Key cannot be null");
        }
    }

    private String o(Key key) {
        String str;
        if (key == null) {
            str = "key is null";
        } else {
            str = "algorithm=" + key.getAlgorithm();
        }
        return "The given key (" + str + ") is not valid ";
    }

    private Signature p(ar0.a aVar) throws or0.g {
        String strF = aVar.b().f();
        String strI = i();
        try {
            Signature signature = strF == null ? Signature.getInstance(strI) : Signature.getInstance(strI, strF);
            AlgorithmParameterSpec algorithmParameterSpec = this.g;
            if (algorithmParameterSpec != null) {
                try {
                    signature.setParameter(algorithmParameterSpec);
                    return signature;
                } catch (UnsupportedOperationException e) {
                    if (this.f.isDebugEnabled()) {
                        this.f.debug("Unable to set algorithm parameter spec on Signature (java algorithm name: " + strI + ") so ignoring the UnsupportedOperationException and relying on the default parameters.", (Throwable) e);
                    }
                }
            }
            return signature;
        } catch (InvalidAlgorithmParameterException e2) {
            throw new or0.g("Invalid algorithm parameter (" + this.g + ") for: " + strI, e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new or0.g("Unable to get an implementation of algorithm name: " + strI, e3);
        } catch (NoSuchProviderException e4) {
            throw new or0.g("Unable to get an implementation of " + strI + " for provider " + strF, e4);
        }
    }

    private void q(Signature signature, Key key) throws or0.f {
        try {
            signature.initVerify((PublicKey) key);
        } catch (InvalidKeyException e) {
            throw new or0.f(o(key) + "for " + i(), e);
        }
    }

    @Override // ir0.e
    public void b(Key key) throws or0.f {
        n(key);
        try {
            s((PublicKey) key);
        } catch (ClassCastException e) {
            throw new or0.f(o(key) + "(not a public key or is the wrong type of key) for " + i() + "/" + f() + EADetailsManagerImpl.NAME_SPACER + e);
        }
    }

    @Override // ir0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, ar0.a aVar) throws or0.g {
        Signature signatureP = p(aVar);
        q(signatureP, key);
        try {
            signatureP.update(bArr2);
            return signatureP.verify(bArr);
        } catch (SignatureException e) {
            if (!this.f.isDebugEnabled()) {
                return false;
            }
            this.f.debug("Problem verifying signature: " + e);
            return false;
        }
    }

    @Override // er0.a
    public boolean isAvailable() {
        try {
            return p(new ar0.a()) != null;
        } catch (Exception e) {
            this.f.debug(f() + " vai " + i() + " is NOT available from the underlying JCE (" + or0.b.a(e) + ").");
            return false;
        }
    }

    protected void r(AlgorithmParameterSpec algorithmParameterSpec) {
        this.g = algorithmParameterSpec;
    }

    public abstract void s(PublicKey publicKey) throws or0.f;
}
