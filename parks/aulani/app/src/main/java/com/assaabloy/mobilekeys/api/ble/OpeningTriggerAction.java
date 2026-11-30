package com.assaabloy.mobilekeys.api.ble;

import com.android.tools.r8.GeneratedOutlineSupport;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    public OpeningAction action() {
        return this.action;
    }

    public String getReaderAddress() {
        Reader reader = this.reader;
        return reader != null ? reader.address() : "";
    }

    public OpeningType openingType() {
        return this.openingType;
    }

    public Reader reader() {
        return this.reader;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Opening request, action: ").append(this.action).append(", reader: ").append(this.reader).append(", opening type: ").append(this.openingType).toString();
    }
}
