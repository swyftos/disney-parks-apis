package com.disney.wdpro.digital_key_core.domain.models;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.utils.MapAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptIntTitle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/models/OptIntTitle;", "", "description", "", MapAttributes.OPTIN_SELECTABLE_TEXT, "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getSelectableText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class OptIntTitle {
    private final String description;
    private final String selectableText;

    /* JADX WARN: Illegal instructions before constructor call */
    public OptIntTitle() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ OptIntTitle copy$default(OptIntTitle optIntTitle, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optIntTitle.description;
        }
        if ((i & 2) != 0) {
            str2 = optIntTitle.selectableText;
        }
        return optIntTitle.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectableText() {
        return this.selectableText;
    }

    public final OptIntTitle copy(String description, String selectableText) {
        return new OptIntTitle(description, selectableText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptIntTitle)) {
            return false;
        }
        OptIntTitle optIntTitle = (OptIntTitle) other;
        return Intrinsics.areEqual(this.description, optIntTitle.description) && Intrinsics.areEqual(this.selectableText, optIntTitle.selectableText);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectableText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OptIntTitle(description=" + this.description + ", selectableText=" + this.selectableText + ')';
    }

    public OptIntTitle(String str, String str2) {
        this.description = str;
        this.selectableText = str2;
    }

    public /* synthetic */ OptIntTitle(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getSelectableText() {
        return this.selectableText;
    }
}
