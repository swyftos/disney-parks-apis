package com.disney.wdpro.support.permission.action;

import com.disney.wdpro.support.permission.checker.PermissionChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface Request {
    Request displayTipDialog(PermissionModel permissionModel);

    Request onDenied(Action action);

    Request onGranted(Action action);

    Request permission(String... strArr);

    Request permission(String[]... strArr);

    Request setPermissionChecker(PermissionChecker permissionChecker);

    Request setWithoutPermissionModel(boolean z);

    void start();
}
