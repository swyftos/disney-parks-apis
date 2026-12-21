package com.allegion.accesssdk.actions;

import android.app.Application;
import com.allegion.accesshub.services.EnrollmentService;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.interfaces.EnrollmentManagement;
import com.allegion.accesssdk.interfaces.Publisher;
import com.allegion.accesssdk.models.Account;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "accountPublisher", "Lcom/allegion/accesssdk/interfaces/Publisher;", "Lcom/allegion/accesssdk/models/Account;", "(Lcom/allegion/accesssdk/configuration/SDKConfiguration;Lcom/allegion/accesssdk/interfaces/Publisher;)V", "enrollmentManager", "Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "getEnrollmentManager", "()Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "singletonManagerFactory", "Lcom/allegion/accesssdk/actions/BLESingletonManagerFactory;", "getSingletonManagerFactory", "()Lcom/allegion/accesssdk/actions/BLESingletonManagerFactory;", "processApplicationContext", "", "applicationContext", "Landroid/app/Application;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BLEManagerFactory {

    @NotNull
    private final Publisher<Account> accountPublisher;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    @NotNull
    private final BLESingletonManagerFactory singletonManagerFactory;

    public BLEManagerFactory(@NotNull SDKConfiguration sDKConfiguration, @NotNull Publisher<Account> publisher) {
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        Intrinsics.checkNotNullParameter(publisher, "accountPublisher");
        this.sdkConfiguration = sDKConfiguration;
        this.accountPublisher = publisher;
        this.singletonManagerFactory = new BLESingletonManagerFactory(sDKConfiguration, publisher);
    }

    @NotNull
    public final EnrollmentManagement getEnrollmentManager() {
        EnrollmentService enrollmentService = null;
        return new EnrollmentManager(new EnrollmentProvider(enrollmentService, this.sdkConfiguration, 1, enrollmentService), this.sdkConfiguration, this.accountPublisher);
    }

    @NotNull
    public final BLESingletonManagerFactory getSingletonManagerFactory() {
        return this.singletonManagerFactory;
    }

    public final void processApplicationContext(@NotNull Application applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.singletonManagerFactory.processApplicationContext(applicationContext, this);
    }
}
