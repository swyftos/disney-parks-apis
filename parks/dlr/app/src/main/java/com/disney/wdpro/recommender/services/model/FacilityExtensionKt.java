package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0001\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"trimAncestorThemeParkName", "", "Lcom/disney/wdpro/facility/model/Facility;", "trimName", "oneSourceId", "getOneSourceId", "(Lcom/disney/wdpro/facility/model/Facility;)Ljava/lang/String;", "disneyNameTrim", "DISNEY_TITLE", "WATER_PARK", "THEME_PARK", "PARK", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FacilityExtensionKt {

    @NotNull
    public static final String DISNEY_TITLE = "Disney's ";

    @NotNull
    public static final String PARK = " Park";

    @NotNull
    public static final String THEME_PARK = " Theme Park";

    @NotNull
    public static final String WATER_PARK = " Water Park";

    @NotNull
    public static final String disneyNameTrim(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(str, DISNEY_TITLE, (String) null, 2, (Object) null), WATER_PARK, (String) null, 2, (Object) null), THEME_PARK, (String) null, 2, (Object) null), PARK, (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String getOneSourceId(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return StringsKt.substringBefore$default(id, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String trimAncestorThemeParkName(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String ancestorThemePark = facility.getAncestorThemePark();
        Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
        return StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(ancestorThemePark, DISNEY_TITLE, (String) null, 2, (Object) null), WATER_PARK, (String) null, 2, (Object) null), THEME_PARK, (String) null, 2, (Object) null), PARK, (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String trimName(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(name, DISNEY_TITLE, (String) null, 2, (Object) null), WATER_PARK, (String) null, 2, (Object) null), THEME_PARK, (String) null, 2, (Object) null), PARK, (String) null, 2, (Object) null);
    }
}
