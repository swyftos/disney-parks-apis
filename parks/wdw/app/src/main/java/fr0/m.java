package fr0;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes10.dex */
public class m extends er0.f implements p {
    String f;

    public m() {
        this.f = "enc";
        j("ECDH-ES");
        k("ECDH");
        m("EC");
        l(mr0.g.ASYMMETRIC);
    }

    private void n(ECPublicKey eCPublicKey, ECPrivateKey eCPrivateKey) throws or0.g {
        EllipticCurve curve = eCPrivateKey.getParams().getCurve();
        ECPoint w = eCPublicKey.getW();
        BigInteger affineX = w.getAffineX();
        BigInteger affineY = w.getAffineY();
        BigInteger a = curve.getA();
        BigInteger b = curve.getB();
        BigInteger p = ((ECFieldFp) curve.getField()).getP();
        if (affineY.pow(2).mod(p).equals(affineX.pow(3).add(a.multiply(affineX)).add(b).mod(p))) {
            return;
        }
        throw new or0.g("epk is invalid for " + mr0.d.b(curve));
    }

    private byte[] o(PrivateKey privateKey, PublicKey publicKey, ar0.a aVar) throws or0.g {
        KeyAgreement keyAgreementP = p(aVar.b().b());
        try {
            keyAgreementP.init(privateKey);
            keyAgreementP.doPhase(publicKey, true);
            return keyAgreementP.generateSecret();
        } catch (InvalidKeyException e) {
            throw new or0.f("Invalid Key for " + i() + " key agreement.", e);
        }
    }

    private KeyAgreement p(String str) throws or0.g {
        String strI = i();
        try {
            return str == null ? KeyAgreement.getInstance(strI) : KeyAgreement.getInstance(strI, str);
        } catch (NoSuchAlgorithmException e) {
            throw new or0.j("No " + strI + " KeyAgreement available.", e);
        } catch (NoSuchProviderException e2) {
            throw new or0.g("Cannot get " + strI + " KeyAgreement with provider " + str, e2);
        }
    }

    private byte[] q(i iVar, lr0.b bVar, byte[] bArr, ar0.a aVar) {
        return new gr0.b(aVar.a().e()).b(bArr, or0.a.a(iVar.b()), bVar.f(this.f), bVar.f("apu"), bVar.f("apv"));
    }

    @Override // fr0.p
    public Key e(Key key, byte[] bArr, i iVar, lr0.b bVar, ar0.a aVar) throws or0.g {
        ECPublicKey eCPublicKey = (ECPublicKey) bVar.e("epk", aVar.a().c()).b();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) key;
        n(eCPublicKey, eCPrivateKey);
        return new SecretKeySpec(q(iVar, bVar, o(eCPrivateKey, eCPublicKey, aVar), aVar), iVar.a());
    }

    @Override // fr0.p
    public void g(Key key, g gVar) throws or0.f {
        lr0.d.a(key, ECPrivateKey.class);
    }

    @Override // er0.a
    public boolean isAvailable() {
        return new mr0.c().c() && er0.b.a("KeyAgreement", i());
    }

    public m(String str) {
        this();
        this.f = str;
    }
}
