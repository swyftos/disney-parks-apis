package com.assaabloy.seos.access.apdu;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ApduResult {
    private static final int STATUS_WORD_LENGTH = 2;
    private byte[] data;
    private StatusWord status;

    public ApduResult(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 2) {
                byte[] bArr2 = new byte[2];
                System.arraycopy(bArr, bArr.length - 2, bArr2, 0, 2);
                this.status = StatusWord.parse(bArr2);
            }
            if (bArr.length > 2) {
                byte[] bArr3 = new byte[bArr.length - 2];
                this.data = bArr3;
                System.arraycopy(bArr, 0, bArr3, 0, bArr3.length);
            }
        }
    }

    public static ApduResult parseHexString(String str) {
        return new ApduResult(HexUtils.toBytes(str));
    }

    public final byte[] data() {
        return ArrayUtils.copy(this.data);
    }

    public final String dataToHexString() {
        if (hasData()) {
            return HexUtils.toHex(this.data);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApduResult) {
            return toHexString().equals(((ApduResult) obj).toHexString());
        }
        return false;
    }

    public final boolean hasData() {
        return this.data != null;
    }

    public final int hashCode() {
        return toHexString().hashCode();
    }

    public final boolean isErrorStatus() {
        return (isValidStatus() || isMoreDataStatus()) ? false : true;
    }

    public final boolean isFileNotFoundStatus() {
        return StatusWord.FILE_NOT_FOUND.equals(this.status);
    }

    public final boolean isMoreDataAvailableWarningStatus() {
        return StatusWord.MORE_DATA_WARNING.equals(this.status);
    }

    public final boolean isMoreDataStatus() {
        return StatusWord.BYTES_REMAINING.equals(this.status);
    }

    public final boolean isResendWithCorrectLeStatus() {
        return StatusWord.CORRECT_LENGTH.equals(this.status);
    }

    public final boolean isValidStatus() {
        return StatusWord.NO_ERROR.equals(this.status);
    }

    public final StatusWord status() {
        return this.status;
    }

    public final byte[] toBytes() throws IOException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        if (hasData()) {
            fluentOutputStream.write(this.data);
        }
        fluentOutputStream.write(this.status.toBytes());
        return fluentOutputStream.toByteArray();
    }

    public final String toHexString() {
        return HexUtils.toHex(toBytes());
    }

    public final String toString() {
        return this.status != null ? toHexString() : "ApduResult(status=null)";
    }

    public ApduResult(StatusWord statusWord, byte[] bArr) {
        this.data = bArr;
        this.status = statusWord;
    }

    public ApduResult(StatusWord statusWord) {
        this.status = statusWord;
    }
}
