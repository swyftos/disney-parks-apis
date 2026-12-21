package co.ujet.android.clean.domain.menu.usecase;

import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.domain.menu.MenuRepository;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuRoot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetMenuPath extends UseCase<RequestValues, ResponseValue> {
    public final MenuRepository c;
    public final LanguageChooser d;

    public static final class RequestValues implements UseCase.RequestValues {
        public final int a;
        public final String b;

        public RequestValues(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final String a;

        public ResponseValue(String str) {
            this.a = str;
        }
    }

    public GetMenuPath(MenuRepositoryImpl menuRepositoryImpl, LanguageChooser languageChooser) {
        this.c = menuRepositoryImpl;
        this.d = languageChooser;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    public final void a(List list) {
        String string;
        Object next;
        if (list == null || list.size() == 0) {
            this.b.onError();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            arrayList.add(((Menu) list.get(size)).getName());
        }
        Iterator it = arrayList.iterator();
        if (it == null) {
            string = null;
        } else if (it.hasNext()) {
            Object next2 = it.next();
            if (it.hasNext()) {
                StringBuilder sb = new StringBuilder(256);
                if (next2 != null) {
                    sb.append(next);
                } else {
                    sb.append(next2);
                    while (it.hasNext()) {
                        sb.append(" / ");
                        next = it.next();
                        if (next != null) {
                            sb.append(next);
                        }
                    }
                    string = sb.toString();
                }
            } else if (next2 == null) {
                string = "";
            } else {
                string = next2.toString();
            }
        } else {
            string = "";
        }
        this.b.a(new ResponseValue(string));
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        final RequestValues requestValues2 = (RequestValues) requestValues;
        this.d.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.menu.usecase.GetMenuPath.1
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                final GetMenuPath getMenuPath = GetMenuPath.this;
                final RequestValues requestValues3 = requestValues2;
                getMenuPath.c.a(str, requestValues3.b, new LoadDataCallback<MenuRoot>() { // from class: co.ujet.android.clean.domain.menu.usecase.GetMenuPath.2
                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a(Object obj) {
                        GetMenuPath getMenuPath2 = GetMenuPath.this;
                        Menu[] menuArrA = ((MenuRoot) obj).a();
                        int i = requestValues3.a;
                        getMenuPath2.getClass();
                        GetMenuPath.this.a(GetMenuPath.a(menuArrA, i));
                    }

                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a() {
                        GetMenuPath.this.a((List) null);
                    }
                });
            }
        });
    }

    public static List a(Menu[] menuArr, int i) {
        if (menuArr != null && menuArr.length != 0) {
            for (Menu menu : menuArr) {
                if (menu.getId() == i) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(menu);
                    return arrayList;
                }
                List listA = a(menu.getChildren(), i);
                if (listA != null) {
                    listA.add(menu);
                    return listA;
                }
            }
        }
        return null;
    }
}
