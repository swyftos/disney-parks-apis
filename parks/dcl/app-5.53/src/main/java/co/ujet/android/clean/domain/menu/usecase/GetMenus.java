package co.ujet.android.clean.domain.menu.usecase;

import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.domain.menu.MenuRepository;
import co.ujet.android.clean.domain.menu.filter.MenuFilter;
import co.ujet.android.clean.domain.menu.filter.MenuFilterFactory;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuRoot;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetMenus extends UseCase<RequestValues, ResponseValue> {
    public final MenuRepository c;
    public final LanguageChooser d;
    public final LoadDataCallback e = new LoadDataCallback<MenuRoot>() { // from class: co.ujet.android.clean.domain.menu.usecase.GetMenus.2
        @Override // co.ujet.android.clean.domain.LoadDataCallback
        public final void a(Object obj) {
            Menu[] menuArrA;
            MenuRoot menuRoot = (MenuRoot) obj;
            MenuFilter menuFilterA = MenuFilterFactory.a(((RequestValues) GetMenus.this.a).d);
            if (menuRoot.b()) {
                if (menuRoot.a().length > 0) {
                    Menu menu = menuRoot.a()[0];
                    menu.setChildren(menuFilterA.a(menu.getChildren()));
                }
                menuArrA = menuRoot.a();
            } else {
                menuArrA = menuFilterA.a(menuRoot.a());
            }
            GetMenus.this.b.a(new ResponseValue(menuArrA, menuRoot.b()));
        }

        @Override // co.ujet.android.clean.domain.LoadDataCallback
        public final void a() {
            GetMenus.this.b.onError();
        }
    };

    public static final class RequestValues implements UseCase.RequestValues {
        public final boolean a;
        public final boolean b;
        public final String c;
        public final int d = 2;

        public RequestValues(boolean z, String str, boolean z2) {
            this.b = z;
            this.c = str;
            this.a = z2;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final Menu[] a;
        public final boolean b;

        public ResponseValue(Menu[] menuArr, boolean z) {
            this.a = menuArr;
            this.b = z;
        }
    }

    public GetMenus(MenuRepositoryImpl menuRepositoryImpl, LanguageChooser languageChooser) {
        this.c = menuRepositoryImpl;
        this.d = languageChooser;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        final RequestValues requestValues2 = (RequestValues) requestValues;
        this.d.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.menu.usecase.GetMenus.1
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                GetMenus getMenus = GetMenus.this;
                RequestValues requestValues3 = requestValues2;
                getMenus.getClass();
                if (requestValues3.b) {
                    getMenus.c.a();
                }
                if (requestValues3.a) {
                    getMenus.c.b(str, requestValues3.c, getMenus.e);
                } else {
                    getMenus.c.a(str, requestValues3.c, getMenus.e);
                }
            }
        });
    }
}
