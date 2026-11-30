package com.disney.wdpro.eservices_ui.key.actions;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.disney.wdpro.eservices_ui.key.jobs.ActivationService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z50.i;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/actions/ActivationAction;", "Lz50/i$b;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "bundle", "", "respondToSilentNotification", "(Landroid/content/Context;Landroid/os/Bundle;)V", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActivationAction implements i.b {

    @NotNull
    public static final String ACTIVATE = "DIGITAL_KEY_NEW_KEY";

    @NotNull
    public static final String CONTENT = "content";

    @NotNull
    public static final String KEY_CONTENT = "Key Content";

    @Inject
    public ActivationAction() {
    }

    public void respondToSilentNotification(@NotNull Context context, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(KEY_CONTENT, bundle.getString(CONTENT));
        Object systemService = context.getSystemService("jobscheduler");
        JobScheduler jobScheduler = systemService instanceof JobScheduler ? (JobScheduler) systemService : null;
        if (jobScheduler != null) {
            jobScheduler.schedule(new JobInfo.Builder(ActivationService.ACTIVATION_JOB_ID, new ComponentName(context, (Class<?>) ActivationService.class)).setRequiredNetworkType(1).setPersisted(true).setExtras(persistableBundle).build());
        }
    }
}
