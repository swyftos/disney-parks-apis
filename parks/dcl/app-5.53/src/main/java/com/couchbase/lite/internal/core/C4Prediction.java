package com.couchbase.lite.internal.core;

import com.couchbase.lite.Dictionary;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.PredictiveModel;
import com.couchbase.lite.internal.DbContext;
import com.couchbase.lite.internal.ShellDb;
import com.couchbase.lite.internal.core.impl.NativeC4Prediction;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.exec.ClientTask;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MRoot;
import com.couchbase.lite.internal.logging.Log;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4Prediction implements AutoCloseable {
    private final NativeImpl impl;
    private final PredictiveModel model;
    private final String name;
    private final long token = PREDICTION_CONTEXT.reserveKey();
    private static final LogDomain LOG_DOMAIN = LogDomain.QUERY;
    static final TaggedWeakPeerBinding<C4Prediction> PREDICTION_CONTEXT = new TaggedWeakPeerBinding<>();
    private static final NativeImpl NATIVE_IMPL = new NativeC4Prediction();

    public interface NativeImpl {
        void nRegisterModel(String str, long j);

        void nUnregisterModel(String str);
    }

    public static C4Prediction create(String str, PredictiveModel predictiveModel) {
        return new C4Prediction(NATIVE_IMPL, str, predictiveModel);
    }

    public static FLSliceResult prediction(long j, long j2, long j3) {
        C4Prediction binding = PREDICTION_CONTEXT.getBinding(j);
        Log.d(LOG_DOMAIN, "C4Prediction.prediction: %s (%x, %x)", binding, Long.valueOf(j2), Long.valueOf(j3));
        if (binding == null) {
            return null;
        }
        return binding.predict(j2, j3);
    }

    public C4Prediction(NativeImpl nativeImpl, String str, PredictiveModel predictiveModel) {
        this.impl = nativeImpl;
        this.name = str;
        this.model = predictiveModel;
    }

    public String toString() {
        return "C4Prediction{@" + this.token + ": " + this.name + ", " + this.model + "}";
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        PREDICTION_CONTEXT.unbind(this.token);
        this.impl.nUnregisterModel(this.name);
    }

    public void register() {
        PREDICTION_CONTEXT.bind(this.token, this);
        this.impl.nRegisterModel(this.name, this.token);
    }

    private FLSliceResult predict(final long j, final long j2) {
        ClientTask clientTask = new ClientTask(new Callable() { // from class: com.couchbase.lite.internal.core.C4Prediction$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.model.predict((Dictionary) new MRoot(new DbContext(new ShellDb(j2)), FLValue.getFLValue(j), false).asNative());
            }
        });
        clientTask.execute();
        Exception failure = clientTask.getFailure();
        if (failure != null) {
            Log.w(LOG_DOMAIN, "Prediction model failed", failure);
            return null;
        }
        Dictionary dictionary = (Dictionary) clientTask.getResult();
        if (dictionary == null) {
            Log.w(LOG_DOMAIN, "Null prediction");
            return null;
        }
        try {
            FLEncoder managedEncoder = FLEncoder.getManagedEncoder();
            try {
                dictionary.encodeTo(managedEncoder);
                FLSliceResult fLSliceResultFinish3 = managedEncoder.finish3();
                managedEncoder.close();
                return fLSliceResultFinish3;
            } catch (Throwable th) {
                if (managedEncoder == null) {
                    throw th;
                }
                try {
                    managedEncoder.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (LiteCoreException e) {
            Log.w(LOG_DOMAIN, "Failed encoding a predictive result", e);
            return null;
        }
    }
}
