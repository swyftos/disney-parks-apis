package com.disney.wdpro.hybrid_framework.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0001&B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020$H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0017\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u000bR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/EasyLoginParamsData;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "isTokenFailed", "", "()Z", "setTokenFailed", "(Z)V", "launchedOneKeyLoginPage", "getLaunchedOneKeyLoginPage", "setLaunchedOneKeyLoginPage", "isLoginServiceFailed", "setLoginServiceFailed", "loginSuccessRegisterPage", "getLoginSuccessRegisterPage", "setLoginSuccessRegisterPage", "loginSuccessCompleteInfoPage", "getLoginSuccessCompleteInfoPage", "setLoginSuccessCompleteInfoPage", "showProfileErrorToast", "getShowProfileErrorToast", "setShowProfileErrorToast", "loginServiceFailedMsg", "", "getLoginServiceFailedMsg", "()Ljava/lang/String;", "setLoginServiceFailedMsg", "(Ljava/lang/String;)V", "writeToParcel", "", "dest", "flags", "", "describeContents", "CREATOR", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EasyLoginParamsData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isLoginServiceFailed;
    private boolean isTokenFailed;
    private boolean launchedOneKeyLoginPage;
    private String loginServiceFailedMsg;
    private boolean loginSuccessCompleteInfoPage;
    private boolean loginSuccessRegisterPage;
    private boolean showProfileErrorToast;

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.model.EasyLoginParamsData$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/EasyLoginParamsData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/hybrid_framework/model/EasyLoginParamsData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "(I)[Lcom/disney/wdpro/hybrid_framework/model/EasyLoginParamsData;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<EasyLoginParamsData> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EasyLoginParamsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EasyLoginParamsData(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EasyLoginParamsData[] newArray(int size) {
            return new EasyLoginParamsData[size];
        }
    }

    public EasyLoginParamsData() {
    }

    private EasyLoginParamsData(Parcel parcel) {
        this.isTokenFailed = parcel.readByte() != 0;
        this.launchedOneKeyLoginPage = parcel.readByte() != 0;
        this.isLoginServiceFailed = parcel.readByte() != 0;
        this.loginSuccessRegisterPage = parcel.readByte() != 0;
        this.loginSuccessCompleteInfoPage = parcel.readByte() != 0;
        this.showProfileErrorToast = parcel.readByte() != 0;
        this.loginServiceFailedMsg = parcel.readString();
    }

    public /* synthetic */ EasyLoginParamsData(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean getLaunchedOneKeyLoginPage() {
        return this.launchedOneKeyLoginPage;
    }

    public final String getLoginServiceFailedMsg() {
        return this.loginServiceFailedMsg;
    }

    public final boolean getLoginSuccessCompleteInfoPage() {
        return this.loginSuccessCompleteInfoPage;
    }

    public final boolean getLoginSuccessRegisterPage() {
        return this.loginSuccessRegisterPage;
    }

    public final boolean getShowProfileErrorToast() {
        return this.showProfileErrorToast;
    }

    /* JADX INFO: renamed from: isLoginServiceFailed, reason: from getter */
    public final boolean getIsLoginServiceFailed() {
        return this.isLoginServiceFailed;
    }

    /* JADX INFO: renamed from: isTokenFailed, reason: from getter */
    public final boolean getIsTokenFailed() {
        return this.isTokenFailed;
    }

    public final void setLaunchedOneKeyLoginPage(boolean z) {
        this.launchedOneKeyLoginPage = z;
    }

    public final void setLoginServiceFailed(boolean z) {
        this.isLoginServiceFailed = z;
    }

    public final void setLoginServiceFailedMsg(String str) {
        this.loginServiceFailedMsg = str;
    }

    public final void setLoginSuccessCompleteInfoPage(boolean z) {
        this.loginSuccessCompleteInfoPage = z;
    }

    public final void setLoginSuccessRegisterPage(boolean z) {
        this.loginSuccessRegisterPage = z;
    }

    public final void setShowProfileErrorToast(boolean z) {
        this.showProfileErrorToast = z;
    }

    public final void setTokenFailed(boolean z) {
        this.isTokenFailed = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(this.isTokenFailed ? (byte) 1 : (byte) 0);
        dest.writeByte(this.launchedOneKeyLoginPage ? (byte) 1 : (byte) 0);
        dest.writeByte(this.isLoginServiceFailed ? (byte) 1 : (byte) 0);
        dest.writeByte(this.loginSuccessRegisterPage ? (byte) 1 : (byte) 0);
        dest.writeByte(this.loginSuccessCompleteInfoPage ? (byte) 1 : (byte) 0);
        dest.writeByte(this.showProfileErrorToast ? (byte) 1 : (byte) 0);
        dest.writeString(this.loginServiceFailedMsg);
    }
}
