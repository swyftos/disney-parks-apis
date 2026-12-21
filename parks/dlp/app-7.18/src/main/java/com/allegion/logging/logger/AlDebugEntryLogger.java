package com.allegion.logging.logger;

import com.allegion.logging.entry.AlLoggingLevel;
import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.entry.IAlExceptionEntry;
import com.allegion.logging.entry.IAlExceptionLogEntry;
import com.allegion.logging.entry.IAlLogEntry;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/allegion/logging/logger/AlDebugEntryLogger;", "", "()V", "write", "", "entry", "Lcom/allegion/logging/entry/IAlExceptionEntry;", "Lcom/allegion/logging/entry/IAlExceptionLogEntry;", "Lcom/allegion/logging/entry/IAlLogEntry;", "writeEntry", "Lcom/allegion/logging/entry/IAlEntry;", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlDebugEntryLogger {

    @NotNull
    public static final AlDebugEntryLogger INSTANCE = new AlDebugEntryLogger();

    private AlDebugEntryLogger() {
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
        String str = entry.getLevel() + "/" + entry.getCategory() + "/" + entry.getAction() + ": " + entry.getMessage();
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] args = entry.getArgs();
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            System.out.println((Object) str2);
        } catch (MissingFormatArgumentException e) {
            System.out.println((Object) ("`" + str + "` is missing arguments!! " + e.getMessage()));
        }
    }

    private final void write(IAlExceptionEntry entry) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        Throwable exception = entry.getException();
        if (exception != null) {
            exception.printStackTrace(printWriter);
        }
        AlLoggingLevel level = entry.getLevel();
        String category = entry.getCategory();
        String action = entry.getAction();
        Throwable exception2 = entry.getException();
        System.out.println((Object) (level + "/" + category + "/" + action + ": " + (exception2 != null ? exception2.getMessage() : null) + "\n" + stringWriter));
    }

    private final void write(IAlExceptionLogEntry entry) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        Throwable exception = entry.getException();
        if (exception != null) {
            exception.printStackTrace(printWriter);
        }
        String str = entry.getLevel() + "/" + entry.getCategory() + "/" + entry.getAction() + ": " + entry.getMessage() + "\n" + stringWriter;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] args = entry.getArgs();
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            System.out.println((Object) str2);
        } catch (MissingFormatArgumentException e) {
            System.out.println((Object) ("`" + str + "` is missing arguments!! " + e.getMessage()));
        }
    }
}
