package com.disney.wdpro.ma.orion.ui.pam_party_model.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0013B3\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType;", "Landroid/os/Parcelable;", "titleText", "", "titleAccessibility", "startDate", "Ljava/time/LocalDate;", "showPartyGuests", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/List;)V", "getTitleText", "()Ljava/lang/String;", "getTitleAccessibility", "getStartDate", "()Ljava/time/LocalDate;", "getShowPartyGuests", "()Ljava/util/List;", "Bundle", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType$Bundle;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PamPurchasedPartyType implements Parcelable {
    public static final int $stable = 8;

    @Nullable
    private final List<ShowPartyGuests> showPartyGuests;

    @Nullable
    private final LocalDate startDate;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String titleText;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType$Bundle;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyType;", "titleText", "", "titleAccessibility", "startDate", "Ljava/time/LocalDate;", "showPartyGuests", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/List;)V", "getTitleText", "()Ljava/lang/String;", "getTitleAccessibility", "getStartDate", "()Ljava/time/LocalDate;", "getShowPartyGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Bundle extends PamPurchasedPartyType implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<Bundle> CREATOR = new Creator();

        @Nullable
        private final List<ShowPartyGuests> showPartyGuests;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final String titleAccessibility;

        @NotNull
        private final String titleText;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Bundle> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Bundle createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList2.add(ShowPartyGuests.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new Bundle(string, string2, localDate, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Bundle[] newArray(int i) {
                return new Bundle[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bundle(@NotNull String str, @NotNull String str2, @Nullable LocalDate localDate, @Nullable List<ShowPartyGuests> list) {
            super(str, str2, localDate, list, null);
            Intrinsics.checkNotNullParameter(str, "titleText");
            Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
            this.titleText = str;
            this.titleAccessibility = str2;
            this.startDate = localDate;
            this.showPartyGuests = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Bundle copy$default(Bundle bundle, String str, String str2, LocalDate localDate, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bundle.titleText;
            }
            if ((i & 2) != 0) {
                str2 = bundle.titleAccessibility;
            }
            if ((i & 4) != 0) {
                localDate = bundle.startDate;
            }
            if ((i & 8) != 0) {
                list = bundle.showPartyGuests;
            }
            return bundle.copy(str, str2, localDate, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @Nullable
        public final List<ShowPartyGuests> component4() {
            return this.showPartyGuests;
        }

        @NotNull
        public final Bundle copy(@NotNull String titleText, @NotNull String titleAccessibility, @Nullable LocalDate startDate, @Nullable List<ShowPartyGuests> showPartyGuests) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
            return new Bundle(titleText, titleAccessibility, startDate, showPartyGuests);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bundle)) {
                return false;
            }
            Bundle bundle = (Bundle) other;
            return Intrinsics.areEqual(this.titleText, bundle.titleText) && Intrinsics.areEqual(this.titleAccessibility, bundle.titleAccessibility) && Intrinsics.areEqual(this.startDate, bundle.startDate) && Intrinsics.areEqual(this.showPartyGuests, bundle.showPartyGuests);
        }

        @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyType
        @Nullable
        public List<ShowPartyGuests> getShowPartyGuests() {
            return this.showPartyGuests;
        }

        @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyType
        @Nullable
        public LocalDate getStartDate() {
            return this.startDate;
        }

        @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyType
        @NotNull
        public String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyType
        @NotNull
        public String getTitleText() {
            return this.titleText;
        }

        public int hashCode() {
            int iHashCode = ((this.titleText.hashCode() * 31) + this.titleAccessibility.hashCode()) * 31;
            LocalDate localDate = this.startDate;
            int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
            List<ShowPartyGuests> list = this.showPartyGuests;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Bundle(titleText=" + this.titleText + ", titleAccessibility=" + this.titleAccessibility + ", startDate=" + this.startDate + ", showPartyGuests=" + this.showPartyGuests + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.titleText);
            dest.writeString(this.titleAccessibility);
            dest.writeSerializable(this.startDate);
            List<ShowPartyGuests> list = this.showPartyGuests;
            if (list == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ShowPartyGuests> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
    }

    public /* synthetic */ PamPurchasedPartyType(String str, String str2, LocalDate localDate, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, localDate, list);
    }

    @Nullable
    public List<ShowPartyGuests> getShowPartyGuests() {
        return this.showPartyGuests;
    }

    @Nullable
    public LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String getTitleText() {
        return this.titleText;
    }

    private PamPurchasedPartyType(String str, String str2, LocalDate localDate, List<ShowPartyGuests> list) {
        this.titleText = str;
        this.titleAccessibility = str2;
        this.startDate = localDate;
        this.showPartyGuests = list;
    }
}
