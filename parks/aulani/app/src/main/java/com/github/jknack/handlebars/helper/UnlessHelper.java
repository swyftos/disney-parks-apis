package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class UnlessHelper implements Helper<Object> {
    public static final Helper<Object> INSTANCE = new UnlessHelper();
    public static final String NAME = "unless";

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(Object obj, Options options) throws IOException {
        if (options.isFalsy(obj)) {
            return options.fn();
        }
        return options.inverse();
    }
}
