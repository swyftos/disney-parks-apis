package com.twilio.util;

import com.inmobile.MMEConstants;
import com.twilio.voice.EventKeys;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoggingLevel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/twilio/util/LoggingLevel;", "Ljava/util/logging/Level;", "name", "", EventKeys.VALUE_KEY, "", "(Ljava/lang/String;I)V", "DEBUG", MMEConstants.ERROR, "INFO", "VERBOSE", "WARN", "Lcom/twilio/util/LoggingLevel$DEBUG;", "Lcom/twilio/util/LoggingLevel$ERROR;", "Lcom/twilio/util/LoggingLevel$INFO;", "Lcom/twilio/util/LoggingLevel$VERBOSE;", "Lcom/twilio/util/LoggingLevel$WARN;", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class LoggingLevel extends Level {
    public /* synthetic */ LoggingLevel(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    /* JADX INFO: compiled from: LoggingLevel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/twilio/util/LoggingLevel$VERBOSE;", "Lcom/twilio/util/LoggingLevel;", "()V", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class VERBOSE extends LoggingLevel {
        public static final VERBOSE INSTANCE = new VERBOSE();

        private VERBOSE() {
            super("VERBOSE", Level.INFO.intValue(), null);
        }
    }

    private LoggingLevel(String str, int i) {
        super(str, i);
    }

    /* JADX INFO: compiled from: LoggingLevel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/twilio/util/LoggingLevel$DEBUG;", "Lcom/twilio/util/LoggingLevel;", "()V", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DEBUG extends LoggingLevel {
        public static final DEBUG INSTANCE = new DEBUG();

        private DEBUG() {
            super("DEBUG", Level.INFO.intValue(), null);
        }
    }

    /* JADX INFO: compiled from: LoggingLevel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/twilio/util/LoggingLevel$INFO;", "Lcom/twilio/util/LoggingLevel;", "()V", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class INFO extends LoggingLevel {
        public static final INFO INSTANCE = new INFO();

        private INFO() {
            super("INFO", Level.INFO.intValue(), null);
        }
    }

    /* JADX INFO: compiled from: LoggingLevel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/twilio/util/LoggingLevel$WARN;", "Lcom/twilio/util/LoggingLevel;", "()V", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class WARN extends LoggingLevel {
        public static final WARN INSTANCE = new WARN();

        private WARN() {
            super("WARN", Level.WARNING.intValue(), null);
        }
    }

    /* JADX INFO: compiled from: LoggingLevel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/twilio/util/LoggingLevel$ERROR;", "Lcom/twilio/util/LoggingLevel;", "()V", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ERROR extends LoggingLevel {
        public static final ERROR INSTANCE = new ERROR();

        private ERROR() {
            super(MMEConstants.ERROR, Level.SEVERE.intValue(), null);
        }
    }
}
