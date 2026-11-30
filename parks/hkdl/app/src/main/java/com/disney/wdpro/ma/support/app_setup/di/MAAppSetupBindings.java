package com.disney.wdpro.ma.support.app_setup.di;

import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcher;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcherImpl;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundTask;
import com.google.ar.core.ImageMetadata;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H!¢\u0006\u0002\b\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH!¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/app_setup/di/MAAppSetupBindings;", "", "<init>", "()V", "foregroundTasksSet", "", "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundTask;", "foregroundTasksSet$ma_app_setup_release", "bindForegroundDispatcher", "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundDispatcher;", "foregroundDispatchers", "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundDispatcherImpl;", "bindForegroundDispatcher$ma_app_setup_release", "ma-app-setup_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public abstract class MAAppSetupBindings {
    public abstract MAForegroundDispatcher bindForegroundDispatcher$ma_app_setup_release(MAForegroundDispatcherImpl foregroundDispatchers);

    public abstract Set<MAForegroundTask> foregroundTasksSet$ma_app_setup_release();
}
