package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CommandResult<T> {
    private T responseData;
    private String resultHex;
    private final Status status;
    private final StatusWord statusWord;

    public enum Status {
        SUCCESS,
        FAILED
    }

    public CommandResult(StatusWord statusWord) {
        this(statusWord, null);
    }

    public CommandResult(StatusWord statusWord, T t) {
        this.statusWord = statusWord;
        this.status = statusFromStatusWord(statusWord);
        this.responseData = t;
    }

    public CommandResult(StatusWord statusWord, T t, String str) {
        this(statusWord, t);
        this.resultHex = str;
    }

    private static Status statusFromStatusWord(StatusWord statusWord) {
        return StatusWord.NO_ERROR.equals(statusWord) ? Status.SUCCESS : Status.FAILED;
    }

    public boolean hasResponseData() {
        return this.responseData != null;
    }

    public T responseData() {
        return this.responseData;
    }

    public Status status() {
        return this.status;
    }

    public StatusWord statusWord() {
        return this.statusWord;
    }

    public String toHex() {
        return this.resultHex;
    }
}
