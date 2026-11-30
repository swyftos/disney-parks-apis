package com.assaabloy.mobilekeys.api.ble;

import java.lang.reflect.InvocationTargetException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.κκϐκϐϐϐ;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public abstract class RangeBasedOpeningTrigger extends OpeningTrigger {
    private static final Logger LOGGER = LoggerFactory.getLogger(RangeBasedOpeningTrigger.class);
    private final long gracePeriod;
    private final boolean gracePeriodAfterFailure;
    private long lastFinishedSession;
    private κκϐκϐϐϐ lastOpenedReader;
    private final OpeningType openingType;

    protected RangeBasedOpeningTrigger(long j, OpeningType openingType) {
        this(j, openingType, false);
    }

    protected RangeBasedOpeningTrigger(long j, OpeningType openingType, boolean z) {
        this.gracePeriod = j;
        this.openingType = openingType;
        this.gracePeriodAfterFailure = z;
    }

    private boolean bleSessionCompleted(OpeningStatus openingStatus) {
        return openingStatus == OpeningStatus.SUCCESS || openingStatus == OpeningStatus.READER_FAILURE || openingStatus == OpeningStatus.REJECTED;
    }

    private boolean isInGracePeriod() {
        return getSystemTime() - this.lastFinishedSession < this.gracePeriod;
    }

    long getSystemTime() throws Throwable {
        try {
            return ((Long) Class.forName(χχχχξχχ.ЏЏ040FЏ040F040F040F("\r\u001b\u0012!\u001f\u001a\u0016`#(c\n1,. )\u007f*.#,", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079855)), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317628), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079839)))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("Sm\r(\u0017]6%(=\u0019\r^ti", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079699)), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079689)), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317489)), new Class[0]).invoke(null, new Object[0])).longValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    protected abstract boolean isInRange(Reader reader);

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onNoReadersInRange() {
        this.lastOpenedReader = null;
        this.lastFinishedSession = 0L;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public OpeningTriggerAction onScanReceived(Reader reader) {
        if (reader == null || !reader.supportsOpeningType(this.openingType)) {
            return OpeningTriggerAction.noOpening();
        }
        if (!isInRange(reader)) {
            if (reader.equals(this.lastOpenedReader)) {
                this.lastOpenedReader = null;
                readerOutOfRange();
            }
            return super.onScanReceived(reader);
        }
        if (reader.equals(this.lastOpenedReader) && isInGracePeriod()) {
            return OpeningTriggerAction.noOpening();
        }
        this.lastOpenedReader = reader;
        this.lastFinishedSession = 0L;
        return OpeningTriggerAction.openReader(reader, this.openingType);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onSessionFinished(String str, OpeningStatus openingStatus, OpeningType openingType) {
        new Object[]{str, openingStatus, openingType};
        κκϐκϐϐϐ r0 = this.lastOpenedReader;
        boolean z = r0 != null && str.equals(r0.address()) && openingType == this.openingType;
        boolean zBleSessionCompleted = bleSessionCompleted(openingStatus);
        if (z) {
            if ((!this.gracePeriodAfterFailure || zBleSessionCompleted) && !zBleSessionCompleted) {
                return;
            }
            this.lastFinishedSession = getSystemTime();
        }
    }

    void readerOutOfRange() {
        this.lastFinishedSession = 0L;
    }
}
