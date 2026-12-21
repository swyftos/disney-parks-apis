package co.ujet.android.clean.domain.menu.filter;

import co.ujet.android.clean.entity.menu.Menu;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MenuFilterFactory {
    public static MenuFilter a(int i) {
        final ArrayList arrayList = new ArrayList();
        if ((i & 2) > 0) {
            arrayList.add(new VisibleMenuFilter());
        }
        return new MenuFilter() { // from class: co.ujet.android.clean.domain.menu.filter.MenuFilterFactory.1
            @Override // co.ujet.android.clean.domain.menu.filter.MenuFilter
            public final Menu[] a(Menu[] menuArr) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    menuArr = ((MenuFilter) it.next()).a(menuArr);
                }
                return menuArr;
            }
        };
    }
}
