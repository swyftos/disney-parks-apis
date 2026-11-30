package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.ByteUtils;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.math.BigInteger;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeosTag {
    private static final int BIT_EIGHT_FILTER = 128;
    private static final int BIT_SIX_EXCLUDED_FILTER = 223;
    private static final int BIT_SIX_FILTER = 32;
    private static final int CONSTRUCTED_RESERVED_RANGE_ENDS = 65407;
    private static final int CONSTRUCTED_RESERVED_RANGE_START = 65328;
    private static final int FIVE_BITS_FILTER = 31;
    private static final int PRIMITIVE_RESERVED_RANGE_ENDS = 57215;
    private static final int PRIMITIVE_RESERVED_RANGE_START = 57136;
    private static final int SEVEN_BITS_FILTER = 127;
    private static final int TWO_BYTES_MAX_VALUE_UNSIGNED = 65535;
    private int tag;
    private int tagNumber;

    public SeosTag(int i) {
        int i2;
        if (i > TWO_BYTES_MAX_VALUE_UNSIGNED) {
            throw new IllegalArgumentException("Tag must fit into two bytes");
        }
        if (i <= 0) {
            throw new IllegalArgumentException("Tag must be greater then zero");
        }
        byte[] bArrTrimLeadingZeros = ByteUtils.trimLeadingZeros(ByteUtils.shortToByteArray((short) i));
        if (bArrTrimLeadingZeros.length != 2) {
            i2 = bArrTrimLeadingZeros.length == 1 ? bArrTrimLeadingZeros[0] & 31 : i2;
            this.tag = i;
        } else {
            byte b = bArrTrimLeadingZeros[1];
            if ((b & 128) != 0) {
                throw new IllegalArgumentException("Second byte must not have bit 8 set");
            }
            i2 = b & 127;
        }
        this.tagNumber = i2;
        this.tag = i;
    }

    private static boolean inReservedConstructedRange(int i) {
        return i >= CONSTRUCTED_RESERVED_RANGE_START && i <= CONSTRUCTED_RESERVED_RANGE_ENDS;
    }

    private static boolean inReservedPrimitiveRange(int i) {
        return i >= PRIMITIVE_RESERVED_RANGE_START && i <= PRIMITIVE_RESERVED_RANGE_ENDS;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && SeosTag.class == obj.getClass() && this.tag == ((SeosTag) obj).tag;
    }

    public int hashCode() {
        return this.tag;
    }

    public boolean isConstructed() {
        return (toBytes()[0] & 32) != 0;
    }

    public boolean isInSeosReservedRange() {
        return inReservedPrimitiveRange(tag()) || inReservedConstructedRange(tag());
    }

    public int tag() {
        return this.tag;
    }

    int tagClearConstructed() {
        return new BigInteger(1, tagDataClearedConstructed()).intValue();
    }

    byte[] tagDataClearedConstructed() {
        byte[] bytes = toBytes();
        bytes[0] = (byte) (bytes[0] & 223);
        return bytes;
    }

    public int tagNumber() {
        return this.tagNumber;
    }

    public byte[] toBytes() {
        return ByteUtils.trimLeadingZeros(ByteUtils.shortToByteArray((short) this.tag));
    }

    public String toHexString() {
        return HexUtils.toHex(toBytes());
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("SeosTag{tag=").append(toHexString()).append('}').toString();
    }
}
