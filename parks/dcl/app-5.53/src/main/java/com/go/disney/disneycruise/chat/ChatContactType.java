package com.go.disney.disneycruise.chat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public enum ChatContactType {
    GUEST("guest"),
    SYSTEM("system"),
    HELP_DESK("help_desk");

    private final String type;

    ChatContactType(final String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}
