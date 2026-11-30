package x60;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class a {
    public C0024a eventDining;
    public Map<String, x60.c> links;
    public List<d> partyMembers;
    public String reservationNumber;
    public C0024a showDining;
    public String status;
    public C0024a tableDining;

    /* JADX INFO: renamed from: x60.a$a, reason: collision with other inner class name */
    public static class C0024a {
        public b enterpriseDiningFacility;
        public Map<String, Integer> partyMix;
        public String startDateTime;
        public f wdproEnterpriseDiningFacility;
    }

    public static class b {
        public Map<String, x60.c> links;
        public String name;
    }

    public static class c {
        public String type;
        public String value;
    }

    public static class d {
        public Map<String, x60.c> links;
        public e profile;
        public List<String> relationship;
        public String role;
    }

    public static class e {
        public int age;
        public String firstName;
        public List<c> guestIdentifiers;
        public String guestType;
        public String lastName;
        public String middleName;
        public String title;
    }

    public static class f {
        public String id;
        public Map<String, x60.c> links;
        public String name;
    }
}
