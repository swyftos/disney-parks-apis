package co.ujet.android.clean.domain.menu.usecase;

import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.menu.MenuRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetSelectedMenuId extends UseCase<RequestValues, ResponseValue> {
    public final MenuRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final String a;

        public RequestValues(String str) {
            this.a = str;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final int a;

        public ResponseValue(int i) {
            this.a = i;
        }
    }

    public GetSelectedMenuId(MenuRepositoryImpl menuRepositoryImpl) {
        this.c = menuRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a(((RequestValues) requestValues).a, new LoadDataCallback<Integer>() { // from class: co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                GetSelectedMenuId.this.b.a(new ResponseValue(((Integer) obj).intValue()));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                GetSelectedMenuId.this.b.onError();
            }
        });
    }
}
