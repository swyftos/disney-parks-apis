package com.disney.wdpro.support.permission.checker;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class StrictChecker implements PermissionChecker {
    private boolean hasPermission(Context context, String str) {
        return true;
    }

    @Override // com.disney.wdpro.support.permission.checker.PermissionChecker
    public boolean hasPermission(Context context, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!hasPermission(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.support.permission.checker.PermissionChecker
    public boolean hasPermission(Context context, String... strArr) {
        for (String str : strArr) {
            if (!hasPermission(context, str)) {
                return false;
            }
        }
        return true;
    }
}
