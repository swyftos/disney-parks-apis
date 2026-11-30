package com.disney.wdpro.support.acp.model;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ImportantInfo;", "Ljava/io/Serializable;", "title", "", MapBundleKey.MapObjKey.OBJ_SL_VISI, "", "text", "facilities", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getVisible", "()Z", "getText", "getFacilities", "()Ljava/util/List;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ImportantInfo implements Serializable {
    private final List<String> facilities;
    private final String text;
    private final String title;
    private final boolean visible;

    public ImportantInfo(String title, boolean z, String text, List<String> facilities) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        this.title = title;
        this.visible = z;
        this.text = text;
        this.facilities = facilities;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportantInfo copy$default(ImportantInfo importantInfo, String str, boolean z, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = importantInfo.title;
        }
        if ((i & 2) != 0) {
            z = importantInfo.visible;
        }
        if ((i & 4) != 0) {
            str2 = importantInfo.text;
        }
        if ((i & 8) != 0) {
            list = importantInfo.facilities;
        }
        return importantInfo.copy(str, z, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<String> component4() {
        return this.facilities;
    }

    public final ImportantInfo copy(String title, boolean visible, String text, List<String> facilities) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        return new ImportantInfo(title, visible, text, facilities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImportantInfo)) {
            return false;
        }
        ImportantInfo importantInfo = (ImportantInfo) other;
        return Intrinsics.areEqual(this.title, importantInfo.title) && this.visible == importantInfo.visible && Intrinsics.areEqual(this.text, importantInfo.text) && Intrinsics.areEqual(this.facilities, importantInfo.facilities);
    }

    public final List<String> getFacilities() {
        return this.facilities;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + Boolean.hashCode(this.visible)) * 31) + this.text.hashCode()) * 31) + this.facilities.hashCode();
    }

    public String toString() {
        return "ImportantInfo(title=" + this.title + ", visible=" + this.visible + ", text=" + this.text + ", facilities=" + this.facilities + ")";
    }
}
