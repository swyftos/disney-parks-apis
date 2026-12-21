package com.disney.cruise.disneycruise.feature.menu.model;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.athome.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListItem;", "", "", "displayName", "type", "menuId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayName", "setDisplayName", "(Ljava/lang/String;)V", "getType", "setType", "getMenuId", "setMenuId", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MenuListItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String displayName;
    private String menuId;
    private String type;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuListItem)) {
            return false;
        }
        MenuListItem menuListItem = (MenuListItem) other;
        return Intrinsics.areEqual(this.displayName, menuListItem.displayName) && Intrinsics.areEqual(this.type, menuListItem.type) && Intrinsics.areEqual(this.menuId, menuListItem.menuId);
    }

    public int hashCode() {
        int iHashCode = ((this.displayName.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.menuId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "MenuListItem(displayName=" + this.displayName + ", type=" + this.type + ", menuId=" + this.menuId + ")";
    }

    public MenuListItem(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "displayName");
        Intrinsics.checkNotNullParameter(str2, "type");
        this.displayName = str;
        this.type = str2;
        this.menuId = str3;
    }

    public /* synthetic */ MenuListItem(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getType() {
        return this.type;
    }

    public final String getMenuId() {
        return this.menuId;
    }

    /* JADX INFO: compiled from: MenuListItem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListItem$Companion;", "", "<init>", "()V", "getAccessibilityId", "", "context", "Landroid/content/Context;", "menuType", "", "displayName", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final Integer getAccessibilityId(Context context, String menuType, String displayName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(menuType, "menuType");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = menuType.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -1597052801:
                    if (upperCase.equals("BEVERAGE")) {
                        return Integer.valueOf(R.id.menu_title_winelist);
                    }
                    return null;
                case 62138778:
                    if (upperCase.equals("ADULT")) {
                        return Integer.valueOf(R.id.menu_title_mainmenu);
                    }
                    return null;
                case 64093436:
                    if (upperCase.equals("CHILD")) {
                        return Integer.valueOf(R.id.menu_title_kidsmenu);
                    }
                    return null;
                case 2016600178:
                    if (upperCase.equals("DINNER")) {
                        return Integer.valueOf(R.id.menu_title_winepackages);
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
