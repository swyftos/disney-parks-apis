package bo.app;

import com.braze.models.outgoing.BrazeProperties;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class d4 extends m6 {
    private final String f;

    public d4(String str, BrazeProperties brazeProperties, x1 x1Var) {
        super(brazeProperties, x1Var);
        this.f = str;
    }

    @Override // bo.app.u2
    public String d() {
        return "purchase";
    }

    public String f() {
        return this.f;
    }
}
