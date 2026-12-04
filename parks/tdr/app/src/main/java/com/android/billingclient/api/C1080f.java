package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1080f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f14093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.z f14094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f14095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14096g;

    /* JADX INFO: renamed from: com.android.billingclient.api.f$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f14099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f14100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f14101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c.a f14102f;

        /* synthetic */ a(Y y4) {
            c.a aVarA = c.a();
            c.a.b(aVarA);
            this.f14102f = aVarA;
        }

        public C1080f a() {
            ArrayList arrayList = this.f14100d;
            boolean z4 = true;
            boolean z5 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            List list = this.f14099c;
            boolean z6 = (list == null || list.isEmpty()) ? false : true;
            if (!z5 && !z6) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z5 && z6) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            Y y4 = null;
            if (!z5) {
                List list2 = this.f14099c;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((b) it.next()) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f14100d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f14100d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f14100d.get(0);
                    String strB = skuDetails.b();
                    ArrayList arrayList2 = this.f14100d;
                    int size = arrayList2.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList2.get(i5);
                        if (!strB.equals("play_pass_subs") && !skuDetails2.b().equals("play_pass_subs") && !strB.equals(skuDetails2.b())) {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String strF = skuDetails.f();
                    ArrayList arrayList3 = this.f14100d;
                    int size2 = arrayList3.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList3.get(i6);
                        if (!strB.equals("play_pass_subs") && !skuDetails3.b().equals("play_pass_subs") && !strF.equals(skuDetails3.f())) {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
            }
            C1080f c1080f = new C1080f(y4);
            if ((!z5 || ((SkuDetails) this.f14100d.get(0)).f().isEmpty()) && (!z6 || ((b) this.f14099c.get(0)).b().f().isEmpty())) {
                z4 = false;
            }
            c1080f.f14090a = z4;
            c1080f.f14091b = this.f14097a;
            c1080f.f14092c = this.f14098b;
            c1080f.f14093d = this.f14102f.a();
            ArrayList arrayList4 = this.f14100d;
            c1080f.f14095f = arrayList4 != null ? new ArrayList(arrayList4) : new ArrayList();
            c1080f.f14096g = this.f14101e;
            List list3 = this.f14099c;
            c1080f.f14094e = list3 != null ? com.google.android.gms.internal.play_billing.z.s(list3) : com.google.android.gms.internal.play_billing.z.t();
            return c1080f;
        }

        public a b(List<b> list) {
            this.f14099c = new ArrayList(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.f$b */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1086l f14103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f14104b;

        /* JADX INFO: renamed from: com.android.billingclient.api.f$b$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private C1086l f14105a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f14106b;

            /* synthetic */ a(Y y4) {
            }

            public b a() {
                com.google.android.gms.internal.play_billing.m.c(this.f14105a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            public a b(C1086l c1086l) {
                this.f14105a = c1086l;
                if (c1086l.a() != null) {
                    c1086l.a().getClass();
                    C1086l.b bVarA = c1086l.a();
                    if (bVarA.a() != null) {
                        this.f14106b = bVarA.a();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, Y y4) {
            this.f14103a = aVar.f14105a;
            this.f14104b = aVar.f14106b;
        }

        public static a a() {
            return new a(null);
        }

        public final C1086l b() {
            return this.f14103a;
        }

        public final String c() {
            return this.f14104b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.f$c */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14109c = 0;

        /* JADX INFO: renamed from: com.android.billingclient.api.f$c$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f14110a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f14111b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f14112c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f14113d = 0;

            /* synthetic */ a(Y y4) {
            }

            static /* synthetic */ a b(a aVar) {
                aVar.f14112c = true;
                return aVar;
            }

            public c a() {
                boolean z4 = true;
                Y y4 = null;
                if (TextUtils.isEmpty(this.f14110a) && TextUtils.isEmpty(null)) {
                    z4 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f14111b);
                if (z4 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f14112c && !z4 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                c cVar = new c(y4);
                cVar.f14107a = this.f14110a;
                cVar.f14109c = this.f14113d;
                cVar.f14108b = this.f14111b;
                return cVar;
            }
        }

        /* synthetic */ c(Y y4) {
        }

        public static a a() {
            return new a(null);
        }

        final int b() {
            return this.f14109c;
        }

        final String c() {
            return this.f14107a;
        }

        final String d() {
            return this.f14108b;
        }
    }

    /* synthetic */ C1080f(Y y4) {
    }

    public static a a() {
        return new a(null);
    }

    public int b() {
        return 0;
    }

    public final int c() {
        return this.f14093d.b();
    }

    public long d() {
        return 0L;
    }

    final C1081g e() {
        C1086l.b next;
        if (this.f14094e.isEmpty()) {
            return c0.f14069i;
        }
        b bVar = (b) this.f14094e.get(0);
        for (int i5 = 1; i5 < this.f14094e.size(); i5++) {
            b bVar2 = (b) this.f14094e.get(i5);
            if (!bVar2.b().d().equals(bVar.b().d()) && !bVar2.b().d().equals("play_pass_subs")) {
                return c0.a(5, "All products should have same ProductType.");
            }
        }
        String strF = bVar.b().f();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        com.google.android.gms.internal.play_billing.z zVar = this.f14094e;
        int size = zVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar3 = (b) zVar.get(i6);
            if (bVar3.b().e() != null && bVar3.c() == null) {
                return c0.a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", bVar3.b().c()));
            }
            if (map.containsKey(bVar3.b().c())) {
                return c0.a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", bVar3.b().c()));
            }
            map.put(bVar3.b().c(), bVar3);
            if (!bVar.b().d().equals("play_pass_subs") && !bVar3.b().d().equals("play_pass_subs") && !strF.equals(bVar3.b().f())) {
                return c0.a(5, "All products must have the same package name.");
            }
        }
        for (String str : hashSet) {
            if (map.containsKey(str)) {
                return c0.a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        List<C1086l.b> listB = bVar.b().b();
        String strC = bVar.c();
        if (strC != null && listB != null) {
            Iterator<C1086l.b> it = listB.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!strC.equals(next.a()));
            if (next != null && next.b() != null) {
                return c0.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return c0.f14069i;
    }

    public final String f() {
        return this.f14091b;
    }

    public final String g() {
        return this.f14092c;
    }

    public String h() {
        return null;
    }

    public final String i() {
        return this.f14093d.c();
    }

    public final String j() {
        return this.f14093d.d();
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f14095f);
        return arrayList;
    }

    public final List l() {
        return this.f14094e;
    }

    public final boolean t() {
        return this.f14096g;
    }

    final boolean u() {
        if (this.f14091b != null || this.f14092c != null || this.f14093d.d() != null || this.f14093d.b() != 0 || this.f14090a || this.f14096g) {
            return true;
        }
        com.google.android.gms.internal.play_billing.z zVar = this.f14094e;
        if (zVar != null) {
            int size = zVar.size();
            for (int i5 = 0; i5 < size; i5++) {
            }
        }
        return false;
    }
}
