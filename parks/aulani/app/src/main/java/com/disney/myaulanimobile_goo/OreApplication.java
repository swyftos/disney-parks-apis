package com.disney.myaulanimobile_goo;

import android.app.Application;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.di.WdprDigitalKeyPluginDaggerWrapper;
import io.flutter.app.FlutterApplication;
import kotlin.Metadata;

/* JADX INFO: compiled from: OreApplication.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/myaulanimobile_goo/OreApplication;", "Lio/flutter/app/FlutterApplication;", "<init>", "()V", "onCreate", "", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OreApplication extends FlutterApplication {
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        WdprDigitalKeyPluginDaggerWrapper.buildAppComponent((Application) this);
    }
}
