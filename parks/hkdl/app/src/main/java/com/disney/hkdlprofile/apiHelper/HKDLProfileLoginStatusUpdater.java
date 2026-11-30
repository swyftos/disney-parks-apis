package com.disney.hkdlprofile.apiHelper;

import com.disney.hkdlprofile.hkdlauthentication.HKDLLoginListener;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\f\u001a\u00020\tH\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/disney/hkdlprofile/apiHelper/HKDLProfileLoginStatusUpdater;", "Lcom/disney/hkdlprofile/hkdlauthentication/HKDLLoginListener;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "onLogin", "", "message", "onError", "updateAffiliations", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class HKDLProfileLoginStatusUpdater implements HKDLLoginListener {
    private final String TAG = Reflection.getOrCreateKotlinClass(HKDLProfileLoginStatusUpdater.class).getSimpleName();

    @Inject
    public HKDLProfileLoginStatusUpdater() {
    }

    private final void updateAffiliations() {
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.HKDLLoginListener
    public void onError(String message) {
        LogInstrumentation.d(this.TAG, "onError: " + message);
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.HKDLLoginListener
    public void onLogin(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        updateAffiliations();
    }
}
