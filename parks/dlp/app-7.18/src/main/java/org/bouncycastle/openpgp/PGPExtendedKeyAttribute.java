package org.bouncycastle.openpgp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.gpg.SExpression;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class PGPExtendedKeyAttribute {
    private final List values;

    public static class Builder {
        ArrayList values = new ArrayList();

        public Builder addAttribute(Object obj) {
            ArrayList arrayList;
            if (!(obj instanceof String) && !(obj instanceof SExpression.QuotedString)) {
                if (obj instanceof byte[]) {
                    arrayList = this.values;
                } else {
                    if (!(obj instanceof SExpression)) {
                        throw new IllegalArgumentException("expected either string or SExpression object.");
                    }
                    Builder builder = new Builder();
                    Iterator<Object> it = ((SExpression) obj).getValues().iterator();
                    while (it.hasNext()) {
                        builder.addAttribute(it.next());
                    }
                    this.values.add(builder.build());
                }
                return this;
            }
            arrayList = this.values;
            obj = obj.toString();
            arrayList.add(obj);
            return this;
        }

        public PGPExtendedKeyAttribute build() {
            return new PGPExtendedKeyAttribute(Collections.unmodifiableList(this.values));
        }
    }

    private PGPExtendedKeyAttribute(List list) {
        this.values = list;
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<Object> getValues() {
        return this.values;
    }
}
