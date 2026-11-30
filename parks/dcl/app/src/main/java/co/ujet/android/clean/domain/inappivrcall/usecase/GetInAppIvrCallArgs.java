package co.ujet.android.clean.domain.inappivrcall.usecase;

import co.ujet.android.clean.data.inappivrcall.InAppIvrCallRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;

/* JADX INFO: loaded from: classes2.dex */
public class GetInAppIvrCallArgs extends UseCase<RequestValues, ResponseValue> {
    public final InAppIvrCallRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final InAppIvrCallArgs a;

        public ResponseValue(InAppIvrCallArgs inAppIvrCallArgs) {
            this.a = inAppIvrCallArgs;
        }
    }

    public GetInAppIvrCallArgs(InAppIvrCallRepositoryImpl inAppIvrCallRepositoryImpl) {
        this.c = inAppIvrCallRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.b.a(new ResponseValue(this.c.b()));
    }
}
