package com.go.disney.disneycruise.cache;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.model.AuthenticationInfo;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.SingleLiveEvent;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
public class GuestData {
    private static GuestData instance;
    private SingleLiveEvent<Boolean> guestDeactivateLiveData;
    private KeyStoreHelper keyStoreHelper;
    private AppMetricsHelper metricsAnalyticsHelper;
    private SharedPreferences prefs;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    private GuestData(Application application) {
        SharedPreferences sharedPreferences = application.getSharedPreferences("authenticatedGuest", 0);
        DclCommonsComponentProvider dclCommonsComponentProvider = (DclCommonsComponentProvider) application;
        this(sharedPreferences, dclCommonsComponentProvider.getDclCommonsComponent().provideKeyStoreHelper(), dclCommonsComponentProvider.getDclCommonsComponent().provideAppMetricsHelper());
    }

    @Inject
    public GuestData(@Named("authenticatedGuest") SharedPreferences sharedPreferences, KeyStoreHelper keyStoreHelper, AppMetricsHelper appMetricsHelper) {
        this.prefs = sharedPreferences;
        this.keyStoreHelper = keyStoreHelper;
        this.metricsAnalyticsHelper = appMetricsHelper;
        this.guestDeactivateLiveData = new SingleLiveEvent<>();
    }

    @Deprecated
    public static GuestData getInstance() {
        GuestData guestData = instance;
        if (guestData != null) {
            return guestData;
        }
        throw new RuntimeException("Did you forget to call init?");
    }

    @Deprecated
    public static void init(Application application) {
        instance = new GuestData(application);
    }

    public void clear() {
        this.prefs.edit().clear().commit();
    }

    public void setAuthenticationInfo(String str, String str2, AuthenticationInfo authenticationInfo) {
        clear();
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        storeToken(authenticationInfo, editorEdit);
        storeIsPrimary(authenticationInfo, editorEdit);
        storeGuestId(authenticationInfo, editorEdit);
        storeCastawayId(authenticationInfo, editorEdit);
        storePersonId(authenticationInfo, editorEdit);
        storeJid(authenticationInfo, editorEdit);
        storeNickname(authenticationInfo, editorEdit);
        storeFirstName(str, editorEdit);
        storeLastName(str2, editorEdit);
        storeOpenfireToken(authenticationInfo, editorEdit);
        storeChatNumber(authenticationInfo, editorEdit);
        storeIsCoppaRestricted(authenticationInfo, editorEdit);
        storeStateroom(authenticationInfo, editorEdit);
        storeAge(authenticationInfo, editorEdit);
        storeRegion(authenticationInfo, editorEdit);
        editorEdit.putBoolean("isAuthenticated", true);
        editorEdit.apply();
    }

