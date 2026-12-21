package co.ujet.android.service.call;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.util.Functor;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/call/CallFactory$getLanguageCode$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/language/usecase/ChooseLanguage$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallFactory$getLanguageCode$1 implements UseCase.UseCaseCallback<ChooseLanguage.ResponseValue> {
    public final /* synthetic */ CallFactory a;
    public final /* synthetic */ Functor b;

    public CallFactory$getLanguageCode$1(CallFactory callFactory, Functor functor) {
        this.a = callFactory;
        this.b = functor;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(responseValue, "response");
        CallFactory callFactory = this.a;
        String str = responseValue.a;
        callFactory.h = str;
        this.b.a(str);
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        this.a.h = Locale.ENGLISH.getLanguage();
        this.b.a(this.a.h);
    }
}
