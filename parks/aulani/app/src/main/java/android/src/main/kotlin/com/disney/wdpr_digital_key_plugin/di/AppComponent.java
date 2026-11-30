package android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di;

import com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin;
import com.disney.wdpr_digital_key_plugin.di.DigitalKeyPluginComponent;
import com.disney.wdpro.digital_key_core.di.DigitalKeyComponent;
import com.disney.wdpro.digital_key_core.di.DigitalKeyModule;
import com.disney.wdpro.digital_key_core.di.KeyCommonsComponent;
import com.disney.wdpro.digital_key_core.di.KeyCommonsModule;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Component(modules = {AppModule.class, DigitalKeyModule.class, KeyCommonsModule.class})
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Landroid/src/main/kotlin/com/disney/wdpr_digital_key_plugin/di/AppComponent;", "", "getDigitalKeyPluginComponent", "Lcom/disney/wdpr_digital_key_plugin/di/DigitalKeyPluginComponent;", "getDigitalKeyComponent", "Lcom/disney/wdpro/digital_key_core/di/DigitalKeyComponent;", "getKeyCommonsComponent", "Lcom/disney/wdpro/digital_key_core/di/KeyCommonsComponent;", "inject", "", "plugin", "Lcom/disney/wdpr_digital_key_plugin/WdprDigitalKeyPlugin;", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AppComponent {
    DigitalKeyComponent getDigitalKeyComponent();

    DigitalKeyPluginComponent getDigitalKeyPluginComponent();

    KeyCommonsComponent getKeyCommonsComponent();

    void inject(WdprDigitalKeyPlugin r1);
}
