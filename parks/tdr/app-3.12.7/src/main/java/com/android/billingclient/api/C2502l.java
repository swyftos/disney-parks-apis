package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2502l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f23609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f23611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f23613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f23614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f23615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f23616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f23617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f23618k;

    /* JADX INFO: renamed from: com.android.billingclient.api.l$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23620b;

        a(JSONObject jSONObject) throws JSONException {
            this.f23619a = jSONObject.getInt("commitmentPaymentsCount");
            this.f23620b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$b */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f23624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f23625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f23626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f23627g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Long f23628h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a f23629i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final d f23630j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final C0272b f23631k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f23632l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final c f23633m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final j0 f23634n;

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Integer f23635a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final C0271a f23636b;

            /* JADX INFO: renamed from: com.android.billingclient.api.l$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
            public static final class C0271a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f23637a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f23638b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final String f23639c;

                C0271a(JSONObject jSONObject) {
                    this.f23637a = jSONObject.optString("formattedDiscountAmount");
                    this.f23638b = jSONObject.optLong("discountAmountMicros");
                    this.f23639c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            a(JSONObject jSONObject) throws JSONException {
                this.f23635a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f23636b = jSONObjectOptJSONObject != null ? new C0271a(jSONObjectOptJSONObject) : null;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class C0272b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f23640a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f23641b;

            C0272b(JSONObject jSONObject) throws JSONException {
                this.f23640a = jSONObject.getInt("maximumQuantity");
                this.f23641b = jSONObject.getInt("remainingQuantity");
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$c */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f23642a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f23643b;

            c(JSONObject jSONObject) throws JSONException {
                this.f23642a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f23643b = true == strOptString.isEmpty() ? null : strOptString;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$d */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Long f23644a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f23645b;

            d(JSONObject jSONObject) throws JSONException {
                this.f23644a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f23645b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        b(JSONObject jSONObject) throws JSONException {
            this.f23621a = jSONObject.optString("formattedPrice");
            this.f23622b = jSONObject.optLong("priceAmountMicros");
            this.f23623c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f23624d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f23625e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f23626f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f23627g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f23627g.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f23628h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f23629i = jSONObjectOptJSONObject == null ? null : new a(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f23630j = jSONObjectOptJSONObject2 == null ? null : new d(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f23631k = jSONObjectOptJSONObject3 == null ? null : new C0272b(jSONObjectOptJSONObject3);
            this.f23632l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f23633m = jSONObjectOptJSONObject5 == null ? null : new c(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f23634n = jSONObjectOptJSONObject6 != null ? new j0(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new d(jSONArrayOptJSONArray2);
        }

        public String a() {
            return this.f23624d;
        }

        public final j0 b() {
            return this.f23634n;
        }

        final String c() {
            return this.f23632l;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$c */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f23649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f23650e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f23651f;

        c(JSONObject jSONObject) {
            this.f23649d = jSONObject.optString("billingPeriod");
            this.f23648c = jSONObject.optString("priceCurrencyCode");
            this.f23646a = jSONObject.optString("formattedPrice");
            this.f23647b = jSONObject.optLong("priceAmountMicros");
            this.f23651f = jSONObject.optInt("recurrenceMode");
            this.f23650e = jSONObject.optInt("billingCycleCount");
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$d */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f23652a;

        d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new c(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f23652a = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$e */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final d f23656d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f23657e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a f23658f;

        e(JSONObject jSONObject) throws JSONException {
            this.f23653a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f23654b = true == strOptString.isEmpty() ? null : strOptString;
            this.f23655c = jSONObject.getString("offerIdToken");
            this.f23656d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f23658f = jSONObjectOptJSONObject != null ? new a(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new c(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f23657e = arrayList;
        }
    }

    C2502l(String str) throws JSONException {
        this.f23608a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f23609b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f23610c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f23611d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f23612e = jSONObject.optString("title");
        this.f23613f = jSONObject.optString("name");
        this.f23614g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f23615h = jSONObject.optString("skuDetailsToken");
        this.f23616i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new e(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f23617j = arrayList;
        } else {
            this.f23617j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f23609b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f23609b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new b(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f23618k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f23618k = null;
        } else {
            arrayList2.add(new b(jSONObjectOptJSONObject));
            this.f23618k = arrayList2;
        }
    }

    public b a() {
        List list = this.f23618k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    public List<b> b() {
        return this.f23618k;
    }

    public String c() {
        return this.f23610c;
    }

    public String d() {
        return this.f23611d;
    }

    public List<e> e() {
        return this.f23617j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2502l) {
            return TextUtils.equals(this.f23608a, ((C2502l) obj).f23608a);
        }
        return false;
    }

    public final String f() {
        return this.f23609b.optString("packageName");
    }

    final String g() {
        return this.f23615h;
    }

    public String h() {
        return this.f23616i;
    }

    public int hashCode() {
        return this.f23608a.hashCode();
    }

    final List i() {
        return this.f23618k;
    }

    public String toString() {
        List list = this.f23617j;
        return "ProductDetails{jsonString='" + this.f23608a + "', parsedJson=" + this.f23609b.toString() + ", productId='" + this.f23610c + "', productType='" + this.f23611d + "', title='" + this.f23612e + "', productDetailsToken='" + this.f23615h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
