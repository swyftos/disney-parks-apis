package com.disney.wdpro.eservices_ui.key.mobilekeys;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\nB\u0013\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ResultFormat;", "", "readerResultValue", "", "<init>", "(I)V", "getReaderResultValue", "()I", "fromInt", "id", "ResultDataFormat", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResultFormat {
    private final int readerResultValue;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ResultFormat$ResultDataFormat;", "", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultDataFormat {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int FORMAT_ERROR = -1;
        public static final int FORMAT_OK = 1;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ResultFormat$ResultDataFormat$Companion;", "", "<init>", "()V", "FORMAT_OK", "", "FORMAT_ERROR", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FORMAT_ERROR = -1;
            public static final int FORMAT_OK = 1;

            private Companion() {
            }
        }
    }

    public ResultFormat(int i) {
        this.readerResultValue = i;
    }

    @NotNull
    public final ResultFormat fromInt(int id) {
        return id == 1 ? new ResultFormat(1) : new ResultFormat(-1);
    }

    public final int getReaderResultValue() {
        return this.readerResultValue;
    }
}
