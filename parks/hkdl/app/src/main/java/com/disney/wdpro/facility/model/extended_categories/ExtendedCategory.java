package com.disney.wdpro.facility.model.extended_categories;

import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/facility/model/extended_categories/Context;", "groups", "", "Lcom/disney/wdpro/facility/model/extended_categories/Group;", NotificationCenterActivity.NOTIFICATION_ID, "", "settings", "Lcom/disney/wdpro/facility/model/extended_categories/Settings;", "<init>", "(Lcom/disney/wdpro/facility/model/extended_categories/Context;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/facility/model/extended_categories/Settings;)V", "getContext", "()Lcom/disney/wdpro/facility/model/extended_categories/Context;", "getGroups", "()Ljava/util/List;", "getId", "()Ljava/lang/String;", "getSettings", "()Lcom/disney/wdpro/facility/model/extended_categories/Settings;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtendedCategory {
    private final Context context;
    private final List<Group> groups;
    private final String id;
    private final Settings settings;

    public ExtendedCategory(@JsonProperty(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT) Context context, @JsonProperty("groups") List<Group> list, @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String str, @JsonProperty("settings") Settings settings) {
        this.context = context;
        this.groups = list;
        this.id = str;
        this.settings = settings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtendedCategory copy$default(ExtendedCategory extendedCategory, Context context, List list, String str, Settings settings, int i, Object obj) {
        if ((i & 1) != 0) {
            context = extendedCategory.context;
        }
        if ((i & 2) != 0) {
            list = extendedCategory.groups;
        }
        if ((i & 4) != 0) {
            str = extendedCategory.id;
        }
        if ((i & 8) != 0) {
            settings = extendedCategory.settings;
        }
        return extendedCategory.copy(context, list, str, settings);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final List<Group> component2() {
        return this.groups;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Settings getSettings() {
        return this.settings;
    }

    public final ExtendedCategory copy(@JsonProperty(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT) Context context, @JsonProperty("groups") List<Group> groups, @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String id, @JsonProperty("settings") Settings settings) {
        return new ExtendedCategory(context, groups, id, settings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtendedCategory)) {
            return false;
        }
        ExtendedCategory extendedCategory = (ExtendedCategory) other;
        return Intrinsics.areEqual(this.context, extendedCategory.context) && Intrinsics.areEqual(this.groups, extendedCategory.groups) && Intrinsics.areEqual(this.id, extendedCategory.id) && Intrinsics.areEqual(this.settings, extendedCategory.settings);
    }

    public final Context getContext() {
        return this.context;
    }

    public final List<Group> getGroups() {
        return this.groups;
    }

    public final String getId() {
        return this.id;
    }

    public final Settings getSettings() {
        return this.settings;
    }

    public int hashCode() {
        Context context = this.context;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        List<Group> list = this.groups;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.id;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Settings settings = this.settings;
        return iHashCode3 + (settings != null ? settings.hashCode() : 0);
    }

    public String toString() {
        return "ExtendedCategory(context=" + this.context + ", groups=" + this.groups + ", id=" + this.id + ", settings=" + this.settings + ")";
    }
}
