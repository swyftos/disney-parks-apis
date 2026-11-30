package com.assaabloy.seos.access.grapefruit;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ScriptLine {
    private StringBuilder asString;
    private FluentOutputStream bytes;
    private boolean encrypted;
    private int size;

    ScriptLine() {
        this.size = 0;
        this.bytes = new FluentOutputStream();
        this.asString = new StringBuilder();
        this.encrypted = false;
    }

    public ScriptLine(byte[] bArr, boolean z) {
        this.size = 0;
        this.bytes = new FluentOutputStream();
        this.asString = new StringBuilder();
        this.encrypted = z;
        append(bArr);
    }

    void append(FluentOutputStream fluentOutputStream) {
        append(fluentOutputStream.toByteArray());
    }

    void append(byte[] bArr) {
        this.size += bArr.length;
        this.bytes.write(bArr);
        this.asString.append(HexUtils.toHex(bArr));
    }

    void appendKey(byte[] bArr) {
        this.size = EncryptionAlgorithm.AES_128.keySize() + this.size;
        this.bytes.write(bArr);
        this.asString.append("$enc(").append(HexUtils.toHex(bArr)).append(")");
        this.encrypted = true;
    }

    ScriptLine appendPrefix(byte[] bArr) {
        this.size += bArr.length;
        this.bytes = new FluentOutputStream().write(bArr).write(this.bytes.toByteArray());
        this.asString.insert(0, HexUtils.toHex(bArr));
        return this;
    }

    public byte[] bytes() {
        return this.bytes.toByteArray();
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    int length() {
        return this.size;
    }

    public String toString() {
        return this.asString.toString();
    }
}
