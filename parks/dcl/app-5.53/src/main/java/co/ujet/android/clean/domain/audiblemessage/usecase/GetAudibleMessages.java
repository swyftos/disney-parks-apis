package co.ujet.android.clean.domain.audiblemessage.usecase;

import co.ujet.android.clean.data.audiblemessages.AudibleMessageRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.audiblemessage.AudibleMessageRepository;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetAudibleMessages extends UseCase<RequestValues, ResponseValue> {
    public final AudibleMessageRepository c;
    public final LanguageChooser d;

    public static final class RequestValues implements UseCase.RequestValues {
        public final boolean a;

        public RequestValues(boolean z) {
            this.a = z;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final AudibleMessages a;

        public ResponseValue(AudibleMessages audibleMessages) {
            this.a = audibleMessages;
        }
    }

    public GetAudibleMessages(AudibleMessageRepositoryImpl audibleMessageRepositoryImpl, LanguageChooser languageChooser) {
        this.c = audibleMessageRepositoryImpl;
        this.d = languageChooser;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(RequestValues requestValues) {
        if (requestValues.a) {
            this.c.a();
        }
        this.d.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages$$ExternalSyntheticLambda0
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                this.f$0.a(str);
            }
        });
    }

    public final /* synthetic */ void a(String str) {
        this.c.a(str, new LoadDataCallback<AudibleMessages>() { // from class: co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                GetAudibleMessages.this.b.a(new ResponseValue((AudibleMessages) obj));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                GetAudibleMessages.this.b.onError();
            }
        });
    }
}
