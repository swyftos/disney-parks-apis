package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.PopUpType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipPopUpType;", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/PopUpType;", "<init>", "()V", "ChangeToVoucher", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipPopUpType$ChangeToVoucher;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class MembershipPopUpType implements PopUpType {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipPopUpType$ChangeToVoucher;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipPopUpType;", "<init>", "()V", "describeContents", C4Constants.LogDomain.DEFAULT, "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ChangeToVoucher extends MembershipPopUpType {
        public static final ChangeToVoucher INSTANCE = new ChangeToVoucher();
        public static final Parcelable.Creator<ChangeToVoucher> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Creator implements Parcelable.Creator<ChangeToVoucher> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ChangeToVoucher createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ChangeToVoucher.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ChangeToVoucher[] newArray(int i) {
                return new ChangeToVoucher[i];
            }
        }

        private ChangeToVoucher() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    public /* synthetic */ MembershipPopUpType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MembershipPopUpType() {
    }
}
