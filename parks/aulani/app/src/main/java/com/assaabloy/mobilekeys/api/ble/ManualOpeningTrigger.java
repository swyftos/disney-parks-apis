package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.internal.DoNotOpenNetworkAction;
import com.assaabloy.mobilekeys.api.ble.internal.DoOpenNetworkAction;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import νεββρλνλοϕγώγθθ.κκκκκϐϐ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    @Deprecated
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
        return bleScanner != null ? bleScanner.listReaders() : Collections.emptyList();
    }

    public void openReader(Reader reader, OpeningType openingType) {
        final BleScanner bleScanner = getBleScanner();
        if (bleScanner == null || !isStarted()) {
            throw new IllegalStateException("Trying to open reader when not scanning, please verify that scanning has started");
        }
        Objects.requireNonNull(bleScanner);
        if (κκκκκϐϐ.ННН041DН041D041D((Context) null, this, openingType, reader, new DoOpenNetworkAction() { // from class: com.assaabloy.mobilekeys.api.ble.ManualOpeningTrigger$$ExternalSyntheticLambda0
            @Override // com.assaabloy.mobilekeys.api.ble.internal.DoOpenNetworkAction
            public final void run(Reader reader2, OpeningType openingType2, boolean z) {
                bleScanner.openNetwork(reader2, openingType2, z);
            }
        }, (DoNotOpenNetworkAction) null)) {
            bleScanner.open(reader, openingType);
        }
    }

    public void openReaderBySupportedOpeningType(Reader reader, OpeningType openingType) {
        ReaderConnectionListener readerConnectionListenerConnectionListener;
        OpeningStatus openingStatus;
        if (!reader.readerSupportsOpeningType(openingType)) {
            readerConnectionListenerConnectionListener = connectionListener();
            openingStatus = OpeningStatus.OPENING_TYPE_NOT_SUPPORTED;
        } else if (reader.isInRange(openingType)) {
            openReader(reader, openingType);
            return;
        } else {
            readerConnectionListenerConnectionListener = connectionListener();
            openingStatus = OpeningStatus.OUT_OF_RANGE;
        }
        readerConnectionListenerConnectionListener.onReaderConnectionFailed(reader, openingType, openingStatus);
    }
}
