package com.github.jknack.handlebars.helper;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class EachHelper implements Helper<Object> {
    public static final Helper<Object> INSTANCE = new EachHelper();
    public static final String NAME = "each";

    @Override // com.github.jknack.handlebars.Helper
    public CharSequence apply(Object obj, Options options) throws IOException {
        if (obj == null) {
            return "";
        }
        if (obj instanceof Iterable) {
            return iterableContext((Iterable) obj, options);
        }
        return hashContext(obj, options);
    }

    private CharSequence hashContext(Object obj, Options options) throws IOException {
        Set<Map.Entry<String, Object>> setPropertySet = options.propertySet(obj);
        StringBuilder sb = new StringBuilder();
        Context context = options.context;
        for (Map.Entry<String, Object> entry : setPropertySet) {
            sb.append(options.fn(Context.newContext(context, entry.getValue()).data("key", entry.getKey())));
        }
        return sb.toString();
    }

    private CharSequence iterableContext(Iterable<Object> iterable, Options options) throws IOException {
        StringBuilder sb = new StringBuilder();
        if (options.isFalsy(iterable)) {
            sb.append(options.inverse());
        } else {
            Iterator<Object> it = iterable.iterator();
            Context context = options.context;
            int i = -1;
            while (it.hasNext()) {
                i++;
                Object next = it.next();
                boolean z = i == 0;
                boolean z2 = i % 2 == 0;
                String str = "";
                Context.Builder builderCombine = Context.newBuilder(context, next).combine("@index", Integer.valueOf(i)).combine("@first", z ? "first" : "").combine("@last", !it.hasNext() ? "last" : "").combine("@odd", z2 ? "" : "odd");
                if (z2) {
                    str = "even";
                }
                Context contextBuild = builderCombine.combine("@even", str).build();
                sb.append(options.fn(contextBuild));
                contextBuild.destroy();
            }
        }
        return sb.toString();
    }
}
