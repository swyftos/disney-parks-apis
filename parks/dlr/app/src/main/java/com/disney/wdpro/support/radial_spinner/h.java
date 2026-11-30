package com.disney.wdpro.support.radial_spinner;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/radial_spinner/h;", "", "", "sizeDp", "textSizeSp", "<init>", "(Ljava/lang/String;III)V", "I", "getSizeDp", "()I", "getTextSizeSp", "SMALL", "MEDIUM", "LARGE", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum h {
    SMALL(32, 12),
    MEDIUM(44, 14),
    LARGE(56, 16);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int sizeDp;
    private final int textSizeSp;

    h(int i, int i2) {
        this.sizeDp = i;
        this.textSizeSp = i2;
    }

    @NotNull
    public static EnumEntries<h> getEntries() {
        return $ENTRIES;
    }

    public final int getSizeDp() {
        return this.sizeDp;
    }

    public final int getTextSizeSp() {
        return this.textSizeSp;
    }
}
