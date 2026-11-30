package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.compose.ui.components.location.e, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/e;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textColor", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", "leftIcon", "backgroundColor", "rightIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;Ljava/lang/String;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "e", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", "b", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", "a", "c", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AffiliationTagModel {
    public static final int $stable = 0;

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final d leftIcon;

    @NotNull
    private final d rightIcon;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    public AffiliationTagModel(@NotNull String str, @NotNull String str2, @NotNull d dVar, @NotNull String str3, @NotNull d dVar2) {
        Intrinsics.checkNotNullParameter(str, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(str2, "textColor");
        Intrinsics.checkNotNullParameter(dVar, "leftIcon");
        Intrinsics.checkNotNullParameter(str3, "backgroundColor");
        Intrinsics.checkNotNullParameter(dVar2, "rightIcon");
        this.text = str;
        this.textColor = str2;
        this.leftIcon = dVar;
        this.backgroundColor = str3;
        this.rightIcon = dVar2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getLeftIcon() {
        return this.leftIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getRightIcon() {
        return this.rightIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliationTagModel)) {
            return false;
        }
        AffiliationTagModel affiliationTagModel = (AffiliationTagModel) other;
        return Intrinsics.areEqual(this.text, affiliationTagModel.text) && Intrinsics.areEqual(this.textColor, affiliationTagModel.textColor) && Intrinsics.areEqual(this.leftIcon, affiliationTagModel.leftIcon) && Intrinsics.areEqual(this.backgroundColor, affiliationTagModel.backgroundColor) && Intrinsics.areEqual(this.rightIcon, affiliationTagModel.rightIcon);
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + this.textColor.hashCode()) * 31) + this.leftIcon.hashCode()) * 31) + this.backgroundColor.hashCode()) * 31) + this.rightIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliationTagModel(text=" + this.text + ", textColor=" + this.textColor + ", leftIcon=" + this.leftIcon + ", backgroundColor=" + this.backgroundColor + ", rightIcon=" + this.rightIcon + ")";
    }
}
