package com.disney.wdpro.support.permission.model;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PermissionModel implements Parcelable {
    private static final int ANDROID_10 = 29;
    private static final int ANDROID_11 = 30;
    public static final Parcelable.Creator<PermissionModel> CREATOR = new Parcelable.Creator<PermissionModel>() { // from class: com.disney.wdpro.support.permission.model.PermissionModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PermissionModel createFromParcel(Parcel parcel) {
            return new PermissionModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PermissionModel[] newArray(int i) {
            return new PermissionModel[i];
        }
    };
    private String analyticsConstant;
    private String goSettingMessage;
    private int message;
    private String messageString;
    private String nextMessage;
    private PermissionModel nextModel;
    private String okMessage;
    private PermissionType permissionType;
    private int title;
    private String titleString;

    /* JADX INFO: renamed from: com.disney.wdpro.support.permission.model.PermissionModel$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$permission$model$PermissionModel$PermissionType;

        static {
            int[] iArr = new int[PermissionType.values().length];
            $SwitchMap$com$disney$wdpro$support$permission$model$PermissionModel$PermissionType = iArr;
            try {
                iArr[PermissionType.Location.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public enum PermissionType {
        Location,
        Store,
        Notification,
        Undefined
    }

    public PermissionModel(int i, int i2) {
        this.permissionType = PermissionType.Undefined;
        this.title = i;
        this.message = i2;
        this.analyticsConstant = getAnalyticsConstant(this);
    }

    public PermissionModel(Context context, PermissionType permissionType) {
        this.permissionType = PermissionType.Undefined;
        if (AnonymousClass2.$SwitchMap$com$disney$wdpro$support$permission$model$PermissionModel$PermissionType[permissionType.ordinal()] != 1) {
            return;
        }
        String string = context.getString(R.string.location_permissions_less_than_pie);
        String string2 = context.getString(R.string.location_permissions_msg_less_than_pie);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            string = context.getString(R.string.location_permissions_android_10);
            string2 = context.getString(R.string.location_permissions_msg_android_10);
        } else if (i >= 30) {
            string = context.getString(R.string.location_permissions_android_11);
            string2 = context.getString(R.string.location_permissions_msg_android_11);
        }
        this.titleString = string;
        this.messageString = string2;
        this.analyticsConstant = "Location";
        this.permissionType = permissionType;
    }

    protected PermissionModel(Parcel parcel) {
        this.permissionType = PermissionType.Undefined;
        this.analyticsConstant = parcel.readString();
        this.title = parcel.readInt();
        this.message = parcel.readInt();
        this.titleString = parcel.readString();
        this.messageString = parcel.readString();
        this.okMessage = parcel.readString();
        this.goSettingMessage = parcel.readString();
        this.nextMessage = parcel.readString();
        this.nextModel = (PermissionModel) parcel.readParcelable(PermissionModel.class.getClassLoader());
        this.permissionType = PermissionType.valueOf(parcel.readString());
    }

    public PermissionModel(String str, String str2) {
        this.permissionType = PermissionType.Undefined;
        this.titleString = str;
        this.messageString = str2;
        this.analyticsConstant = getAnalyticsConstant(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnalyticsConstant() {
        return this.analyticsConstant;
    }

    public String getAnalyticsConstant(PermissionModel permissionModel) {
        if (permissionModel.getTitle() == R.string.push_notifications) {
            return PermissionAnalyticsConstants.PUSH_NOTIFICATION;
        }
        if (permissionModel.getTitle() == R.string.location_permissions) {
            return "Location";
        }
        if (permissionModel.getTitle() == R.string.camera_permissions) {
            return PermissionAnalyticsConstants.CAMERA;
        }
        return permissionModel.getTitle() == R.string.payment_permissions ? PermissionAnalyticsConstants.DEVICE_INFO : "";
    }

    public String getGoSettingMessage() {
        return this.goSettingMessage;
    }

    public int getMessage() {
        return this.message;
    }

    public String getMessageString() {
        return this.messageString;
    }

    public String getNextMessage() {
        return this.nextMessage;
    }

    public PermissionModel getNextModel() {
        return this.nextModel;
    }

    public String getOkMessage() {
        return this.okMessage;
    }

    public PermissionType getPermissionType() {
        return this.permissionType;
    }

    public int getTitle() {
        return this.title;
    }

    public String getTitleString() {
        return this.titleString;
    }

    public void setGoSettingMessage(String str) {
        this.goSettingMessage = str;
    }

    public void setMessage(int i) {
        this.message = i;
    }

    public void setNextMessage(String str) {
        this.nextMessage = str;
    }

    public void setNextModel(PermissionModel permissionModel) {
        this.nextModel = permissionModel;
    }

    public void setOkMessage(String str) {
        this.okMessage = str;
    }

    public void setTitle(int i) {
        this.title = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.analyticsConstant);
        parcel.writeInt(this.title);
        parcel.writeInt(this.message);
        parcel.writeString(this.titleString);
        parcel.writeString(this.messageString);
        parcel.writeString(this.okMessage);
        parcel.writeString(this.goSettingMessage);
        parcel.writeString(this.nextMessage);
        parcel.writeParcelable(this.nextModel, i);
        parcel.writeString(this.permissionType.name());
    }
}
