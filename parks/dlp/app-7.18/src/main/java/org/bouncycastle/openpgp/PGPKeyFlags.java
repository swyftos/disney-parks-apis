package org.bouncycastle.openpgp;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public interface PGPKeyFlags {
    public static final int CAN_AUTHENTICATE = 32;
    public static final int CAN_CERTIFY = 1;
    public static final int CAN_ENCRYPT_COMMS = 4;
    public static final int CAN_ENCRYPT_STORAGE = 8;
    public static final int CAN_SIGN = 2;
    public static final int MAYBE_SHARED = 128;
    public static final int MAYBE_SPLIT = 16;
}
