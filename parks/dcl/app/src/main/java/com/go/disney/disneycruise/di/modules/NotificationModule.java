package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.braze.Braze;
import com.braze.IBraze;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.notification.NotificationAuthenticationListener;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/di/modules/NotificationModule;", "", "<init>", "()V", "provideIBraze", "Lcom/braze/IBraze;", "context", "Landroid/content/Context;", "provideNotificationAuthenticationListener", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "universalNotificationWrapper", "Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class NotificationModule {
    @Provides
    @Singleton
    public final IBraze provideIBraze(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Braze.INSTANCE.getInstance(context);
    }

    @Provides
    @Singleton
    @Named("NotificationAuthenticationListener")
    public final AuthenticationListener provideNotificationAuthenticationListener(UniversalNotificationWrapper universalNotificationWrapper) {
        Intrinsics.checkNotNullParameter(universalNotificationWrapper, "universalNotificationWrapper");
        return new NotificationAuthenticationListener(universalNotificationWrapper);
    }
}
