package com.assaabloy.mobilekeys.api.ble;

import android.os.SystemClock;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class RangeBasedOpeningTrigger extends OpeningTrigger {
    private static final Log4KeysLogger LOGGER;
    private final long gracePeriod;
    private final boolean gracePeriodAfterFailure;
    private long lastFinishedSession;
    private com.assaabloy.mobilekeys.api.ble.b.c.d.b lastOpenedReader;
    private final OpeningType openingType;

    static {
        Intrinsics.checkNotNullParameter(RangeBasedOpeningTrigger.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {RangeBasedOpeningTrigger.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - ExpandableListView.getPackedPositionType(0L), 42 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    protected RangeBasedOpeningTrigger(long j, OpeningType openingType) {
        this(j, openingType, false);
    }

    private boolean bleSessionCompleted(OpeningStatus openingStatus) {
        return openingStatus == OpeningStatus.SUCCESS || openingStatus == OpeningStatus.READER_FAILURE || openingStatus == OpeningStatus.REJECTED;
    }

    private boolean isInGracePeriod() {
        return getSystemTime() - this.lastFinishedSession < this.gracePeriod;
    }

    long getSystemTime() {
        return SystemClock.elapsedRealtime();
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
        LOGGER.debug("PeripheralDevice {} session finished with onClose reason: {}, openingType: {}", str, openingStatus, openingType);
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = this.lastOpenedReader;
        boolean z = bVar != null && str.equals(bVar.address()) && openingType == this.openingType;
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

    protected RangeBasedOpeningTrigger(long j, OpeningType openingType, boolean z) {
        this.gracePeriod = j;
        this.openingType = openingType;
        this.gracePeriodAfterFailure = z;
    }
}
