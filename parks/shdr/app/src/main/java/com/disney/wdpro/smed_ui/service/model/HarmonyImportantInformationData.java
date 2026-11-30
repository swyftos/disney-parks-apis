package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/HarmonyImportantInformationData;", "Ljava/io/Serializable;", "id", "", "importantInformation", "Lcom/disney/wdpro/smed_ui/service/model/ImportantInformation;", "customizeText", "Lcom/disney/wdpro/smed_ui/service/model/CustomizeText;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/smed_ui/service/model/ImportantInformation;Lcom/disney/wdpro/smed_ui/service/model/CustomizeText;)V", "getId", "()Ljava/lang/String;", "getImportantInformation", "()Lcom/disney/wdpro/smed_ui/service/model/ImportantInformation;", "getCustomizeText", "()Lcom/disney/wdpro/smed_ui/service/model/CustomizeText;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HarmonyImportantInformationData implements Serializable {
    private final CustomizeText customizeText;
    private final String id;
    private final ImportantInformation importantInformation;

    public HarmonyImportantInformationData(String id, ImportantInformation importantInformation, CustomizeText customizeText) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(importantInformation, "importantInformation");
        Intrinsics.checkNotNullParameter(customizeText, "customizeText");
        this.id = id;
        this.importantInformation = importantInformation;
        this.customizeText = customizeText;
    }

    public static /* synthetic */ HarmonyImportantInformationData copy$default(HarmonyImportantInformationData harmonyImportantInformationData, String str, ImportantInformation importantInformation, CustomizeText customizeText, int i, Object obj) {
        if ((i & 1) != 0) {
            str = harmonyImportantInformationData.id;
        }
        if ((i & 2) != 0) {
            importantInformation = harmonyImportantInformationData.importantInformation;
        }
        if ((i & 4) != 0) {
            customizeText = harmonyImportantInformationData.customizeText;
        }
        return harmonyImportantInformationData.copy(str, importantInformation, customizeText);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImportantInformation getImportantInformation() {
        return this.importantInformation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CustomizeText getCustomizeText() {
        return this.customizeText;
    }

    public final HarmonyImportantInformationData copy(String id, ImportantInformation importantInformation, CustomizeText customizeText) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(importantInformation, "importantInformation");
        Intrinsics.checkNotNullParameter(customizeText, "customizeText");
        return new HarmonyImportantInformationData(id, importantInformation, customizeText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HarmonyImportantInformationData)) {
            return false;
        }
        HarmonyImportantInformationData harmonyImportantInformationData = (HarmonyImportantInformationData) other;
        return Intrinsics.areEqual(this.id, harmonyImportantInformationData.id) && Intrinsics.areEqual(this.importantInformation, harmonyImportantInformationData.importantInformation) && Intrinsics.areEqual(this.customizeText, harmonyImportantInformationData.customizeText);
    }

    public final CustomizeText getCustomizeText() {
        return this.customizeText;
    }

    public final String getId() {
        return this.id;
    }

    public final ImportantInformation getImportantInformation() {
        return this.importantInformation;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.importantInformation.hashCode()) * 31) + this.customizeText.hashCode();
    }

    public String toString() {
        return "HarmonyImportantInformationData(id=" + this.id + ", importantInformation=" + this.importantInformation + ", customizeText=" + this.customizeText + ")";
    }
}
