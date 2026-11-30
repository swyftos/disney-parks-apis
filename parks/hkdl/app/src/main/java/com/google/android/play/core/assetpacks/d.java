package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class d {
    public static d a(Bundle bundle, q1 q1Var, c3 c3Var, k0 k0Var) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        HashMap map = new HashMap();
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            String str = stringArrayList.get(i);
            map.put(str, AssetPackState.c(bundle, str, q1Var, c3Var, k0Var));
        }
        return new t0(bundle.getLong("total_bytes_to_download"), map);
    }

    public abstract Map<String, AssetPackState> b();

    public abstract long c();
}
