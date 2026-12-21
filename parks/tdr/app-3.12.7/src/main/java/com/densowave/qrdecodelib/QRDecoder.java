package com.densowave.qrdecodelib;

import android.graphics.PointF;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class QRDecoder {
    static {
        System.loadLibrary("DensoWaveDecode");
    }

    public native int DCD_DecodeSymbol(byte[] bArr, int[] iArr);

    public native int DCD_DecodeSymbol_Crop(byte[] bArr, int i10, int i11, int i12, int i13, int[] iArr);

    public native int DCD_GetCellData(byte[] bArr, int i10);

    public native int DCD_GetCellDataCode(int i10);

    public native int DCD_GetCellDataLen(int i10);

    public native int DCD_GetCodeMark(byte[] bArr, int i10);

    public native int DCD_GetCodeNum();

    public native int DCD_GetCodeOutline(int[] iArr, int i10);

    public native int DCD_GetCodePosition(int[] iArr, int i10);

    public native int DCD_GetDecodedBinData(byte[] bArr, int i10);

    public native int DCD_GetDecodedBinLen(int i10);

    public native int DCD_GetDecodedCode(int i10);

    public native int DCD_GetDecodedData(byte[] bArr, int i10);

    public native int DCD_GetDecodedLen(int i10);

    public native String DCD_GetExpirationDate();

    public native int DCD_GetExpirationDateInfo();

    public native int DCD_GetLogInterval();

    public native int DCD_GetOutlineCode(int i10);

    public native float DCD_GetPointScanPosX();

    public native float DCD_GetPointScanPosY();

    public native String DCD_GetRequestAppID();

    public native String DCD_GetRequestDecodeUrl();

    public native String DCD_GetRequestID();

    public native String DCD_GetRequestLogUrl();

    public native String DCD_GetRequestPassword();

    public native String DCD_GetRequestServiceID();

    public native int DCD_GetSQRCsetInfo();

    public native int DCD_GetVersion(byte[] bArr);

    public native int DCD_SetKangarooCodeQRData(String str);

    public native int DCD_SetLicenseData(String str);

    public native int DCD_SetPointScanPos(float f10, float f11);

    public native int DCD_YUVDecodeSymbol(byte[] bArr, int i10, int i11, int[] iArr);

    public PointF GetPointScanPosition() {
        PointF pointF = new PointF();
        pointF.x = DCD_GetPointScanPosX();
        pointF.y = DCD_GetPointScanPosY();
        return pointF;
    }

    public int SetPointScanPosition(float f10, float f11) {
        return DCD_SetPointScanPos(f10, f11);
    }
}
