package com.allegion.logging.property;

import com.allegion.logging.entry.IAlEntry;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"consolidate", "", "", "Ljava/io/Serializable;", "", "Lcom/allegion/logging/property/AlProperty;", "entry", "Lcom/allegion/logging/entry/IAlEntry;", "AlLogging_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlProperty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlProperty.kt\ncom/allegion/logging/property/AlPropertyKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,39:1\n215#2,2:40\n*S KotlinDebug\n*F\n+ 1 AlProperty.kt\ncom/allegion/logging/property/AlPropertyKt\n*L\n32#1:40,2\n*E\n"})
public final class AlPropertyKt {
    @NotNull
    public static final Map<String, Serializable> consolidate(@NotNull Set<AlProperty> set, @NotNull IAlEntry iAlEntry) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(iAlEntry, "entry");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AlProperty alProperty : set) {
            if (((Boolean) alProperty.getAppliesToEntry().invoke(iAlEntry)).booleanValue()) {
                for (Map.Entry<String, Serializable> entry : alProperty.getPairs().entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return linkedHashMap;
    }
}
