package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.Template;
import java.io.IOException;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class EmbeddedHelper implements Helper<String> {
    public static final Helper<String> INSTANCE = new EmbeddedHelper();
    public static final String NAME = "embedded";

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(String str, Options options) throws IOException {
        Validate.notEmpty(str, "found '%s', expected 'partial's name'", new Object[]{str});
        String str2 = (String) options.param(0, (str + options.handlebars.getLoader().getSuffix()).replace('/', '-').replace('.', '-'));
        Template templateCompile = options.handlebars.compile(str);
        StringBuilder sb = new StringBuilder();
        sb.append("<script id=\"").append(str2).append("\" type=\"text/x-handlebars\">\n");
        sb.append(templateCompile.text()).append("\n</script>");
        return new Handlebars.SafeString(sb);
    }
}
