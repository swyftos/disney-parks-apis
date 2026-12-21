package co.ujet.android.clean.domain;

import co.ujet.android.clean.domain.UseCase.RequestValues;
import co.ujet.android.clean.domain.UseCase.ResponseValue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class UseCase<Q extends RequestValues, P extends ResponseValue> {
    public RequestValues a;
    public UseCaseCallback b;

    public interface RequestValues {
    }

    public interface ResponseValue {
    }

    public interface UseCaseCallback<R> {
        void a(Object obj);

        void onError();
    }

    public abstract void a(RequestValues requestValues);
}
