package com.disney.commerce.hkdlcommercelib.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import com.disney.hkdluilib.view.selectorrow.CircleOptionSelectorRowComposeDisplayModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionDisplayModel;", C4Constants.LogDomain.DEFAULT, "iconTitleDisplayModel", "Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "circleOptionSelectorComposeDisplayModel", "Lcom/disney/hkdluilib/view/selectorrow/CircleOptionSelectorRowComposeDisplayModel;", "errorAlertDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel;", "content", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;Lcom/disney/hkdluilib/view/selectorrow/CircleOptionSelectorRowComposeDisplayModel;Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel;Ljava/lang/String;)V", "getIconTitleDisplayModel", "()Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "getCircleOptionSelectorComposeDisplayModel", "()Lcom/disney/hkdluilib/view/selectorrow/CircleOptionSelectorRowComposeDisplayModel;", "getErrorAlertDisplayModel", "()Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel;", "getContent", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PreferencesSectionDisplayModel {
    public static final int $stable = 0;
    private final CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorComposeDisplayModel;
    private final String content;
    private final PreferencesSectionErrorAlertDisplayModel errorAlertDisplayModel;
    private final IconTitleDisplayModel iconTitleDisplayModel;

    public PreferencesSectionDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel, PreferencesSectionErrorAlertDisplayModel preferencesSectionErrorAlertDisplayModel, String str) {
        Intrinsics.checkNotNullParameter(iconTitleDisplayModel, "iconTitleDisplayModel");
        Intrinsics.checkNotNullParameter(circleOptionSelectorRowComposeDisplayModel, "circleOptionSelectorComposeDisplayModel");
        this.iconTitleDisplayModel = iconTitleDisplayModel;
        this.circleOptionSelectorComposeDisplayModel = circleOptionSelectorRowComposeDisplayModel;
        this.errorAlertDisplayModel = preferencesSectionErrorAlertDisplayModel;
        this.content = str;
    }

    public static /* synthetic */ PreferencesSectionDisplayModel copy$default(PreferencesSectionDisplayModel preferencesSectionDisplayModel, IconTitleDisplayModel iconTitleDisplayModel, CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel, PreferencesSectionErrorAlertDisplayModel preferencesSectionErrorAlertDisplayModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            iconTitleDisplayModel = preferencesSectionDisplayModel.iconTitleDisplayModel;
        }
        if ((i & 2) != 0) {
            circleOptionSelectorRowComposeDisplayModel = preferencesSectionDisplayModel.circleOptionSelectorComposeDisplayModel;
        }
        if ((i & 4) != 0) {
            preferencesSectionErrorAlertDisplayModel = preferencesSectionDisplayModel.errorAlertDisplayModel;
        }
        if ((i & 8) != 0) {
            str = preferencesSectionDisplayModel.content;
        }
        return preferencesSectionDisplayModel.copy(iconTitleDisplayModel, circleOptionSelectorRowComposeDisplayModel, preferencesSectionErrorAlertDisplayModel, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IconTitleDisplayModel getIconTitleDisplayModel() {
        return this.iconTitleDisplayModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CircleOptionSelectorRowComposeDisplayModel getCircleOptionSelectorComposeDisplayModel() {
        return this.circleOptionSelectorComposeDisplayModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PreferencesSectionErrorAlertDisplayModel getErrorAlertDisplayModel() {
        return this.errorAlertDisplayModel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final PreferencesSectionDisplayModel copy(IconTitleDisplayModel iconTitleDisplayModel, CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorComposeDisplayModel, PreferencesSectionErrorAlertDisplayModel errorAlertDisplayModel, String content) {
        Intrinsics.checkNotNullParameter(iconTitleDisplayModel, "iconTitleDisplayModel");
        Intrinsics.checkNotNullParameter(circleOptionSelectorComposeDisplayModel, "circleOptionSelectorComposeDisplayModel");
        return new PreferencesSectionDisplayModel(iconTitleDisplayModel, circleOptionSelectorComposeDisplayModel, errorAlertDisplayModel, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferencesSectionDisplayModel)) {
            return false;
        }
        PreferencesSectionDisplayModel preferencesSectionDisplayModel = (PreferencesSectionDisplayModel) other;
        return Intrinsics.areEqual(this.iconTitleDisplayModel, preferencesSectionDisplayModel.iconTitleDisplayModel) && Intrinsics.areEqual(this.circleOptionSelectorComposeDisplayModel, preferencesSectionDisplayModel.circleOptionSelectorComposeDisplayModel) && Intrinsics.areEqual(this.errorAlertDisplayModel, preferencesSectionDisplayModel.errorAlertDisplayModel) && Intrinsics.areEqual(this.content, preferencesSectionDisplayModel.content);
    }

    public final CircleOptionSelectorRowComposeDisplayModel getCircleOptionSelectorComposeDisplayModel() {
        return this.circleOptionSelectorComposeDisplayModel;
    }

    public final String getContent() {
        return this.content;
    }

    public final PreferencesSectionErrorAlertDisplayModel getErrorAlertDisplayModel() {
        return this.errorAlertDisplayModel;
    }

    public final IconTitleDisplayModel getIconTitleDisplayModel() {
        return this.iconTitleDisplayModel;
    }

    public int hashCode() {
        int iHashCode = ((this.iconTitleDisplayModel.hashCode() * 31) + this.circleOptionSelectorComposeDisplayModel.hashCode()) * 31;
        PreferencesSectionErrorAlertDisplayModel preferencesSectionErrorAlertDisplayModel = this.errorAlertDisplayModel;
        int iHashCode2 = (iHashCode + (preferencesSectionErrorAlertDisplayModel == null ? 0 : preferencesSectionErrorAlertDisplayModel.hashCode())) * 31;
        String str = this.content;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PreferencesSectionDisplayModel(iconTitleDisplayModel=" + this.iconTitleDisplayModel + ", circleOptionSelectorComposeDisplayModel=" + this.circleOptionSelectorComposeDisplayModel + ", errorAlertDisplayModel=" + this.errorAlertDisplayModel + ", content=" + this.content + ")";
    }

    public /* synthetic */ PreferencesSectionDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel, PreferencesSectionErrorAlertDisplayModel preferencesSectionErrorAlertDisplayModel, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconTitleDisplayModel, circleOptionSelectorRowComposeDisplayModel, (i & 4) != 0 ? null : preferencesSectionErrorAlertDisplayModel, (i & 8) != 0 ? null : str);
    }
}
