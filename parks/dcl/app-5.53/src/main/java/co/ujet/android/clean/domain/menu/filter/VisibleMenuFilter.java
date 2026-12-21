package co.ujet.android.clean.domain.menu.filter;

import android.text.TextUtils;
import co.ujet.android.clean.entity.menu.Menu;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class VisibleMenuFilter implements MenuFilter {
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    @Override // co.ujet.android.clean.domain.menu.filter.MenuFilter
    public final Menu[] a(Menu[] menuArr) {
        if (menuArr == null || menuArr.length == 0) {
            return new Menu[0];
        }
        ArrayList arrayList = new ArrayList();
        for (Menu menu : menuArr) {
            if (!menu.isLeafMenu()) {
                menu.setChildren(a(menu.getChildren()));
            }
            if (!menu.isHidden() && !TextUtils.isEmpty(menu.getName())) {
                if (menu.isLeafMenu()) {
                    if ((menu.getRedirect() != null && menu.getRedirect().b()) || menu.getEnabledChannels().size() > 0) {
                        arrayList.add(menu);
                    }
                } else if (menu.getChildren().length > 0) {
                    arrayList.add(menu);
                }
            }
        }
        return (Menu[]) arrayList.toArray(new Menu[arrayList.size()]);
    }
}
