package com.go.disney.disneycruise.chat;

/* JADX INFO: loaded from: classes5.dex */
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
