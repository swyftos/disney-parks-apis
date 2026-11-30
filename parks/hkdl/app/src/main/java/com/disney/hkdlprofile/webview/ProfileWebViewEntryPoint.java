package com.disney.hkdlprofile.webview;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\t\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "Landroid/os/Parcelable;", "baseUrl", "", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getPath", "MagicAccessTicketUpgrade", "MagicAccessRegistration", "MagicAccessRenewRegistration", "MagicAccessCertToPass", "MagicAccessViewCards", "A20DigitalDownload", "DpaMyPurchase", "MyTicketView", "AdmissionTicketUpgrade", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$A20DigitalDownload;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$AdmissionTicketUpgrade;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$DpaMyPurchase;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessCertToPass;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessRegistration;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessRenewRegistration;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessTicketUpgrade;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessViewCards;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MyTicketView;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileWebViewEntryPoint implements Parcelable {
    private final String baseUrl;
    private final String path;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$A20DigitalDownload;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class A20DigitalDownload extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<A20DigitalDownload> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<A20DigitalDownload> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final A20DigitalDownload createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new A20DigitalDownload(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final A20DigitalDownload[] newArray(int i) {
                return new A20DigitalDownload[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A20DigitalDownload(String str) {
            super(str, str + "/" + LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, (LocaleUtility.LocaleType) null, 1, (Object) null) + HKDLProfileConstants.WEB_PATH_20A_DIGITAL_DOWNLOAD, null);
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            this.baseUrl = str;
        }

        public static /* synthetic */ A20DigitalDownload copy$default(A20DigitalDownload a20DigitalDownload, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = a20DigitalDownload.baseUrl;
            }
            return a20DigitalDownload.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final A20DigitalDownload copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new A20DigitalDownload(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof A20DigitalDownload) && Intrinsics.areEqual(this.baseUrl, ((A20DigitalDownload) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "A20DigitalDownload(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$AdmissionTicketUpgrade;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AdmissionTicketUpgrade extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<AdmissionTicketUpgrade> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AdmissionTicketUpgrade> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdmissionTicketUpgrade createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AdmissionTicketUpgrade(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdmissionTicketUpgrade[] newArray(int i) {
                return new AdmissionTicketUpgrade[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdmissionTicketUpgrade(String str) {
            super(str, str + "/" + LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.LocaleTypeV2) + HKDLProfileConstants.WEB_PATH_CHANGE_VISIT_DATE, null);
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            this.baseUrl = str;
        }

        public static /* synthetic */ AdmissionTicketUpgrade copy$default(AdmissionTicketUpgrade admissionTicketUpgrade, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = admissionTicketUpgrade.baseUrl;
            }
            return admissionTicketUpgrade.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final AdmissionTicketUpgrade copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new AdmissionTicketUpgrade(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdmissionTicketUpgrade) && Intrinsics.areEqual(this.baseUrl, ((AdmissionTicketUpgrade) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "AdmissionTicketUpgrade(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$DpaMyPurchase;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DpaMyPurchase extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<DpaMyPurchase> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DpaMyPurchase> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DpaMyPurchase createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DpaMyPurchase(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DpaMyPurchase[] newArray(int i) {
                return new DpaMyPurchase[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DpaMyPurchase(String str) {
            super(str, str + "/" + LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.LocaleTypeV2) + HKDLProfileConstants.WEB_PATH_DPA_MY_PURCHASE, null);
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            this.baseUrl = str;
        }

        public static /* synthetic */ DpaMyPurchase copy$default(DpaMyPurchase dpaMyPurchase, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dpaMyPurchase.baseUrl;
            }
            return dpaMyPurchase.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final DpaMyPurchase copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new DpaMyPurchase(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DpaMyPurchase) && Intrinsics.areEqual(this.baseUrl, ((DpaMyPurchase) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "DpaMyPurchase(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessCertToPass;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicAccessCertToPass extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<MagicAccessCertToPass> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MagicAccessCertToPass> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessCertToPass createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MagicAccessCertToPass(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessCertToPass[] newArray(int i) {
                return new MagicAccessCertToPass[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MagicAccessCertToPass(String str) {
            String str2;
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            LocaleUtility localeUtility = LocaleUtility.INSTANCE;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (StringsKt.isBlank(LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null))) {
                str2 = "";
            } else {
                str2 = "/" + LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null);
            }
            super(str, str + str2 + HKDLProfileConstants.WEB_PATH_MAGIC_ACCESS_CERT_TO_PASS, defaultConstructorMarker);
            this.baseUrl = str;
        }

        public static /* synthetic */ MagicAccessCertToPass copy$default(MagicAccessCertToPass magicAccessCertToPass, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = magicAccessCertToPass.baseUrl;
            }
            return magicAccessCertToPass.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final MagicAccessCertToPass copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new MagicAccessCertToPass(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MagicAccessCertToPass) && Intrinsics.areEqual(this.baseUrl, ((MagicAccessCertToPass) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "MagicAccessCertToPass(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessRegistration;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", HKDLProfileConstants.DEEPLINK_PARAM_KEY_TRANSACTION_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getTransactionId", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicAccessRegistration extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<MagicAccessRegistration> CREATOR = new Creator();
        private final String baseUrl;
        private final String transactionId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MagicAccessRegistration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessRegistration createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MagicAccessRegistration(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessRegistration[] newArray(int i) {
                return new MagicAccessRegistration[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MagicAccessRegistration(String str, String str2) {
            String str3;
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            Intrinsics.checkNotNullParameter(str2, HKDLProfileConstants.DEEPLINK_PARAM_KEY_TRANSACTION_ID);
            LocaleUtility localeUtility = LocaleUtility.INSTANCE;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (StringsKt.isBlank(LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null))) {
                str3 = "";
            } else {
                str3 = "/" + LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null);
            }
            super(str, str + str3 + HKDLProfileConstants.WEB_PATH_MAGIC_ACCESS_REGISTRATION + str2, defaultConstructorMarker);
            this.baseUrl = str;
            this.transactionId = str2;
        }

        public static /* synthetic */ MagicAccessRegistration copy$default(MagicAccessRegistration magicAccessRegistration, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = magicAccessRegistration.baseUrl;
            }
            if ((i & 2) != 0) {
                str2 = magicAccessRegistration.transactionId;
            }
            return magicAccessRegistration.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTransactionId() {
            return this.transactionId;
        }

        public final MagicAccessRegistration copy(String baseUrl, String transactionId) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(transactionId, HKDLProfileConstants.DEEPLINK_PARAM_KEY_TRANSACTION_ID);
            return new MagicAccessRegistration(baseUrl, transactionId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicAccessRegistration)) {
                return false;
            }
            MagicAccessRegistration magicAccessRegistration = (MagicAccessRegistration) other;
            return Intrinsics.areEqual(this.baseUrl, magicAccessRegistration.baseUrl) && Intrinsics.areEqual(this.transactionId, magicAccessRegistration.transactionId);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getTransactionId() {
            return this.transactionId;
        }

        public int hashCode() {
            return (this.baseUrl.hashCode() * 31) + this.transactionId.hashCode();
        }

        public String toString() {
            return "MagicAccessRegistration(baseUrl=" + this.baseUrl + ", transactionId=" + this.transactionId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
            dest.writeString(this.transactionId);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessRenewRegistration;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", HKDLProfileConstants.DEEPLINK_PARAM_KEY_PASS_ACCT, HKDLProfileConstants.DEEPLINK_PARAM_KEY_SKIP_DEMOGRAPHICS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getPassAcct", "getSkipDemographics", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicAccessRenewRegistration extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<MagicAccessRenewRegistration> CREATOR = new Creator();
        private final String baseUrl;
        private final String passAcct;
        private final String skipDemographics;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MagicAccessRenewRegistration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessRenewRegistration createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MagicAccessRenewRegistration(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessRenewRegistration[] newArray(int i) {
                return new MagicAccessRenewRegistration[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MagicAccessRenewRegistration(String str, String str2, String str3) {
            String str4;
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            Intrinsics.checkNotNullParameter(str2, HKDLProfileConstants.DEEPLINK_PARAM_KEY_PASS_ACCT);
            Intrinsics.checkNotNullParameter(str3, HKDLProfileConstants.DEEPLINK_PARAM_KEY_SKIP_DEMOGRAPHICS);
            LocaleUtility localeUtility = LocaleUtility.INSTANCE;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (StringsKt.isBlank(LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null))) {
                str4 = "";
            } else {
                str4 = "/" + LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null);
            }
            super(str, str + str4 + HKDLProfileConstants.WEB_PATH_MAGIC_ACCESS_RENEW_REGISTRATION + str2 + "&skipDemographics=" + str3, defaultConstructorMarker);
            this.baseUrl = str;
            this.passAcct = str2;
            this.skipDemographics = str3;
        }

        public static /* synthetic */ MagicAccessRenewRegistration copy$default(MagicAccessRenewRegistration magicAccessRenewRegistration, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = magicAccessRenewRegistration.baseUrl;
            }
            if ((i & 2) != 0) {
                str2 = magicAccessRenewRegistration.passAcct;
            }
            if ((i & 4) != 0) {
                str3 = magicAccessRenewRegistration.skipDemographics;
            }
            return magicAccessRenewRegistration.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassAcct() {
            return this.passAcct;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSkipDemographics() {
            return this.skipDemographics;
        }

        public final MagicAccessRenewRegistration copy(String baseUrl, String passAcct, String skipDemographics) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(passAcct, HKDLProfileConstants.DEEPLINK_PARAM_KEY_PASS_ACCT);
            Intrinsics.checkNotNullParameter(skipDemographics, HKDLProfileConstants.DEEPLINK_PARAM_KEY_SKIP_DEMOGRAPHICS);
            return new MagicAccessRenewRegistration(baseUrl, passAcct, skipDemographics);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicAccessRenewRegistration)) {
                return false;
            }
            MagicAccessRenewRegistration magicAccessRenewRegistration = (MagicAccessRenewRegistration) other;
            return Intrinsics.areEqual(this.baseUrl, magicAccessRenewRegistration.baseUrl) && Intrinsics.areEqual(this.passAcct, magicAccessRenewRegistration.passAcct) && Intrinsics.areEqual(this.skipDemographics, magicAccessRenewRegistration.skipDemographics);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getPassAcct() {
            return this.passAcct;
        }

        public final String getSkipDemographics() {
            return this.skipDemographics;
        }

        public int hashCode() {
            return (((this.baseUrl.hashCode() * 31) + this.passAcct.hashCode()) * 31) + this.skipDemographics.hashCode();
        }

        public String toString() {
            return "MagicAccessRenewRegistration(baseUrl=" + this.baseUrl + ", passAcct=" + this.passAcct + ", skipDemographics=" + this.skipDemographics + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
            dest.writeString(this.passAcct);
            dest.writeString(this.skipDemographics);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessTicketUpgrade;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicAccessTicketUpgrade extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<MagicAccessTicketUpgrade> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MagicAccessTicketUpgrade> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessTicketUpgrade createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MagicAccessTicketUpgrade(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessTicketUpgrade[] newArray(int i) {
                return new MagicAccessTicketUpgrade[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicAccessTicketUpgrade(String str) {
            super(str, str + "/" + LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, (LocaleUtility.LocaleType) null, 1, (Object) null) + HKDLProfileConstants.WEB_PATH_MAGIC_ACCESS_UPGRADE_TICKET, null);
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            this.baseUrl = str;
        }

        public static /* synthetic */ MagicAccessTicketUpgrade copy$default(MagicAccessTicketUpgrade magicAccessTicketUpgrade, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = magicAccessTicketUpgrade.baseUrl;
            }
            return magicAccessTicketUpgrade.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final MagicAccessTicketUpgrade copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new MagicAccessTicketUpgrade(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MagicAccessTicketUpgrade) && Intrinsics.areEqual(this.baseUrl, ((MagicAccessTicketUpgrade) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "MagicAccessTicketUpgrade(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MagicAccessViewCards;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicAccessViewCards extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<MagicAccessViewCards> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MagicAccessViewCards> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessViewCards createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MagicAccessViewCards(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MagicAccessViewCards[] newArray(int i) {
                return new MagicAccessViewCards[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicAccessViewCards(String str) {
            super(str, str + "/" + LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.LocaleTypeV2) + HKDLProfileConstants.WEB_PATH_MAGIC_ACCESS_VIEW_CARDS, null);
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            this.baseUrl = str;
        }

        public static /* synthetic */ MagicAccessViewCards copy$default(MagicAccessViewCards magicAccessViewCards, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = magicAccessViewCards.baseUrl;
            }
            return magicAccessViewCards.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final MagicAccessViewCards copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new MagicAccessViewCards(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MagicAccessViewCards) && Intrinsics.areEqual(this.baseUrl, ((MagicAccessViewCards) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "MagicAccessViewCards(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint$MyTicketView;", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MyTicketView extends ProfileWebViewEntryPoint {
        public static final Parcelable.Creator<MyTicketView> CREATOR = new Creator();
        private final String baseUrl;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MyTicketView> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MyTicketView createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MyTicketView(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MyTicketView[] newArray(int i) {
                return new MyTicketView[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MyTicketView(String str) {
            String str2;
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            LocaleUtility localeUtility = LocaleUtility.INSTANCE;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (StringsKt.isBlank(LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null))) {
                str2 = "";
            } else {
                str2 = "/" + LocaleUtility.getLocale$default(localeUtility, (LocaleUtility.LocaleType) null, 1, (Object) null);
            }
            super(str, str + str2 + HKDLProfileConstants.WEB_PATH_MY_TICKET_VIEW, defaultConstructorMarker);
            this.baseUrl = str;
        }

        public static /* synthetic */ MyTicketView copy$default(MyTicketView myTicketView, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = myTicketView.baseUrl;
            }
            return myTicketView.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final MyTicketView copy(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new MyTicketView(baseUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MyTicketView) && Intrinsics.areEqual(this.baseUrl, ((MyTicketView) other).baseUrl);
        }

        @Override // com.disney.hkdlprofile.webview.ProfileWebViewEntryPoint
        public String getBaseUrl() {
            return this.baseUrl;
        }

        public int hashCode() {
            return this.baseUrl.hashCode();
        }

        public String toString() {
            return "MyTicketView(baseUrl=" + this.baseUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.baseUrl);
        }
    }

    public /* synthetic */ ProfileWebViewEntryPoint(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getPath() {
        return this.path;
    }

    private ProfileWebViewEntryPoint(String str, String str2) {
        this.baseUrl = str;
        this.path = str2;
    }
}
