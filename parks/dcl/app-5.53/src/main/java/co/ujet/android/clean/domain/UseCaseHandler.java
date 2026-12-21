package co.ujet.android.clean.domain;

import co.ujet.android.clean.presentation.UseCaseMainThreadExecutor;
import co.ujet.android.clean.presentation.UseCaseThreadPoolScheduler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UseCaseHandler {
    public static UseCaseHandler c;
    public final UseCaseScheduler a;
    public final UseCaseScheduler b;

    public static final class UiCallbackWrapper<V extends UseCase.ResponseValue> implements UseCase.UseCaseCallback<V> {
        public final UseCase.UseCaseCallback a;
        public final UseCaseHandler b;

        public UiCallbackWrapper(UseCase.UseCaseCallback useCaseCallback, UseCaseHandler useCaseHandler) {
            this.a = useCaseCallback;
            this.b = useCaseHandler;
        }

        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
        public final void a(Object obj) {
            UseCaseHandler useCaseHandler = this.b;
            UseCase.UseCaseCallback useCaseCallback = this.a;
            useCaseHandler.a.a((UseCase.ResponseValue) obj, useCaseCallback);
        }

        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
        public final void onError() {
            UseCaseHandler useCaseHandler = this.b;
            useCaseHandler.a.a(this.a);
        }
    }

    public static final class UiCallbackWrapperBlocking<V extends UseCase.ResponseValue> implements UseCase.UseCaseCallback<V> {
        public final UseCase.UseCaseCallback a;
        public final UseCaseHandler b;

        public UiCallbackWrapperBlocking(UseCase.UseCaseCallback useCaseCallback, UseCaseHandler useCaseHandler) {
            this.a = useCaseCallback;
            this.b = useCaseHandler;
        }

        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
        public final void a(Object obj) {
            UseCaseHandler useCaseHandler = this.b;
            UseCase.UseCaseCallback useCaseCallback = this.a;
            useCaseHandler.b.a((UseCase.ResponseValue) obj, useCaseCallback);
        }

        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
        public final void onError() {
            UseCaseHandler useCaseHandler = this.b;
            useCaseHandler.b.a(this.a);
        }
    }

    public UseCaseHandler(UseCaseThreadPoolScheduler useCaseThreadPoolScheduler, UseCaseMainThreadExecutor useCaseMainThreadExecutor) {
        this.a = useCaseThreadPoolScheduler;
        this.b = useCaseMainThreadExecutor;
    }

    public final void a(final UseCase useCase, UseCase.RequestValues requestValues) {
        useCase.a = requestValues;
        useCase.b = new UiCallbackWrapper(new EmptyUseCaseCallback(), this);
        this.a.execute(new Runnable() { // from class: co.ujet.android.clean.domain.UseCaseHandler.3
            @Override // java.lang.Runnable
            public final void run() {
                UseCase useCase2 = useCase;
                useCase2.a(useCase2.a);
            }
        });
    }

    public final void b(final UseCase useCase, UseCase.RequestValues requestValues, UseCase.UseCaseCallback useCaseCallback) {
        useCase.a = requestValues;
        useCase.b = new UiCallbackWrapperBlocking(useCaseCallback, this);
        this.b.execute(new Runnable() { // from class: co.ujet.android.clean.domain.UseCaseHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                UseCase useCase2 = useCase;
                useCase2.a(useCase2.a);
            }
        });
    }

    public final void a(final UseCase useCase, UseCase.RequestValues requestValues, UseCase.UseCaseCallback useCaseCallback) {
        useCase.a = requestValues;
        useCase.b = new UiCallbackWrapper(useCaseCallback, this);
        this.a.execute(new Runnable() { // from class: co.ujet.android.clean.domain.UseCaseHandler.2
            @Override // java.lang.Runnable
            public final void run() {
                UseCase useCase2 = useCase;
                useCase2.a(useCase2.a);
            }
        });
    }
}
