package co.ujet.android.clean.domain.menu.usecase;

import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.domain.menu.MenuRepository;
import co.ujet.android.clean.entity.menu.Menu;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetSelectedMenu extends UseCase<RequestValues, ResponseValue> {
    public final MenuRepository c;
    public final LanguageChooser d;

    public static final class RequestValues implements UseCase.RequestValues {
        public final String a;

        public RequestValues(String str) {
            this.a = str;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final Menu a;

        public ResponseValue(Menu menu) {
            this.a = menu;
        }
    }

    public GetSelectedMenu(MenuRepositoryImpl menuRepositoryImpl, LanguageChooser languageChooser) {
        this.c = menuRepositoryImpl;
        this.d = languageChooser;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        final RequestValues requestValues2 = (RequestValues) requestValues;
        this.d.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu.1
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                final GetSelectedMenu getSelectedMenu = GetSelectedMenu.this;
                getSelectedMenu.c.c(str, requestValues2.a, new LoadDataCallback<Menu>() { // from class: co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu.2
                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a(Object obj) {
                        GetSelectedMenu.this.b.a(new ResponseValue((Menu) obj));
                    }

                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a() {
                        GetSelectedMenu.this.b.onError();
                    }
                });
            }
        });
    }
}
