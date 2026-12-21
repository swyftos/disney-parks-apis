package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Prediction;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Prediction {
    private final Map<String, C4Prediction> models = new HashMap();

    Prediction() {
    }

    public synchronized void registerModel(String str, PredictiveModel predictiveModel) {
        Preconditions.assertNotNull(str, "name");
        Preconditions.assertNotNull(predictiveModel, "model");
        unregisterModel(str);
        C4Prediction c4PredictionCreate = C4Prediction.create(str, predictiveModel);
        this.models.put(str, c4PredictionCreate);
        c4PredictionCreate.register();
    }

    public synchronized void unregisterModel(String str) {
        Preconditions.assertNotNull(str, "name");
        C4Prediction c4PredictionRemove = this.models.remove(str);
        if (c4PredictionRemove != null) {
            c4PredictionRemove.close();
        }
    }
}
