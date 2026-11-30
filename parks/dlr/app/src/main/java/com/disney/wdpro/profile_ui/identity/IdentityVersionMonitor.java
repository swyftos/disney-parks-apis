package com.disney.wdpro.profile_ui.identity;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityVersionMonitor;", "", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Landroid/app/Activity;", "activity", "", "showOneIdV4RollbackModal", "(Landroid/app/Activity;)V", "startMonitoring", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Landroidx/appcompat/app/c;", "rollbackModal", "Landroidx/appcompat/app/c;", "getRollbackModal", "()Landroidx/appcompat/app/c;", "setRollbackModal", "(Landroidx/appcompat/app/c;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IdentityVersionMonitor {

    @NotNull
    private final IdentityClient identityClient;

    @NotNull
    private final ProfileConfiguration profileConfiguration;

    @Nullable
    private c rollbackModal;

    @Inject
    public IdentityVersionMonitor(@NotNull IdentityClient identityClient, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        this.identityClient = identityClient;
        this.profileConfiguration = profileConfiguration;
    }

    private final void showOneIdV4RollbackModal(Activity activity) {
        c cVar = this.rollbackModal;
        if ((cVar != null && cVar.isShowing()) || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        this.rollbackModal = new c.a(activity).setTitle(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(activity, R.array.profile_oneidv4_rollback_alert_title, new String[0])).h(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(activity, R.array.profile_oneidv4_rollback_alert_text, new String[0])).o(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(activity, R.array.profile_oneidv4_rollback_alert_ok, new String[0]), (DialogInterface.OnClickListener) null).m(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.profile_ui.identity.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.a.rollbackModal = null;
            }
        }).b(false).r();
    }

    @Nullable
    public final c getRollbackModal() {
        return this.rollbackModal;
    }

    public final void setRollbackModal(@Nullable c cVar) {
        this.rollbackModal = cVar;
    }

    public final void startMonitoring(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IdentityClient.IdentityVersion identityVersion = IdentityClient.IdentityVersion.DEFAULT;
        IdentityClient.IdentityVersion identityVersion2 = IdentityClient.IdentityVersion.V5;
        if (identityVersion == identityVersion2 && (this.identityClient instanceof IdentityClientV5) && this.profileConfiguration.getIdentityVersion() != identityVersion2) {
            activity.getClass();
            showOneIdV4RollbackModal(activity);
        }
    }
}
