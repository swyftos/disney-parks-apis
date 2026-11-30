package co.ujet.android.clean.domain.language.usecase;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.LanguageChooser;

/* JADX INFO: loaded from: classes2.dex */
public class ChooseLanguage extends UseCase<RequestValues, ResponseValue> {
    public final LanguageChooser c;

    public static final class RequestValues implements UseCase.RequestValues {
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final String a;

        public ResponseValue(String str) {
            this.a = str;
        }
    }

    public ChooseLanguage(LanguageChooser languageChooser) {
        this.c = languageChooser;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.language.usecase.ChooseLanguage.1
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                ChooseLanguage.this.b.a(new ResponseValue(str));
            }
        });
    }
}
