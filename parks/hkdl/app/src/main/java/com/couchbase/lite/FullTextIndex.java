package com.couchbase.lite;

import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FullTextIndex extends Index {
    private final List<FullTextIndexItem> indexItems;
    private String language = Locale.getDefault().getLanguage();
    private boolean ignoreDiacrits = false;

    FullTextIndex(FullTextIndexItem... fullTextIndexItemArr) {
        this.indexItems = Arrays.asList(fullTextIndexItemArr);
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createFullTextIndex(str, QueryLanguage.JSON.getCode(), getIndexSpec(), this.language, this.ignoreDiacrits, null);
    }

    @Override // com.couchbase.lite.Index
    List<Object> getJson() {
        ArrayList arrayList = new ArrayList();
        Iterator<FullTextIndexItem> it = this.indexItems.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().expression.asJSON());
        }
        return arrayList;
    }

    public String getLanguage() {
        return this.language;
    }

    public FullTextIndex ignoreAccents(boolean z) {
        this.ignoreDiacrits = z;
        return this;
    }

    public boolean isIgnoringAccents() {
        return this.ignoreDiacrits;
    }

    public FullTextIndex setLanguage(String str) {
        if (StringUtils.isEmpty(str)) {
            str = null;
        }
        this.language = str;
        return this;
    }
}
