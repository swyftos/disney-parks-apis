package co.ujet.android.clean.domain;

/* JADX INFO: loaded from: classes2.dex */
public interface UseCaseScheduler {
    void a(UseCase.ResponseValue responseValue, UseCase.UseCaseCallback useCaseCallback);

    void a(UseCase.UseCaseCallback useCaseCallback);

    void execute(Runnable runnable);
}
