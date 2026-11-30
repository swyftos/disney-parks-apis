package com.github.jknack.handlebars.internal;

import java.util.Arrays;
import java.util.EnumSet;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
enum Transformer {
    NONE,
    ARRAY { // from class: com.github.jknack.handlebars.internal.Transformer.1
        @Override // com.github.jknack.handlebars.internal.Transformer
        boolean apply(Object obj) {
            return obj != null && obj.getClass().isArray();
        }

        @Override // com.github.jknack.handlebars.internal.Transformer
        public Object doTransform(Object obj) {
            return Arrays.asList((Object[]) obj);
        }
    };

    private static final EnumSet<Transformer> transformers;

    boolean apply(Object obj) {
        return false;
    }

    Object doTransform(Object obj) {
        return obj;
    }

    static {
        Transformer transformer = NONE;
        EnumSet<Transformer> enumSetAllOf = EnumSet.allOf(Transformer.class);
        transformers = enumSetAllOf;
        enumSetAllOf.remove(transformer);
    }

    public static Object transform(Object obj) {
        return get(obj).doTransform(obj);
    }

    private static Transformer get(Object obj) {
        for (Transformer transformer : transformers) {
            if (transformer.apply(obj)) {
                return transformer;
            }
        }
        return NONE;
    }
}
