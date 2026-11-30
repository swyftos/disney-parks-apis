package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.bouncycastle.asn1.ASN1InputStream;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class EndpointParameters extends SeosObjectBase {
    private static final int BYTES_IN_INTEGER = 4;
    private static final int DEBUG_FIELD_LENGTH = 2;
    public static final SeosTag ENDPOINT_PARAM_TAG = new SeosTag(65348);
    private static final int EXTENDED_DEBUG_FIELD_LENGTH = 4;
    private static final int HALF_BYTE_IN_BITS = 4;
    private static final byte PERSONALIZED = -127;
    private static final int VERSION_BUILD_NUMBER_FILTER = 127;
    private static final int VERSION_MINOR_FILTER = 15;
    private static final int VERSION_SNAPSHOT_FILTER = 128;
    private Integer allocatedFileSystemSize;
    private Integer currentTopOfFileSystem;
    private String fileSystemAppletVersion;
    private String javaCardVersion;
    private String optionFlags;
    private Integer remainingEpromSize;
    private Integer remainingTransientObjectSpace;
    private String seosAppletVersion;
    private Integer snmpBufferSize;
    private byte[] snmpEngineId;
    private byte[] snmpUserName;
    private boolean snmpUserStatus;
    private String toolsAppletVersion;

    private static class InsufficientDataException extends RuntimeException {
        private InsufficientDataException() {
        }
    }

    static class Parser implements Parsable<EndpointParameters> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(EndpointParameters.ENDPOINT_PARAM_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public EndpointParameters parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new EndpointParameters(bArr);
        }
    }

    EndpointParameters(byte[] bArr) throws Throwable {
        super(ENDPOINT_PARAM_TAG, bArr);
        ASN1InputStream aSN1InputStream = null;
        try {
            try {
                try {
                    ASN1InputStream aSN1InputStream2 = new ASN1InputStream(bArr);
                    try {
                        this.snmpEngineId = aSN1InputStream2.readObject().getOctets();
                        this.snmpUserName = aSN1InputStream2.readObject().getOctets();
                        this.snmpUserStatus = aSN1InputStream2.readObject().getOctets()[0] == -127;
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(aSN1InputStream2.readObject().getOctets());
                        this.toolsAppletVersion = extractVersionInfo(nextDebugDataPart(byteArrayInputStream, 2));
                        this.fileSystemAppletVersion = extractVersionInfo(nextDebugDataPart(byteArrayInputStream, 2));
                        this.seosAppletVersion = extractVersionInfo(nextDebugDataPart(byteArrayInputStream, 2));
                        byte[] bArrNextDebugDataPart = nextDebugDataPart(byteArrayInputStream, 2);
                        this.javaCardVersion = ((int) bArrNextDebugDataPart[0]) + "." + ((int) bArrNextDebugDataPart[1]);
                        this.optionFlags = Integer.toBinaryString(toInt(nextDebugDataPart(byteArrayInputStream, 4)));
                        this.allocatedFileSystemSize = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.currentTopOfFileSystem = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.snmpBufferSize = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.remainingEpromSize = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.remainingTransientObjectSpace = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        aSN1InputStream2.close();
                    } catch (InsufficientDataException unused) {
                        aSN1InputStream = aSN1InputStream2;
                        if (aSN1InputStream != null) {
                            aSN1InputStream.close();
                        }
                    } catch (IOException e) {
                        e = e;
                        throw new SeosException("Failed to read endpoint parameters from stream, data: " + HexUtils.toHex(bArr), e);
                    } catch (Throwable th) {
                        th = th;
                        aSN1InputStream = aSN1InputStream2;
                        if (aSN1InputStream != null) {
                            try {
                                aSN1InputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (InsufficientDataException unused4) {
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String extractVersionInfo(byte[] bArr) {
        byte b = bArr[0];
        int i = b >>> 4;
        int i2 = b & 15;
        byte b2 = bArr[1];
        return i + "." + i2 + "." + (b2 & 127) + ((b2 & 128) != 0 ? "-SNAPSHOT" : "");
    }

    private byte[] nextDebugDataPart(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        if (inputStream.read(bArr) >= i) {
            return bArr;
        }
        throw new InsufficientDataException();
    }

    static int toInt(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 4 - bArr.length, bArr.length);
        return ByteBuffer.wrap(bArr2).getInt();
    }

    public Integer allocatedFileSystemSize() {
        return this.allocatedFileSystemSize;
    }

    public Integer currentTopOfFileSystem() {
        return this.currentTopOfFileSystem;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String fileSystemAppletVersion() {
        return this.fileSystemAppletVersion;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public String javaCardVersion() {
        return this.javaCardVersion;
    }

    public String optionFlags() {
        return this.optionFlags;
    }

    public Integer remainingEpromSize() {
        return this.remainingEpromSize;
    }

    public Integer remainingTransientObjectSpace() {
        return this.remainingTransientObjectSpace;
    }

    public String seosAppletVersion() {
        return this.seosAppletVersion;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    public Integer snmpBufferSize() {
        return this.snmpBufferSize;
    }

    public byte[] snmpEngineId() {
        return ArrayUtils.copy(this.snmpEngineId);
    }

    public boolean snmpUserActive() {
        return this.snmpUserStatus;
    }

    public byte[] snmpUserName() {
        return ArrayUtils.copy(this.snmpUserName);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public String toolsAppletVersion() {
        return this.toolsAppletVersion;
    }
}
