package com.github.penfeizhou.animation.apng.io;

import android.text.TextUtils;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.github.penfeizhou.animation.io.FilterReader;
import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class APNGReader extends FilterReader {
    private static ThreadLocal __intBytes = new ThreadLocal();

    protected static byte[] ensureBytes() {
        byte[] bArr = (byte[]) __intBytes.get();
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[4];
        __intBytes.set(bArr2);
        return bArr2;
    }

    public APNGReader(Reader reader) {
        super(reader);
    }

    public int readInt() throws IOException {
        byte[] bArrEnsureBytes = ensureBytes();
        read(bArrEnsureBytes, 0, 4);
        return (bArrEnsureBytes[3] & CBORConstants.BYTE_BREAK) | ((bArrEnsureBytes[2] & CBORConstants.BYTE_BREAK) << 8) | ((bArrEnsureBytes[1] & CBORConstants.BYTE_BREAK) << 16) | ((bArrEnsureBytes[0] & CBORConstants.BYTE_BREAK) << 24);
    }

    public short readShort() throws IOException {
        byte[] bArrEnsureBytes = ensureBytes();
        read(bArrEnsureBytes, 0, 2);
        return (short) ((bArrEnsureBytes[1] & CBORConstants.BYTE_BREAK) | ((bArrEnsureBytes[0] & CBORConstants.BYTE_BREAK) << 8));
    }

    public boolean matchFourCC(String str) throws IOException {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int fourCC = readFourCC();
        for (int i = 0; i < 4; i++) {
            if (((fourCC >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public int readFourCC() throws IOException {
        byte[] bArrEnsureBytes = ensureBytes();
        read(bArrEnsureBytes, 0, 4);
        return (bArrEnsureBytes[0] & CBORConstants.BYTE_BREAK) | ((bArrEnsureBytes[1] & CBORConstants.BYTE_BREAK) << 8) | ((bArrEnsureBytes[2] & CBORConstants.BYTE_BREAK) << 16) | ((bArrEnsureBytes[3] & CBORConstants.BYTE_BREAK) << 24);
    }
}
