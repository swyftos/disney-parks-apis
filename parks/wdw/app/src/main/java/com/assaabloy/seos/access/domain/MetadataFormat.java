package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.internal.util.StreamUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.DERUTCTime;
import org.bouncycastle.asn1.DERVisibleString;
import org.bouncycastle.asn1.DLSequence;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes13.dex */
public enum MetadataFormat {
    SPECIFICATION(0),
    SEOS_TSM(-1),
    SPECIFICATION_STRICT(0);

    private static final int BEGIN_DATE_TAG = 4;
    private static final int CARD_NUMBER_TAG = 9;
    private static final int CONFIG_URL_TAG = 6;
    private static final int CREDENTIAL_TYPE_TAG = 1;
    private static final int DER_UTC_TIME_FIELD_LENGTH = 2;
    private static final int END_DATE_TAG = 5;
    private static final int EXTERNAL_ID_TAG = 2;
    public static final int ICE_NUMBER_TAG = 11;
    private static final int ISSUER_TAG = 7;
    private static final int LABEL_TAG = 3;
    private static final int OID_TAG = 0;
    public static final int PRE_ISSUANCE_WORK_ORDER_TAG = 10;
    public static final int READBACK_URL_TAG = 10;
    private static final int TYPE_TAG = 8;
    private final int tagOffset;
    private static final Charset CHARSET = Charset.forName("UTF-8");
    public static final SeosTag EXTENDED_METADATA_TAG = new SeosTag(160);
    private static final List<Integer> RESERVED_TAGS = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9);

    MetadataFormat(int i) {
        this.tagOffset = i;
    }

    static Calendar createCalendar(int i, int i2, int i3, int i4, int i5) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, i3);
        calendar.set(11, i4);
        calendar.set(12, i5);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    static boolean isReservedTag(int i) {
        return RESERVED_TAGS.contains(Integer.valueOf(i));
    }

    private int nextInt(String str, int i) {
        return Integer.parseInt(str.substring(i, i + 2));
    }

    private String nullSafeString(String str) {
        return str != null ? str : ResidentOffersDataFactory.EMPTY_STRING;
    }

    private Calendar parseDate(DEROctetString dEROctetString) {
        if (dEROctetString.getOctets().length == 0) {
            return null;
        }
        String str = new String(dEROctetString.getOctets(), CHARSET);
        try {
            try {
                return parseDerUtcTime(new DERUTCTime(str));
            } catch (Exception unused) {
                Date date = new SimpleDateFormat("M/dd/yyyy KK:mm:ss aa", Locale.US).parse(str);
                Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                calendar.setTime(date);
                return calendar;
            }
        } catch (ParseException e) {
            StringBuilder sb = new StringBuilder(" (");
            sb.append(HexUtils.toHex(dEROctetString.getOctets()));
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e.getMessage());
            sb2.append(string);
            throw new IllegalArgumentException(sb2.toString(), e);
        }
    }

    private Calendar parseDerUtcTime(DERUTCTime dERUTCTime) {
        String time = dERUTCTime.getTime();
        Calendar calendarCreateCalendar = createCalendar(nextInt(time, 0) + 2000, nextInt(time, 2) - 1, nextInt(time, 4), nextInt(time, 6), nextInt(time, 8));
        if (this == SPECIFICATION_STRICT) {
            calendarCreateCalendar.set(13, nextInt(time, 10));
            calendarCreateCalendar.setTimeZone(TimeZone.getTimeZone(time.substring(12, time.length())));
        }
        return calendarCreateCalendar;
    }

    private void readMetadataField(Metadata.Builder builder, ASN1TaggedObject aSN1TaggedObject, DEROctetString dEROctetString) {
        switch (aSN1TaggedObject.getTagNo() - this.tagOffset) {
            case 0:
                builder.withOid(dEROctetString.getOctets());
                break;
            case 1:
                builder.withCredentialType(Metadata.CredentialType.parse(dEROctetString.getOctets()));
                break;
            case 2:
                builder.withExternalId(visibleStringValue(dEROctetString));
                break;
            case 3:
                builder.withLabel(visibleStringValue(dEROctetString));
                break;
            case 4:
                builder.withBeginDate(parseDate(dEROctetString));
                break;
            case 5:
                builder.withEndDate(parseDate(dEROctetString));
                break;
            case 6:
                builder.withConfigUrl(Strings.fromByteArray(dEROctetString.getOctets()));
                break;
            case 7:
                builder.withIssuer(visibleStringValue(dEROctetString));
                break;
            case 8:
                builder.withType(visibleStringValue(dEROctetString));
                break;
            case 9:
                builder.withCardNumber(visibleStringValue(dEROctetString));
                break;
            default:
                builder.withAdditionalField(aSN1TaggedObject.getTagNo() - this.tagOffset, dEROctetString.getOctets());
                break;
        }
    }

    private String visibleStringValue(DEROctetString dEROctetString) {
        return Strings.fromByteArray(dEROctetString.getOctets());
    }

    final byte[] encodeContent(Metadata metadata) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ASN1OutputStream aSN1OutputStreamCreate = ASN1OutputStream.create(byteArrayOutputStream, "DER");
            if (metadata.oid() != null && this != SEOS_TSM) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset, new DEROctetString(metadata.oid())));
            }
            aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 1, new ASN1Integer(metadata.credentialType().code())));
            aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 2, new DERVisibleString(nullSafeString(metadata.externalId()))));
            if (metadata.label() != null && metadata.label().length() != 0) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 3, new DERVisibleString(nullSafeString(metadata.label()))));
            }
            if (metadata.beginDate() != null) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 4, new DERUTCTime(metadata.beginDate().getTime())));
            }
            if (metadata.endDate() != null) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 5, new DERUTCTime(metadata.endDate().getTime())));
            }
            if (metadata.configUrl() != null && metadata.configUrl().length() != 0) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 6, new DERPrintableString(nullSafeString(metadata.configUrl()))));
            }
            if (this == SPECIFICATION_STRICT) {
                if (metadata.issuer() != null && metadata.issuer().length() != 0) {
                    aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 7, new DERVisibleString(nullSafeString(metadata.issuer()))));
                }
                if (metadata.type() != null && metadata.type().length() != 0) {
                    aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 8, new DERVisibleString(nullSafeString(metadata.type()))));
                }
            } else {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 7, new DERVisibleString(nullSafeString(metadata.issuer()))));
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 8, new DERVisibleString(nullSafeString(metadata.type()))));
            }
            if (metadata.cardNumber() != null && metadata.cardNumber().length() != 0) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, this.tagOffset + 9, new DERVisibleString(nullSafeString(metadata.cardNumber()))));
            }
            for (Map.Entry<Integer, byte[]> entry : metadata.additionalFields().entrySet()) {
                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, entry.getKey().intValue() + this.tagOffset, new DEROctetString(entry.getValue())));
            }
            if (metadata.extendedMetadata() != null) {
                byteArrayOutputStream.write(new FluentOutputStream().writeTlv(EXTENDED_METADATA_TAG.toBytes(), metadata.extendedMetadata().encode()).toByteArray());
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to DER encode metadata", e);
        }
    }

    public final Metadata parseContent(byte[] bArr) throws Throwable {
        SeosInputStream seosInputStream;
        Metadata.Builder builder = new Metadata.Builder(this);
        SeosInputStream seosInputStream2 = null;
        try {
            SeosInputStream aSN1InputStream = new ASN1InputStream(bArr);
            while (true) {
                try {
                    ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1InputStream.readObject();
                    if (aSN1TaggedObject == null) {
                        StreamUtils.close(aSN1InputStream);
                        StreamUtils.close(seosInputStream2);
                        return builder.build();
                    }
                    if (aSN1TaggedObject.getBaseObject() instanceof DEROctetString) {
                        readMetadataField(builder, aSN1TaggedObject, (DEROctetString) aSN1TaggedObject.getBaseObject());
                    } else if ((aSN1TaggedObject.getBaseObject() instanceof ASN1TaggedObject) || (aSN1TaggedObject.getBaseObject() instanceof DLSequence)) {
                        seosInputStream = new SeosInputStream(aSN1TaggedObject.getEncoded());
                        try {
                            SeosObject object = seosInputStream.readObject();
                            if (EXTENDED_METADATA_TAG.equals(object.seosTag())) {
                                builder.withExtendedMetadata(ExtendedMetadata.parseContent(object.seosData()));
                            }
                            seosInputStream2 = seosInputStream;
                        } catch (IOException e) {
                            e = e;
                            seosInputStream2 = aSN1InputStream;
                            try {
                                StringBuilder sb = new StringBuilder("Failed to read metadata from stream, data: ");
                                sb.append(HexUtils.toHex(bArr));
                                throw new SeosException(sb.toString(), e);
                            } catch (Throwable th2) {
                                th = th2;
                                StreamUtils.close(seosInputStream2);
                                StreamUtils.close(seosInputStream);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            seosInputStream2 = aSN1InputStream;
                            StreamUtils.close(seosInputStream2);
                            StreamUtils.close(seosInputStream);
                            throw th;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    seosInputStream = seosInputStream2;
                } catch (Throwable th4) {
                    th = th4;
                    seosInputStream = seosInputStream2;
                }
            }
        } catch (IOException e3) {
            e = e3;
            seosInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            seosInputStream = null;
        }
    }

    final int tagOffset() {
        return this.tagOffset;
    }
}
