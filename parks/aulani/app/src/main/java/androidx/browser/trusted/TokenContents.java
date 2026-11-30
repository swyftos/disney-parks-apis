package androidx.browser.trusted;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
final class TokenContents {
    private final byte[] mContents;
    private List<byte[]> mFingerprints;
    private String mPackageName;

    public static /* synthetic */ int $r8$lambda$CBVg26zUpxC1pz1KzAQxDAVlyy0(byte[] r0, byte[] r1) {
        return compareByteArrays(r0, r1);
    }

    static TokenContents deserialize(byte[] r1) {
        return new TokenContents(r1);
    }

    private TokenContents(byte[] r1) {
        this.mContents = r1;
    }

    static TokenContents create(String r2, List<byte[]> r3) throws IOException {
        return new TokenContents(createToken(r2, r3), r2, r3);
    }

    private TokenContents(byte[] r2, String r3, List<byte[]> r4) {
        this.mContents = r2;
        this.mPackageName = r3;
        this.mFingerprints = new ArrayList(r4.size());
        Iterator<byte[]> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        byte[] r6 = r5.next();
        this.mFingerprints.add(Arrays.copyOf(r6, r6.length));
        goto L4
    }

    public String getPackageName() throws IOException {
        parseIfNeeded();
        String r0 = this.mPackageName;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException();
    }

    public int getFingerprintCount() throws IOException {
        parseIfNeeded();
        List<byte[]> r0 = this.mFingerprints;
        if (r0 == null) goto L7;
        return r0.size();
    L7:
        throw new IllegalStateException();
    }

    public byte[] getFingerprint(int r2) throws IOException {
        parseIfNeeded();
        List<byte[]> r0 = this.mFingerprints;
        if (r0 == null) goto L7;
        return Arrays.copyOf(r0.get(r2), this.mFingerprints.get(r2).length);
    L7:
        throw new IllegalStateException();
    }

    public byte[] serialize() {
        byte[] r1 = this.mContents;
        return Arrays.copyOf(r1, r1.length);
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.mContents, ((TokenContents) r3).mContents);
    }

    public int hashCode() {
        return Arrays.hashCode(this.mContents);
    }

    private static byte[] createToken(String r3, List<byte[]> r4) throws IOException {
        Collections.sort(r4, new TokenContents$$ExternalSyntheticLambda0());
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        DataOutputStream r1 = new DataOutputStream(r0);
        r1.writeUTF(r3);
        r1.writeInt(r4.size());
        Iterator<byte[]> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        byte[] r6 = r5.next();
        r1.writeInt(r6.length);
        r1.write(r6);
        goto L4
    L6:
        r1.flush();
        return r0.toByteArray();
    }

    private static int compareByteArrays(byte[] r4, byte[] r5) {
        if (r4 != r5) goto L5;
        return 0;
    L5:
        if (r4 != null) goto L8;
        return -1;
    L8:
        if (r5 != null) goto L11;
        return 1;
    L11:
        int r1 = 0;
    L13:
        if (r1 >= Math.min(r4.length, r5.length)) goto L20;
        byte r2 = r4[r1];
        byte r3 = r5[r1];
        if (r2 != r3) goto L17;
        r1 = r1 + 1;
        goto L13
    L17:
        return r2 - r3;
    L20:
        if (r4.length != r5.length) goto L22;
        return 0;
    L22:
        return r4.length - r5.length;
    }

    private void parseIfNeeded() throws IOException {
        if (this.mPackageName != null) goto L12;
        DataInputStream r0 = new DataInputStream(new ByteArrayInputStream(this.mContents));
        this.mPackageName = r0.readUTF();
        int r1 = r0.readInt();
        this.mFingerprints = new ArrayList(r1);
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L15;
        int r3 = r0.readInt();
        byte[] r4 = new byte[r3];
        if (r0.read(r4) != r3) goto L11;
        this.mFingerprints.add(r4);
        r2 = r2 + 1;
        goto L6
    L11:
        throw new IllegalStateException("Could not read fingerprint");
    L15:
        return;
    }
}
