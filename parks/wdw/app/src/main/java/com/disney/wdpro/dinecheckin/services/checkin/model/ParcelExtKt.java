package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.service.utils.Currency;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a6\u0010\u0004\u001a\u00020\u0005*\u00020\u00032*\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0007\u001a6\u0010\u000b\u001a\u00020\u0005*\u00020\u00032*\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0007\u001a@\u0010\f\u001a\u00020\u0005\"\b\b\u0000\u0010\r*\u00020\u000e*\u00020\u00032\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r0\u000fj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r`\u00102\u0006\u0010\u0011\u001a\u00020\t\u001a=\u0010\u0012\u001a\u00020\u0005\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u000e*\u00020\u00032\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r0\u000fj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r`\u0010H\u0086\b\u001aB\u0010\u0013\u001a\u00020\u0005\"\b\b\u0000\u0010\r*\u00020\u000e*\u00020\u00032\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r0\u0014j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r`\u00152\b\b\u0002\u0010\u0011\u001a\u00020\t\u001a=\u0010\u0016\u001a\u00020\u0005\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u000e*\u00020\u00032\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r0\u0014j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\r`\u0015H\u0086\b\u001a:\u0010\u0017\u001a\u00020\u0005*\u00020\u00032.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00190\u0014j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0019`\u00150\u0018\u001af\u0010\u001a\u001a\u00020\u0005*\u00020\u00032Z\u0010\u0006\u001aV\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00190\u0014j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0019`\u00150\u0014j*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00190\u0014j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0019`\u0015`\u0015¨\u0006\u001b"}, d2 = {"readStringList", "", "", "Landroid/os/Parcel;", "readMap", "", "map", "", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/service/utils/Currency;", "writeMutableMap", "writeLinkedHashMap", "T", "Landroid/os/Parcelable;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "parcelableFlags", "readLinkedHashMap", "writeParcelableHashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "readParcelableHashMap", "writeSelectableOptionsMap", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "readSelectableOptionsMap", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParcelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParcelExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,119:1\n1#2:120\n221#3:121\n221#3,2:122\n222#3:124\n221#3,2:125\n221#3,2:127\n221#3:129\n221#3,2:130\n222#3:132\n*S KotlinDebug\n*F\n+ 1 ParcelExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelExtKt\n*L\n42#1:121\n45#1:122,2\n42#1:124\n55#1:125,2\n74#1:127,2\n93#1:129\n96#1:130,2\n93#1:132\n*E\n"})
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

    public static final void readMap(@NotNull Parcel parcel, @NotNull Map<String, Map<String, Pair<Integer, Currency>>> map) {
        Map<String, Pair<Integer, Currency>> map2;
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            map.put(string, new LinkedHashMap());
            int i3 = parcel.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                String string2 = parcel.readString();
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                if (string2 != null && (map2 = map.get(string)) != null) {
                    map2.put(string2, new Pair<>(Integer.valueOf(i5), new Currency(i6)));
                }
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

    public static final void writeMutableMap(@NotNull Parcel parcel, @NotNull Map<String, Map<String, Pair<Integer, Currency>>> map) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        parcel.writeInt(map.size());
        for (Map.Entry<String, Map<String, Pair<Integer, Currency>>> entry : map.entrySet()) {
            String key = entry.getKey();
            Map<String, Pair<Integer, Currency>> value = entry.getValue();
            parcel.writeString(key);
            parcel.writeInt(value.size());
            for (Map.Entry<String, Pair<Integer, Currency>> entry2 : value.entrySet()) {
                String key2 = entry2.getKey();
                Pair<Integer, Currency> value2 = entry2.getValue();
                parcel.writeString(key2);
                parcel.writeInt(((Number) value2.getFirst()).intValue());
                Currency currency = (Currency) value2.getSecond();
                if (currency != null) {
                    parcel.writeInt(currency.getCents());
                }
            }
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
