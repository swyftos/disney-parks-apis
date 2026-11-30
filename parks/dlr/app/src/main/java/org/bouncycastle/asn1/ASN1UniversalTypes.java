package org.bouncycastle.asn1;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class ASN1UniversalTypes {
    private ASN1UniversalTypes() {
    }

    static ASN1UniversalType get(int i) {
        switch (i) {
            case BERTags.BOOLEAN /* 1 */:
                return ASN1Boolean.TYPE;
            case BERTags.INTEGER /* 2 */:
                return ASN1Integer.TYPE;
            case BERTags.BIT_STRING /* 3 */:
                return ASN1BitString.TYPE;
            case BERTags.OCTET_STRING /* 4 */:
                return ASN1OctetString.TYPE;
            case BERTags.NULL /* 5 */:
                return ASN1Null.TYPE;
            case BERTags.OBJECT_IDENTIFIER /* 6 */:
                return ASN1ObjectIdentifier.TYPE;
            case BERTags.OBJECT_DESCRIPTOR /* 7 */:
                return ASN1ObjectDescriptor.TYPE;
            case 8:
                return ASN1External.TYPE;
            case BERTags.REAL /* 9 */:
            case BERTags.EMBEDDED_PDV /* 11 */:
            case BERTags.TIME /* 14 */:
            case 15:
            case BERTags.UNRESTRICTED_STRING /* 29 */:
            default:
                return null;
            case BERTags.ENUMERATED /* 10 */:
                return ASN1Enumerated.TYPE;
            case BERTags.UTF8_STRING /* 12 */:
                return ASN1UTF8String.TYPE;
            case BERTags.RELATIVE_OID /* 13 */:
                return ASN1RelativeOID.TYPE;
            case 16:
                return ASN1Sequence.TYPE;
            case 17:
                return ASN1Set.TYPE;
            case BERTags.NUMERIC_STRING /* 18 */:
                return ASN1NumericString.TYPE;
            case BERTags.PRINTABLE_STRING /* 19 */:
                return ASN1PrintableString.TYPE;
            case BERTags.T61_STRING /* 20 */:
                return ASN1T61String.TYPE;
            case BERTags.VIDEOTEX_STRING /* 21 */:
                return ASN1VideotexString.TYPE;
            case BERTags.IA5_STRING /* 22 */:
                return ASN1IA5String.TYPE;
            case BERTags.UTC_TIME /* 23 */:
                return ASN1UTCTime.TYPE;
            case BERTags.GENERALIZED_TIME /* 24 */:
                return ASN1GeneralizedTime.TYPE;
            case BERTags.GRAPHIC_STRING /* 25 */:
                return ASN1GraphicString.TYPE;
            case BERTags.VISIBLE_STRING /* 26 */:
                return ASN1VisibleString.TYPE;
            case BERTags.GENERAL_STRING /* 27 */:
                return ASN1GeneralString.TYPE;
            case BERTags.UNIVERSAL_STRING /* 28 */:
                return ASN1UniversalString.TYPE;
            case BERTags.BMP_STRING /* 30 */:
                return ASN1BMPString.TYPE;
        }
    }
}
