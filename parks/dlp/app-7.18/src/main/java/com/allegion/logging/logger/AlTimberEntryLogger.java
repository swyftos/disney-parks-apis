package com.allegion.logging.logger;

import com.allegion.logging.entry.AlLoggingLevel;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.entry.IAlExceptionEntry;
import com.allegion.logging.entry.IAlExceptionLogEntry;
import com.allegion.logging.entry.IAlLogEntry;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/allegion/logging/logger/AlTimberEntryLogger;", "", "()V", "write", "", "entry", "Lcom/allegion/logging/entry/IAlExceptionEntry;", "Lcom/allegion/logging/entry/IAlExceptionLogEntry;", "Lcom/allegion/logging/entry/IAlLogEntry;", "writeEntry", "Lcom/allegion/logging/entry/IAlEntry;", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlTimberEntryLogger {

    @NotNull
    public static final AlTimberEntryLogger INSTANCE = new AlTimberEntryLogger();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AlLoggingLevel.values().length];
            try {
                iArr[AlLoggingLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlLoggingLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlLoggingLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AlLoggingLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AlLoggingLevel.VERBOSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AlLoggingLevel.ASSERT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AlTimberEntryLogger() {
    }

    @JvmStatic
    public static final void writeEntry(@NotNull IAlEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (entry instanceof IAlLogEntry) {
            INSTANCE.write((IAlLogEntry) entry);
        } else if (entry instanceof IAlExceptionLogEntry) {
            INSTANCE.write((IAlExceptionLogEntry) entry);
        } else if (entry instanceof IAlExceptionEntry) {
            INSTANCE.write((IAlExceptionEntry) entry);
        }
    }

    private final void write(IAlLogEntry entry) {
        Timber.tag(entry.getCategory() + " " + entry.getAction());
        switch (WhenMappings.$EnumSwitchMapping$0[entry.getLevel().ordinal()]) {
            case 1:
                String message = entry.getMessage();
                Object[] args = entry.getArgs();
                Timber.d(message, Arrays.copyOf(args, args.length));
                break;
            case 2:
                String message2 = entry.getMessage();
                Object[] args2 = entry.getArgs();
                Timber.w(message2, Arrays.copyOf(args2, args2.length));
                break;
            case 3:
                String message3 = entry.getMessage();
                Object[] args3 = entry.getArgs();
                Timber.i(message3, Arrays.copyOf(args3, args3.length));
                break;
            case 4:
                String message4 = entry.getMessage();
                Object[] args4 = entry.getArgs();
                Timber.e(message4, Arrays.copyOf(args4, args4.length));
                break;
            case 5:
                String message5 = entry.getMessage();
                Object[] args5 = entry.getArgs();
                Timber.v(message5, Arrays.copyOf(args5, args5.length));
                break;
            case 6:
                String message6 = entry.getMessage();
                Object[] args6 = entry.getArgs();
                Timber.wtf(message6, Arrays.copyOf(args6, args6.length));
                break;
        }
    }

    private final void write(IAlExceptionEntry entry) {
        Timber.tag(entry.getCategory() + " " + entry.getAction());
        switch (WhenMappings.$EnumSwitchMapping$0[entry.getLevel().ordinal()]) {
            case 1:
                Timber.d(entry.getException());
                break;
            case 2:
                Timber.w(entry.getException());
                break;
            case 3:
                Timber.i(entry.getException());
                break;
            case 4:
                Timber.e(entry.getException());
                break;
            case 5:
                Timber.v(entry.getException());
                break;
            case 6:
                Timber.wtf(entry.getException());
                break;
        }
    }

    private final void write(IAlExceptionLogEntry entry) {
        Timber.tag(entry.getCategory() + " " + entry.getAction());
        switch (WhenMappings.$EnumSwitchMapping$0[entry.getLevel().ordinal()]) {
            case 1:
                Throwable exception = entry.getException();
                String message = entry.getMessage();
                Object[] args = entry.getArgs();
                Timber.d(exception, message, Arrays.copyOf(args, args.length));
                break;
            case 2:
                Throwable exception2 = entry.getException();
                String message2 = entry.getMessage();
                Object[] args2 = entry.getArgs();
                Timber.w(exception2, message2, Arrays.copyOf(args2, args2.length));
                break;
            case 3:
                Throwable exception3 = entry.getException();
                String message3 = entry.getMessage();
                Object[] args3 = entry.getArgs();
                Timber.i(exception3, message3, Arrays.copyOf(args3, args3.length));
                break;
            case 4:
                Throwable exception4 = entry.getException();
                String message4 = entry.getMessage();
                Object[] args4 = entry.getArgs();
                Timber.e(exception4, message4, Arrays.copyOf(args4, args4.length));
                break;
            case 5:
                Throwable exception5 = entry.getException();
                String message5 = entry.getMessage();
                Object[] args5 = entry.getArgs();
                Timber.v(exception5, message5, Arrays.copyOf(args5, args5.length));
                break;
            case 6:
                Throwable exception6 = entry.getException();
                String message6 = entry.getMessage();
                Object[] args6 = entry.getArgs();
                Timber.wtf(exception6, message6, Arrays.copyOf(args6, args6.length));
                break;
        }
    }
}
