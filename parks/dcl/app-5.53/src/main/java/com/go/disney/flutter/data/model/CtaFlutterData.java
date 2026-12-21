package com.go.disney.flutter.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CtaFlutterData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u0011R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b#\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Lcom/go/disney/flutter/data/model/CtaFlutterData;", "", "", AnalyticsConstants.EVENT_ID, "theme", "label", "accessibilityLabel", "actionAnalyticsType", "actionAnalyticsValue", "", "Lcom/go/disney/flutter/data/model/MyPlansAnalyticsRecordPayload;", "actionAnalyticsData", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTheme", "getLabel", "getAccessibilityLabel", "getActionAnalyticsType", "getActionAnalyticsValue", "Ljava/util/List;", "getActionAnalyticsData", "()Ljava/util/List;", "getType", "getValue", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CtaFlutterData {
    private final String accessibilityLabel;
    private final List<MyPlansAnalyticsRecordPayload> actionAnalyticsData;
    private final String actionAnalyticsType;
    private final String actionAnalyticsValue;
    private final String id;
    private final String label;
    private final String theme;
    private final String type;
    private final String value;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaFlutterData)) {
            return false;
        }
        CtaFlutterData ctaFlutterData = (CtaFlutterData) other;
        return Intrinsics.areEqual(this.id, ctaFlutterData.id) && Intrinsics.areEqual(this.theme, ctaFlutterData.theme) && Intrinsics.areEqual(this.label, ctaFlutterData.label) && Intrinsics.areEqual(this.accessibilityLabel, ctaFlutterData.accessibilityLabel) && Intrinsics.areEqual(this.actionAnalyticsType, ctaFlutterData.actionAnalyticsType) && Intrinsics.areEqual(this.actionAnalyticsValue, ctaFlutterData.actionAnalyticsValue) && Intrinsics.areEqual(this.actionAnalyticsData, ctaFlutterData.actionAnalyticsData) && Intrinsics.areEqual(this.type, ctaFlutterData.type) && Intrinsics.areEqual(this.value, ctaFlutterData.value);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.theme;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.actionAnalyticsType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.actionAnalyticsValue;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<MyPlansAnalyticsRecordPayload> list = this.actionAnalyticsData;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.type;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.value;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "CtaFlutterData(id=" + this.id + ", theme=" + this.theme + ", label=" + this.label + ", accessibilityLabel=" + this.accessibilityLabel + ", actionAnalyticsType=" + this.actionAnalyticsType + ", actionAnalyticsValue=" + this.actionAnalyticsValue + ", actionAnalyticsData=" + this.actionAnalyticsData + ", type=" + this.type + ", value=" + this.value + ")";
    }

    public CtaFlutterData(String str, String str2, String str3, String str4, String str5, String str6, List<MyPlansAnalyticsRecordPayload> list, String str7, String str8) {
        this.id = str;
        this.theme = str2;
        this.label = str3;
        this.accessibilityLabel = str4;
        this.actionAnalyticsType = str5;
        this.actionAnalyticsValue = str6;
        this.actionAnalyticsData = list;
        this.type = str7;
        this.value = str8;
    }
}
