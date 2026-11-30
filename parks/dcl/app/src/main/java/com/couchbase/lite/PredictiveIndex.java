package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.utils.Preconditions;
import com.inmobile.MMEConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class PredictiveIndex extends Index {
    private final Expression input;
    private final String model;
    private final List<String> properties;

    PredictiveIndex(String str, Expression expression, List<String> list) {
        this.model = (String) Preconditions.assertNotNull(str, MMEConstants.ML_MODEL);
        this.input = (Expression) Preconditions.assertNotNull(expression, "input");
        this.properties = list;
    }

    @Override // com.couchbase.lite.Index
    List<Object> getJson() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PREDICTION()");
        arrayList.add(this.model);
        arrayList.add(this.input.asJSON());
        List<String> list = this.properties;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add("." + it.next());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        return arrayList2;
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createPredictiveIndex(str, getIndexSpec());
    }
}
