package co.ujet.android.clean.data.menu;

import co.ujet.android.clean.data.menu.source.MenuLocalDataSource;
import co.ujet.android.clean.data.menu.source.MenuRemoteDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.menu.MenuRepository;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuRoot;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MenuRepositoryImpl implements MenuRepository {
    public static WeakReference d;
    public final MenuDataSource a;
    public final MenuDataSource b;
    public boolean c = true;

    public MenuRepositoryImpl(MenuLocalDataSource menuLocalDataSource, MenuRemoteDataSource menuRemoteDataSource) {
        this.a = menuLocalDataSource;
        this.b = menuRemoteDataSource;
    }

    public static Menu a(Menu[] menuArr, int i) {
        if (menuArr != null && menuArr.length != 0) {
            for (Menu menu : menuArr) {
                if (menu.getId() == i) {
                    return menu;
                }
                Menu menuA = a(menu.getChildren(), i);
                if (menuA != null) {
                    return menuA;
                }
            }
        }
        return null;
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void b(String str, String str2, final LoadDataCallback loadDataCallback) {
        this.a.a(str, str2, new LoadDataCallback<MenuRoot>() { // from class: co.ujet.android.clean.data.menu.MenuRepositoryImpl.4
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                loadDataCallback.a((MenuRoot) obj);
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                loadDataCallback.a();
            }
        });
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void c(String str, String str2, LoadDataCallback loadDataCallback) {
        int iB = this.a.b(str2);
        if (iB == 0) {
            loadDataCallback.a();
        } else {
            a(iB, str, str2, loadDataCallback);
        }
    }

    public final void d(String str, String str2, LoadDataCallback loadDataCallback) {
        this.b.a(str, str2, new AnonymousClass5(str, str2, loadDataCallback));
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void a(final int i, final String str, final String str2, final LoadDataCallback loadDataCallback) {
        if (this.c) {
            b(i, str, str2, loadDataCallback);
        } else {
            this.a.a(str, str2, new LoadDataCallback<MenuRoot>() { // from class: co.ujet.android.clean.data.menu.MenuRepositoryImpl.1
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    MenuRepositoryImpl menuRepositoryImpl = MenuRepositoryImpl.this;
                    Menu[] menuArrA = ((MenuRoot) obj).a();
                    int i2 = i;
                    menuRepositoryImpl.getClass();
                    Menu menuA = MenuRepositoryImpl.a(menuArrA, i2);
                    if (menuA != null) {
                        loadDataCallback.a(menuA);
                    } else {
                        MenuRepositoryImpl.this.b(i, str, str2, loadDataCallback);
                    }
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    MenuRepositoryImpl.this.b(i, str, str2, loadDataCallback);
                }
            });
        }
    }

    public final void b(final int i, String str, final String str2, final LoadDataCallback loadDataCallback) {
        this.b.a(str, str2, new AnonymousClass5(str, str2, new LoadDataCallback<MenuRoot>() { // from class: co.ujet.android.clean.data.menu.MenuRepositoryImpl.2
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                MenuRepositoryImpl menuRepositoryImpl = MenuRepositoryImpl.this;
                Menu[] menuArrA = ((MenuRoot) obj).a();
                int i2 = i;
                menuRepositoryImpl.getClass();
                Menu menuA = MenuRepositoryImpl.a(menuArrA, i2);
                if (menuA != null) {
                    loadDataCallback.a(menuA);
                } else {
                    MenuRepositoryImpl.this.a.a(str2);
                    loadDataCallback.a();
                }
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                loadDataCallback.a();
            }
        }));
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void a(final String str, final String str2, final LoadDataCallback loadDataCallback) {
        if (this.c) {
            this.b.a(str, str2, new AnonymousClass5(str, str2, loadDataCallback));
        } else {
            this.a.a(str, str2, new LoadDataCallback<MenuRoot>() { // from class: co.ujet.android.clean.data.menu.MenuRepositoryImpl.3
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    loadDataCallback.a((MenuRoot) obj);
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    MenuRepositoryImpl.this.d(str, str2, loadDataCallback);
                }
            });
        }
    }

    /* JADX INFO: renamed from: co.ujet.android.clean.data.menu.MenuRepositoryImpl$5, reason: invalid class name */
    class AnonymousClass5 implements LoadDataCallback<MenuRoot> {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ LoadDataCallback c;

        public AnonymousClass5(String str, String str2, LoadDataCallback loadDataCallback) {
            this.a = str;
            this.b = str2;
            this.c = loadDataCallback;
        }

        @Override // co.ujet.android.clean.domain.LoadDataCallback
        public final void a(Object obj) {
            MenuRoot menuRoot = (MenuRoot) obj;
            MenuRepositoryImpl menuRepositoryImpl = MenuRepositoryImpl.this;
            String str = this.a;
            String str2 = this.b;
            menuRepositoryImpl.c = false;
            menuRepositoryImpl.a.a(str, menuRoot, str2);
            this.c.a(menuRoot);
        }

        @Override // co.ujet.android.clean.domain.LoadDataCallback
        public final void a() {
            this.c.a();
        }
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void a(String str, LoadDataCallback loadDataCallback) {
        int iB = this.a.b(str);
        if (iB == 0) {
            loadDataCallback.a();
        } else {
            loadDataCallback.a(Integer.valueOf(iB));
        }
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void a() {
        this.c = true;
    }

    @Override // co.ujet.android.clean.domain.menu.MenuRepository
    public final void a(int i, String str) {
        this.a.a(i, str);
    }
}