    private void storeAge(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "age", String.valueOf(authenticationInfo.getAge()));
    }

    private void storeRegion(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "region", String.valueOf(authenticationInfo.getRegion()));
    }

    private void storeStateroom(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "stateroom", String.valueOf(authenticationInfo.getStateroom()));
    }

    private void storeIsCoppaRestricted(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "isCoppaRestricted", String.valueOf(authenticationInfo.isCoppaRestricted()));
    }

    private void storeChatNumber(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "chatNumber", String.valueOf(authenticationInfo.getChatNumber()));
    }

    private void storeOpenfireToken(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "openfireToken", String.valueOf(authenticationInfo.getOpenfireToken()));
    }

    private void storeNickname(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "nickname", String.valueOf(authenticationInfo.getNickname()));
    }

    private void storeFirstName(String str, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "firstName", String.valueOf(str));
    }

    private void storeLastName(String str, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "lastName", String.valueOf(str));
    }

    private void storeJid(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "jid", String.valueOf(authenticationInfo.getJid()));
    }

    private void storePersonId(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "personId", String.valueOf(authenticationInfo.getPersonId()));
    }

    private void storeCastawayId(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, AnalyticsConstants.CASTAWAY_ID, String.valueOf(authenticationInfo.getCastawayId()));
    }

    private void storeToken(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, Constants.TOKEN_KEY, authenticationInfo.getToken());
    }

    private void storeIsPrimary(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "isPrimary", String.valueOf(authenticationInfo.isPrimary()));
    }

    private void storeGuestId(AuthenticationInfo authenticationInfo, SharedPreferences.Editor editor) {
        storeEncryptedPreference(editor, "guestId", String.valueOf(authenticationInfo.getGuestId()));
    }

    public String getToken() {
        return getStringDecryptedPreference(this.prefs.getString(Constants.TOKEN_KEY, ""));
    }

    public boolean isPrimary() {
        if (this.prefs.contains("isPrimary")) {
            return getBooleanDecryptedPreference(this.prefs.getString("isPrimary", "")).booleanValue();
        }
        return false;
    }

    public long getGuestId() {
        if (this.prefs.contains("guestId")) {
            return getLongDecryptedPreference(this.prefs.getString("guestId", ""));
        }
        return -1L;
    }

    public String getJid() {
        return getStringDecryptedPreference(this.prefs.getString("jid", ""));
    }

    public String getCastawayId() {
        return getStringDecryptedPreference(this.prefs.getString(AnalyticsConstants.CASTAWAY_ID, ""));
    }

    public String getPersonId() {
        return getStringDecryptedPreference(this.prefs.getString("personId", ""));
    }

    public String getNickname() {
        return getStringDecryptedPreference(this.prefs.getString("nickname", ""));
    }

    public String getFirstName() {
        return getStringDecryptedPreference(this.prefs.getString("firstName", ""));
    }

    public String getLastName() {
        return getStringDecryptedPreference(this.prefs.getString("lastName", ""));
    }

    public void setNickname(String str) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        storeEncryptedPreference(editorEdit, "nickname", str);
        editorEdit.apply();
    }

    public String getOpenfireToken() {
        return getStringDecryptedPreference(this.prefs.getString("openfireToken", ""));
    }

    public long getChatNumber() {
        try {
            if (this.prefs.contains("chatNumber")) {
                return getLongDecryptedPreference(this.prefs.getString("chatNumber", ""));
            }
            return -1L;
        } catch (ClassCastException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsDecryptInfo());
            return -1L;
        }
    }

    public long getStateroom() {
        try {
            if (this.prefs.contains("stateroom")) {
                return getLongDecryptedPreference(this.prefs.getString("stateroom", ""));
            }
            return -1L;
        } catch (ClassCastException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsDecryptInfo());
            return -1L;
        }
    }

    public int getAge() {
        if (this.prefs.contains("age")) {
            return getIntDecryptedPreference(this.prefs.getString("age", ""));
        }
        return 0;
    }

    public String getRegion() {
        String stringDecryptedPreference;
        if (!this.prefs.contains("region") || (stringDecryptedPreference = getStringDecryptedPreference(this.prefs.getString("region", ""))) == null || stringDecryptedPreference.isEmpty() || "null".equals(stringDecryptedPreference)) {
            return null;
        }
        return stringDecryptedPreference;
    }

    public boolean isAuthenticated() {
        return this.prefs.getBoolean("isAuthenticated", false);
    }

    public boolean isDeactivated() {
        return this.prefs.getBoolean("isDeactivated", false);
    }

    public LiveData<Boolean> isDeactivatedLiveData() {
        return this.guestDeactivateLiveData;
    }

    public void activate() {
        this.prefs.edit().putBoolean("isDeactivated", false).apply();
        this.guestDeactivateLiveData.postValue(Boolean.FALSE);
    }

    public void deactivate() {
        this.prefs.edit().putBoolean("isDeactivated", true).apply();
        this.prefs.edit().putBoolean("isAuthenticated", false).apply();
        this.guestDeactivateLiveData.postValue(Boolean.TRUE);
    }

    public boolean isLoggedIn() {
        return isAuthenticated() && !isDeactivated();
    }

    public boolean hasChargingPrivileges() {
        return this.prefs.getBoolean("hasChargingPrivileges", false);
    }

    public void setChargingPrivileges(boolean z) {
        this.prefs.edit().putBoolean("hasChargingPrivileges", z).apply();
    }

    public boolean hasPurchasePin() {
        return this.prefs.getBoolean("hasPurchasePin", false);
    }

    public boolean getCanSetMinorPermission() {
        return this.prefs.getBoolean("canSetMinorPermission", false);
    }

    public void setCanSetMinorPermission(boolean z) {
        this.prefs.edit().putBoolean("canSetMinorPermission", z).apply();
    }

    public void setPurchasePin(boolean z) {
        this.prefs.edit().putBoolean("hasPurchasePin", z).apply();
    }

    public boolean canChatWithCrewMember() {
        return this.prefs.getBoolean("canChatWithCrewMember", false);
    }

    public void setCanChatWithCrewMember(boolean z) {
        this.prefs.edit().putBoolean("canChatWithCrewMember", z).apply();
    }

    public void setCanUseBluetooth(boolean z) {
        this.prefs.edit().putBoolean("canUseBluetooth", z).apply();
    }

    public boolean getCanUseBluetooth() {
        return this.prefs.getBoolean("canUseBluetooth", false);
    }

    public int getVacationPlanningQueuePosition() {
        return this.prefs.getInt("vacationPlanningQueuePosition", -1);
    }

    public void setVacationPlanningQueuePosition(int i) {
        this.prefs.edit().putInt("vacationPlanningQueuePosition", i).apply();
    }

    public boolean isKeyAvailableInPreference(String str) {
        return this.prefs.contains(str);
    }

    public boolean isAdult() {
        return getAge() >= 18;
    }

    private Map<String, Object> getMetricsEncryptInfo() {
        HashMap map = new HashMap();
        map.put("task", "encrypt");
        return map;
    }

    private Map<String, Object> getMetricsDecryptInfo() {
        HashMap map = new HashMap();
        map.put("task", "decrypt");
        return map;
    }

    private void storeEncryptedPreference(SharedPreferences.Editor editor, String str, String str2) {
        try {
            editor.putString(str, this.keyStoreHelper.encrypt(str2));
        } catch (IllegalArgumentException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsEncryptInfo());
            e.printStackTrace();
        }
    }

    private String getStringDecryptedPreference(String str) {
        try {
            return this.keyStoreHelper.decrypt(str);
        } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsDecryptInfo());
            return "";
        }
    }

    private Boolean getBooleanDecryptedPreference(String str) {
        try {
            return Boolean.valueOf(this.keyStoreHelper.decrypt(str));
        } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsDecryptInfo());
            return Boolean.FALSE;
        }
    }

    private long getLongDecryptedPreference(String str) {
        try {
            return Long.valueOf(this.keyStoreHelper.decrypt(str)).longValue();
        } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsDecryptInfo());
            return -1L;
        }
    }

    private int getIntDecryptedPreference(String str) {
        try {
            return Integer.valueOf(this.keyStoreHelper.decrypt(str)).intValue();
        } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            this.metricsAnalyticsHelper.recordHandledException(e, getMetricsDecryptInfo());
            return 0;
        }
    }
}
