package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template456.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template456;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "theme", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "icon", "text", "accessibilityText", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/Media;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTheme", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getIcon", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getText", "getAccessibilityText", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template456 extends Template {
    private final String accessibilityText;
    private final Media icon;
    private final String text;
    private final String theme;

    public Template456() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template456)) {
            return false;
        }
        Template456 template456 = (Template456) other;
        return Intrinsics.areEqual(this.theme, template456.theme) && Intrinsics.areEqual(this.icon, template456.icon) && Intrinsics.areEqual(this.text, template456.text) && Intrinsics.areEqual(this.accessibilityText, template456.accessibilityText);
    }

    public int hashCode() {
        String str = this.theme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Media media = this.icon;
        int iHashCode2 = (iHashCode + (media == null ? 0 : media.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityText;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template456(theme=" + this.theme + ", icon=" + this.icon + ", text=" + this.text + ", accessibilityText=" + this.accessibilityText + ')';
    }

    public /* synthetic */ Template456(String str, Media media, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : media, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    public final String getTheme() {
        return this.theme;
    }

    public final Media getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public Template456(String str, Media media, String str2, String str3) {
        this.theme = str;
        this.icon = media;
        this.text = str2;
        this.accessibilityText = str3;
    }
}
