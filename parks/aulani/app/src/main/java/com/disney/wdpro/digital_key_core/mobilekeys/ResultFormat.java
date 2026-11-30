package com.disney.wdpro.digital_key_core.mobilekeys;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* JADX INFO: compiled from: ResultFormat.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ResultFormat;", "", "readerResultValue", "", "(I)V", "getReaderResultValue", "()I", "fromInt", "id", "ResultDataFormat", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ResultFormat {
    private final int readerResultValue;

    public ResultFormat(int i) {
        this.readerResultValue = i;
    }

    public final int getReaderResultValue() {
        return this.readerResultValue;
    }

    public final ResultFormat fromInt(int id) {
        if (id == 1) {
            return new ResultFormat(1);
        }
        return new ResultFormat(-1);
    }

    /* JADX INFO: compiled from: ResultFormat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ResultFormat$ResultDataFormat;", "", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultDataFormat {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int FORMAT_ERROR = -1;
        public static final int FORMAT_OK = 1;

        /* JADX INFO: compiled from: ResultFormat.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ResultFormat$ResultDataFormat$Companion;", "", "()V", "FORMAT_ERROR", "", "FORMAT_OK", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FORMAT_ERROR = -1;
            public static final int FORMAT_OK = 1;

            private Companion() {
            }
        }
    }
}
