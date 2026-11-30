package com.looksery.sdk;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface Logger {

    public enum LogLevel {
        ERROR,
        WARNING,
        INFO,
        DEBUG,
        USER
    }

    void printMessage(LogLevel logLevel, String str);
}
