package co.ujet.android.modulemanager;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Configurable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lco/ujet/android/modulemanager/Configurable;", "", "configure", "", "configurationsMap", "", "", "isEnabled", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Configurable {

    /* JADX INFO: compiled from: Configurable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isEnabled(Configurable configurable) {
            return true;
        }
    }

    void configure(Map<String, ? extends Object> configurationsMap);

    boolean isEnabled();
}
