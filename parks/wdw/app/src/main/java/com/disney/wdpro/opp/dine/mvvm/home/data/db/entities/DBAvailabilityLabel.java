package com.disney.wdpro.opp.dine.mvvm.home.data.db.entities;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityLabel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "icon", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", "text", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "textColor", "backgroundColor", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", "getText", "()Ljava/lang/String;", "getTextColor", "getBackgroundColor", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DBAvailabilityLabel {
    public static final int $stable = 0;

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final DBAvailabilityIcon icon;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    public DBAvailabilityLabel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DBAvailabilityLabel copy$default(DBAvailabilityLabel dBAvailabilityLabel, DBAvailabilityIcon dBAvailabilityIcon, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            dBAvailabilityIcon = dBAvailabilityLabel.icon;
        }
        if ((i & 2) != 0) {
            str = dBAvailabilityLabel.text;
        }
        if ((i & 4) != 0) {
            str2 = dBAvailabilityLabel.textColor;
        }
        if ((i & 8) != 0) {
            str3 = dBAvailabilityLabel.backgroundColor;
        }
        return dBAvailabilityLabel.copy(dBAvailabilityIcon, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DBAvailabilityIcon getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final DBAvailabilityLabel copy(@NotNull DBAvailabilityIcon icon, @NotNull String text, @NotNull String textColor, @NotNull String backgroundColor) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        return new DBAvailabilityLabel(icon, text, textColor, backgroundColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBAvailabilityLabel)) {
            return false;
        }
        DBAvailabilityLabel dBAvailabilityLabel = (DBAvailabilityLabel) other;
        return Intrinsics.areEqual(this.icon, dBAvailabilityLabel.icon) && Intrinsics.areEqual(this.text, dBAvailabilityLabel.text) && Intrinsics.areEqual(this.textColor, dBAvailabilityLabel.textColor) && Intrinsics.areEqual(this.backgroundColor, dBAvailabilityLabel.backgroundColor);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final DBAvailabilityIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        return (((((this.icon.hashCode() * 31) + this.text.hashCode()) * 31) + this.textColor.hashCode()) * 31) + this.backgroundColor.hashCode();
    }

    @NotNull
    public String toString() {
        return "DBAvailabilityLabel(icon=" + this.icon + ", text=" + this.text + ", textColor=" + this.textColor + ", backgroundColor=" + this.backgroundColor + ")";
    }

    public DBAvailabilityLabel(@NotNull DBAvailabilityIcon dBAvailabilityIcon, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(dBAvailabilityIcon, "icon");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "textColor");
        Intrinsics.checkNotNullParameter(str3, "backgroundColor");
        this.icon = dBAvailabilityIcon;
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
    }

    public /* synthetic */ DBAvailabilityLabel(DBAvailabilityIcon dBAvailabilityIcon, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DBAvailabilityIcon(null, null, null, 7, null) : dBAvailabilityIcon, (i & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i & 4) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i & 8) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3);
    }
}
