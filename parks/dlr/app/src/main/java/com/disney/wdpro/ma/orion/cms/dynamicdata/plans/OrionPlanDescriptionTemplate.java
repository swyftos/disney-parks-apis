package com.disney.wdpro.ma.orion.cms.dynamicdata.plans;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J2\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003J2\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003J<\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0002J\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplate;", "", "descriptionTemplate", "", "accessibilityTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "createPlanDescription", "startTime", "endTime", "name", "location", "replaceAccessibilityTemplate", "replaceTemplatedFields", "template", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPlanDescriptionTemplate {

    @NotNull
    private static final String END_TIME_PLACEHOLDER = "{endTime}";

    @NotNull
    private static final String LOCATION_PLACEHOLDER = "{experienceLocation}";

    @NotNull
    private static final String NAME_PLACEHOLDER = "{experienceName}";

    @NotNull
    private static final String START_TIME_PLACEHOLDER = "{startTime}";

    @NotNull
    private final String accessibilityTemplate;

    @NotNull
    private final String descriptionTemplate;

    public OrionPlanDescriptionTemplate(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "descriptionTemplate");
        Intrinsics.checkNotNullParameter(str2, "accessibilityTemplate");
        this.descriptionTemplate = str;
        this.accessibilityTemplate = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getDescriptionTemplate() {
        return this.descriptionTemplate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getAccessibilityTemplate() {
        return this.accessibilityTemplate;
    }

    public static /* synthetic */ OrionPlanDescriptionTemplate copy$default(OrionPlanDescriptionTemplate orionPlanDescriptionTemplate, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPlanDescriptionTemplate.descriptionTemplate;
        }
        if ((i & 2) != 0) {
            str2 = orionPlanDescriptionTemplate.accessibilityTemplate;
        }
        return orionPlanDescriptionTemplate.copy(str, str2);
    }

    public static /* synthetic */ String createPlanDescription$default(OrionPlanDescriptionTemplate orionPlanDescriptionTemplate, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return orionPlanDescriptionTemplate.createPlanDescription(str, str2, str3, str4);
    }

    public static /* synthetic */ String replaceAccessibilityTemplate$default(OrionPlanDescriptionTemplate orionPlanDescriptionTemplate, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return orionPlanDescriptionTemplate.replaceAccessibilityTemplate(str, str2, str3, str4);
    }

    private final String replaceTemplatedFields(String template, String startTime, String endTime, String name, String location) {
        String strReplace$default = StringsKt.replace$default(template, START_TIME_PLACEHOLDER, startTime, false, 4, (Object) null);
        if (endTime != null && endTime.length() != 0) {
            strReplace$default = StringsKt.replace$default(strReplace$default, END_TIME_PLACEHOLDER, endTime, false, 4, (Object) null);
        }
        String strReplace$default2 = strReplace$default;
        if (name != null && name.length() != 0) {
            strReplace$default2 = StringsKt.replace$default(strReplace$default2, NAME_PLACEHOLDER, name, false, 4, (Object) null);
        }
        String str = strReplace$default2;
        return (location == null || location.length() == 0) ? str : StringsKt.replace$default(str, LOCATION_PLACEHOLDER, location, false, 4, (Object) null);
    }

    static /* synthetic */ String replaceTemplatedFields$default(OrionPlanDescriptionTemplate orionPlanDescriptionTemplate, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        return orionPlanDescriptionTemplate.replaceTemplatedFields(str, str2, str3, str4, str5);
    }

    @NotNull
    public final OrionPlanDescriptionTemplate copy(@NotNull String descriptionTemplate, @NotNull String accessibilityTemplate) {
        Intrinsics.checkNotNullParameter(descriptionTemplate, "descriptionTemplate");
        Intrinsics.checkNotNullParameter(accessibilityTemplate, "accessibilityTemplate");
        return new OrionPlanDescriptionTemplate(descriptionTemplate, accessibilityTemplate);
    }

    @NotNull
    public final String createPlanDescription(@NotNull String startTime, @Nullable String endTime, @Nullable String name, @Nullable String location) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        return replaceTemplatedFields(this.descriptionTemplate, startTime, endTime, name, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPlanDescriptionTemplate)) {
            return false;
        }
        OrionPlanDescriptionTemplate orionPlanDescriptionTemplate = (OrionPlanDescriptionTemplate) other;
        return Intrinsics.areEqual(this.descriptionTemplate, orionPlanDescriptionTemplate.descriptionTemplate) && Intrinsics.areEqual(this.accessibilityTemplate, orionPlanDescriptionTemplate.accessibilityTemplate);
    }

    public int hashCode() {
        return (this.descriptionTemplate.hashCode() * 31) + this.accessibilityTemplate.hashCode();
    }

    @NotNull
    public final String replaceAccessibilityTemplate(@NotNull String startTime, @Nullable String endTime, @Nullable String name, @Nullable String location) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        return replaceTemplatedFields(this.accessibilityTemplate, startTime, endTime, name, location);
    }

    @NotNull
    public String toString() {
        return "OrionPlanDescriptionTemplate(descriptionTemplate=" + this.descriptionTemplate + ", accessibilityTemplate=" + this.accessibilityTemplate + ")";
    }
}
