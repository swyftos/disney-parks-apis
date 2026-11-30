package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OtpValue implements SeosObject {
    private static final int EIGHT_BITS_FILTER = 255;
    private static final int EXPECTED_MAC_LENGTH = 20;
    private static final int FOUR_LOWER_BITS_FILTER = 15;
    static final SeosTag OTP_VALUE_NESTED_TAG = new SeosTag(143);
    private final OtpFormat format;
    private final byte[] raw;

    static class Parser implements Parsable<OtpValue> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(Otp.OTP_TAG) && seosTag2.equals(OtpValue.OTP_VALUE_NESTED_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public OtpValue parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new OtpValue(bArr);
        }
    }

    OtpValue(byte[] bArr) {
        this.raw = ArrayUtils.copy(bArr);
        this.format = bArr.length == 20 ? OtpFormat.rawHash() : OtpFormat.formatted(bArr.length);
    }

    private static String asString(int i, int i2) {
        StringBuilder sb = new StringBuilder(Integer.toString(i2));
        while (sb.length() < i) {
            sb.insert(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        }
        return sb.toString();
    }

    public OtpFormat format() {
        return this.format;
    }

    public String formatted() {
        if (this.format.type() != OtpFormat.Type.DIGITS) {
            throw new IllegalStateException(GeneratedOutlineSupport.outline1("Value from Seos is not correctly formatted, OtpFormat: ").append(this.format).toString());
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : this.raw) {
            sb.append((int) b);
        }
        return sb.toString();
    }

    public byte[] raw() {
        if (this.format.type() == OtpFormat.Type.RAW) {
            return ArrayUtils.copy(this.raw);
        }
        throw new IllegalStateException(GeneratedOutlineSupport.outline1("Value from Seos is not raw, OtpFormat: ").append(this.format).toString());
    }

    public String rawFormatted(int i) {
        if (this.format.type() != OtpFormat.Type.RAW) {
            throw new IllegalStateException(GeneratedOutlineSupport.outline1("Value from Seos is not raw, OtpFormat: ").append(this.format).toString());
        }
        DataValidator.between(i, 6, 9, "size");
        byte[] bArr = this.raw;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i2 = bArrCopyOf[bArrCopyOf.length - 1] & 15;
        return asString(i, (int) (((double) ((bArrCopyOf[i2 + 3] & 255) | ((((bArrCopyOf[i2] & 127) << 24) | ((bArrCopyOf[i2 + 1] & 255) << 16)) | ((bArrCopyOf[i2 + 2] & 255) << 8)))) % Math.pow(10.0d, i)));
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() {
        return ArrayUtils.copy(this.raw);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public SeosTag seosTag() {
        return OTP_VALUE_NESTED_TAG;
    }
}
