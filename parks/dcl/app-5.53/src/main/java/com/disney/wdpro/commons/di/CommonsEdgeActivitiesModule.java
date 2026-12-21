package com.disney.wdpro.commons.di;

import android.app.Activity;
import com.couchbase.lite.internal.core.C4Constants;
import dagger.Module;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonsEdgeActivitiesModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004H'J\u0016\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004H'¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/di/CommonsEdgeActivitiesModule;", "", "()V", "excludedActivities", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "includedActivities", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public abstract class CommonsEdgeActivitiesModule {
    @Named("ExcludedActivities")
    public abstract Set<Class<? extends Activity>> excludedActivities();

    @Named("IncludedActivities")
    public abstract Set<Class<? extends Activity>> includedActivities();
}
