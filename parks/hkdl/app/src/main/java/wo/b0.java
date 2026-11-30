package wo;

import android.content.Context;
import bp.m;
import j70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v80.c;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lq80/b0;", "Lwo/d;", "Lq80/s;", "permissionsListener", "Landroid/content/Context;", "context", "Lq80/r;", "permissionsDialogs", "<init>", "(Lq80/s;Landroid/content/Context;Lq80/r;)V", "Lwo/f;", "permission", "", "denied", "(Lwo/f;)V", "deniedPermanently", "granted", "Lq80/s;", "Landroid/content/Context;", "Lq80/r;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 implements d {
    private final Context context;
    private final r permissionsDialogs;
    private final s permissionsListener;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"q80/b0$a", "Lq80/q;", "", "b", "()V", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements q {
        final /* synthetic */ f $permission;

        a(f fVar) {
            this.$permission = fVar;
        }

        @Override // wo.q
        public void a() {
            s sVar = b0.this.permissionsListener;
            if (sVar != null) {
                sVar.denied(this.$permission);
            }
        }

        @Override // wo.q
        public void b() {
            c.a(b0.this.context);
        }

        @Override // wo.q
        public /* bridge */ void c() {
            super.c();
        }
    }

    public b0(s sVar, Context context, r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "permissionsDialogs");
        this.permissionsListener = sVar;
        this.context = context;
        this.permissionsDialogs = rVar;
    }

    public void denied(f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        s sVar = this.permissionsListener;
        if (sVar != null) {
            sVar.denied(permission);
        }
    }

    public void deniedPermanently(f permission) {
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
        C0144z.q(context, permissionDialogConfigC, m.a(context.getString(l.permissions_denied_alert_button_positive)), aVar, m.a(this.context.getString(l.permissions_denied_alert_button_negative)), null, 0, 96, null);
    }

    public void granted(f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        s sVar = this.permissionsListener;
        if (sVar != null) {
            sVar.granted(permission);
        }
    }
}
