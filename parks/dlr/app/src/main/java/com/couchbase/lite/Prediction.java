package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Prediction;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class Prediction {
    private final Map<String, C4Prediction> models = new HashMap();

    Prediction() {
    }

    public synchronized void registerModel(String str, PredictiveModel predictiveModel) {
        Preconditions.assertNotNull(str, PassesResourceConstants.AffiliationConstants.NAME);
        Preconditions.assertNotNull(predictiveModel, "model");
        unregisterModel(str);
        C4Prediction c4PredictionCreate = C4Prediction.create(str, predictiveModel);
        this.models.put(str, c4PredictionCreate);
        c4PredictionCreate.register();
    }

    public synchronized void unregisterModel(String str) {
        Preconditions.assertNotNull(str, PassesResourceConstants.AffiliationConstants.NAME);
        C4Prediction c4PredictionRemove = this.models.remove(str);
        if (c4PredictionRemove != null) {
            c4PredictionRemove.close();
        }
    }
}
