package com.disney.wdpro.ma.support.couchbase_styles;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase_styles/MAFontNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "fontId", "", "<init>", "(Ljava/lang/String;)V", "ma-couchbase-styles_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAFontNotFoundException extends Exception {
    public MAFontNotFoundException(@Nullable String str) {
        super("Didn't find font with id " + str);
    }
}
