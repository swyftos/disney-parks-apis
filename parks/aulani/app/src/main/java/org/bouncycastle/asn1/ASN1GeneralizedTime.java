package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import org.apache.tika.metadata.TikaCoreProperties;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ASN1GeneralizedTime extends ASN1Primitive {
    private byte[] time;

    public ASN1GeneralizedTime(String str) {
        this.time = Strings.toByteArray(str);
        try {
            getDate();
        } catch (ParseException e) {
            throw new IllegalArgumentException("invalid date string: " + e.getMessage());
        }
    }

    public ASN1GeneralizedTime(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat.format(date));
    }

    public ASN1GeneralizedTime(Date date, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat.format(date));
    }

    ASN1GeneralizedTime(byte[] bArr) {
        this.time = bArr;
    }

    private String calculateGMTOffset() {
        String str;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str = "-";
        } else {
            str = "+";
        }
        int i = rawOffset / 3600000;
        int i2 = (rawOffset - (3600000 * i)) / 60000;
        try {
            if (timeZone.useDaylightTime() && timeZone.inDaylightTime(getDate())) {
                i += str.equals("+") ? 1 : -1;
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str + convert(i) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + convert(i2);
    }

    private String convert(int i) {
        return i < 10 ? "0" + i : Integer.toString(i);
    }

    public static ASN1GeneralizedTime getInstance(Object obj) {
        if (obj == null || (obj instanceof ASN1GeneralizedTime)) {
            return (ASN1GeneralizedTime) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (ASN1GeneralizedTime) fromByteArray((byte[]) obj);
        } catch (Exception e) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
        }
    }

    public static ASN1GeneralizedTime getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        return (z || (object instanceof ASN1GeneralizedTime)) ? getInstance(object) : new ASN1GeneralizedTime(((ASN1OctetString) object).getOctets());
    }

    private boolean hasFractionalSeconds() {
        int i = 0;
        while (true) {
            byte[] bArr = this.time;
            if (i == bArr.length) {
                return false;
            }
            if (bArr[i] == 46 && i == 14) {
                return true;
            }
            i++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof ASN1GeneralizedTime) {
            return Arrays.areEqual(this.time, ((ASN1GeneralizedTime) aSN1Primitive).time);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream) throws IOException {
        aSN1OutputStream.writeEncoded(24, this.time);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
        int length = this.time.length;
        return StreamUtil.calculateBodyLength(length) + 1 + length;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:44:0x0107  */
    public Date getDate() throws ParseException {
        SimpleDateFormat simpleDateFormat;
        SimpleTimeZone simpleTimeZone;
        String strSubstring;
        int i;
        int i2;
        String str;
        StringBuilder sb;
        char cCharAt;
        String strFromByteArray = Strings.fromByteArray(this.time);
        if (!strFromByteArray.endsWith("Z")) {
            if (strFromByteArray.indexOf(45) > 0 || strFromByteArray.indexOf(43) > 0) {
                strFromByteArray = getTime();
                simpleDateFormat = hasFractionalSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : new SimpleDateFormat("yyyyMMddHHmmssz");
                simpleTimeZone = new SimpleTimeZone(0, "Z");
            } else {
                simpleDateFormat = hasFractionalSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS") : new SimpleDateFormat("yyyyMMddHHmmss");
                simpleDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
            }
            if (hasFractionalSeconds()) {
                strSubstring = strFromByteArray.substring(14);
                i = 1;
                while (i < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i)) && cCharAt <= '9') {
                    i++;
                }
                i2 = i - 1;
                if (i2 > 3) {
                    str = strSubstring.substring(0, 4) + strSubstring.substring(i);
                    sb = new StringBuilder();
                } else if (i2 == 1) {
                    str = strSubstring.substring(0, i) + "00" + strSubstring.substring(i);
                    sb = new StringBuilder();
                } else if (i2 == 2) {
                    str = strSubstring.substring(0, i) + "0" + strSubstring.substring(i);
                    sb = new StringBuilder();
                }
                strFromByteArray = sb.append(strFromByteArray.substring(0, 14)).append(str).toString();
            }
            return simpleDateFormat.parse(strFromByteArray);
        }
        simpleDateFormat = hasFractionalSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'") : new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpleTimeZone = new SimpleTimeZone(0, "Z");
        simpleDateFormat.setTimeZone(simpleTimeZone);
        if (hasFractionalSeconds()) {
            strSubstring = strFromByteArray.substring(14);
            i = 1;
            while (i < strSubstring.length()) {
                i++;
            }
            i2 = i - 1;
            if (i2 > 3) {
                str = strSubstring.substring(0, 4) + strSubstring.substring(i);
                sb = new StringBuilder();
            } else if (i2 == 1) {
                str = strSubstring.substring(0, i) + "00" + strSubstring.substring(i);
                sb = new StringBuilder();
            } else if (i2 == 2) {
                str = strSubstring.substring(0, i) + "0" + strSubstring.substring(i);
                sb = new StringBuilder();
            }
            strFromByteArray = sb.append(strFromByteArray.substring(0, 14)).append(str).toString();
        }
        return simpleDateFormat.parse(strFromByteArray);
    }

    public String getTime() {
        StringBuilder sbAppend;
        String strSubstring;
        StringBuilder sbAppend2;
        String strFromByteArray = Strings.fromByteArray(this.time);
        if (strFromByteArray.charAt(strFromByteArray.length() - 1) == 'Z') {
            sbAppend = new StringBuilder().append(strFromByteArray.substring(0, strFromByteArray.length() - 1));
            strSubstring = "GMT+00:00";
        } else {
            int length = strFromByteArray.length();
            int i = length - 5;
            char cCharAt = strFromByteArray.charAt(i);
            if (cCharAt != '-' && cCharAt != '+') {
                int length2 = strFromByteArray.length() - 3;
                char cCharAt2 = strFromByteArray.charAt(length2);
                if (cCharAt2 == '-' || cCharAt2 == '+') {
                    sbAppend = new StringBuilder().append(strFromByteArray.substring(0, length2)).append("GMT").append(strFromByteArray.substring(length2));
                    strSubstring = ":00";
                } else {
                    sbAppend2 = new StringBuilder().append(strFromByteArray).append(calculateGMTOffset());
                }
                return sbAppend2.toString();
            }
            int i2 = length - 2;
            sbAppend = new StringBuilder().append(strFromByteArray.substring(0, i)).append("GMT").append(strFromByteArray.substring(i, i2)).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
            strSubstring = strFromByteArray.substring(i2);
        }
        sbAppend2 = sbAppend.append(strSubstring);
        return sbAppend2.toString();
    }

    public String getTimeString() {
        return Strings.fromByteArray(this.time);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        return Arrays.hashCode(this.time);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
        return false;
    }
}
