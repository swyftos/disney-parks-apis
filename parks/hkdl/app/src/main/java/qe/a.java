package qe;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private final String a;
    private final String b;

    private a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static a c(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new a((String) map.get(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME), (String) map.get("defType"));
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
