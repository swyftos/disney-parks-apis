package com.disney.wdpro.dine.mvvm.specialrequests;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestSelectionModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Ljava/util/Calendar;", "selectedCalendar", "", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "dietaryRequests", "accessibilityRequests", "Lro/x;", "finderItem", "<init>", "(Ljava/util/Calendar;Ljava/util/List;Ljava/util/List;Lro/x;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/Calendar;", "getSelectedCalendar", "()Ljava/util/Calendar;", "Ljava/util/List;", "getDietaryRequests", "()Ljava/util/List;", "getAccessibilityRequests", "Lro/x;", "getFinderItem", "()Lro/x;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialRequestsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestsModel.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,41:1\n12#2,4:42\n*S KotlinDebug\n*F\n+ 1 SpecialRequestsModel.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel\n*L\n38#1:42,4\n*E\n"})
public final class SpecialRequestsModel implements KParcelable {

    @Nullable
    private final List<SpecialRequestSelectionModel> accessibilityRequests;

    @Nullable
    private final List<SpecialRequestSelectionModel> dietaryRequests;

    @NotNull
    private final x finderItem;

    @Nullable
    private final Calendar selectedCalendar;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SpecialRequestsModel> CREATOR = new Parcelable.Creator<SpecialRequestsModel>() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public SpecialRequestsModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new SpecialRequestsModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public SpecialRequestsModel[] newArray(int size) {
            return new SpecialRequestsModel[size];
        }
    };

    public SpecialRequestsModel(@Nullable Calendar calendar, @Nullable List<SpecialRequestSelectionModel> list, @Nullable List<SpecialRequestSelectionModel> list2, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        this.selectedCalendar = calendar;
        this.dietaryRequests = list;
        this.accessibilityRequests = list2;
        this.finderItem = xVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @Nullable
    public final List<SpecialRequestSelectionModel> getAccessibilityRequests() {
        return this.accessibilityRequests;
    }

    @Nullable
    public final List<SpecialRequestSelectionModel> getDietaryRequests() {
        return this.dietaryRequests;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    public final Calendar getSelectedCalendar() {
        return this.selectedCalendar;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.selectedCalendar);
        parcel.writeTypedList(this.dietaryRequests);
        parcel.writeTypedList(this.accessibilityRequests);
        parcel.writeSerializable(this.finderItem);
    }

    public /* synthetic */ SpecialRequestsModel(Calendar calendar, List list, List list2, x xVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : calendar, list, list2, xVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpecialRequestsModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Serializable serializable = parcel.readSerializable();
        Calendar calendar = serializable instanceof Calendar ? (Calendar) serializable : null;
        Parcelable.Creator<SpecialRequestSelectionModel> creator = SpecialRequestSelectionModel.CREATOR;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        Intrinsics.checkNotNull(arrayListCreateTypedArrayList);
        ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(creator);
        Intrinsics.checkNotNull(arrayListCreateTypedArrayList2);
        x serializable2 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        this(calendar, arrayListCreateTypedArrayList, arrayListCreateTypedArrayList2, serializable2);
    }
}
