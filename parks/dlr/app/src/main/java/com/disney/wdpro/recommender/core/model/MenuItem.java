package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.ui.interfaces.ItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/MenuItem;", "Lcom/disney/wdpro/recommender/ui/interfaces/ItemType;", "menuItemTitle", "", "menuItemDescription", "menuImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMenuItemTitle", "()Ljava/lang/String;", "setMenuItemTitle", "(Ljava/lang/String;)V", "getMenuItemDescription", "setMenuItemDescription", "getMenuImageUrl", "setMenuImageUrl", RecommenderThemerConstants.TYPE, "", "getType", "()I", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MenuItem implements ItemType {
    public static final int MENU_ITEM_TYPE = 4000;

    @NotNull
    private String menuImageUrl;

    @NotNull
    private String menuItemDescription;

    @NotNull
    private String menuItemTitle;
    private final int type;
    public static final int $stable = 8;

    public MenuItem(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "menuItemTitle");
        Intrinsics.checkNotNullParameter(str2, "menuItemDescription");
        Intrinsics.checkNotNullParameter(str3, "menuImageUrl");
        this.menuItemTitle = str;
        this.menuItemDescription = str2;
        this.menuImageUrl = str3;
        this.type = MENU_ITEM_TYPE;
    }

    @NotNull
    public final String getMenuImageUrl() {
        return this.menuImageUrl;
    }

    @NotNull
    public final String getMenuItemDescription() {
        return this.menuItemDescription;
    }

    @NotNull
    public final String getMenuItemTitle() {
        return this.menuItemTitle;
    }

    public int getType() {
        return this.type;
    }

    public final void setMenuImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuImageUrl = str;
    }

    public final void setMenuItemDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuItemDescription = str;
    }

    public final void setMenuItemTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuItemTitle = str;
    }

    public /* synthetic */ MenuItem(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3);
    }
}
