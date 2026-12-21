package com.neovisionaries.ws.client;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class CounterPayloadGenerator implements PayloadGenerator {
    private long mCount;

    CounterPayloadGenerator() {
    }

    @Override // com.neovisionaries.ws.client.PayloadGenerator
    public byte[] generate() {
        return Misc.getBytesUTF8(String.valueOf(increment()));
    }

    private long increment() {
        long jMax = Math.max(this.mCount + 1, 1L);
        this.mCount = jMax;
        return jMax;
    }
}
