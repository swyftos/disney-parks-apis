package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class w1 extends ti.a {

    @NotNull
    public final JSONObject n;

    public static final class a extends ti.a.AbstractC0313a<w1> {

        @NotNull
        public JSONObject k;

        public a() {
            super(16);
            this.k = new JSONObject();
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new w1(this);
        }

        @NotNull
        public final void t(@NotNull ei.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "transaction");
            cj.c cVar = new cj.c("TransactionEventBuilder");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("vl", fVar.getValue());
                jSONObject.put("cu", fVar.getCurrency());
                if (fVar.getId() != null) {
                    jSONObject.put("id", fVar.getId());
                }
                this.k = jSONObject;
            } catch (JSONException e) {
                wd.a(cVar, "Not valid transaction JSON", e);
                throw new IllegalArgumentException("Invalid transaction");
            }
        }
    }

    public w1(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ti.a
    public final void m() {
        double dOptDouble = this.n.optDouble("vl", 0.0d);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dOptDouble)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        int iOptInt = this.n.optInt("cu", 0);
        String strOptString = this.n.optString("id", ResidentOffersDataFactory.EMPTY_STRING);
        ti.a.INSTANCE.a().j("Transaction - Value: " + str + " - Currency: " + iOptInt + " - ID: " + strOptString);
    }
}
