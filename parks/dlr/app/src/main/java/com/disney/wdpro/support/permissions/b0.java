package com.disney.wdpro.support.permissions;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/permissions/b0;", "Ljm/d;", "Lcom/disney/wdpro/support/permissions/s;", "permissionsListener", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/permissions/r;", "permissionsDialogs", "<init>", "(Lcom/disney/wdpro/support/permissions/s;Landroid/content/Context;Lcom/disney/wdpro/support/permissions/r;)V", "Ljm/f;", "permission", "", "denied", "(Ljm/f;)V", "deniedPermanently", "granted", "Lcom/disney/wdpro/support/permissions/s;", "Landroid/content/Context;", "Lcom/disney/wdpro/support/permissions/r;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 implements jm.d {
    public static final int $stable = 8;

    @Nullable
    private final Context context;

    @NotNull
    private final r permissionsDialogs;

    @Nullable
    private final s permissionsListener;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/wdpro/support/permissions/b0$a", "Lcom/disney/wdpro/support/permissions/q;", "", "b", "()V", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements q {
        final /* synthetic */ jm.f $permission;

        a(jm.f fVar) {
            this.$permission = fVar;
        }

        @Override // com.disney.wdpro.support.permissions.q
        public void a() {
            s sVar = b0.this.permissionsListener;
            if (sVar != null) {
                sVar.denied(this.$permission);
            }
        }

        @Override // com.disney.wdpro.support.permissions.q
        public void b() {
            com.disney.wdpro.facility.flex.c.a(b0.this.context);
        }

        @Override // com.disney.wdpro.support.permissions.q
        public /* bridge */ void c() {
            super.c();
        }
    }

    public b0(@Nullable s sVar, @Nullable Context context, @NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "permissionsDialogs");
        this.permissionsListener = sVar;
        this.context = context;
        this.permissionsDialogs = rVar;
    }

    public void denied(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        s sVar = this.permissionsListener;
        if (sVar != null) {
            sVar.denied(permission);
        }
    }

    public void deniedPermanently(@NotNull jm.f permission) {
        PermissionDialogConfig permissionDialogConfigC;
        Intrinsics.checkNotNullParameter(permission, "permission");
        s sVar = this.permissionsListener;
        if (sVar != null) {
            sVar.deniedPermanently(permission);
        }
        if (this.context == null || !this.permissionsDialogs.getShouldShowDefaultDialog() || (permissionDialogConfigC = this.permissionsDialogs.c(permission)) == null) {
            return;
        }
        a aVar = new a(permission);
        Context context = this.context;
        z.r(context, permissionDialogConfigC, com.disney.wdpro.commons.utils.m.a(context.getString(h70.l.permissions_denied_alert_button_positive)), aVar, com.disney.wdpro.commons.utils.m.a(this.context.getString(h70.l.permissions_denied_alert_button_negative)), null, 0, 96, null);
    }

    public void granted(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        s sVar = this.permissionsListener;
        if (sVar != null) {
            sVar.granted(permission);
        }
    }
}
