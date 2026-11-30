package com.disney.wdpro.park.model;

import com.disney.wdpro.aligator.NavigationEntry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\u0011\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "Lcom/disney/wdpro/park/model/ActionItem;", "title", "", "subTitle", "contentDescription", "icon", "", "stringIcon", "messages", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "analyticsText", "tileId", "bookingWindow", "badgingEnabled", "", "accessibilityPosition", "actionAnalytics", "", "maxMessageString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;Ljava/lang/String;IZILjava/util/Map;Ljava/lang/String;)V", "getStringIcon", "()Ljava/lang/String;", "setStringIcon", "(Ljava/lang/String;)V", "getTileId", "getAccessibilityPosition", "()I", "setAccessibilityPosition", "(I)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActionItemWithStringIcon extends ActionItem {
    public static final int $stable = 8;
    private int accessibilityPosition;

    @Nullable
    private String stringIcon;

    @NotNull
    private final String tileId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionItemWithStringIcon(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable String str4, @Nullable Integer num, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str5, @NotNull String str6, int i2, boolean z, int i3, @NotNull Map<String, String> map, @NotNull String str7) {
        super(str, str2, str3, i, num, navigationEntry, str5, i2, z, map, str7);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str5, "analyticsText");
        Intrinsics.checkNotNullParameter(str6, "tileId");
        Intrinsics.checkNotNullParameter(map, "actionAnalytics");
        Intrinsics.checkNotNullParameter(str7, "maxMessageString");
        this.stringIcon = str4;
        this.tileId = str6;
        this.accessibilityPosition = i3;
    }

    public final int getAccessibilityPosition() {
        return this.accessibilityPosition;
    }

    @Nullable
    public final String getStringIcon() {
        return this.stringIcon;
    }

    @NotNull
    public final String getTileId() {
        return this.tileId;
    }

    public final void setAccessibilityPosition(int i) {
        this.accessibilityPosition = i;
    }

    public final void setStringIcon(@Nullable String str) {
        this.stringIcon = str;
    }

    public /* synthetic */ ActionItemWithStringIcon(String str, String str2, String str3, int i, String str4, Integer num, NavigationEntry navigationEntry, String str5, String str6, int i2, boolean z, int i3, Map map, String str7, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) != 0 ? -1 : i, (i4 & 16) != 0 ? "" : str4, (i4 & 32) != 0 ? 0 : num, navigationEntry, str5, str6, (i4 & 512) != 0 ? 0 : i2, (i4 & 1024) != 0 ? false : z, (i4 & 2048) != 0 ? 0 : i3, (i4 & 4096) != 0 ? MapsKt.emptyMap() : map, (i4 & 8192) != 0 ? "" : str7);
    }
}
