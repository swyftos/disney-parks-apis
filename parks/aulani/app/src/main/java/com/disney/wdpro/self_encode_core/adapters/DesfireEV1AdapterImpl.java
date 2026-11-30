package com.disney.wdpro.self_encode_core.adapters;

import android.util.Log;
import com.disney.wdpro.self_encode_core.utils.AESEncryptionAndDecryption;
import com.disney.wdpro.self_encode_core.utils.ByteOperationUtil;
import com.disney.wdpro.self_encode_core.utils.CRC32Calculator;
import com.disney.wdpro.self_encode_core.utils.ISOCommand;
import com.disney.wdpro.self_encode_core.utils.PICCOperationsUtil;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class DesfireEV1AdapterImpl {
    private static final String TAG = "DesfireEV1AdapterImpl";

    /* JADX WARN: Multi-variable type inference failed */
    public <L, T> L computedRndAndB(T... tArr) throws Exception {
        return (L) PICCOperationsUtil.computedRndAndB((String) tArr[0], (String) tArr[1]);
    }

    public byte[] getSessionKey(byte[] bArr, byte[] bArr2) {
        return PICCOperationsUtil.getSessionKey(bArr, bArr2);
    }

    public byte[] prepareWritableData(byte[] bArr, byte[] bArr2) {
        byte[] bArrDetermineCRC32 = CRC32Calculator.determineCRC32(getDataAndWriteCommand(bArr));
        Log.d(TAG, "WRITE_CMD_STEP5 : Generated CRC32 is : " + PICCOperationsUtil.bytesToHex(bArrDetermineCRC32));
        byte[] bArrConcatBytes = PICCOperationsUtil.concatBytes(bArr, bArrDetermineCRC32);
        Log.d(TAG, "WRITE_CMD_STEP6 : Data Concatenated with CRC32 is : " + PICCOperationsUtil.bytesToHex(bArrConcatBytes));
        byte[] bArrDetermineAndAppendPadding = determineAndAppendPadding(bArrConcatBytes);
        Log.d(TAG, "WRITE_CMD_STEP7 : Data padding with 0 to make it divisible by 16 : " + PICCOperationsUtil.bytesToHex(bArrDetermineAndAppendPadding));
        byte[] bArrSymmetricEncrypt = new AESEncryptionAndDecryption().symmetricEncrypt(bArrDetermineAndAppendPadding, bArr2);
        Log.d(TAG, "WRITE_CMD_STEP8 : Encrypted Data to be encoded : " + PICCOperationsUtil.bytesToHex(bArrSymmetricEncrypt));
        return bArrSymmetricEncrypt;
    }

    private static byte[] getDataAndWriteCommand(byte[] bArr) {
        ISOCommand iSOCommand = new ISOCommand();
        byte[] writeRoundOne = iSOCommand.getWriteRoundOne();
        Log.d(TAG, "WRITE_CMD_STEP1 : DesFire write command : " + PICCOperationsUtil.bytesToHex(writeRoundOne));
        byte[] dataLength = iSOCommand.getDataLength(bArr);
        Log.d(TAG, "WRITE_CMD_STEP2 : Get Data Length as 3 Bytes : " + PICCOperationsUtil.bytesToHex(dataLength));
        byte[] bArrConcatBytes = PICCOperationsUtil.concatBytes(writeRoundOne, dataLength);
        Log.d(TAG, "WRITE_CMD_STEP3 : Append Command with length : " + PICCOperationsUtil.bytesToHex(bArrConcatBytes));
        byte[] bArrConcatBytes2 = PICCOperationsUtil.concatBytes(bArrConcatBytes, bArr);
        Log.d(TAG, "WRITE_CMD_STEP4 : Append Data with CommandPluslength as CRC32 Input : " + PICCOperationsUtil.bytesToHex(bArrConcatBytes2));
        return bArrConcatBytes2;
    }

    private static byte[] determineAndAppendPadding(byte[] bArr) {
        int length = bArr.length;
        float f = length / 16.0f;
        if (f <= 0.0f) {
            return bArr;
        }
        int iCeil = (((int) Math.ceil(f)) * 16) - length;
        byte[] bArr2 = new byte[iCeil];
        for (int i = 0; i < iCeil; i++) {
            bArr2[i] = 0;
        }
        return ByteOperationUtil.concatBytes(bArr, bArr2);
    }
}
