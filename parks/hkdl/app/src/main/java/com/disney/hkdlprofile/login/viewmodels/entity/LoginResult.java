package com.disney.hkdlprofile.login.viewmodels.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0018"}, d2 = {"Lcom/disney/hkdlprofile/login/viewmodels/entity/LoginResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAILED", "loginInfo", "Lcom/disney/hkdlprofile/login/viewmodels/entity/LoginInfo;", "getLoginInfo", "()Lcom/disney/hkdlprofile/login/viewmodels/entity/LoginInfo;", "setLoginInfo", "(Lcom/disney/hkdlprofile/login/viewmodels/entity/LoginInfo;)V", "errorMessage", "", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "needCleanUpOldToken", "", "getNeedCleanUpOldToken", "()Z", "setNeedCleanUpOldToken", "(Z)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum LoginResult {
    SUCCESS,
    FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private String errorMessage;
    private LoginInfo loginInfo;
    private boolean needCleanUpOldToken;

    public static EnumEntries<LoginResult> getEntries() {
        return $ENTRIES;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final LoginInfo getLoginInfo() {
        return this.loginInfo;
    }

    public final boolean getNeedCleanUpOldToken() {
        return this.needCleanUpOldToken;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setLoginInfo(LoginInfo loginInfo) {
        this.loginInfo = loginInfo;
    }

    public final void setNeedCleanUpOldToken(boolean z) {
        this.needCleanUpOldToken = z;
    }
}
