package x60;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class d {
    public List<a> accommodations;
    public String arrivalDateTime;
    public String contactName;
    public String departureDateTime;
    public List<b> externalReferenceList;
    private e primaryGuest;
    public String reservationNumber;

    public static class a {
        public C0025d packageEntitlement;
        public Map<String, Integer> partyMix;
        public f room;
        public List<x60.b> transactionalGuestList;
        public g wdproResort;
    }

    public static class b {
        public String number;
        public String source;
        public String type;
    }

    public static class c {
        private String firstName;
        private String lastName;

        public String a() {
            return this.firstName;
        }

        public String b() {
            return this.lastName;
        }
    }

    /* JADX INFO: renamed from: x60.d$d, reason: collision with other inner class name */
    public static class C0025d {
        public String code;
        public String description;
        public Map<String, x60.c> links;
    }

    public static class e {
        private c name;
    }

    public static class f {
        public String description;
        public String typeCode;
    }

    public static class g {
        public Map<String, x60.c> links;
    }

    public c a() {
        e eVar = this.primaryGuest;
        if (eVar == null || eVar.name == null) {
            return null;
        }
        return this.primaryGuest.name;
    }
}
