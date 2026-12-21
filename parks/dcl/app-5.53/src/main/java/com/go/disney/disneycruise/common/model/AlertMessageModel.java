package com.go.disney.disneycruise.common.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertMessageModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", "buttons", "", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Ljava/util/Map;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "setContent", "(Lcom/go/disney/disneycruise/common/model/ContentModel;)V", "getContentAccessibility", "getButtons", "()Ljava/util/Map;", "setButtons", "(Ljava/util/Map;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AlertMessageModel {
    public static final int $stable = 8;
    private Map<String, AssemblyButtonModel> buttons;
    private ContentModel content;
    private final ContentModel contentAccessibility;

    public AlertMessageModel() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlertMessageModel copy$default(AlertMessageModel alertMessageModel, ContentModel contentModel, ContentModel contentModel2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = alertMessageModel.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = alertMessageModel.contentAccessibility;
        }
        if ((i & 4) != 0) {
            map = alertMessageModel.buttons;
        }
        return alertMessageModel.copy(contentModel, contentModel2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> component3() {
        return this.buttons;
    }

    public final AlertMessageModel copy(ContentModel content, ContentModel contentAccessibility, Map<String, AssemblyButtonModel> buttons) {
        return new AlertMessageModel(content, contentAccessibility, buttons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertMessageModel)) {
            return false;
        }
        AlertMessageModel alertMessageModel = (AlertMessageModel) other;
        return Intrinsics.areEqual(this.content, alertMessageModel.content) && Intrinsics.areEqual(this.contentAccessibility, alertMessageModel.contentAccessibility) && Intrinsics.areEqual(this.buttons, alertMessageModel.buttons);
    }

    public int hashCode() {
        ContentModel contentModel = this.content;
        int iHashCode = (contentModel == null ? 0 : contentModel.hashCode()) * 31;
        ContentModel contentModel2 = this.contentAccessibility;
        int iHashCode2 = (iHashCode + (contentModel2 == null ? 0 : contentModel2.hashCode())) * 31;
        Map<String, AssemblyButtonModel> map = this.buttons;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AlertMessageModel(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", buttons=" + this.buttons + ')';
    }

    public AlertMessageModel(ContentModel contentModel, ContentModel contentModel2, Map<String, AssemblyButtonModel> map) {
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.buttons = map;
    }

    public /* synthetic */ AlertMessageModel(ContentModel contentModel, ContentModel contentModel2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentModel, (i & 2) != 0 ? null : contentModel2, (i & 4) != 0 ? null : map);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final void setContent(ContentModel contentModel) {
        this.content = contentModel;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> getButtons() {
        return this.buttons;
    }

    public final void setButtons(Map<String, AssemblyButtonModel> map) {
        this.buttons = map;
    }
}
