package com.assaabloy.seos.access.domain;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OtpCounter implements SeosObject {
    public static final SeosTag OTP_COUNTER_NESTED_TAG = new SeosTag(128);
    private final long counter;

    static class Parser implements Parsable<OtpCounter> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(Otp.OTP_TAG) && seosTag2.equals(OtpCounter.OTP_COUNTER_NESTED_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public OtpCounter parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new OtpCounter(bArr);
        }
    }

    OtpCounter(byte[] bArr) {
        this.counter = ByteBuffer.wrap(bArr).getLong();
    }

    public long counter() {
        return this.counter;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() {
        return ByteBuffer.allocate(8).putLong(this.counter).array();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public SeosTag seosTag() {
        return OTP_COUNTER_NESTED_TAG;
    }
}
