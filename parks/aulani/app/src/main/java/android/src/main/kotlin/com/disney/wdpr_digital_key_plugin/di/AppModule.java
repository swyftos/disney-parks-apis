package android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di;

import android.app.Application;
import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyConfiguration;
import dagger.Module;
import dagger.Provides;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroid/src/main/kotlin/com/disney/wdpr_digital_key_plugin/di/AppModule;", "", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "ORLANDO_TIME_ZONE", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "provideContext", "Landroid/content/Context;", "provideDigitalKeyConfiguration", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyConfiguration;", "providesTime", "Lcom/disney/wdpro/commons/Time;", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module
public final class AppModule {
    private final TimeZone ORLANDO_TIME_ZONE;
    private final Application application;

    public AppModule(Application r2) {
        Intrinsics.checkNotNullParameter(r2, "application");
        this.application = r2;
        this.ORLANDO_TIME_ZONE = TimeZone.getTimeZone("America/New_York");
    }

    @Provides
    public final Context provideContext() {
        Context r1 = this.application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r1, "getApplicationContext(...)");
        return r1;
    }

    @Provides
    @Singleton
    public final DigitalKeyConfiguration provideDigitalKeyConfiguration() {
        return new DigitalKeyConfiguration.Builder().setApplicationId("AAH-DISNEY").setLockServiceCodes(new Integer[]{9, 33}).build();
    }

    @Provides
    @Singleton
    public final Time providesTime() {
        return new Time(this.ORLANDO_TIME_ZONE, Locale.US);
    }
}
