package co.ujet.android.clean.domain.device.usecase;

import co.ujet.android.clean.data.device.DeviceRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.device.DeviceRepository;
import co.ujet.android.clean.entity.device.PhoneNumber;

/* JADX INFO: loaded from: classes2.dex */
public class GetPhoneNumber extends UseCase<RequestValues, ResponseValue> {
    public final DeviceRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final PhoneNumber a;

        public ResponseValue(PhoneNumber phoneNumber) {
            this.a = phoneNumber;
        }
    }

    public GetPhoneNumber(DeviceRepositoryImpl deviceRepositoryImpl) {
        this.c = deviceRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        PhoneNumber phoneNumberA = this.c.a();
        if (phoneNumberA == null || !phoneNumberA.d()) {
            this.b.onError();
        } else {
            this.b.a(new ResponseValue(phoneNumberA));
        }
    }
}
