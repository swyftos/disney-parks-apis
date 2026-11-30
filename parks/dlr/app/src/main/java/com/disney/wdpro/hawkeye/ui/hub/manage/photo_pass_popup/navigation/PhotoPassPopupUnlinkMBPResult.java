package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;", "Landroid/os/Parcelable;", "UnlinkMBPSuccess", "UnlinkMBPFailure", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult$UnlinkMBPFailure;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult$UnlinkMBPSuccess;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassPopupUnlinkMBPResult extends Parcelable {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult$UnlinkMBPFailure;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnlinkMBPFailure implements PhotoPassPopupUnlinkMBPResult {

        @NotNull
        public static final UnlinkMBPFailure INSTANCE = new UnlinkMBPFailure();

        @NotNull
        public static final Parcelable.Creator<UnlinkMBPFailure> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<UnlinkMBPFailure> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UnlinkMBPFailure createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return UnlinkMBPFailure.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final UnlinkMBPFailure[] newArray(int i) {
                return new UnlinkMBPFailure[i];
            }
        }

        private UnlinkMBPFailure() {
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

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult$UnlinkMBPSuccess;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;", "", "vId", "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnlinkMBPSuccess implements PhotoPassPopupUnlinkMBPResult {

        @NotNull
        private final String vId;

        @NotNull
        public static final Parcelable.Creator<UnlinkMBPSuccess> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<UnlinkMBPSuccess> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UnlinkMBPSuccess createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UnlinkMBPSuccess(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final UnlinkMBPSuccess[] newArray(int i) {
                return new UnlinkMBPSuccess[i];
            }
        }

        public UnlinkMBPSuccess(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "vId");
            this.vId = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getVId() {
            return this.vId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnlinkMBPSuccess) && Intrinsics.areEqual(this.vId, ((UnlinkMBPSuccess) other).vId);
        }

        public int hashCode() {
            return this.vId.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnlinkMBPSuccess(vId=" + this.vId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.vId);
        }
    }
}
