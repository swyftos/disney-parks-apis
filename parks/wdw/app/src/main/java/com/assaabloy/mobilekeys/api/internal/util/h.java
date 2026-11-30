package com.assaabloy.mobilekeys.api.internal.util;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h {
    @NotNull
    public static final String d(@NotNull Throwable th2) {
        Intrinsics.checkNotNullParameter(th2, ResidentOffersDataFactory.EMPTY_STRING);
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, ResidentOffersDataFactory.EMPTY_STRING);
        return string;
    }
}
