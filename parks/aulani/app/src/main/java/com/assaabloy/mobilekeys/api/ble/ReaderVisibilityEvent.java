package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ReaderVisibilityEvent {
    private final ReaderVisibilityEventType eventType;
    private final Reader reader;

    enum ReaderVisibilityEventType {
        READER_APPEARED,
        READER_UPDATED,
        READER_DISAPPEARED
    }

    ReaderVisibilityEvent(ReaderVisibilityEventType readerVisibilityEventType, Reader reader) {
        this.eventType = readerVisibilityEventType;
        this.reader = reader;
    }

    public static ReaderVisibilityEvent readerAppeared(Reader reader) {
        return new ReaderVisibilityEvent(ReaderVisibilityEventType.READER_APPEARED, reader);
    }

    public static ReaderVisibilityEvent readerDisappeared(Reader reader) {
        return new ReaderVisibilityEvent(ReaderVisibilityEventType.READER_DISAPPEARED, reader);
    }

    public static ReaderVisibilityEvent readerUpdated(Reader reader) {
        return new ReaderVisibilityEvent(ReaderVisibilityEventType.READER_UPDATED, reader);
    }

    ReaderVisibilityEventType getEventType() {
        return this.eventType;
    }

    Reader getReader() {
        return this.reader;
    }
}
