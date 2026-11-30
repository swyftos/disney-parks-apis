package u00;

import android.content.res.Resources;
import rx.i;
import t00.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b {
    public static String a(Resources resources, int i, int i2) {
        int i3;
        if (i == 1) {
            i3 = i.opp_dine_cart_item_footer_type_meal;
        } else if (i != 2) {
            i3 = i != 3 ? i.opp_dine_cart_item_footer_type_meal : i.opp_dine_cart_item_footer_type_mug;
        } else {
            i3 = i.opp_dine_cart_item_footer_type_snack;
        }
        return resources.getQuantityString(i3, i2, Integer.valueOf(i2));
    }

    public static String b(Resources resources, j jVar) {
        return a(resources, jVar.d(), jVar.c());
    }
}
