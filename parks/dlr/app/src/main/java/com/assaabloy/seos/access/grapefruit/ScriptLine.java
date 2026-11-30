package com.assaabloy.seos.access.grapefruit;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ScriptLine {
    private StringBuilder asString;
    private FluentOutputStream bytes;
    private boolean encrypted;
    private int size;

    public ScriptLine(byte[] bArr, boolean z) throws IOException {
        this.size = 0;
        this.bytes = new FluentOutputStream();
        this.asString = new StringBuilder();
        this.encrypted = z;
        append(bArr);
    }

    void append(FluentOutputStream fluentOutputStream) throws IOException {
        append(fluentOutputStream.toByteArray());
    }

    void appendKey(byte[] bArr) throws IOException {
        this.size += EncryptionAlgorithm.AES_128.keySize();
        this.bytes.write(bArr);
        StringBuilder sb = this.asString;
        sb.append("$enc(");
        sb.append(HexUtils.toHex(bArr));
        sb.append(")");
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

    void append(byte[] bArr) throws IOException {
        this.size += bArr.length;
        this.bytes.write(bArr);
        this.asString.append(HexUtils.toHex(bArr));
    }

    ScriptLine() {
        this.size = 0;
        this.bytes = new FluentOutputStream();
        this.asString = new StringBuilder();
        this.encrypted = false;
    }
}
