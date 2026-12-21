package com.couchbase.lite;

import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.utils.StringUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FullTextIndexConfiguration extends IndexConfiguration {
    private boolean ignoreDiacrits;
    private String language;
    private String where;

    public FullTextIndexConfiguration(String... strArr) {
        this((List<String>) Arrays.asList(strArr));
    }

    public FullTextIndexConfiguration(List<String> list) {
        super(list);
        this.language = Locale.getDefault().getLanguage();
        this.ignoreDiacrits = false;
    }

    public FullTextIndexConfiguration setLanguage(String str) {
        if (StringUtils.isEmpty(str)) {
            str = null;
        }
        this.language = str;
        return this;
    }

    public String getLanguage() {
        return this.language;
    }

    public FullTextIndexConfiguration ignoreAccents(boolean z) {
        this.ignoreDiacrits = z;
        return this;
    }

    public boolean isIgnoringAccents() {
        return this.ignoreDiacrits;
    }

    public String getWhere() {
        return this.where;
    }

    public FullTextIndexConfiguration setWhere(String str) {
        this.where = str;
        return this;
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createFullTextIndex(str, QueryLanguage.N1QL.getCode(), getIndexSpec(), this.language, this.ignoreDiacrits, this.where);
    }
}
