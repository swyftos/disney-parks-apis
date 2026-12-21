package org.jivesoftware.smack.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ToStringUtil {
    public static Builder builderFor(Class<?> cls) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getSimpleName());
        sb.append('(');
        return new Builder(sb);
    }

    public static final class Builder {
        private final StringBuilder sb;

        private Builder(StringBuilder sb) {
            this.sb = sb;
        }

        public Builder addValue(String str, Object obj) {
            if (obj == null) {
                return this;
            }
            StringBuilder sb = this.sb;
            if (sb.charAt(sb.length() - 1) != '(') {
                this.sb.append(' ');
            }
            StringBuilder sb2 = this.sb;
            sb2.append(str);
            sb2.append("='");
            sb2.append(obj);
            sb2.append('\'');
            return this;
        }

        public <V> Builder add(String str, Collection<? extends V> collection, Function<?, V> function) {
            if (collection.isEmpty()) {
                return this;
            }
            StringBuilder sb = this.sb;
            sb.append(' ');
            sb.append(str);
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<? extends V> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(function.apply(it.next()).toString());
            }
            StringUtils.appendTo(arrayList, ", ", this.sb);
            this.sb.append(AbstractJsonLexerKt.END_LIST);
            return this;
        }

        public String build() {
            this.sb.append(')');
            return this.sb.toString();
        }
    }
}
