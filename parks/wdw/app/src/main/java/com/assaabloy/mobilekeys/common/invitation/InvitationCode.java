package com.assaabloy.mobilekeys.common.invitation;

import com.assaabloy.mobilekeys.common.tools.Base32;
import com.assaabloy.mobilekeys.common.tools.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes13.dex */
public class InvitationCode {
    private static final int CODE_CHARACTERS = 16;
    private static final int CODE_PARTS = 4;
    private static final int CODE_PART_SIZE = 4;
    private static final int HALF_BYTE_IN_BITS = 4;
    private static final int HIGH_BITS_FILTER = 240;
    private static final int LOW_BITS_FILTER = 15;
    private static final String PART_SEPARATOR = "-";
    private static final int RANDOM_DATA_SEED_LENGTH = 9;
    private final int environment;
    private final byte[] invitationCode;

    public InvitationCode(int i) {
        if (i < 0 || i > 15) {
            throw new IllegalArgumentException("Environment code must be between 0 and 15");
        }
        this.environment = i;
        this.invitationCode = randomCodeForEnvironment(i);
    }

    private void addRndStreamData(ByteArrayOutputStream byteArrayOutputStream, int i, String str) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = false;
            int i3 = 0;
            while (!z) {
                i3++;
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(byteArray, 0, byteArray.length);
                byte[] bArr = new byte[1];
                new SecureRandom().nextBytes(bArr);
                byteArrayOutputStream2.write(bArr, 0, 1);
                if (Base32.encode(byteArrayOutputStream2.toByteArray()).matches(str)) {
                    byteArrayOutputStream.write(bArr, 0, 1);
                    z = true;
                }
                if (i3 > 100) {
                    throw new RuntimeException("Suspected endless loop. Probably due to an invalid regexp string.");
                }
            }
        }
    }

    public static byte[] decode(String str) {
        if (validateCodeFormat(str)) {
            return Base32.decode(str.replace(PART_SEPARATOR, ResidentOffersDataFactory.EMPTY_STRING));
        }
        throw new IllegalArgumentException("Invalid invitation code format");
    }

    public static int environmentFromCode(String str) {
        return (Base32.decode(str)[0] & 240) >> 4;
    }

    private byte getValidEnvByte(int i, String str) {
        boolean z = false;
        byte bNextInt = 0;
        while (!z) {
            bNextInt = (byte) (((byte) (i << 4)) + new SecureRandom().nextInt(16));
            if (Base32.encode(new byte[]{bNextInt}).matches(str)) {
                z = true;
            }
        }
        return bNextInt;
    }

    private byte[] randomCodeForEnvironment(int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(getValidEnvByte(i, "[^10IO]*"));
        addRndStreamData(byteArrayOutputStream, 9, "[^10IO]*");
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean validateCodeFormat(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, PART_SEPARATOR);
        if (stringTokenizer.countTokens() != 4) {
            return false;
        }
        while (stringTokenizer.hasMoreTokens()) {
            if (stringTokenizer.nextToken().length() != 4) {
                return false;
            }
        }
        return true;
    }

    String encoded() {
        return Base32.encode(this.invitationCode);
    }

    public int environment() {
        return this.environment;
    }

    public String formatEncoded() {
        StringBuilder sb = new StringBuilder();
        String strEncoded = encoded();
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            sb.append(strEncoded.charAt(i));
            if (i2 < 16 && i2 % 4 == 0) {
                sb.append(PART_SEPARATOR);
            }
            i = i2;
        }
        return sb.toString();
    }

    public InvitationCode(Environment environment) {
        this(environment.environmentCode());
    }
}
