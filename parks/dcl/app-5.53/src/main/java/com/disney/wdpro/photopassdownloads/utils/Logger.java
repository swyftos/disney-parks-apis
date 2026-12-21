package com.disney.wdpro.photopassdownloads.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "", "", "message", "Lcom/disney/wdpro/photopassdownloads/utils/LogLevel;", "level", "", "log", "(Ljava/lang/String;Lcom/disney/wdpro/photopassdownloads/utils/LogLevel;)V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Logger {
    void log(String message, LogLevel level);

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void log$default(Logger logger, String str, LogLevel logLevel, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i & 2) != 0) {
                logLevel = LogLevel.INFO;
            }
            logger.log(str, logLevel);
        }
    }
}
