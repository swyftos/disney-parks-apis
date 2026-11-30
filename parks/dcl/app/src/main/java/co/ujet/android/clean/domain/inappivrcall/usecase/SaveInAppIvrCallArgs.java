package co.ujet.android.clean.domain.inappivrcall.usecase;

import co.ujet.android.clean.data.inappivrcall.InAppIvrCallRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.libs.logger.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class SaveInAppIvrCallArgs extends UseCase<RequestValues, ResponseValue> {
    public final InAppIvrCallRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final InAppIvrCallArgs a;

        public RequestValues(InAppIvrCallArgs inAppIvrCallArgs) {
            this.a = inAppIvrCallArgs;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
    }

    public SaveInAppIvrCallArgs(InAppIvrCallRepositoryImpl inAppIvrCallRepositoryImpl) {
        this.c = inAppIvrCallRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        RequestValues requestValues2 = (RequestValues) requestValues;
        this.c.a(requestValues2.a);
        this.b.a(new ResponseValue());
        Logger.b("SaveInAppIvrCallArgs callId: %d, startFromLink: %s", Integer.valueOf(requestValues2.a.a()), Boolean.valueOf(requestValues2.a.b()));
    }
}
