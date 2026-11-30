package com.disney.wdpro.hybrid_framework.di;

import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH&J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u000e\u001a\u00020\u0006H&J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/di/HybridZootopiaProvider;", "", "getDateOfBirth", "", "getZid", HybridActionConstants.ACTION_LOGIN_SUCCESS, "", HybridActionConstants.ACTION_LOGOUT_SUCCESS, "isFirstEnterForZootopia", "", "saveIsFirstEnterZootopia", HybridActionConstants.ACTION_ZOOTOPIA_IS_FIRST_ENTER, "updateZootopiaZidInfo", "zidInfoJson", HybridActionConstants.ACTION_ZOOTOPIA_DELETE_ZOOTOPIA_INFO, HybridActionConstants.ACTION_SAVE_USER_BIRTHDAY, "userBirthday", HybridActionConstants.ACTION_SYNC_ZPROFILE_EDIT_INFO, "zProfileInfo", HybridActionConstants.ACTION_UPDATE_ZOOTOPIA_ACP, "data", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface HybridZootopiaProvider {
    void deleteZootopiaInfo();

    String getDateOfBirth();

    String getZid();

    boolean isFirstEnterForZootopia();

    void loginSuccess();

    void logoutSuccess();

    void saveIsFirstEnterZootopia(boolean isFirstEnterZootopia);

    void saveUserBirthDay(String userBirthday);

    void syncZProfileEditInfo(String zProfileInfo);

    void updateZootopiaACP(String data);

    void updateZootopiaZidInfo(String zidInfoJson);
}
