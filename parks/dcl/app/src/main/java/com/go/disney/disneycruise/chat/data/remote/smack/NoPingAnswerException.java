package com.go.disney.disneycruise.chat.data.remote.smack;

/* JADX INFO: loaded from: classes5.dex */
public final class NoPingAnswerException extends Exception {
    public NoPingAnswerException() {
        super("user authenticated but closing connection due server didn't answer the ping.");
    }
}
