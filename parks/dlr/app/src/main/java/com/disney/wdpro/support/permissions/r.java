package com.disney.wdpro.support.permissions;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/permissions/r;", "", "", "", "Lcom/disney/wdpro/support/permissions/p;", "permissionsDialogs", "defaultPermissionsDialog", "", "shouldShowDefaultDialog", "<init>", "(Ljava/util/Map;Ljava/util/Map;Z)V", "Ljm/f;", "permission", "config", "", "b", "(Ljm/f;Lcom/disney/wdpro/support/permissions/p;)V", "a", "c", "(Ljm/f;)Lcom/disney/wdpro/support/permissions/p;", "Ljava/util/Map;", "Z", "d", "()Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, PermissionDialogConfig> defaultPermissionsDialog;

    @NotNull
    private final Map<String, PermissionDialogConfig> permissionsDialogs;
    private final boolean shouldShowDefaultDialog;

    public r() {
        this(null, null, false, 7, null);
    }

    public final void a(@NotNull jm.f permission, @NotNull PermissionDialogConfig config) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(config, "config");
        this.defaultPermissionsDialog.put(permission.getPermissionName(), config);
    }

    public final void b(@NotNull jm.f permission, @NotNull PermissionDialogConfig config) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(config, "config");
        this.permissionsDialogs.put(permission.getPermissionName(), config);
    }

    @Nullable
    public final PermissionDialogConfig c(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return this.defaultPermissionsDialog.get(permission.getPermissionName());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShouldShowDefaultDialog() {
        return this.shouldShowDefaultDialog;
    }

    public r(@NotNull Map<String, PermissionDialogConfig> map, @NotNull Map<String, PermissionDialogConfig> map2, boolean z) {
        Intrinsics.checkNotNullParameter(map, "permissionsDialogs");
        Intrinsics.checkNotNullParameter(map2, "defaultPermissionsDialog");
        this.permissionsDialogs = map;
        this.defaultPermissionsDialog = map2;
        this.shouldShowDefaultDialog = z;
    }

    public /* synthetic */ r(Map map, Map map2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : map, (i & 2) != 0 ? new LinkedHashMap() : map2, (i & 4) != 0 ? true : z);
    }
}
