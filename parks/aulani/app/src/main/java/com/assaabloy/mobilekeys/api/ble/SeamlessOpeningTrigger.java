package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeamlessOpeningTrigger extends RangeBasedOpeningTrigger {
    private static final int TIMEOUT = 10000;

    public SeamlessOpeningTrigger() {
        super(10000L, OpeningType.SEAMLESS, true);
    }

    private boolean isInProximityRange(Reader reader) {
        return reader.supportsOpeningType(OpeningType.PROXIMITY) && reader.isInProximityRange();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.RangeBasedOpeningTrigger
    protected boolean isInRange(Reader reader) {
        return !isInProximityRange(reader) && reader.isInSeamlessRange();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.RangeBasedOpeningTrigger
    void readerOutOfRange() {
    }
}
