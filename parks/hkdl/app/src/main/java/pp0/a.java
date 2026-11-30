package pp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class a extends lp0.f implements e {
    private final dq0.c f = dq0.e.l(getClass());
    private AlgorithmParameterSpec g;

    public a(String str, String str2, String str3) {
        j(str);
        k(str2);
        l(tp0.g.ASYMMETRIC);
        m(str3);
    }

    private void n(Key key) throws vp0.f {
        if (key == null) {
            throw new vp0.f("Key cannot be null");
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

    private Signature p(hp0.a aVar) throws vp0.g {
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
                    if (this.f.r()) {
                        this.f.o("Unable to set algorithm parameter spec on Signature (java algorithm name: " + strI + ") so ignoring the UnsupportedOperationException and relying on the default parameters.", e);
                    }
                }
            }
            return signature;
        } catch (InvalidAlgorithmParameterException e2) {
            throw new vp0.g("Invalid algorithm parameter (" + this.g + ") for: " + strI, e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new vp0.g("Unable to get an implementation of algorithm name: " + strI, e3);
        } catch (NoSuchProviderException e4) {
            throw new vp0.g("Unable to get an implementation of " + strI + " for provider " + strF, e4);
        }
    }

    private void q(Signature signature, Key key) throws vp0.f {
        try {
            signature.initVerify((PublicKey) key);
        } catch (InvalidKeyException e) {
            throw new vp0.f(o(key) + "for " + i(), e);
        }
    }

    @Override // pp0.e
    public void a(Key key) throws vp0.f {
        n(key);
        try {
            s((PublicKey) key);
        } catch (ClassCastException e) {
            throw new vp0.f(o(key) + "(not a public key or is the wrong type of key) for " + i() + Constants.SEPARATOR + f() + " " + e);
        }
    }

    @Override // pp0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, hp0.a aVar) throws vp0.g {
        Signature signatureP = p(aVar);
        q(signatureP, key);
        try {
            signatureP.update(bArr2);
            return signatureP.verify(bArr);
        } catch (SignatureException e) {
            if (!this.f.r()) {
                return false;
            }
            this.f.debug("Problem verifying signature: " + e);
            return false;
        }
    }

    @Override // lp0.a
    public boolean isAvailable() {
        try {
            return p(new hp0.a()) != null;
        } catch (Exception e) {
            this.f.debug(f() + " vai " + i() + " is NOT available from the underlying JCE (" + vp0.b.a(e) + ").");
            return false;
        }
    }

    protected void r(AlgorithmParameterSpec algorithmParameterSpec) {
        this.g = algorithmParameterSpec;
    }

    public abstract void s(PublicKey publicKey) throws vp0.f;
}
