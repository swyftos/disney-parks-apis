package com.baidu.platform.comapi.d;

import com.baidu.mapapi.map.MapLanguage;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends a {
    private static volatile b c;

    private b() {
        super("map_language");
    }

    public static b e() {
        if (c != null) {
            return c;
        }
        synchronized (b.class) {
            try {
                if (c != null) {
                    return c;
                }
                c = new b();
                return c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(MapLanguage mapLanguage) {
        if (mapLanguage == null) {
            return;
        }
        b(mapLanguage.ordinal());
    }

    public void c() {
        b();
    }

    public MapLanguage d() {
        MapLanguage mapLanguage = MapLanguage.CHINESE;
        int iA = a(mapLanguage.ordinal());
        if (mapLanguage.ordinal() == iA) {
            return mapLanguage;
        }
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        if (mapLanguage2.ordinal() == iA) {
            return mapLanguage2;
        }
        throw new IllegalArgumentException();
    }
}
