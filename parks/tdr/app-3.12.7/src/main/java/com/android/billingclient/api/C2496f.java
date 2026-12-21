package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractC3091z;
import com.google.android.gms.internal.play_billing.C3027m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2496f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f23571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC3091z f23572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f23573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23574g;

    /* JADX INFO: renamed from: com.android.billingclient.api.f$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f23576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f23577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f23578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f23579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c.a f23580f;

        /* synthetic */ a(Y y10) {
            c.a aVarA = c.a();
            c.a.b(aVarA);
            this.f23580f = aVarA;
        }

        public C2496f a() {
            ArrayList arrayList = this.f23578d;
            boolean z10 = true;
            boolean z11 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            List list = this.f23577c;
            boolean z12 = (list == null || list.isEmpty()) ? false : true;
            if (!z11 && !z12) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z11 && z12) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            Y y10 = null;
            if (!z11) {
                List list2 = this.f23577c;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((b) it.next()) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f23578d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f23578d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f23578d.get(0);
                    String strB = skuDetails.b();
                    ArrayList arrayList2 = this.f23578d;
                    int size = arrayList2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList2.get(i10);
                        if (!strB.equals("play_pass_subs") && !skuDetails2.b().equals("play_pass_subs") && !strB.equals(skuDetails2.b())) {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String strF = skuDetails.f();
                    ArrayList arrayList3 = this.f23578d;
                    int size2 = arrayList3.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList3.get(i11);
                        if (!strB.equals("play_pass_subs") && !skuDetails3.b().equals("play_pass_subs") && !strF.equals(skuDetails3.f())) {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
            }
            C2496f c2496f = new C2496f(y10);
            if ((!z11 || ((SkuDetails) this.f23578d.get(0)).f().isEmpty()) && (!z12 || ((b) this.f23577c.get(0)).b().f().isEmpty())) {
                z10 = false;
            }
            c2496f.f23568a = z10;
            c2496f.f23569b = this.f23575a;
            c2496f.f23570c = this.f23576b;
            c2496f.f23571d = this.f23580f.a();
            ArrayList arrayList4 = this.f23578d;
            c2496f.f23573f = arrayList4 != null ? new ArrayList(arrayList4) : new ArrayList();
            c2496f.f23574g = this.f23579e;
            List list3 = this.f23577c;
            c2496f.f23572e = list3 != null ? AbstractC3091z.s(list3) : AbstractC3091z.t();
            return c2496f;
        }

        public a b(List<b> list) {
            this.f23577c = new ArrayList(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.f$b */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2502l f23581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23582b;

        /* JADX INFO: renamed from: com.android.billingclient.api.f$b$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private C2502l f23583a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f23584b;

            /* synthetic */ a(Y y10) {
            }

            public b a() {
                C3027m.c(this.f23583a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            public a b(C2502l c2502l) {
                this.f23583a = c2502l;
                if (c2502l.a() != null) {
                    c2502l.a().getClass();
                    C2502l.b bVarA = c2502l.a();
                    if (bVarA.a() != null) {
                        this.f23584b = bVarA.a();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, Y y10) {
            this.f23581a = aVar.f23583a;
            this.f23582b = aVar.f23584b;
        }

        public static a a() {
            return new a(null);
        }

        public final C2502l b() {
            return this.f23581a;
        }

        public final String c() {
            return this.f23582b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.f$c */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f23586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23587c = 0;

        /* JADX INFO: renamed from: com.android.billingclient.api.f$c$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f23588a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f23589b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f23590c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f23591d = 0;

            /* synthetic */ a(Y y10) {
            }

            static /* synthetic */ a b(a aVar) {
                aVar.f23590c = true;
                return aVar;
            }

            public c a() {
                boolean z10 = true;
                Y y10 = null;
                if (TextUtils.isEmpty(this.f23588a) && TextUtils.isEmpty(null)) {
                    z10 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f23589b);
                if (z10 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f23590c && !z10 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                c cVar = new c(y10);
                cVar.f23585a = this.f23588a;
                cVar.f23587c = this.f23591d;
                cVar.f23586b = this.f23589b;
                return cVar;
            }
        }

        /* synthetic */ c(Y y10) {
        }

        public static a a() {
            return new a(null);
        }

        final int b() {
            return this.f23587c;
        }

        final String c() {
            return this.f23585a;
        }

        final String d() {
            return this.f23586b;
        }
    }

    /* synthetic */ C2496f(Y y10) {
    }

    public static a a() {
        return new a(null);
    }

    public int b() {
        return 0;
    }

    public final int c() {
        return this.f23571d.b();
    }

    public long d() {
        return 0L;
    }

    final C2497g e() {
        C2502l.b next;
        if (this.f23572e.isEmpty()) {
            return c0.f23547i;
        }
        b bVar = (b) this.f23572e.get(0);
        for (int i10 = 1; i10 < this.f23572e.size(); i10++) {
            b bVar2 = (b) this.f23572e.get(i10);
            if (!bVar2.b().d().equals(bVar.b().d()) && !bVar2.b().d().equals("play_pass_subs")) {
                return c0.a(5, "All products should have same ProductType.");
            }
        }
        String strF = bVar.b().f();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        AbstractC3091z abstractC3091z = this.f23572e;
        int size = abstractC3091z.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar3 = (b) abstractC3091z.get(i11);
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
        List<C2502l.b> listB = bVar.b().b();
        String strC = bVar.c();
        if (strC != null && listB != null) {
            Iterator<C2502l.b> it = listB.iterator();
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
        return c0.f23547i;
    }

    public final String f() {
        return this.f23569b;
    }

    public final String g() {
        return this.f23570c;
    }

    public String h() {
        return null;
    }

    public final String i() {
        return this.f23571d.c();
    }

    public final String j() {
        return this.f23571d.d();
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f23573f);
        return arrayList;
    }

    public final List l() {
        return this.f23572e;
    }

    public final boolean t() {
        return this.f23574g;
    }

    final boolean u() {
        if (this.f23569b != null || this.f23570c != null || this.f23571d.d() != null || this.f23571d.b() != 0 || this.f23568a || this.f23574g) {
            return true;
        }
        AbstractC3091z abstractC3091z = this.f23572e;
        if (abstractC3091z != null) {
            int size = abstractC3091z.size();
            for (int i10 = 0; i10 < size; i10++) {
            }
        }
        return false;
    }
}
