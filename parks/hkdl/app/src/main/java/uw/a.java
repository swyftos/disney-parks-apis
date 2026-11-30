package uw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class a {
    private static a instance;

    private a() {
    }

    public static a b() {
        if (instance == null) {
            instance = new a();
        }
        return instance;
    }

    public final String a(String str) {
        try {
            return ap.e.INSTANCE.e(str, "com.disney.wdpro.itinerary_cache");
        } catch (Exception e) {
            e.getCause();
            e.getMessage();
            return null;
        }
    }
}
