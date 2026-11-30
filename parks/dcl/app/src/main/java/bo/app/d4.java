package bo.app;

import com.braze.models.outgoing.BrazeProperties;
import com.google.android.gms.analytics.ecommerce.ProductAction;

/* JADX INFO: loaded from: classes2.dex */
public class d4 extends m6 {
    private final String f;

    public d4(String str, BrazeProperties brazeProperties, x1 x1Var) {
        super(brazeProperties, x1Var);
        this.f = str;
    }

    @Override // bo.app.u2
    public String d() {
        return ProductAction.ACTION_PURCHASE;
    }

    public String f() {
        return this.f;
    }
}
