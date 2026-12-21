package com.amazonaws.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class DynamoDBBackoffStrategy extends CustomBackoffStrategy {
    public static final CustomBackoffStrategy DEFAULT = new DynamoDBBackoffStrategy();

    @Override // com.amazonaws.internal.CustomBackoffStrategy
    public int getBackoffPeriod(int i) {
        if (i <= 0) {
            return 0;
        }
        int iPow = ((int) Math.pow(2.0d, i - 1)) * 50;
        if (iPow < 0) {
            return Integer.MAX_VALUE;
        }
        return iPow;
    }
}
