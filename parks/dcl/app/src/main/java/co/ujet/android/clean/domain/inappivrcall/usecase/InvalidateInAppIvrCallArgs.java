package co.ujet.android.clean.domain.inappivrcall.usecase;

import co.ujet.android.clean.data.inappivrcall.InAppIvrCallRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.inappivrcall.InAppIvrCallRepository;

/* JADX INFO: loaded from: classes2.dex */
public class InvalidateInAppIvrCallArgs extends UseCase<RequestValues, ResponseValue> {
    public final InAppIvrCallRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
    }

    public InvalidateInAppIvrCallArgs(InAppIvrCallRepositoryImpl inAppIvrCallRepositoryImpl) {
        this.c = inAppIvrCallRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a();
        this.b.a(new ResponseValue());
    }
}
