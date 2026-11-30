package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
enum ParamType {
    CONTEXT { // from class: com.github.jknack.handlebars.internal.ParamType.1
        @Override // com.github.jknack.handlebars.internal.ParamType
        boolean apply(Object obj) {
            return obj instanceof Context;
        }

        @Override // com.github.jknack.handlebars.internal.ParamType
        Object doParse(Context context, Object obj) {
            return ((Context) obj).model();
        }
    },
    STRING { // from class: com.github.jknack.handlebars.internal.ParamType.2
        @Override // com.github.jknack.handlebars.internal.ParamType
        boolean apply(Object obj) {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.startsWith("\"") && str.endsWith("\"")) {
                    return true;
                }
                if (str.startsWith("'") && str.endsWith("'")) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.github.jknack.handlebars.internal.ParamType
        Object doParse(Context context, Object obj) {
            String str = (String) obj;
            return str.subSequence(1, str.length() - 1);
        }
    },
    BOOLEAN { // from class: com.github.jknack.handlebars.internal.ParamType.3
        @Override // com.github.jknack.handlebars.internal.ParamType
        Object doParse(Context context, Object obj) {
            return obj;
        }

        @Override // com.github.jknack.handlebars.internal.ParamType
        boolean apply(Object obj) {
            return obj instanceof Boolean;
        }
    },
    INTEGER { // from class: com.github.jknack.handlebars.internal.ParamType.4
        @Override // com.github.jknack.handlebars.internal.ParamType
        Object doParse(Context context, Object obj) {
            return obj;
        }

        @Override // com.github.jknack.handlebars.internal.ParamType
        boolean apply(Object obj) {
            return obj instanceof Integer;
        }
    },
    REFERENCE { // from class: com.github.jknack.handlebars.internal.ParamType.5
        @Override // com.github.jknack.handlebars.internal.ParamType
        boolean apply(Object obj) {
            return obj instanceof String;
        }

        @Override // com.github.jknack.handlebars.internal.ParamType
        Object doParse(Context context, Object obj) {
            return context.get((String) obj);
        }
    },
    SUB_EXPRESSION { // from class: com.github.jknack.handlebars.internal.ParamType.6
        @Override // com.github.jknack.handlebars.internal.ParamType
        boolean apply(Object obj) {
            return obj instanceof Variable;
        }

        @Override // com.github.jknack.handlebars.internal.ParamType
        Object doParse(Context context, Object obj) throws IOException {
            return ((Variable) obj).apply(context);
        }
    };

    abstract boolean apply(Object obj);

    abstract Object doParse(Context context, Object obj) throws IOException;

    public static Object parse(Context context, Object obj) throws IOException {
        return get(obj).doParse(context, obj);
    }

    private static ParamType get(Object obj) {
        for (ParamType paramType : values()) {
            if (paramType.apply(obj)) {
                return paramType;
            }
        }
        throw new IllegalArgumentException("Unsupported param: " + obj);
    }
}
