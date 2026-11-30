package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import java.io.IOException;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PartialHelper implements Helper<Object> {
    public static final Helper<Object> INSTANCE = new PartialHelper();
    public static final String NAME = "partial";

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(Object obj, Options options) throws IOException {
        Validate.isTrue(obj instanceof String, "found '%s', expected 'partial's name'", new Object[]{obj});
        options.partial((String) obj, options.fn);
        return null;
    }
}
