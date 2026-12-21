package org.bouncycastle.bcpg;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class CRC24 {
    private int crc = 11994318;

    public int getValue() {
        return this.crc;
    }

    public void reset() {
        this.crc = 11994318;
    }

    public void update(int i) {
        this.crc = (i << 16) ^ this.crc;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = this.crc << 1;
            this.crc = i3;
            if ((16777216 & i3) != 0) {
                this.crc = i3 ^ 25578747;
            }
        }
    }
}
