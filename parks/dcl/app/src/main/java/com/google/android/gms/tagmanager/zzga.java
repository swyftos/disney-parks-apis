package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzga implements DataLayer.zzb {
    private final /* synthetic */ TagManager zzalh;

    zzga(TagManager tagManager) {
        this.zzalh = tagManager;
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzb
    public final void zzc(Map<String, Object> map) {
        Object obj = map.get("event");
        if (obj != null) {
            this.zzalh.zzbl(obj.toString());
        }
    }
}
