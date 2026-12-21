package com.allegion.core.scanning;

import android.util.Log;
import com.allegion.core.operations.support.HexConverter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class AdvertisementParser {
    public static final String LOG_TAG = "AdvertisementParser";

    private AdvertisementParser() {
        throw new IllegalStateException("Utility class cannot be instantiated");
    }

    public static Advertisement parseUUIDs(byte[] bArr) {
        Log.d(LOG_TAG, "Advertisement Data: " + HexConverter.bytesToString(bArr));
        Advertisement advertisement = new Advertisement();
        int i = 0;
        while (i < bArr.length - 2) {
            int i2 = i + 1;
            try {
                int i3 = bArr[i] & 255;
                if ((i2 + i3) - 1 > bArr.length || i3 == 0) {
                    break;
                    break;
                }
                int i4 = i + 2;
                byte b = bArr[i2];
                String str = LOG_TAG;
                Log.d(str, "Type: " + ((int) b));
                if (b == -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Company Info: ");
                    int i5 = (i4 + i3) - 1;
                    sb.append(HexConverter.bytesToString(Arrays.copyOfRange(bArr, i4, i5)));
                    Log.d(str, sb.toString());
                    advertisement.setCompanyData(Arrays.copyOfRange(bArr, i4, i5));
                } else if (b == 9) {
                    String str2 = new String(Arrays.copyOfRange(bArr, i4, (i4 + i3) - 1), StandardCharsets.UTF_8);
                    Log.d(str, "Name: " + str2);
                    advertisement.setName(str2);
                } else if (b == 16) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Serial Number: ");
                    int i6 = (i4 + i3) - 1;
                    sb2.append(HexConverter.bytesToString(Arrays.copyOfRange(bArr, i4, i6)));
                    Log.d(str, sb2.toString());
                    advertisement.setSerialNumber(Arrays.copyOfRange(bArr, i4, i6));
                } else if (b != 22) {
                    if (b == 2 || b == 3) {
                        while (i3 > 1) {
                            int i7 = i4 + 1;
                            byte b2 = bArr[i4];
                            i4 += 2;
                            i3 -= 2;
                            advertisement.addUUID(UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Integer.valueOf(b2 + (bArr[i7] << 8)))));
                        }
                    } else if (b == 6 || b == 7) {
                        while (i3 >= 16) {
                            try {
                                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i4, 16).order(ByteOrder.LITTLE_ENDIAN);
                                advertisement.addUUID(new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong()));
                            } catch (IndexOutOfBoundsException e) {
                                Log.e(LOG_TAG, "Advertisement buffer overrun " + e.toString(), e);
                            }
                            i4 += 16;
                            i3 -= 16;
                        }
                    }
                    i = i4;
                } else {
                    int i8 = i + 4;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Serial Number: ");
                    int i9 = ((i3 - 2) + i8) - 1;
                    sb3.append(HexConverter.bytesToString(Arrays.copyOfRange(bArr, i8, i9)));
                    Log.d(str, sb3.toString());
                    advertisement.setSerialNumber(Arrays.copyOfRange(bArr, i8, i9));
                    i = i8 + (i3 - 3);
                }
                i4 += i3 - 1;
                i = i4;
            } catch (Exception e2) {
                Log.e(LOG_TAG, "Unexpected exception: " + e2.toString(), e2);
            }
        }
        return advertisement;
    }
}
