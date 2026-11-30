package com.looksery.sdk.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class StickerMegapack {
    private final Map<String, List<String>> mStickerMap;

    private StickerMegapack(Map<String, List<String>> map) {
        this.mStickerMap = map;
    }

    public static StickerMegapack withStickerPack(String str, List<String> list) {
        HashMap map = new HashMap(1);
        map.put(str, list);
        return new StickerMegapack(map);
    }

    public StickerMegapack addStickerPack(String str, List<String> list) {
        HashMap map = new HashMap(this.mStickerMap);
        map.put(str, list);
        return new StickerMegapack(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StickerMegapack.class == obj.getClass()) {
            StickerMegapack stickerMegapack = (StickerMegapack) obj;
            Map<String, List<String>> map = this.mStickerMap;
            if (map != null) {
                return map.equals(stickerMegapack.mStickerMap);
            }
            if (stickerMegapack.mStickerMap == null) {
                return true;
            }
        }
        return false;
    }

    public String[] getPackIds() {
        Set<String> setKeySet = this.mStickerMap.keySet();
        return (String[]) setKeySet.toArray(new String[setKeySet.size()]);
    }

    public String[] getStickersForId(String str) {
        List<String> list = this.mStickerMap.get(str);
        return (String[]) list.toArray(new String[list.size()]);
    }

    public int hashCode() {
        Map<String, List<String>> map = this.mStickerMap;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "StickerMegapack{mStickerMap=" + this.mStickerMap + '}';
    }
}
