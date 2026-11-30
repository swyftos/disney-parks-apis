package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import co.MapPinModel;
import com.disney.wdpro.commons.utils.p;
import com.google.android.gms.maps.model.LatLng;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001\u001aB?\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0012\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u000101H\u0096\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020)H\u0016¢\u0006\u0004\b5\u0010+R*\u00108\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u000106j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010\u0019\"\u0004\b<\u0010=R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010:\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010=R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010:\u001a\u0004\b@\u0010\u0019\"\u0004\bA\u0010=R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010B\u001a\u0004\b\f\u0010$\"\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "Landroid/os/Parcelable;", "Ldc0/b;", "Ljava/io/Serializable;", "Lpo/c;", "Lco/o;", "mapItem", "", "pinIconColor", "pinGradientColorStart", "pinGradientColorEnd", "", "isMapPinDistinct", "<init>", "(Lco/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "Lcom/google/android/gms/maps/model/LatLng;", "getPosition", "()Lcom/google/android/gms/maps/model/LatLng;", "Lcom/disney/wdpro/commons/utils/p;", "c", "()Lcom/disney/wdpro/commons/utils/p;", "getTitle", "()Ljava/lang/String;", "b", "", "e", "()Ljava/lang/Float;", "", "getItems", "()Ljava/util/List;", "f", "()Lco/o;", "a", "()Z", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)Z", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "pinItems", "Ljava/util/ArrayList;", "Ljava/lang/String;", "i", "setPinIconColor", "(Ljava/lang/String;)V", "h", "setPinGradientColorStart", "g", "setPinGradientColorEnd", "Z", "setMapPinDistinct", "(Z)V", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericGoogleMapClusterItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericGoogleMapClusterItem.kt\ncom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
public final class GenericGoogleMapClusterItem implements Parcelable, dc0.b, Serializable, po.c<MapPinModel> {
    private boolean isMapPinDistinct;

    @Nullable
    private String pinGradientColorEnd;

    @Nullable
    private String pinGradientColorStart;

    @Nullable
    private String pinIconColor;

    @Nullable
    private ArrayList<MapPinModel> pinItems;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<GenericGoogleMapClusterItem> CREATOR = new a();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem$a", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "Landroid/os/Parcel;", "in", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<GenericGoogleMapClusterItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GenericGoogleMapClusterItem createFromParcel(Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new GenericGoogleMapClusterItem(in, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GenericGoogleMapClusterItem[] newArray(int size) {
            return new GenericGoogleMapClusterItem[size];
        }
    }

    public /* synthetic */ GenericGoogleMapClusterItem(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // po.c
    public boolean a() {
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList == null) {
            return false;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList.size() > 1;
    }

    @Nullable
    public String b() {
        return null;
    }

    @Override // po.c
    @NotNull
    public p c() {
        LatLng position = getPosition();
        return new p(position.latitude, position.longitude);
    }

    @Override // po.c
    public boolean d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.isMapPinDistinct;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public Float e() {
        return null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericGoogleMapClusterItem)) {
            return false;
        }
        MapPinModel item = getItem();
        MapPinModel item2 = ((GenericGoogleMapClusterItem) other).getItem();
        if (Intrinsics.areEqual(item != null ? item.getUniqueId() : null, item2 != null ? item2.getUniqueId() : null)) {
            if (Intrinsics.areEqual(item != null ? Double.valueOf(item.getLatitude()) : null, item2 != null ? Double.valueOf(item2.getLatitude()) : null)) {
                if (Intrinsics.areEqual(item != null ? Double.valueOf(item.getLongitude()) : null, item2 != null ? Double.valueOf(item2.getLongitude()) : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // po.c
    @Nullable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public MapPinModel getItem() {
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList != null) {
            return (MapPinModel) CollectionsKt.first(arrayList);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPinGradientColorEnd() {
        return this.pinGradientColorEnd;
    }

    @Override // po.c
    @Nullable
    public List<MapPinModel> getItems() {
        return this.pinItems;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @NotNull
    public LatLng getPosition() {
        LatLng latLng;
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                ArrayList<MapPinModel> arrayList2 = this.pinItems;
                Intrinsics.checkNotNull(arrayList2);
                double latitude = arrayList2.get(0).getLatitude();
                ArrayList<MapPinModel> arrayList3 = this.pinItems;
                Intrinsics.checkNotNull(arrayList3);
                latLng = new LatLng(latitude, arrayList3.get(0).getLongitude());
            } else {
                latLng = null;
            }
        } else {
            latLng = null;
        }
        Intrinsics.checkNotNull(latLng);
        return latLng;
    }

    @Nullable
    public String getTitle() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPinGradientColorStart() {
        return this.pinGradientColorStart;
    }

    public int hashCode() {
        MapPinModel item = getItem();
        return Objects.hash(item != null ? item.getUniqueId() : null, item != null ? Double.valueOf(item.getLatitude()) : null, item != null ? Double.valueOf(item.getLongitude()) : null);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPinIconColor() {
        return this.pinIconColor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.pinItems);
    }

    public GenericGoogleMapClusterItem(@Nullable MapPinModel mapPinModel, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z) {
        ArrayList<MapPinModel> arrayList = new ArrayList<>();
        this.pinItems = arrayList;
        if (mapPinModel != null) {
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(mapPinModel);
        }
        this.pinIconColor = str;
        this.pinGradientColorStart = str2;
        this.pinGradientColorEnd = str3;
        this.isMapPinDistinct = z;
    }

    private GenericGoogleMapClusterItem(Parcel parcel) {
        this.pinItems = (ArrayList) parcel.readSerializable();
    }
}
