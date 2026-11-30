package com.disney.wdpro.support.permissions;

import com.disney.wdpro.commons.permissions.Permissions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B;\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/permissions/PermissionsDialogs;", "", "permissionsDialogs", "", "", "Lcom/disney/wdpro/support/permissions/PermissionDialogConfig;", "defaultPermissionsDialog", "shouldShowDefaultDialog", "", "(Ljava/util/Map;Ljava/util/Map;Z)V", "getShouldShowDefaultDialog", "()Z", "addDefaultDialogForPermission", "", "permission", "Lcom/disney/wdpro/commons/permissions/Permissions;", "config", "addDialogForPermission", "getDefaultDialogForPermission", "getDialogForPermission", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PermissionsDialogs {
    private final Map<String, PermissionDialogConfig> defaultPermissionsDialog;
    private final Map<String, PermissionDialogConfig> permissionsDialogs;
    private final boolean shouldShowDefaultDialog;

    public PermissionsDialogs() {
        this(null, null, false, 7, null);
    }

    public PermissionsDialogs(Map<String, PermissionDialogConfig> map, Map<String, PermissionDialogConfig> map2, boolean z) {
        Intrinsics.checkNotNullParameter(map, "permissionsDialogs");
        Intrinsics.checkNotNullParameter(map2, "defaultPermissionsDialog");
        this.permissionsDialogs = map;
        this.defaultPermissionsDialog = map2;
        this.shouldShowDefaultDialog = z;
    }

    public /* synthetic */ PermissionsDialogs(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : linkedHashMap, (i & 2) != 0 ? new LinkedHashMap() : linkedHashMap2, (i & 4) != 0 ? true : z);
    }

    public final boolean getShouldShowDefaultDialog() {
        return this.shouldShowDefaultDialog;
    }

    public final void addDialogForPermission(Permissions permission, PermissionDialogConfig config) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(config, "config");
        this.permissionsDialogs.put(permission.getPermissionName(), config);
    }

    public final PermissionDialogConfig getDialogForPermission(Permissions permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.permissionsDialogs.get(permission.getPermissionName());
    }

    public final void addDefaultDialogForPermission(Permissions permission, PermissionDialogConfig config) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(config, "config");
        this.defaultPermissionsDialog.put(permission.getPermissionName(), config);
    }

    public final PermissionDialogConfig getDefaultDialogForPermission(Permissions permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.defaultPermissionsDialog.get(permission.getPermissionName());
    }
}
