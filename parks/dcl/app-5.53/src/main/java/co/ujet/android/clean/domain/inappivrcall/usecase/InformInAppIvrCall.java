package co.ujet.android.clean.domain.inappivrcall.usecase;

import co.ujet.android.clean.data.inappivrcall.InAppIvrCallRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InformInAppIvrCall extends UseCase<RequestValues, ResponseValue> {
    public final InAppIvrCallRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final String a;
        public final String b;
        public final int c;
        public final String d;
        public final Map e;

        public RequestValues(String str, String str2, int i, String str3, Map map) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = str3;
            this.e = map;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
    }

    public InformInAppIvrCall(InAppIvrCallRepositoryImpl inAppIvrCallRepositoryImpl) {
        this.c = inAppIvrCallRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        RequestValues requestValues2 = (RequestValues) requestValues;
        this.c.a(requestValues2.a, requestValues2.c, requestValues2.b, requestValues2.d, requestValues2.e, new LoadDataCallback<String>() { // from class: co.ujet.android.clean.domain.inappivrcall.usecase.InformInAppIvrCall.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                InformInAppIvrCall.this.b.a(new ResponseValue());
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                InformInAppIvrCall.this.b.onError();
            }
        });
    }
}
