package com.disney.wdpro.digital_key_core.domain.states;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalKeyButtonInfo.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "", "title", "", LightboxActivity.ACTION_NAME_EXTRA, "action", "Lkotlin/Function0;", "", "style", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getAction", "()Lkotlin/jvm/functions/Function0;", "getActionName", "()Ljava/lang/String;", "getStyle", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DigitalKeyButtonInfo {
    private final Function0<Unit> action;
    private final String actionName;
    private final String style;
    private final String title;

    public DigitalKeyButtonInfo() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DigitalKeyButtonInfo copy$default(DigitalKeyButtonInfo digitalKeyButtonInfo, String str, String str2, Function0 function0, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = digitalKeyButtonInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = digitalKeyButtonInfo.actionName;
        }
        if ((i & 4) != 0) {
            function0 = digitalKeyButtonInfo.action;
        }
        if ((i & 8) != 0) {
            str3 = digitalKeyButtonInfo.style;
        }
        return digitalKeyButtonInfo.copy(str, str2, function0, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    public final Function0<Unit> component3() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    public final DigitalKeyButtonInfo copy(String title, String actionName, Function0<Unit> action, String style) {
        return new DigitalKeyButtonInfo(title, actionName, action, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalKeyButtonInfo)) {
            return false;
        }
        DigitalKeyButtonInfo digitalKeyButtonInfo = (DigitalKeyButtonInfo) other;
        return Intrinsics.areEqual(this.title, digitalKeyButtonInfo.title) && Intrinsics.areEqual(this.actionName, digitalKeyButtonInfo.actionName) && Intrinsics.areEqual(this.action, digitalKeyButtonInfo.action) && Intrinsics.areEqual(this.style, digitalKeyButtonInfo.style);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function0<Unit> function0 = this.action;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str3 = this.style;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DigitalKeyButtonInfo(title=" + this.title + ", actionName=" + this.actionName + ", action=" + this.action + ", style=" + this.style + ')';
    }

    public DigitalKeyButtonInfo(String str, String str2, Function0<Unit> function0, String str3) {
        this.title = str;
        this.actionName = str2;
        this.action = function0;
        this.style = str3;
    }

    public /* synthetic */ DigitalKeyButtonInfo(String str, String str2, Function0 function0, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : str3);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final Function0<Unit> getAction() {
        return this.action;
    }

    public final String getStyle() {
        return this.style;
    }
}
