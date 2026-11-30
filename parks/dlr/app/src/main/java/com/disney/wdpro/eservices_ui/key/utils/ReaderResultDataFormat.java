package com.disney.wdpro.eservices_ui.key.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/ReaderResultDataFormat;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "Standard", "Unknown", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ReaderResultDataFormat {
    Standard(1),
    Unknown(-1);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/ReaderResultDataFormat$Companion;", "", "<init>", "()V", "fromInt", "Lcom/disney/wdpro/eservices_ui/key/utils/ReaderResultDataFormat;", "id", "", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ReaderResultDataFormat fromInt(int id) {
            ReaderResultDataFormat readerResultDataFormat = ReaderResultDataFormat.Unknown;
            for (ReaderResultDataFormat readerResultDataFormat2 : ReaderResultDataFormat.values()) {
                if (readerResultDataFormat2.value == id) {
                    return readerResultDataFormat2;
                }
            }
            return readerResultDataFormat;
        }

        private Companion() {
        }
    }

    ReaderResultDataFormat(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<ReaderResultDataFormat> getEntries() {
        return $ENTRIES;
    }
}
