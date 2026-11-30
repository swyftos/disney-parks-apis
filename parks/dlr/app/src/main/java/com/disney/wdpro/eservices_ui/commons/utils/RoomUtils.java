package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.dto.RoomAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/RoomUtils;", "", "<init>", "()V", "buildRoomLocationText", "", "roomAttributes", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomAttributes;", "addInfo", "", "stringBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "info", "separator", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RoomUtils {

    @NotNull
    public static final RoomUtils INSTANCE = new RoomUtils();

    private RoomUtils() {
    }

    private final void addInfo(StringBuilder stringBuilder, String info, String separator) {
        if (info == null || info.length() == 0) {
            return;
        }
        if (stringBuilder.length() > 0) {
            stringBuilder.append(separator);
        }
        stringBuilder.append(info);
    }

    @NotNull
    public final String buildRoomLocationText(@NotNull RoomAttributes roomAttributes) {
        Intrinsics.checkNotNullParameter(roomAttributes, "roomAttributes");
        String theme = roomAttributes.getTheme();
        String building = roomAttributes.getBuilding();
        String floor = roomAttributes.getFloor();
        StringBuilder sb = new StringBuilder();
        addInfo(sb, theme, "");
        addInfo(sb, building, (theme == null || theme.length() == 0) ? "" : ",\n");
        if ((building == null || building.length() == 0) && (theme == null || theme.length() == 0)) {
            addInfo(sb, floor, "");
        } else if (building == null || building.length() == 0 || theme == null || theme.length() == 0) {
            addInfo(sb, floor, ",\n");
        } else {
            addInfo(sb, floor, ", ");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
