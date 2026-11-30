package com.couchbase.lite;

import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.utils.StringUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FullTextIndexConfiguration extends IndexConfiguration {
    private boolean ignoreDiacrits;
    private String language;
    private String where;

    public FullTextIndexConfiguration(String... strArr) {
        this((List<String>) Arrays.asList(strArr));
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createFullTextIndex(str, QueryLanguage.N1QL.getCode(), getIndexSpec(), this.language, this.ignoreDiacrits, this.where);
    }

    public String getLanguage() {
        return this.language;
    }

    public String getWhere() {
        return this.where;
    }

    public FullTextIndexConfiguration ignoreAccents(boolean z) {
        this.ignoreDiacrits = z;
        return this;
    }

    public boolean isIgnoringAccents() {
        return this.ignoreDiacrits;
    }

    public FullTextIndexConfiguration setLanguage(String str) {
        if (StringUtils.isEmpty(str)) {
            str = null;
        }
        this.language = str;
        return this;
    }

    public FullTextIndexConfiguration setWhere(String str) {
        this.where = str;
        return this;
    }

    public FullTextIndexConfiguration(List<String> list) {
        super(list);
        this.language = Locale.getDefault().getLanguage();
        this.ignoreDiacrits = false;
    }
}
