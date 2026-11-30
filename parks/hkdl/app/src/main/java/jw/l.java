package jw;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.wdpro.park.fragments.r4;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class l extends r4 {

    @Inject
    HKDLCommonResourceManager hkdlCommonResourceManager;

    public static /* synthetic */ boolean a5(SharedPreferences sharedPreferences, Preference preference, Object obj) {
        sharedPreferences.edit().putBoolean("mock_data_enabled", ((Boolean) obj).booleanValue()).apply();
        return true;
    }

    private void b5() {
        CheckBoxPreference checkBoxPreferenceR0 = r0("das_mock_data_enabled_ui");
        if (checkBoxPreferenceR0 == null) {
            return;
        }
        final SharedPreferences sharedPreferences = requireContext().getSharedPreferences("das_preferences", 0);
        checkBoxPreferenceR0.J0(sharedPreferences.getBoolean("mock_data_enabled", false));
        checkBoxPreferenceR0.v0(new Preference.c() { // from class: jw.k
            public final boolean a(Preference preference, Object obj) {
                return l.a5(sharedPreferences, preference, obj);
            }
        });
    }

    protected void S4() {
        super.S4();
        this.hkdlCommonResourceManager.deleteData();
    }

    public void x2(Bundle bundle, String str) {
        super.x2(bundle, str);
        b5();
    }
}
