package com.disney.wdpro.profile_ui.di;

import android.app.Activity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import dagger.Module;
import dagger.Provides;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ProfileUIEdgeToEdgeModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004H\u0007J\u0016\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileUIEdgeToEdgeModule;", "", "()V", "provideEdgeToEdgeExcludedActivities", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "provideEdgeToEdgeIncludedActivities", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class ProfileUIEdgeToEdgeModule {
    public static final ProfileUIEdgeToEdgeModule INSTANCE = new ProfileUIEdgeToEdgeModule();

    private ProfileUIEdgeToEdgeModule() {
    }

    @Provides
    @JvmStatic
    @Named("IncludedActivities")
    public static final Set<Class<? extends Activity>> provideEdgeToEdgeIncludedActivities() {
        return SetsKt.setOf(new Class[]{ProfileStackActivity.class, ProfileFoundationActivity.class, ProfileSecondLevelActivity.class, ProfileViewActivity.class, ResidencyVerificationActivity.class});
    }

    @Provides
    @JvmStatic
    @Named("ExcludedActivities")
    public static final Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return SetsKt.emptySet();
    }
}
