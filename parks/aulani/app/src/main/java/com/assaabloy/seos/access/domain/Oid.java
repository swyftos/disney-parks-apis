package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Oid extends WritableSeosObjectBase {
    private static final int MAX_OID_DATA_SIZE = 30;
    private final State state;
    private final Type type;
    static final SeosTag ENABLED_OID_TAG = new SeosTag(6);
    static final SeosTag RELATIVEOID_TAG = new SeosTag(13);
    static final SeosTag DISABLED_OID_TAG = new SeosTag(214);
    static final SeosTag ENABLED_ONE_TIME_OID_TAG = new SeosTag(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION);

    static class Parser implements Parsable<Oid> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(Oid.DISABLED_OID_TAG) || seosTag.equals(Oid.ENABLED_OID_TAG) || seosTag.equals(Oid.ENABLED_ONE_TIME_OID_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public Oid parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            if (seosTag.equals(Oid.ENABLED_OID_TAG)) {
                return new Oid(bArr);
            }
            if (seosTag.equals(Oid.DISABLED_OID_TAG)) {
                return new Oid(Type.FULL, bArr, State.DISABLED);
            }
            if (seosTag.equals(Oid.ENABLED_ONE_TIME_OID_TAG)) {
                return new Oid(Type.FULL, bArr, State.ENABLED_ONE_USE);
            }
            throw new IllegalStateException(GeneratedOutlineSupport.outline1("Oid.Parser can't handle tag: ").append(seosTag.toHexString()).toString());
        }
    }

    public enum State {
        ENABLED,
        ENABLED_ONE_USE,
        DISABLED
    }

    public enum Type {
        FULL(Oid.ENABLED_OID_TAG),
        RELATIVE(Oid.RELATIVEOID_TAG);

        private final SeosTag seosTag;

        Type(SeosTag seosTag) {
            this.seosTag = seosTag;
        }

        SeosTag seosTag() {
            return this.seosTag;
        }
    }

    public Oid(Type type, byte[] bArr) {
        this(type, bArr, State.ENABLED);
    }

    Oid(Type type, byte[] bArr, State state) {
        super(type.seosTag(), bArr, true, AmrObjectPriority.OID_PRIORITY);
        this.type = type;
        this.state = state;
    }

    public Oid(byte[] bArr) {
        this(Type.FULL, bArr);
        DataValidator.length(bArr, 0, 30, "derEncodedValue");
    }

    public static Oid copyOf(Oid oid) {
        return new Oid(oid.type, Arrays.copyOf(oid.seosData(), oid.seosData().length));
    }

    public static Oid fromDotNotation(String str) {
        try {
            return (Oid) new SeosInputStream(new ASN1ObjectIdentifier(str).getEncoded("DER")).readObject();
        } catch (IOException e) {
            throw new SeosException("Failed to parse OID dot notation", e);
        }
    }

    public boolean active() {
        State state = this.state;
        return state == State.ENABLED || state == State.ENABLED_ONE_USE;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    public String dataAsHex() {
        return HexUtils.toHex(seosData());
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public State oidState() {
        return this.state;
    }

    public Type oidType() {
        return this.type;
    }

    public boolean relative() {
        return seosTag().tag() == RELATIVEOID_TAG.tag();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    public String toDotNotation() {
        return ASN1ObjectIdentifier.getInstance(tlvEncode()).getId();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public String toString() {
        return GeneratedOutlineSupport.outline1("Oid{type=").append(this.type).append(", state=").append(this.state).append(", value=").append(HexUtils.toHex(seosData())).append('}').toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }
}
