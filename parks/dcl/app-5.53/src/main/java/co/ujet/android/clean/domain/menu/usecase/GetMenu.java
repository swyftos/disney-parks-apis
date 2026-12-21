package co.ujet.android.clean.domain.menu.usecase;

import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.domain.menu.MenuRepository;
import co.ujet.android.clean.domain.menu.filter.MenuFilterFactory;
import co.ujet.android.clean.entity.menu.Menu;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetMenu extends UseCase<RequestValues, ResponseValue> {
    public final MenuRepository c;
    public final LanguageChooser d;

    public static final class RequestValues implements UseCase.RequestValues {
        public final int a;
        public final String b;
        public final int c = 2;
        public final boolean d;

        public RequestValues(int i, String str, boolean z) {
            this.a = i;
            this.b = str;
            this.d = z;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final Menu a;

        public ResponseValue(Menu menu) {
            this.a = menu;
        }
    }

    public GetMenu(MenuRepositoryImpl menuRepositoryImpl, LanguageChooser languageChooser) {
        this.c = menuRepositoryImpl;
        this.d = languageChooser;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        final RequestValues requestValues2 = (RequestValues) requestValues;
        this.d.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.menu.usecase.GetMenu.1
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                final GetMenu getMenu = GetMenu.this;
                final RequestValues requestValues3 = requestValues2;
                getMenu.getClass();
                if (requestValues3.d) {
                    getMenu.c.a();
                }
                getMenu.c.a(requestValues3.a, str, requestValues3.b, new LoadDataCallback<Menu>() { // from class: co.ujet.android.clean.domain.menu.usecase.GetMenu.2
                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a(Object obj) {
                        Menu menu = (Menu) obj;
                        menu.setChildren(MenuFilterFactory.a(requestValues3.c).a(menu.getChildren()));
                        GetMenu.this.b.a(new ResponseValue(menu));
                    }

                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a() {
                        GetMenu.this.b.onError();
                    }
                });
            }
        });
    }
}
