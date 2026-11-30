package com.disney.wdpro.dinecheckin.devtools.secretsettings;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/secretsettings/SecretLocationOverrideResolver;", "", "<init>", "()V", "resolveEffectiveCoordinates", "", "anchorCoordinatesOverride", "offsetMetersRaw", "bearingDegreesRaw", "parseLatLon", "Lkotlin/Pair;", "", "anchor", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecretLocationOverrideResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecretLocationOverrideResolver.kt\ncom/disney/wdpro/dinecheckin/devtools/secretsettings/SecretLocationOverrideResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1563#2:55\n1634#2,3:56\n774#2:59\n865#2,2:60\n*S KotlinDebug\n*F\n+ 1 SecretLocationOverrideResolver.kt\ncom/disney/wdpro/dinecheckin/devtools/secretsettings/SecretLocationOverrideResolver\n*L\n47#1:55\n47#1:56,3\n47#1:59\n47#1:60,2\n*E\n"})
public final class SecretLocationOverrideResolver {
    public static final int $stable = 0;

    @NotNull
    public static final SecretLocationOverrideResolver INSTANCE = new SecretLocationOverrideResolver();

    private SecretLocationOverrideResolver() {
    }

    private final Pair<Double, Double> parseLatLon(String anchor) {
        Double doubleOrNull;
        Double doubleOrNull2;
        List listSplit$default = StringsKt.split$default(anchor, new String[]{EventConstantsKt.CHECK_IN_COMMA_SYMBOL}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() < 2 || (doubleOrNull = StringsKt.toDoubleOrNull((String) arrayList2.get(0))) == null || (doubleOrNull2 = StringsKt.toDoubleOrNull((String) arrayList2.get(1))) == null) {
            return null;
        }
        return TuplesKt.to(doubleOrNull, doubleOrNull2);
    }

    @Nullable
    public final String resolveEffectiveCoordinates(@Nullable String anchorCoordinatesOverride, @Nullable String offsetMetersRaw, @Nullable String bearingDegreesRaw) {
        Pair<Double, Double> latLon;
        String string;
        Double doubleOrNull;
        String string2;
        Double doubleOrNull2;
        String string3 = anchorCoordinatesOverride != null ? StringsKt.trim(anchorCoordinatesOverride).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        if (string3.length() == 0) {
            return null;
        }
        double dDoubleValue = (offsetMetersRaw == null || (string2 = StringsKt.trim(offsetMetersRaw).toString()) == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(string2)) == null) ? 0.0d : doubleOrNull2.doubleValue();
        double dDoubleValue2 = (bearingDegreesRaw == null || (string = StringsKt.trim(bearingDegreesRaw).toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) ? 0.0d : doubleOrNull.doubleValue();
        if (dDoubleValue <= 0.0d || (latLon = parseLatLon(string3)) == null) {
            return string3;
        }
        Pair<Double, Double> pairOffsetFromAnchor = GeolocationOffsetCalculator.INSTANCE.offsetFromAnchor(((Number) latLon.component1()).doubleValue(), ((Number) latLon.component2()).doubleValue(), dDoubleValue, dDoubleValue2);
        double dDoubleValue3 = ((Number) pairOffsetFromAnchor.component1()).doubleValue();
        double dDoubleValue4 = ((Number) pairOffsetFromAnchor.component2()).doubleValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.8f,%.8f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3), Double.valueOf(dDoubleValue4)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
