package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.api.model.Transaction;
import com.contentsquare.android.core.features.logging.Logger;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class G7 extends AbstractC0164e {

    @NotNull
    public final JSONObject m;

    public static final class a extends AbstractC0164e.a<G7> {

        @NotNull
        public JSONObject k;

        public a() {
            super(16);
            this.k = new JSONObject();
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new G7(this);
        }

        @NotNull
        public final void a(@NotNull Transaction transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Logger logger = new Logger("TransactionEventBuilder");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("vl", transaction.getValue());
                jSONObject.put("cu", transaction.getCurrency());
                if (transaction.getId() != null) {
                    jSONObject.put(DatabaseConstants.ID_FIELD, transaction.getId());
                }
                this.k = jSONObject;
            } catch (JSONException e) {
                Q2.a(logger, "Not valid transaction JSON", e);
                throw new IllegalArgumentException("Invalid transaction");
            }
        }
    }

    public G7(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        double dOptDouble = this.m.optDouble("vl", 0.0d);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dOptDouble)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        int iOptInt = this.m.optInt("cu", 0);
        String strOptString = this.m.optString(DatabaseConstants.ID_FIELD, "");
        AbstractC0164e.l.i("Transaction - Value: " + str + " - Currency: " + iOptInt + " - ID: " + strOptString);
    }
}
