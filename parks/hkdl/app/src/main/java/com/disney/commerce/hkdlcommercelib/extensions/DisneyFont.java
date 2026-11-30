package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/extensions/DisneyFont;", C4Constants.LogDomain.DEFAULT, "fontID", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;II)V", "getFontID", "()I", "Heavy", "Roman", "Black", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum DisneyFont {
    Heavy(R.font.inspiretwdc_heavy),
    Roman(R.font.inspiretwdc_roman),
    Black(R.font.inspiretwdc_black);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int fontID;

    DisneyFont(int i) {
        this.fontID = i;
    }

    public static EnumEntries<DisneyFont> getEntries() {
        return $ENTRIES;
    }

    public final int getFontID() {
        return this.fontID;
    }
}
