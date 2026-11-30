package com.disney.wdpro.support.permissions;

import com.tekartik.sqflite.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/permissions/PermissionDialogConfig;", "", "title", "", Constant.PARAM_ERROR_MESSAGE, "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PermissionDialogConfig {
    private final String message;
    private final String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public PermissionDialogConfig(String str) {
        Intrinsics.checkNotNullParameter(str, Constant.PARAM_ERROR_MESSAGE);
        String str2 = null;
        this(str2, str, 1, str2);
    }

    public static /* synthetic */ PermissionDialogConfig copy$default(PermissionDialogConfig permissionDialogConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = permissionDialogConfig.title;
        }
        if ((i & 2) != 0) {
            str2 = permissionDialogConfig.message;
        }
        return permissionDialogConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final PermissionDialogConfig copy(String title, String message) {
        Intrinsics.checkNotNullParameter(message, Constant.PARAM_ERROR_MESSAGE);
        return new PermissionDialogConfig(title, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionDialogConfig)) {
            return false;
        }
        PermissionDialogConfig permissionDialogConfig = (PermissionDialogConfig) other;
        return Intrinsics.areEqual(this.title, permissionDialogConfig.title) && Intrinsics.areEqual(this.message, permissionDialogConfig.message);
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "PermissionDialogConfig(title=" + this.title + ", message=" + this.message + ')';
    }

    public PermissionDialogConfig(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, Constant.PARAM_ERROR_MESSAGE);
        this.title = str;
        this.message = str2;
    }

    public /* synthetic */ PermissionDialogConfig(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }
}
