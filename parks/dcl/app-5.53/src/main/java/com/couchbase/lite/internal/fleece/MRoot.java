package com.couchbase.lite.internal.fleece;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MRoot extends MCollection {
    private final MValue content;

    public MRoot(MContext mContext, FLValue fLValue, boolean z) {
        super(mContext, z);
        this.content = new MValue(fLValue);
    }

    @Override // com.couchbase.lite.internal.fleece.Encodable
    public void encodeTo(FLEncoder fLEncoder) {
        this.content.encodeTo(fLEncoder);
    }

    @Override // com.couchbase.lite.internal.fleece.MCollection
    public boolean isMutated() {
        return this.content.isMutated();
    }

    public Object asNative() {
        return this.content.asNative(this);
    }
}
