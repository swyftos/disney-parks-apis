package com.assaabloy.seos.access.domain;

import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DEROctetString;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SeosInputStream implements Closeable {
    private ASN1InputStream inputStream;
    private final List<Parsable> parsers;

    static class SeosASN1InputStream extends ASN1InputStream {
        public SeosASN1InputStream(byte[] bArr) {
            super(bArr);
        }

        private int readTagNumber(InputStream inputStream, int i) throws IOException {
            int i2 = i & 31;
            if (i2 != 31) {
                return i2;
            }
            int i3 = inputStream.read();
            int i4 = 0;
            while (i3 >= 0 && (i3 & 128) != 0) {
                i4 = ((i3 & SignalFilter.MAX_RSSI) | i4) << 7;
                i3 = inputStream.read();
            }
            if (i3 >= 0) {
                return (i3 & SignalFilter.MAX_RSSI) | i4;
            }
            throw new EOFException("EOF found inside tag value.");
        }

        protected ASN1Primitive buildObject(int i, int i2, int i3) throws IOException {
            return new SeosObjectInput(i, i2, super.buildObject(4, 4, i3));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ASN1Primitive readObject() throws IOException {
            int i = read();
            if (i <= 0) {
                if (i != 0) {
                    return null;
                }
                throw new IOException("unexpected end-of-contents marker");
            }
            int tagNumber = readTagNumber(this, i);
            int length = readLength();
            if (length >= 0) {
                return buildObject(i, tagNumber, length);
            }
            throw new IllegalStateException("indefinite length not supported");
        }
    }

    static class SeosObjectImpl extends SeosObjectBase {
        SeosObjectImpl(SeosTag seosTag, byte[] bArr) {
            super(seosTag, bArr);
        }
    }

    static class SeosObjectInput extends DEROctetString {
        private static final int HIGH_BIT_FILTER = 128;
        private static final int TAG_NUMBER_FILTER = 31;
        private int tag;
        private int tagNo;

        SeosObjectInput(int i, int i2, DEROctetString dEROctetString) {
            super(dEROctetString.getOctets());
            this.tag = i;
            this.tagNo = i2;
        }

        SeosTag seosTag() {
            int i = this.tag;
            if ((i & TAG_NUMBER_FILTER) == TAG_NUMBER_FILTER) {
                int i2 = this.tagNo;
                if ((i2 & HIGH_BIT_FILTER) != 0) {
                    throw new SeosException("Seos supports max two byte tags");
                }
                i = (i << 8) + i2;
            }
            return new SeosTag(i);
        }
    }

    public SeosInputStream(byte[] bArr, int i, int i2, DataObject.Verifier verifier) {
        this.inputStream = new SeosASN1InputStream(ArrayUtils.copy(bArr, i, i2));
        this.parsers = ParserFactory.registeredParsers(verifier);
    }

    public final void addCustomDataParser(Parsable parsable) {
        this.parsers.add(0, parsable);
    }

    public final int available() throws IOException {
        return this.inputStream.available();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.inputStream.close();
    }

    public final int read(byte[] bArr, int i, int i2) throws IOException {
        return this.inputStream.read(bArr, i, i2);
    }

    public final SeosObject readObject() throws IOException {
        return readObject(null);
    }

    public final SeosObject readRawObject() throws IOException {
        SeosObjectInput object = this.inputStream.readObject();
        if (object == null) {
            return null;
        }
        return new SeosObjectImpl(object.seosTag(), object.getOctets());
    }

    public final int read(byte[] bArr) throws IOException {
        return this.inputStream.read(bArr);
    }

    public final SeosObject readObject(SeosTag seosTag) throws IOException {
        SeosObjectInput object = this.inputStream.readObject();
        if (object == null) {
            return null;
        }
        byte[] octets = object.getOctets();
        SeosTag seosTag2 = object.seosTag();
        if (seosTag == null) {
            seosTag = seosTag2;
        }
        for (Parsable parsable : this.parsers) {
            if (parsable.canParse(seosTag, seosTag2, octets)) {
                return parsable.parse(seosTag, seosTag2, octets);
            }
        }
        return new SeosObjectImpl(seosTag2, octets);
    }

    public SeosInputStream(byte[] bArr, int i, DataObject.Verifier verifier) {
        this(bArr, i, bArr.length, verifier);
    }

    public SeosInputStream(byte[] bArr, int i) {
        this(bArr, i, DataObject.Verifier.Asn1InputStream);
    }

    public SeosInputStream(byte[] bArr, DataObject.Verifier verifier) {
        this(bArr, 0, verifier);
    }

    public SeosInputStream(byte[] bArr) {
        this(bArr, 0);
    }
}
