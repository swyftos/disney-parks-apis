package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000fR%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ActionEvent;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType;", "actionType", "", "deepLink", AtHomeContentViewModel.VIDEO_ANALYTICS_TYPE, AtHomeContentViewModel.VIDEO_ANALYTICS_ACTION, "", "analyticsParams", "", "params", "<init>", "(Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType;", "getActionType", "()Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType;", "Ljava/lang/String;", "getDeepLink", "setDeepLink", "(Ljava/lang/String;)V", "getAnalyticsType", "getAnalyticsAction", "Ljava/util/Map;", "getAnalyticsParams", "()Ljava/util/Map;", "Ljava/lang/Object;", "getParams", "()Ljava/lang/Object;", "setParams", "(Ljava/lang/Object;)V", "ActionType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ActionEvent implements Serializable {
    private final ActionType actionType;
    private final String analyticsAction;
    private final Map<String, String> analyticsParams;
    private final String analyticsType;
    private String deepLink;
    private Object params;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionEvent)) {
            return false;
        }
        ActionEvent actionEvent = (ActionEvent) other;
        return this.actionType == actionEvent.actionType && Intrinsics.areEqual(this.deepLink, actionEvent.deepLink) && Intrinsics.areEqual(this.analyticsType, actionEvent.analyticsType) && Intrinsics.areEqual(this.analyticsAction, actionEvent.analyticsAction) && Intrinsics.areEqual(this.analyticsParams, actionEvent.analyticsParams) && Intrinsics.areEqual(this.params, actionEvent.params);
    }

    public int hashCode() {
        ActionType actionType = this.actionType;
        int iHashCode = (((actionType == null ? 0 : actionType.hashCode()) * 31) + this.deepLink.hashCode()) * 31;
        String str = this.analyticsType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.analyticsAction;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.analyticsParams;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.params;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "ActionEvent(actionType=" + this.actionType + ", deepLink=" + this.deepLink + ", analyticsType=" + this.analyticsType + ", analyticsAction=" + this.analyticsAction + ", analyticsParams=" + this.analyticsParams + ", params=" + this.params + ')';
    }

    public ActionEvent(ActionType actionType, String str, String str2, String str3, Map<String, String> map, Object obj) {
        Intrinsics.checkNotNullParameter(str, "deepLink");
        this.actionType = actionType;
        this.deepLink = str;
        this.analyticsType = str2;
        this.analyticsAction = str3;
        this.analyticsParams = map;
        this.params = obj;
    }

    public /* synthetic */ ActionEvent(ActionType actionType, String str, String str2, String str3, Map map, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionType, str, str2, str3, map, (i & 32) != 0 ? null : obj);
    }

    public final ActionType getActionType() {
        return this.actionType;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final void setDeepLink(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deepLink = str;
    }

    public final String getAnalyticsType() {
        return this.analyticsType;
    }

    public final String getAnalyticsAction() {
        return this.analyticsAction;
    }

    public final Map<String, String> getAnalyticsParams() {
        return this.analyticsParams;
    }

    public final Object getParams() {
        return this.params;
    }

    public final void setParams(Object obj) {
        this.params = obj;
    }

    /* JADX INFO: compiled from: ActionEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "DEEPLINK", "LOCAL_ACTION", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum ActionType {
        DEEPLINK(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK),
        LOCAL_ACTION("localAction");

        private final String type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        ActionType(String str) {
            this.type = str;
        }

        public final String getType() {
            return this.type;
        }

        /* JADX INFO: compiled from: ActionEvent.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType$Companion;", "", "<init>", "()V", "getType", "Lcom/go/disney/disneycruise/common/model/ActionEvent$ActionType;", "type", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @SourceDebugExtension({"SMAP\nActionEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionEvent.kt\ncom/go/disney/disneycruise/common/model/ActionEvent$ActionType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,31:1\n1310#2,2:32\n*S KotlinDebug\n*F\n+ 1 ActionEvent.kt\ncom/go/disney/disneycruise/common/model/ActionEvent$ActionType$Companion\n*L\n27#1:32,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ActionType getType(String type) {
                for (ActionType actionType : ActionType.values()) {
                    if (Intrinsics.areEqual(actionType.getType(), type)) {
                        return actionType;
                    }
                }
                return null;
            }
        }
    }
}
