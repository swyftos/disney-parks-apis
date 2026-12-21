package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.foundation.layout.Arrangement;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageArrangementMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\rR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageArrangementMapper;", "", "()V", "horizontalArrangementMap", "", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangementMap", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getHorizontalArrangement", "alignment", "getHorizontalArrangement$core_phoneRelease", "getVerticalArrangement", "getVerticalArrangement$core_phoneRelease", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MessageArrangementMapper {
    public static final MessageArrangementMapper INSTANCE = new MessageArrangementMapper();
    private static final Map<InAppMessageSettings.MessageAlignment, Arrangement.Horizontal> horizontalArrangementMap;
    private static final Map<InAppMessageSettings.MessageAlignment, Arrangement.Vertical> verticalArrangementMap;

    private MessageArrangementMapper() {
    }

    static {
        InAppMessageSettings.MessageAlignment messageAlignment = InAppMessageSettings.MessageAlignment.LEFT;
        Arrangement arrangement = Arrangement.INSTANCE;
        Pair pair = TuplesKt.to(messageAlignment, arrangement.getStart());
        Pair pair2 = TuplesKt.to(InAppMessageSettings.MessageAlignment.RIGHT, arrangement.getEnd());
        InAppMessageSettings.MessageAlignment messageAlignment2 = InAppMessageSettings.MessageAlignment.CENTER;
        horizontalArrangementMap = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(messageAlignment2, arrangement.getCenter())});
        verticalArrangementMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(InAppMessageSettings.MessageAlignment.TOP, arrangement.getTop()), TuplesKt.to(InAppMessageSettings.MessageAlignment.BOTTOM, arrangement.getBottom()), TuplesKt.to(messageAlignment2, arrangement.getCenter())});
    }

    public final Arrangement.Horizontal getHorizontalArrangement$core_phoneRelease(InAppMessageSettings.MessageAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Arrangement.Horizontal horizontal = horizontalArrangementMap.get(alignment);
        return horizontal == null ? Arrangement.INSTANCE.getCenter() : horizontal;
    }

    public final Arrangement.Vertical getVerticalArrangement$core_phoneRelease(InAppMessageSettings.MessageAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Arrangement.Vertical vertical = verticalArrangementMap.get(alignment);
        return vertical == null ? Arrangement.INSTANCE.getCenter() : vertical;
    }
}
