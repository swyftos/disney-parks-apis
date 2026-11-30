package gq;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\b\u001a\u00020\u0007*\u00020\u00002.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u00050\u0001¢\u0006\u0004\b\b\u0010\t\u001am\u0010\n\u001a\u00020\u0007*\u00020\u00002Z\u0010\u0006\u001aV\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u00050\u0003j*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u0005`\u0005¢\u0006\u0004\b\n\u0010\u000b\u001aI\u0010\u0010\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\f*\u00020\u00002\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0003j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000`\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001aG\u0010\u0014\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\f*\u00020\u00002\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0012j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000`\u00132\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroid/os/Parcel;", "", "", "Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lkotlin/collections/HashMap;", "map", "", "e", "(Landroid/os/Parcel;Ljava/util/Map;)V", "a", "(Landroid/os/Parcel;Ljava/util/HashMap;)V", "Landroid/os/Parcelable;", "T", "", "parcelableFlags", "c", "(Landroid/os/Parcel;Ljava/util/HashMap;I)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "b", "(Landroid/os/Parcel;Ljava/util/LinkedHashMap;I)V", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParcelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n216#2:84\n216#2,2:85\n217#2:87\n216#2,2:88\n216#2,2:90\n1#3:92\n*S KotlinDebug\n*F\n+ 1 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n*L\n10#1:84\n13#1:85,2\n10#1:87\n40#1:88,2\n59#1:90,2\n*E\n"})
public final class i {
    public static final void a(Parcel parcel, HashMap<String, HashMap<String, SelectableOptionWrapper>> map) {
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

    public static final <T extends Parcelable> void b(Parcel parcel, LinkedHashMap<String, T> linkedHashMap, int i) {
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

    public static final <T extends Parcelable> void c(Parcel parcel, HashMap<String, T> map, int i) {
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

    public static /* synthetic */ void d(Parcel parcel, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        c(parcel, map, i);
    }

    public static final void e(Parcel parcel, Map<String, ? extends HashMap<String, SelectableOptionWrapper>> map) {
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
