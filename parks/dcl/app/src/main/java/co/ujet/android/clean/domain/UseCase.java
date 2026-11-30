package co.ujet.android.clean.domain;

import co.ujet.android.clean.domain.UseCase.RequestValues;
import co.ujet.android.clean.domain.UseCase.ResponseValue;

/* JADX INFO: loaded from: classes2.dex */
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
