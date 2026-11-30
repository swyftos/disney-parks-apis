package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MessageOffsetMapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageOffsetMapper;", "", "()V", "getHorizontalOffset", "Landroidx/compose/ui/unit/Dp;", "horizontalAlignment", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "offsetPercent", "", "screenWidthDp", "getHorizontalOffset-sI9pFWI$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;IF)F", "getVerticalOffset", "verticalAlignment", "screenHeightDp", "getVerticalOffset-sI9pFWI$core_phoneRelease", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageOffsetMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageOffsetMapper.kt\ncom/adobe/marketing/mobile/services/ui/message/mapping/MessageOffsetMapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,82:1\n174#2:83\n154#2:85\n154#2:86\n174#2:87\n154#2:89\n154#2:90\n64#3:84\n64#3:88\n*S KotlinDebug\n*F\n+ 1 MessageOffsetMapper.kt\ncom/adobe/marketing/mobile/services/ui/message/mapping/MessageOffsetMapper\n*L\n43#1:83\n48#1:85\n49#1:86\n72#1:87\n77#1:89\n78#1:90\n47#1:84\n76#1:88\n*E\n"})
public final class MessageOffsetMapper {
    public static final MessageOffsetMapper INSTANCE = new MessageOffsetMapper();

    /* JADX INFO: compiled from: MessageOffsetMapper.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InAppMessageSettings.MessageAlignment.values().length];
            try {
                iArr[InAppMessageSettings.MessageAlignment.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MessageOffsetMapper() {
    }

    /* JADX INFO: renamed from: getHorizontalOffset-sI9pFWI$core_phoneRelease, reason: not valid java name */
    public final float m2851getHorizontalOffsetsI9pFWI$core_phoneRelease(InAppMessageSettings.MessageAlignment horizontalAlignment, int offsetPercent, float screenWidthDp) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        float fM2445constructorimpl = Dp.m2445constructorimpl((offsetPercent * screenWidthDp) / 100);
        int i = WhenMappings.$EnumSwitchMapping$0[horizontalAlignment.ordinal()];
        if (i == 1) {
            return fM2445constructorimpl;
        }
        if (i == 2) {
            return Dp.m2445constructorimpl(-fM2445constructorimpl);
        }
        if (i == 3) {
            return Dp.m2445constructorimpl(0);
        }
        return Dp.m2445constructorimpl(0);
    }

    /* JADX INFO: renamed from: getVerticalOffset-sI9pFWI$core_phoneRelease, reason: not valid java name */
    public final float m2852getVerticalOffsetsI9pFWI$core_phoneRelease(InAppMessageSettings.MessageAlignment verticalAlignment, int offsetPercent, float screenHeightDp) {
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        float fM2445constructorimpl = Dp.m2445constructorimpl((offsetPercent * screenHeightDp) / 100);
        int i = WhenMappings.$EnumSwitchMapping$0[verticalAlignment.ordinal()];
        if (i == 3) {
            return Dp.m2445constructorimpl(0);
        }
        if (i == 4) {
            return fM2445constructorimpl;
        }
        if (i == 5) {
            return Dp.m2445constructorimpl(-fM2445constructorimpl);
        }
        return Dp.m2445constructorimpl(0);
    }
}
