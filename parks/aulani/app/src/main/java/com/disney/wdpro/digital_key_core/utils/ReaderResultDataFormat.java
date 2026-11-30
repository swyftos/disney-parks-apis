package com.disney.wdpro.digital_key_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReaderResultDataFormat.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/ReaderResultDataFormat;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "Standard", "Unknown", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum ReaderResultDataFormat {
    Standard(1),
    Unknown(-1);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    @JvmStatic
    public static final ReaderResultDataFormat fromInt(int i) {
        return INSTANCE.fromInt(i);
    }

    ReaderResultDataFormat(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: ReaderResultDataFormat.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/ReaderResultDataFormat$Companion;", "", "()V", "fromInt", "Lcom/disney/wdpro/digital_key_core/utils/ReaderResultDataFormat;", "id", "", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        @JvmStatic
        public final ReaderResultDataFormat fromInt(int id) {
            for (ReaderResultDataFormat readerResultDataFormat : ReaderResultDataFormat.values()) {
                if (readerResultDataFormat.getValue() == id) {
                    if (readerResultDataFormat == null) {
                        return ReaderResultDataFormat.Unknown;
                    }
                    return readerResultDataFormat;
                }
            }
            readerResultDataFormat = null;
            if (readerResultDataFormat == null) {
                return ReaderResultDataFormat.Unknown;
            }
            return readerResultDataFormat;
        }
    }
}
