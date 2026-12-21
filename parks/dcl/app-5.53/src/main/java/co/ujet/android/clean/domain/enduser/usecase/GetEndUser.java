package co.ujet.android.clean.domain.enduser.usecase;

import co.ujet.android.clean.data.enduser.EndUserRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.enduser.EndUserRepository;
import co.ujet.android.clean.entity.enduser.EndUser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetEndUser extends UseCase<RequestValues, ResponseValue> {
    public final EndUserRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final EndUser a;

        public ResponseValue(EndUser endUser) {
            this.a = endUser;
        }
    }

    public GetEndUser(EndUserRepositoryImpl endUserRepositoryImpl) {
        this.c = endUserRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a(new LoadDataCallback<EndUser>() { // from class: co.ujet.android.clean.domain.enduser.usecase.GetEndUser.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                GetEndUser.this.b.a(new ResponseValue((EndUser) obj));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                GetEndUser.this.b.onError();
            }
        });
    }
}
