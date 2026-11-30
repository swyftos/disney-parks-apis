package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.Template;
import java.io.IOException;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BlockHelper implements Helper<Object> {
    public static final Helper<Object> INSTANCE = new BlockHelper();
    public static final String NAME = "block";

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(Object obj, Options options) throws IOException {
        Validate.isTrue(obj instanceof String, "found '%s', expected 'partial's name'", new Object[]{obj});
        String str = (String) obj;
        Template templatePartial = options.partial(str);
        if (templatePartial == null) {
            try {
                templatePartial = options.handlebars.compile(str);
            } catch (IOException e) {
                Handlebars.debug(e.getMessage());
                templatePartial = options.fn;
            }
        }
        CharSequence charSequenceApply = options.apply(templatePartial);
        if (((Boolean) options.hash("delete-after-merge", Boolean.valueOf(options.handlebars.deletePartialAfterMerge()))).booleanValue()) {
            options.partial(str, null);
        }
        return charSequenceApply;
    }
}
