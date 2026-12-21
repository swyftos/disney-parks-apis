package co.ujet.android.clean.domain;

import co.ujet.android.clean.domain.UseCase.ResponseValue;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UseCaseHandler2<R extends UseCase.ResponseValue, R2 extends UseCase.ResponseValue> {
    public final UseCaseHandler a;
    public UseCase.ResponseValue b;
    public UseCase.ResponseValue c;
    public boolean d;
    public boolean e;

    public interface UseCaseCallback2<R, R2> {
        void a(Object obj, boolean z, Object obj2, boolean z2);
    }

    public UseCaseHandler2(UseCaseHandler useCaseHandler) {
        this.a = useCaseHandler;
    }

    public final void a(UseCase useCase, GetCompany.RequestValues requestValues, UseCase useCase2, GetMenuPath.RequestValues requestValues2, final UseCaseCallback2 useCaseCallback2) {
        UseCaseHandler useCaseHandler = this.a;
        useCaseHandler.a(useCase, requestValues, new UseCaseHandler.UiCallbackWrapper(new UseCase.UseCaseCallback<UseCase.ResponseValue>() { // from class: co.ujet.android.clean.domain.UseCaseHandler2.1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                UseCaseHandler2 useCaseHandler2 = UseCaseHandler2.this;
                useCaseHandler2.b = (UseCase.ResponseValue) obj;
                useCaseHandler2.a(useCaseCallback2);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                UseCaseHandler2 useCaseHandler2 = UseCaseHandler2.this;
                useCaseHandler2.d = true;
                useCaseHandler2.a(useCaseCallback2);
            }
        }, useCaseHandler));
        UseCaseHandler useCaseHandler2 = this.a;
        useCaseHandler2.a(useCase2, requestValues2, new UseCaseHandler.UiCallbackWrapper(new UseCase.UseCaseCallback<UseCase.ResponseValue>() { // from class: co.ujet.android.clean.domain.UseCaseHandler2.2
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                UseCaseHandler2 useCaseHandler3 = UseCaseHandler2.this;
                useCaseHandler3.c = (UseCase.ResponseValue) obj;
                useCaseHandler3.a(useCaseCallback2);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                UseCaseHandler2 useCaseHandler3 = UseCaseHandler2.this;
                useCaseHandler3.e = true;
                useCaseHandler3.a(useCaseCallback2);
            }
        }, useCaseHandler2));
    }

    public final void a(UseCaseCallback2 useCaseCallback2) {
        UseCase.ResponseValue responseValue = this.b;
        if (responseValue != null || this.d) {
            UseCase.ResponseValue responseValue2 = this.c;
            if (responseValue2 != null || this.e) {
                useCaseCallback2.a(responseValue, this.d, responseValue2, this.e);
            }
        }
    }
}
