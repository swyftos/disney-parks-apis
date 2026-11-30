package com.disney.hkdlfulfillment.view.order.detail;

import android.os.Bundle;
import androidx.navigation.m1;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class c {

    public static class a implements m1 {
        private final HashMap a;

        public String a() {
            return (String) this.a.get("displayAmount");
        }

        public String b() {
            return (String) this.a.get("transactionId");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a.containsKey("displayAmount") != aVar.a.containsKey("displayAmount")) {
                return false;
            }
            if (a() == null ? aVar.a() != null : !a().equals(aVar.a())) {
                return false;
            }
            if (this.a.containsKey("transactionId") != aVar.a.containsKey("transactionId")) {
                return false;
            }
            if (b() == null ? aVar.b() == null : b().equals(aVar.b())) {
                return getActionId() == aVar.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return zk.c.b;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.a.containsKey("displayAmount")) {
                bundle.putString("displayAmount", (String) this.a.get("displayAmount"));
            }
            if (this.a.containsKey("transactionId")) {
                bundle.putString("transactionId", (String) this.a.get("transactionId"));
            }
            return bundle;
        }

        public int hashCode() {
            return (((((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() != null ? b().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionOrderHistoryDetailFragmentToPaymentSuccessFragment(actionId=" + getActionId() + "){displayAmount=" + a() + ", transactionId=" + b() + "}";
        }

        private a(String str, String str2) {
            HashMap map = new HashMap();
            this.a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"displayAmount\" is marked as non-null but was passed a null value.");
            }
            map.put("displayAmount", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"transactionId\" is marked as non-null but was passed a null value.");
            }
            map.put("transactionId", str2);
        }
    }

    public static class b implements m1 {
        private final HashMap a;

        public String a() {
            return (String) this.a.get("listOfTripleTitleNameContent");
        }

        public String b() {
            return (String) this.a.get("maintenanceDomain");
        }

        public String c() {
            return (String) this.a.get("title");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a.containsKey("listOfTripleTitleNameContent") != bVar.a.containsKey("listOfTripleTitleNameContent")) {
                return false;
            }
            if (a() == null ? bVar.a() != null : !a().equals(bVar.a())) {
                return false;
            }
            if (this.a.containsKey("title") != bVar.a.containsKey("title")) {
                return false;
            }
            if (c() == null ? bVar.c() != null : !c().equals(bVar.c())) {
                return false;
            }
            if (this.a.containsKey("maintenanceDomain") != bVar.a.containsKey("maintenanceDomain")) {
                return false;
            }
            if (b() == null ? bVar.b() == null : b().equals(bVar.b())) {
                return getActionId() == bVar.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return zk.c.c;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.a.containsKey("listOfTripleTitleNameContent")) {
                bundle.putString("listOfTripleTitleNameContent", (String) this.a.get("listOfTripleTitleNameContent"));
            }
            if (this.a.containsKey("title")) {
                bundle.putString("title", (String) this.a.get("title"));
            }
            if (this.a.containsKey("maintenanceDomain")) {
                bundle.putString("maintenanceDomain", (String) this.a.get("maintenanceDomain"));
            }
            return bundle;
        }

        public int hashCode() {
            return (((((((a() != null ? a().hashCode() : 0) + 31) * 31) + (c() != null ? c().hashCode() : 0)) * 31) + (b() != null ? b().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionOrderHistoryDetailFragmentToTextIconListFragment(actionId=" + getActionId() + "){listOfTripleTitleNameContent=" + a() + ", title=" + c() + ", maintenanceDomain=" + b() + "}";
        }

        private b(String str, String str2, String str3) {
            HashMap map = new HashMap();
            this.a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
            }
            map.put("listOfTripleTitleNameContent", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put("title", str2);
            map.put("maintenanceDomain", str3);
        }
    }

    public static a a(String str, String str2) {
        return new a(str, str2);
    }

    public static b b(String str, String str2, String str3) {
        return new b(str, str2, str3);
    }
}
