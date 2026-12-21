package co.ujet.android.clean.domain.deflectedevent.usecase;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.deflectedevent.DeflectedEventRepository;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SendDeflectedEvent extends UseCase<RequestValues, ResponseValue> {
    public final DeflectedEventRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final DeflectedEventRequest a;

        public RequestValues(DeflectedEventRequest deflectedEventRequest) {
            this.a = deflectedEventRequest;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
    }

    public SendDeflectedEvent(DeflectedEventRepository deflectedEventRepository) {
        this.c = deflectedEventRepository;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a(((RequestValues) requestValues).a, new LoadDataCallback<String>() { // from class: co.ujet.android.clean.domain.deflectedevent.usecase.SendDeflectedEvent.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                SendDeflectedEvent.this.b.a(new ResponseValue());
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                SendDeflectedEvent.this.b.onError();
            }
        });
    }
}
