package co.ujet.android.clean.domain.enduser.usecase;

import co.ujet.android.clean.data.enduser.EndUserRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.enduser.EndUserRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SaveUserPreferredLanguage extends UseCase<RequestValues, ResponseValue> {
    public final EndUserRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final String a;

        public RequestValues(String str) {
            this.a = str;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
    }

    public SaveUserPreferredLanguage(EndUserRepositoryImpl endUserRepositoryImpl) {
        this.c = endUserRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a(((RequestValues) requestValues).a);
        this.b.a(new ResponseValue());
    }
}
