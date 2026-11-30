package i30;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class j implements g {
    private String characterSet;
    private Collection<vd0.a> decodeFormats;
    private Map<vd0.e, ?> hints;
    private int scanType;

    public j() {
    }

    @Override // i30.g
    public f a(Map<vd0.e, ?> map) {
        EnumMap enumMap = new EnumMap(vd0.e.class);
        enumMap.putAll(map);
        Map<vd0.e, ?> map2 = this.hints;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<vd0.a> collection = this.decodeFormats;
        if (collection != null) {
            enumMap.put(vd0.e.POSSIBLE_FORMATS, collection);
        }
        String str = this.characterSet;
        if (str != null) {
            enumMap.put(vd0.e.CHARACTER_SET, str);
        }
        vd0.k kVar = new vd0.k();
        kVar.e(enumMap);
        int i = this.scanType;
        if (i == 0) {
            return new f(kVar);
        }
        if (i != 1) {
            return i != 2 ? new f(kVar) : new o(kVar);
        }
        return new n(kVar);
    }

    public j(Collection<vd0.a> collection, Map<vd0.e, ?> map, String str, int i) {
        this.decodeFormats = collection;
        this.hints = map;
        this.characterSet = str;
        this.scanType = i;
    }
}
