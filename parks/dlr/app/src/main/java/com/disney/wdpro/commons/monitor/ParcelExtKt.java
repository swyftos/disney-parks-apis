package com.disney.wdpro.commons.monitor;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00022.\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007`\b0\u0004\u001af\u0010\t\u001a\u00020\u0001*\u00020\u00022Z\u0010\u0003\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007`\b0\u0006j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007`\b`\b\u001aB\u0010\n\u001a\u00020\u0001\"\b\b\u0000\u0010\u000b*\u00020\f*\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b`\b2\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a=\u0010\u000f\u001a\u00020\u0001\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\f*\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b`\bH\u0086\b\u001a@\u0010\u0010\u001a\u00020\u0001\"\b\b\u0000\u0010\u000b*\u00020\f*\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b0\u0011j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b`\u00122\u0006\u0010\r\u001a\u00020\u000e\u001a=\u0010\u0013\u001a\u00020\u0001\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\f*\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b0\u0011j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b`\u0012H\u0086\b\u001a\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015*\u00020\u0002¨\u0006\u0016"}, d2 = {"writeSelectableOptionsMap", "", "Landroid/os/Parcel;", "map", "", "", "Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lkotlin/collections/HashMap;", "readSelectableOptionsMap", "writeParcelableHashMap", "T", "Landroid/os/Parcelable;", "parcelableFlags", "", "readParcelableHashMap", "writeLinkedHashMap", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "readLinkedHashMap", "readStringList", "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParcelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n216#2:84\n216#2,2:85\n217#2:87\n216#2,2:88\n216#2,2:90\n1#3:92\n*S KotlinDebug\n*F\n+ 1 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n*L\n10#1:84\n13#1:85,2\n10#1:87\n40#1:88,2\n59#1:90,2\n*E\n"})
public final class ParcelExtKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T extends Parcelable> void readLinkedHashMap(Parcel parcel, LinkedHashMap<String, T> linkedHashMap) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(linkedHashMap, "map");
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            Intrinsics.reifiedOperationMarker(4, "T");
            Parcelable parcelable = parcel.readParcelable(Parcelable.class.getClassLoader());
            if (string != null && parcelable != null) {
                linkedHashMap.put(string, parcelable);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T extends Parcelable> void readParcelableHashMap(Parcel parcel, HashMap<String, T> map) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            Intrinsics.reifiedOperationMarker(4, "T");
            Parcelable parcelable = parcel.readParcelable(Parcelable.class.getClassLoader());
            if (string != null && parcelable != null) {
                map.put(string, parcelable);
            }
        }
    }

    public static final void readSelectableOptionsMap(@NotNull Parcel parcel, @NotNull HashMap<String, HashMap<String, SelectableOptionWrapper>> map) {
        HashMap<String, SelectableOptionWrapper> map2;
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string != null) {
                map.put(string, new HashMap<>());
                int i3 = parcel.readInt();
                for (int i4 = 0; i4 < i3; i4++) {
                    String string2 = parcel.readString();
                    SelectableOptionWrapper selectableOptionWrapper = (SelectableOptionWrapper) parcel.readParcelable(SelectableOptionWrapper.class.getClassLoader());
                    if (string2 != null && selectableOptionWrapper != null && (map2 = map.get(string)) != null) {
                        map2.put(string2, selectableOptionWrapper);
                    }
                }
            }
        }
    }

    @NotNull
    public static final List<String> readStringList(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    public static final <T extends Parcelable> void writeLinkedHashMap(@NotNull Parcel parcel, @NotNull LinkedHashMap<String, T> linkedHashMap, int i) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(linkedHashMap, "map");
        parcel.writeInt(linkedHashMap.size());
        for (Map.Entry<String, T> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            T value = entry.getValue();
            parcel.writeString(key);
            parcel.writeParcelable(value, i);
        }
    }

    public static final <T extends Parcelable> void writeParcelableHashMap(@NotNull Parcel parcel, @NotNull HashMap<String, T> map, int i) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        parcel.writeInt(map.size());
        for (Map.Entry<String, T> entry : map.entrySet()) {
            String key = entry.getKey();
            T value = entry.getValue();
            parcel.writeString(key);
            parcel.writeParcelable(value, i);
        }
    }

    public static /* synthetic */ void writeParcelableHashMap$default(Parcel parcel, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        writeParcelableHashMap(parcel, map, i);
    }

    public static final void writeSelectableOptionsMap(@NotNull Parcel parcel, @NotNull Map<String, ? extends HashMap<String, SelectableOptionWrapper>> map) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        parcel.writeInt(map.size());
        for (Map.Entry<String, ? extends HashMap<String, SelectableOptionWrapper>> entry : map.entrySet()) {
            String key = entry.getKey();
            HashMap<String, SelectableOptionWrapper> value = entry.getValue();
            parcel.writeString(key);
            parcel.writeInt(value.size());
            for (Map.Entry<String, SelectableOptionWrapper> entry2 : value.entrySet()) {
                String key2 = entry2.getKey();
                SelectableOptionWrapper value2 = entry2.getValue();
                parcel.writeString(key2);
                parcel.writeParcelable(value2, 0);
            }
        }
    }
}
