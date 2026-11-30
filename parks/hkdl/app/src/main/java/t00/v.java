package t00;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class v extends ru.b implements Comparable<v> {
    private List<v> allModifiersInCurrentCardForAccessibility;
    private final String id;
    private final boolean isComboMeal;
    private final boolean isParentItem;
    private final String modifierName;
    private final int price;
    private final String productName;
    private final int type;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(v vVar) {
        if (this.type != vVar.h()) {
            return this.type - vVar.h();
        }
        boolean z = this.isParentItem;
        boolean z2 = vVar.isParentItem;
        if (z == z2) {
            return vVar.f() - this.price;
        }
        return z2 ? 1 : -1;
    }

    public List<v> d() {
        return this.allModifiersInCurrentCardForAccessibility;
    }

    public String e(Context context) {
        String str = this.modifierName;
        if (str != null && this.productName == null) {
            return str;
        }
        if (str == null) {
            return "";
        }
        return 2 == this.type ? context.getString(rx.j.opp_dine_receipt_optional_modifier_label_format, str, this.productName) : context.getString(rx.j.opp_dine_receipt_required_modifier_label_format, this.productName);
    }

    public int f() {
        return this.price;
    }

    public String g(Context context) {
        return v00.h.d(context, this.price);
    }

    public String getId() {
        return this.id;
    }

    public int getViewType() {
        return 2012;
    }

    public int h() {
        return this.type;
    }

    public boolean j() {
        return !hy.a.b(this.allModifiersInCurrentCardForAccessibility);
    }

    public boolean l() {
        return this.isComboMeal;
    }
}
