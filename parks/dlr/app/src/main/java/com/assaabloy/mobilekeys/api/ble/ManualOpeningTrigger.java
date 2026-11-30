package com.assaabloy.mobilekeys.api.ble;

import com.assaabloy.mobilekeys.api.ble.b.j;
import com.assaabloy.mobilekeys.api.ble.b.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class ManualOpeningTrigger extends OpeningTrigger {
    public ReaderConnectionListener connectionListener() {
        BleScanner bleScanner = getBleScanner();
        if (bleScanner == null || !isCreated()) {
            throw new IllegalStateException("Trying to open reader when not scanning, please verify that scanning is created");
        }
        return bleScanner.getReaderConnectionListener();
    }

    public Reader getClosestReader() {
        List<Reader> listListReaders = listReaders();
        if (listListReaders.isEmpty()) {
            return null;
        }
        return listListReaders.get(0);
    }

    @Deprecated(since = "7.4.7")
    public Reader getClosestReaderByOpeningType(OpeningType openingType) {
        for (Reader reader : listReaders()) {
            if (reader.supportsOpeningType(openingType) && reader.isInRange(openingType)) {
                return reader;
            }
        }
        return null;
    }

    public Reader getClosestReaderBySupportedOpeningType(OpeningType openingType) {
        for (Reader reader : listReaders()) {
            if (reader.readerSupportsOpeningType(openingType) && reader.isInRange(openingType)) {
                return reader;
            }
        }
        return null;
    }

    public List<Reader> listReaders() {
        BleScanner bleScanner = getBleScanner();
        return bleScanner != null ? bleScanner.listReaders() : Collections.EMPTY_LIST;
    }

    public void openReader(Reader reader, OpeningType openingType) {
        final BleScanner bleScanner = getBleScanner();
        if (bleScanner == null || !isStarted()) {
            throw new IllegalStateException("Trying to open reader when not scanning, please verify that scanning has started");
        }
        if (r.a(null, this, openingType, reader, new j() { // from class: com.assaabloy.mobilekeys.api.ble.a
            @Override // com.assaabloy.mobilekeys.api.ble.b.j
            public final void run(Reader reader2, OpeningType openingType2, boolean z) {
                bleScanner.openNetwork(reader2, openingType2, z);
            }
        }, null)) {
            bleScanner.open(reader, openingType);
        }
    }

    public void openReaderBySupportedOpeningType(Reader reader, OpeningType openingType) {
        if (!reader.readerSupportsOpeningType(openingType)) {
            connectionListener().onReaderConnectionFailed(reader, openingType, OpeningStatus.OPENING_TYPE_NOT_SUPPORTED);
        } else if (reader.isInRange(openingType)) {
            openReader(reader, openingType);
        } else {
            connectionListener().onReaderConnectionFailed(reader, openingType, OpeningStatus.OUT_OF_RANGE);
        }
    }
}
