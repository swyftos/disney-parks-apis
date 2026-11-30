package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class OpeningTriggerAction {
    private static final OpeningTriggerAction NO_OPENING_ACTION = new OpeningTriggerAction(OpeningAction.NONE, null, null);
    private final OpeningAction action;
    private final OpeningType openingType;
    private final Reader reader;

    public enum OpeningAction {
        OPEN,
        NONE
    }

    private OpeningTriggerAction(OpeningAction openingAction, Reader reader, OpeningType openingType) {
        this.action = openingAction;
        this.reader = reader;
        this.openingType = openingType;
    }

    public static OpeningTriggerAction noOpening() {
        return NO_OPENING_ACTION;
    }

    public static OpeningTriggerAction openReader(Reader reader, OpeningType openingType) {
        return new OpeningTriggerAction(OpeningAction.OPEN, reader, openingType);
    }

    public final OpeningAction action() {
        return this.action;
    }

    public final String getReaderAddress() {
        Reader reader = this.reader;
        return reader != null ? reader.address() : "";
    }

    public final OpeningType openingType() {
        return this.openingType;
    }

    public final Reader reader() {
        return this.reader;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Opening request, action: ");
        sb.append(this.action);
        sb.append(", reader: ");
        sb.append(this.reader);
        sb.append(", opening type: ");
        sb.append(this.openingType);
        return sb.toString();
    }
}
