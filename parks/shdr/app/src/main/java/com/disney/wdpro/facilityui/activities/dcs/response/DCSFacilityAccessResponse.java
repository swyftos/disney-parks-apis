package com.disney.wdpro.facilityui.activities.dcs.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0018\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0018\u00010\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/response/DCSFacilityAccessResponse;", "Ljava/io/Serializable;", "name", "", "facilities", "", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Facility;", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo;", "names", "", "Lcom/disney/wdpro/facilityui/activities/dcs/response/DCSFacilityAccessResponse$Name;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getFacilities", "()Ljava/util/List;", "getNames", "()Ljava/util/Map;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "Name", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DCSFacilityAccessResponse implements Serializable {
    private final List<GroupInfo.Facility> facilities;
    private final String name;
    private final Map<String, Name> names;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/response/DCSFacilityAccessResponse$Name;", "Ljava/io/Serializable;", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Name implements Serializable {
        private final String html;
        private final String text;

        public Name(String text, String html) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(html, "html");
            this.text = text;
            this.html = html;
        }

        public static /* synthetic */ Name copy$default(Name name, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = name.text;
            }
            if ((i & 2) != 0) {
                str2 = name.html;
            }
            return name.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHtml() {
            return this.html;
        }

        public final Name copy(String text, String html) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(html, "html");
            return new Name(text, html);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Name)) {
                return false;
            }
            Name name = (Name) other;
            return Intrinsics.areEqual(this.text, name.text) && Intrinsics.areEqual(this.html, name.html);
        }

        public final String getHtml() {
            return this.html;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.html.hashCode();
        }

        public String toString() {
            return "Name(text=" + this.text + ", html=" + this.html + ")";
        }
    }

    public DCSFacilityAccessResponse(String name, List<GroupInfo.Facility> list, Map<String, Name> names) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(names, "names");
        this.name = name;
        this.facilities = list;
        this.names = names;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DCSFacilityAccessResponse copy$default(DCSFacilityAccessResponse dCSFacilityAccessResponse, String str, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dCSFacilityAccessResponse.name;
        }
        if ((i & 2) != 0) {
            list = dCSFacilityAccessResponse.facilities;
        }
        if ((i & 4) != 0) {
            map = dCSFacilityAccessResponse.names;
        }
        return dCSFacilityAccessResponse.copy(str, list, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<GroupInfo.Facility> component2() {
        return this.facilities;
    }

    public final Map<String, Name> component3() {
        return this.names;
    }

    public final DCSFacilityAccessResponse copy(String name, List<GroupInfo.Facility> facilities, Map<String, Name> names) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(names, "names");
        return new DCSFacilityAccessResponse(name, facilities, names);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DCSFacilityAccessResponse)) {
            return false;
        }
        DCSFacilityAccessResponse dCSFacilityAccessResponse = (DCSFacilityAccessResponse) other;
        return Intrinsics.areEqual(this.name, dCSFacilityAccessResponse.name) && Intrinsics.areEqual(this.facilities, dCSFacilityAccessResponse.facilities) && Intrinsics.areEqual(this.names, dCSFacilityAccessResponse.names);
    }

    public final List<GroupInfo.Facility> getFacilities() {
        return this.facilities;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Name> getNames() {
        return this.names;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        List<GroupInfo.Facility> list = this.facilities;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.names.hashCode();
    }

    public String toString() {
        return "DCSFacilityAccessResponse(name=" + this.name + ", facilities=" + this.facilities + ", names=" + this.names + ")";
    }
}
