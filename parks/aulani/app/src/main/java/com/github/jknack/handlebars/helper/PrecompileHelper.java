package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.io.TemplateLoader;
import java.io.IOException;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class PrecompileHelper implements Helper<String> {
    public static final Helper<String> INSTANCE = new PrecompileHelper();
    public static final String NAME = "precompile";

    private enum JsWrapper {
        ANONYMOUS { // from class: com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper.1
            @Override // com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper
            public void header(String str, StringBuilder sb) {
                sb.append("(function() {");
            }

            @Override // com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper
            public void tail(StringBuilder sb) {
                sb.append("})();");
            }
        },
        AMD { // from class: com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper.2
            @Override // com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper
            public void header(String str, StringBuilder sb) {
                sb.append("define('").append(str).append("', ['handlebars'], function(Handlebars) {");
            }

            @Override // com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper
            public void tail(StringBuilder sb) {
                sb.append("  return template;\n");
                sb.append("});");
            }
        },
        NONE { // from class: com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper.3
            @Override // com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper
            public void header(String str, StringBuilder sb) {
            }

            @Override // com.github.jknack.handlebars.helper.PrecompileHelper.JsWrapper
            public void tail(StringBuilder sb) {
            }
        };

        public abstract void header(String str, StringBuilder sb);

        public abstract void tail(StringBuilder sb);

        public void registerTemplate(StringBuilder sb, String str, String str2) {
            sb.append("\n  var template = Handlebars.template(").append(str2).append(");\n");
            String[] strArr = {"templates", "partials"};
            for (int i = 0; i < 2; i++) {
                String str3 = strArr[i];
                sb.append("  var ").append(str3).append(" = Handlebars.").append(str3).append(" = Handlebars.").append(str3).append(" || {};\n");
                sb.append("  ").append(str3).append("['").append(str).append("'] = template").append(";\n");
            }
        }

        public CharSequence wrap(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            header(str, sb);
            registerTemplate(sb, str, str2);
            tail(sb);
            return sb;
        }

        public static JsWrapper wrapper(String str) {
            for (JsWrapper jsWrapper : values()) {
                if (str.equalsIgnoreCase(jsWrapper.name())) {
                    return jsWrapper;
                }
            }
            return null;
        }
    }

    private PrecompileHelper() {
    }

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(String str, Options options) throws IOException {
        Validate.notEmpty(str, "found: '%s', expected 'template path'", new Object[]{str});
        String str2 = (String) options.hash("wrapper", "anonymous");
        JsWrapper jsWrapperWrapper = JsWrapper.wrapper(str2);
        Validate.notNull(jsWrapperWrapper, "found '%s', expected: '%s'", new Object[]{str2, StringUtils.join(JsWrapper.values(), ", ").toLowerCase()});
        Handlebars handlebars = options.handlebars;
        String strSubstring = str.startsWith(TemplateLoader.DEFAULT_PREFIX) ? str.substring(1) : str;
        if (jsWrapperWrapper == JsWrapper.AMD) {
            strSubstring = strSubstring + handlebars.getLoader().getSuffix();
        }
        return new Handlebars.SafeString(jsWrapperWrapper.wrap(strSubstring, handlebars.compile(str).toJavaScript()));
    }
}
