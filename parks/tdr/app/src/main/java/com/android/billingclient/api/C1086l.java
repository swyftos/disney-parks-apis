package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1086l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f14131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f14133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f14134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f14135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f14136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f14137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f14138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f14139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f14140k;

    /* JADX INFO: renamed from: com.android.billingclient.api.l$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14142b;

        a(JSONObject jSONObject) throws JSONException {
            this.f14141a = jSONObject.getInt("commitmentPaymentsCount");
            this.f14142b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$b */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f14146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f14147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f14148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f14149g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Long f14150h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a f14151i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final d f14152j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final C0151b f14153k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f14154l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final c f14155m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final j0 f14156n;

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Integer f14157a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final C0150a f14158b;

            /* JADX INFO: renamed from: com.android.billingclient.api.l$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
            public static final class C0150a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f14159a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f14160b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final String f14161c;

                C0150a(JSONObject jSONObject) {
                    this.f14159a = jSONObject.optString("formattedDiscountAmount");
                    this.f14160b = jSONObject.optLong("discountAmountMicros");
                    this.f14161c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            a(JSONObject jSONObject) throws JSONException {
                this.f14157a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f14158b = jSONObjectOptJSONObject != null ? new C0150a(jSONObjectOptJSONObject) : null;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class C0151b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f14162a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f14163b;

            C0151b(JSONObject jSONObject) throws JSONException {
                this.f14162a = jSONObject.getInt("maximumQuantity");
                this.f14163b = jSONObject.getInt("remainingQuantity");
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$c */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f14164a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f14165b;

            c(JSONObject jSONObject) throws JSONException {
                this.f14164a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f14165b = true == strOptString.isEmpty() ? null : strOptString;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.l$b$d */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Long f14166a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f14167b;

            d(JSONObject jSONObject) throws JSONException {
                this.f14166a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f14167b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        b(JSONObject jSONObject) throws JSONException {
            this.f14143a = jSONObject.optString("formattedPrice");
            this.f14144b = jSONObject.optLong("priceAmountMicros");
            this.f14145c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f14146d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f14147e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f14148f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f14149g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                    this.f14149g.add(jSONArrayOptJSONArray.getString(i5));
                }
            }
            this.f14150h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f14151i = jSONObjectOptJSONObject == null ? null : new a(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f14152j = jSONObjectOptJSONObject2 == null ? null : new d(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f14153k = jSONObjectOptJSONObject3 == null ? null : new C0151b(jSONObjectOptJSONObject3);
            this.f14154l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f14155m = jSONObjectOptJSONObject5 == null ? null : new c(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f14156n = jSONObjectOptJSONObject6 != null ? new j0(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new d(jSONArrayOptJSONArray2);
        }

        public String a() {
            return this.f14146d;
        }

        public final j0 b() {
            return this.f14156n;
        }

        final String c() {
            return this.f14154l;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$c */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f14171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f14172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f14173f;

        c(JSONObject jSONObject) {
            this.f14171d = jSONObject.optString("billingPeriod");
            this.f14170c = jSONObject.optString("priceCurrencyCode");
            this.f14168a = jSONObject.optString("formattedPrice");
            this.f14169b = jSONObject.optLong("priceAmountMicros");
            this.f14173f = jSONObject.optInt("recurrenceMode");
            this.f14172e = jSONObject.optInt("billingCycleCount");
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$d */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f14174a;

        d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new c(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f14174a = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.l$e */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f14176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final d f14178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f14179e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a f14180f;

        e(JSONObject jSONObject) throws JSONException {
            this.f14175a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f14176b = true == strOptString.isEmpty() ? null : strOptString;
            this.f14177c = jSONObject.getString("offerIdToken");
            this.f14178d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f14180f = jSONObjectOptJSONObject != null ? new a(jSONObjectOptJSONObject) : null;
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
                for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i5));
                }
            }
            this.f14179e = arrayList;
        }
    }

    C1086l(String str) throws JSONException {
        this.f14130a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f14131b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f14132c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f14133d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f14134e = jSONObject.optString("title");
        this.f14135f = jSONObject.optString("name");
        this.f14136g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f14137h = jSONObject.optString("skuDetailsToken");
        this.f14138i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                arrayList.add(new e(jSONArrayOptJSONArray.getJSONObject(i5)));
            }
            this.f14139j = arrayList;
        } else {
            this.f14139j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f14131b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f14131b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray2.length(); i6++) {
                arrayList2.add(new b(jSONArrayOptJSONArray2.getJSONObject(i6)));
            }
            this.f14140k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f14140k = null;
        } else {
            arrayList2.add(new b(jSONObjectOptJSONObject));
            this.f14140k = arrayList2;
        }
    }

    public b a() {
        List list = this.f14140k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    public List<b> b() {
        return this.f14140k;
    }

    public String c() {
        return this.f14132c;
    }

    public String d() {
        return this.f14133d;
    }

    public List<e> e() {
        return this.f14139j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1086l) {
            return TextUtils.equals(this.f14130a, ((C1086l) obj).f14130a);
        }
        return false;
    }

    public final String f() {
        return this.f14131b.optString("packageName");
    }

    final String g() {
        return this.f14137h;
    }

    public String h() {
        return this.f14138i;
    }

    public int hashCode() {
        return this.f14130a.hashCode();
    }

    final List i() {
        return this.f14140k;
    }

    public String toString() {
        List list = this.f14139j;
        return "ProductDetails{jsonString='" + this.f14130a + "', parsedJson=" + this.f14131b.toString() + ", productId='" + this.f14132c + "', productType='" + this.f14133d + "', title='" + this.f14134e + "', productDetailsToken='" + this.f14137h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
