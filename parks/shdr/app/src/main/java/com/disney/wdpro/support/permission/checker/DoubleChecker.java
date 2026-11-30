package com.disney.wdpro.support.permission.checker;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DoubleChecker implements PermissionChecker {
    private static final PermissionChecker STANDARD_CHECKER = new StandardChecker();
    private static final PermissionChecker STRICT_CHECKER = new StrictChecker();

    @Override // com.disney.wdpro.support.permission.checker.PermissionChecker
    public boolean hasPermission(Context context, List<String> list) {
        return STANDARD_CHECKER.hasPermission(context, list) && STRICT_CHECKER.hasPermission(context, list);
    }

    @Override // com.disney.wdpro.support.permission.checker.PermissionChecker
    public boolean hasPermission(Context context, String... strArr) {
        return STANDARD_CHECKER.hasPermission(context, strArr) && STRICT_CHECKER.hasPermission(context, strArr);
    }
}
