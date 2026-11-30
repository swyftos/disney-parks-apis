package com.disney.wdpro.hawkeye.ui.scanner.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;", "Landroid/os/Parcelable;", "<init>", "()V", "ScanSuccessful", "ScanCancelled", "Failed", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$Failed;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanCancelled;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HawkeyeNfcDeviceScanningResult implements Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$Failed;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;", "Lky/a;", DineCrashHelper.DINE_ERROR_TYPE, "<init>", "(Lky/a;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lky/a;", "a", "()Lky/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failed extends HawkeyeNfcDeviceScanningResult {

        @NotNull
        private final ky.a errorType;

        @NotNull
        public static final Parcelable.Creator<Failed> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Failed> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Failed createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Failed(ky.a.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Failed[] newArray(int i) {
                return new Failed[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull ky.a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, DineCrashHelper.DINE_ERROR_TYPE);
            this.errorType = aVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ky.a getErrorType() {
            return this.errorType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.errorType == ((Failed) other).errorType;
        }

        public int hashCode() {
            return this.errorType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failed(errorType=" + this.errorType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.errorType.name());
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanCancelled;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ScanCancelled extends HawkeyeNfcDeviceScanningResult {

        @NotNull
        public static final ScanCancelled INSTANCE = new ScanCancelled();

        @NotNull
        public static final Parcelable.Creator<ScanCancelled> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ScanCancelled> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ScanCancelled createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ScanCancelled.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ScanCancelled[] newArray(int i) {
                return new ScanCancelled[i];
            }
        }

        private ScanCancelled() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;", "value", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;", "a", "()Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;", "ScanIdValue", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScanSuccessful extends HawkeyeNfcDeviceScanningResult {

        @NotNull
        private final ScanIdValue value;

        @NotNull
        public static final Parcelable.Creator<ScanSuccessful> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;", "Landroid/os/Parcelable;", "<init>", "()V", "Vid", "Pid", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue$Pid;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue$Vid;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class ScanIdValue implements Parcelable {
            public static final int $stable = 0;

            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue$Pid;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;", "", "pid", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Pid extends ScanIdValue {

                @NotNull
                private final String pid;

                @NotNull
                public static final Parcelable.Creator<Pid> CREATOR = new a();
                public static final int $stable = 8;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class a implements Parcelable.Creator<Pid> {
                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Pid createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new Pid(parcel.readString());
                    }

                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Pid[] newArray(int i) {
                        return new Pid[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Pid(@NotNull String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "pid");
                    this.pid = str;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getPid() {
                    return this.pid;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Pid) && Intrinsics.areEqual(this.pid, ((Pid) other).pid);
                }

                public int hashCode() {
                    return this.pid.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Pid(pid=" + this.pid + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.pid);
                }
            }

            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue$Vid;", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult$ScanSuccessful$ScanIdValue;", "", "vid", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Vid extends ScanIdValue {

                @NotNull
                private final String vid;

                @NotNull
                public static final Parcelable.Creator<Vid> CREATOR = new a();
                public static final int $stable = 8;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class a implements Parcelable.Creator<Vid> {
                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Vid createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new Vid(parcel.readString());
                    }

                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Vid[] newArray(int i) {
                        return new Vid[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Vid(@NotNull String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "vid");
                    this.vid = str;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getVid() {
                    return this.vid;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Vid) && Intrinsics.areEqual(this.vid, ((Vid) other).vid);
                }

                public int hashCode() {
                    return this.vid.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Vid(vid=" + this.vid + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.vid);
                }
            }

            public /* synthetic */ ScanIdValue(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private ScanIdValue() {
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ScanSuccessful> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ScanSuccessful createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ScanSuccessful((ScanIdValue) parcel.readParcelable(ScanSuccessful.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ScanSuccessful[] newArray(int i) {
                return new ScanSuccessful[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanSuccessful(@NotNull ScanIdValue scanIdValue) {
            super(null);
            Intrinsics.checkNotNullParameter(scanIdValue, "value");
            this.value = scanIdValue;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ScanIdValue getValue() {
            return this.value;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanSuccessful) && Intrinsics.areEqual(this.value, ((ScanSuccessful) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScanSuccessful(value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.value, flags);
        }
    }

    public /* synthetic */ HawkeyeNfcDeviceScanningResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeNfcDeviceScanningResult() {
    }
}
