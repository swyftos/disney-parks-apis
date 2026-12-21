package org.bouncycastle.openpgp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import org.bouncycastle.bcpg.SignaturePacket;
import org.bouncycastle.bcpg.SignatureSubpacket;
import org.bouncycastle.bcpg.sig.Exportable;
import org.bouncycastle.bcpg.sig.Features;
import org.bouncycastle.bcpg.sig.IntendedRecipientFingerprint;
import org.bouncycastle.bcpg.sig.IssuerFingerprint;
import org.bouncycastle.bcpg.sig.IssuerKeyID;
import org.bouncycastle.bcpg.sig.KeyExpirationTime;
import org.bouncycastle.bcpg.sig.KeyFlags;
import org.bouncycastle.bcpg.sig.NotationData;
import org.bouncycastle.bcpg.sig.PreferredAlgorithms;
import org.bouncycastle.bcpg.sig.PrimaryUserID;
import org.bouncycastle.bcpg.sig.Revocable;
import org.bouncycastle.bcpg.sig.RevocationKey;
import org.bouncycastle.bcpg.sig.RevocationReason;
import org.bouncycastle.bcpg.sig.SignatureCreationTime;
import org.bouncycastle.bcpg.sig.SignatureExpirationTime;
import org.bouncycastle.bcpg.sig.SignatureTarget;
import org.bouncycastle.bcpg.sig.SignerUserID;
import org.bouncycastle.bcpg.sig.TrustSignature;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class PGPSignatureSubpacketVector {
    SignatureSubpacket[] packets;

    PGPSignatureSubpacketVector(SignatureSubpacket[] signatureSubpacketArr) {
        this.packets = signatureSubpacketArr;
    }

    public static PGPSignatureSubpacketVector fromSubpackets(SignatureSubpacket[] signatureSubpacketArr) {
        if (signatureSubpacketArr == null) {
            signatureSubpacketArr = new SignatureSubpacket[0];
        }
        return new PGPSignatureSubpacketVector(signatureSubpacketArr);
    }

    public int[] getCriticalTags() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            SignatureSubpacket[] signatureSubpacketArr = this.packets;
            if (i2 == signatureSubpacketArr.length) {
                break;
            }
            if (signatureSubpacketArr[i2].isCritical()) {
                i3++;
            }
            i2++;
        }
        int[] iArr = new int[i3];
        int i4 = 0;
        while (true) {
            SignatureSubpacket[] signatureSubpacketArr2 = this.packets;
            if (i == signatureSubpacketArr2.length) {
                return iArr;
            }
            if (signatureSubpacketArr2[i].isCritical()) {
                iArr[i4] = this.packets[i].getType();
                i4++;
            }
            i++;
        }
    }

    public PGPSignatureList getEmbeddedSignatures() throws PGPException {
        SignatureSubpacket[] subpackets = getSubpackets(32);
        ArrayList arrayList = new ArrayList();
        for (SignatureSubpacket signatureSubpacket : subpackets) {
            try {
                arrayList.add(new PGPSignature(SignaturePacket.fromByteArray(signatureSubpacket.getData())));
            } catch (IOException e) {
                throw new PGPException("Unable to parse signature packet: " + e.getMessage(), e);
            }
        }
        return new PGPSignatureList((PGPSignature[]) arrayList.toArray(new PGPSignature[arrayList.size()]));
    }

    public Exportable getExportable() {
        SignatureSubpacket subpacket = getSubpacket(4);
        if (subpacket == null) {
            return null;
        }
        return new Exportable(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public Features getFeatures() {
        SignatureSubpacket subpacket = getSubpacket(30);
        if (subpacket == null) {
            return null;
        }
        return new Features(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public IntendedRecipientFingerprint getIntendedRecipientFingerprint() {
        SignatureSubpacket subpacket = getSubpacket(35);
        if (subpacket == null) {
            return null;
        }
        return new IntendedRecipientFingerprint(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public IntendedRecipientFingerprint[] getIntendedRecipientFingerprints() {
        SignatureSubpacket[] subpackets = getSubpackets(35);
        int length = subpackets.length;
        IntendedRecipientFingerprint[] intendedRecipientFingerprintArr = new IntendedRecipientFingerprint[length];
        for (int i = 0; i < length; i++) {
            intendedRecipientFingerprintArr[i] = new IntendedRecipientFingerprint(subpackets[i].isCritical(), subpackets[i].isLongLength(), subpackets[i].getData());
        }
        return intendedRecipientFingerprintArr;
    }

    public IssuerFingerprint getIssuerFingerprint() {
        SignatureSubpacket subpacket = getSubpacket(33);
        if (subpacket == null) {
            return null;
        }
        return new IssuerFingerprint(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public long getIssuerKeyID() {
        SignatureSubpacket subpacket = getSubpacket(16);
        if (subpacket == null) {
            return 0L;
        }
        return ((IssuerKeyID) subpacket).getKeyID();
    }

    public long getKeyExpirationTime() {
        SignatureSubpacket subpacket = getSubpacket(9);
        if (subpacket == null) {
            return 0L;
        }
        return ((KeyExpirationTime) subpacket).getTime();
    }

    public int getKeyFlags() {
        SignatureSubpacket subpacket = getSubpacket(27);
        if (subpacket == null) {
            return 0;
        }
        return ((KeyFlags) subpacket).getFlags();
    }

    public NotationData[] getNotationDataOccurences() {
        return getNotationDataOccurrences();
    }

    public NotationData[] getNotationDataOccurrences() {
        SignatureSubpacket[] subpackets = getSubpackets(20);
        NotationData[] notationDataArr = new NotationData[subpackets.length];
        for (int i = 0; i < subpackets.length; i++) {
            notationDataArr[i] = (NotationData) subpackets[i];
        }
        return notationDataArr;
    }

    public NotationData[] getNotationDataOccurrences(String str) {
        NotationData[] notationDataOccurrences = getNotationDataOccurrences();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i != notationDataOccurrences.length; i++) {
            NotationData notationData = notationDataOccurrences[i];
            if (notationData.getNotationName().equals(str)) {
                arrayList.add(notationData);
            }
        }
        return (NotationData[]) arrayList.toArray(new NotationData[0]);
    }

    public int[] getPreferredAEADAlgorithms() {
        SignatureSubpacket subpacket = getSubpacket(34);
        if (subpacket == null) {
            return null;
        }
        return ((PreferredAlgorithms) subpacket).getPreferences();
    }

    public int[] getPreferredCompressionAlgorithms() {
        SignatureSubpacket subpacket = getSubpacket(22);
        if (subpacket == null) {
            return null;
        }
        return ((PreferredAlgorithms) subpacket).getPreferences();
    }

    public int[] getPreferredHashAlgorithms() {
        SignatureSubpacket subpacket = getSubpacket(21);
        if (subpacket == null) {
            return null;
        }
        return ((PreferredAlgorithms) subpacket).getPreferences();
    }

    public int[] getPreferredSymmetricAlgorithms() {
        SignatureSubpacket subpacket = getSubpacket(11);
        if (subpacket == null) {
            return null;
        }
        return ((PreferredAlgorithms) subpacket).getPreferences();
    }

    public Revocable getRevocable() {
        SignatureSubpacket subpacket = getSubpacket(7);
        if (subpacket == null) {
            return null;
        }
        return new Revocable(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public RevocationKey[] getRevocationKeys() {
        SignatureSubpacket[] subpackets = getSubpackets(12);
        int length = subpackets.length;
        RevocationKey[] revocationKeyArr = new RevocationKey[length];
        for (int i = 0; i < length; i++) {
            revocationKeyArr[i] = new RevocationKey(subpackets[i].isCritical(), subpackets[i].isLongLength(), subpackets[i].getData());
        }
        return revocationKeyArr;
    }

    public RevocationReason getRevocationReason() {
        SignatureSubpacket subpacket = getSubpacket(29);
        if (subpacket == null) {
            return null;
        }
        return new RevocationReason(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public Date getSignatureCreationTime() {
        SignatureSubpacket subpacket = getSubpacket(2);
        if (subpacket == null) {
            return null;
        }
        return ((SignatureCreationTime) subpacket).getTime();
    }

    public long getSignatureExpirationTime() {
        SignatureSubpacket subpacket = getSubpacket(3);
        if (subpacket == null) {
            return 0L;
        }
        return ((SignatureExpirationTime) subpacket).getTime();
    }

    public SignatureTarget getSignatureTarget() {
        SignatureSubpacket subpacket = getSubpacket(31);
        if (subpacket == null) {
            return null;
        }
        return new SignatureTarget(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public String getSignerUserID() {
        SignatureSubpacket subpacket = getSubpacket(28);
        if (subpacket == null) {
            return null;
        }
        return ((SignerUserID) subpacket).getID();
    }

    public SignatureSubpacket getSubpacket(int i) {
        int i2 = 0;
        while (true) {
            SignatureSubpacket[] signatureSubpacketArr = this.packets;
            if (i2 == signatureSubpacketArr.length) {
                return null;
            }
            if (signatureSubpacketArr[i2].getType() == i) {
                return this.packets[i2];
            }
            i2++;
        }
    }

    public SignatureSubpacket[] getSubpackets(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            SignatureSubpacket[] signatureSubpacketArr = this.packets;
            if (i2 == signatureSubpacketArr.length) {
                return (SignatureSubpacket[]) arrayList.toArray(new SignatureSubpacket[0]);
            }
            if (signatureSubpacketArr[i2].getType() == i) {
                arrayList.add(this.packets[i2]);
            }
            i2++;
        }
    }

    public TrustSignature getTrust() {
        SignatureSubpacket subpacket = getSubpacket(5);
        if (subpacket == null) {
            return null;
        }
        return new TrustSignature(subpacket.isCritical(), subpacket.isLongLength(), subpacket.getData());
    }

    public boolean hasSubpacket(int i) {
        return getSubpacket(i) != null;
    }

    public boolean isExportable() {
        Exportable exportable = getExportable();
        return exportable == null || exportable.isExportable();
    }

    public boolean isPrimaryUserID() {
        PrimaryUserID primaryUserID = (PrimaryUserID) getSubpacket(25);
        if (primaryUserID != null) {
            return primaryUserID.isPrimaryUserID();
        }
        return false;
    }

    public boolean isRevocable() {
        Revocable revocable = getRevocable();
        return revocable == null || revocable.isRevocable();
    }

    public int size() {
        return this.packets.length;
    }

    public SignatureSubpacket[] toArray() {
        SignatureSubpacket[] signatureSubpacketArr = this.packets;
        int length = signatureSubpacketArr.length;
        SignatureSubpacket[] signatureSubpacketArr2 = new SignatureSubpacket[length];
        System.arraycopy(signatureSubpacketArr, 0, signatureSubpacketArr2, 0, length);
        return signatureSubpacketArr2;
    }

    SignatureSubpacket[] toSubpacketArray() {
        return this.packets;
    }
}
