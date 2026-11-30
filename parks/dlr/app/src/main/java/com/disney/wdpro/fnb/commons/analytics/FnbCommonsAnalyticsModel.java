package com.disney.wdpro.fnb.commons.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import dp.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR3\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "Landroid/os/Parcelable;", "Ldp/c;", "stateOrAction", StringUtils.EMPTY, StringUtils.EMPTY, "data", "<init>", "(Ldp/c;Ljava/util/Map;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ldp/c;", "b", "()Ldp/c;", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FnbCommonsAnalyticsModel implements Parcelable {

    @Nullable
    private final Map<String, Map<String, String>> data;

    @NotNull
    private final c stateOrAction;

    @NotNull
    public static final Parcelable.Creator<FnbCommonsAnalyticsModel> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<FnbCommonsAnalyticsModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FnbCommonsAnalyticsModel createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            c cVarValueOf = c.valueOf(parcel.readString());
            LinkedHashMap linkedHashMap2 = null;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    String string = parcel.readString();
                    if (parcel.readInt() == 0) {
                        linkedHashMap = null;
                    } else {
                        int i3 = parcel.readInt();
                        linkedHashMap = new LinkedHashMap(i3);
                        for (int i4 = 0; i4 != i3; i4++) {
                            linkedHashMap.put(parcel.readString(), parcel.readString());
                        }
                    }
                    linkedHashMap3.put(string, linkedHashMap);
                }
                linkedHashMap2 = linkedHashMap3;
            }
            return new FnbCommonsAnalyticsModel(cVarValueOf, linkedHashMap2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FnbCommonsAnalyticsModel[] newArray(int i) {
            return new FnbCommonsAnalyticsModel[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FnbCommonsAnalyticsModel(@NotNull c cVar, @Nullable Map<String, ? extends Map<String, String>> map) {
        Intrinsics.checkNotNullParameter(cVar, "stateOrAction");
        this.stateOrAction = cVar;
        this.data = map;
    }

    @Nullable
    public final Map<String, Map<String, String>> a() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getStateOrAction() {
        return this.stateOrAction;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FnbCommonsAnalyticsModel)) {
            return false;
        }
        FnbCommonsAnalyticsModel fnbCommonsAnalyticsModel = (FnbCommonsAnalyticsModel) other;
        return this.stateOrAction == fnbCommonsAnalyticsModel.stateOrAction && Intrinsics.areEqual(this.data, fnbCommonsAnalyticsModel.data);
    }

    public int hashCode() {
        int iHashCode = this.stateOrAction.hashCode() * 31;
        Map<String, Map<String, String>> map = this.data;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        return "FnbCommonsAnalyticsModel(stateOrAction=" + this.stateOrAction + ", data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stateOrAction.name());
        Map<String, Map<String, String>> map = this.data;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, Map<String, String>> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            Map<String, String> value = entry.getValue();
            if (value == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(value.size());
                for (Map.Entry<String, String> entry2 : value.entrySet()) {
                    dest.writeString(entry2.getKey());
                    dest.writeString(entry2.getValue());
                }
            }
        }
    }
}
