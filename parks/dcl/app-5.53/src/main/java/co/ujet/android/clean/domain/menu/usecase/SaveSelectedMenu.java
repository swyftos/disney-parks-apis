package co.ujet.android.clean.domain.menu.usecase;

import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.menu.MenuRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SaveSelectedMenu extends UseCase<RequestValues, ResponseValue> {
    public final MenuRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final int a;
        public final String b;

        public RequestValues(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
    }

    public SaveSelectedMenu(MenuRepositoryImpl menuRepositoryImpl) {
        this.c = menuRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        RequestValues requestValues2 = (RequestValues) requestValues;
        this.c.a(requestValues2.a, requestValues2.b);
        this.b.a(new ResponseValue());
    }
}
