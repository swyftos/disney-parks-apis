package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BLUE_STROKE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;", "", "contentColorStates", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "backgroundColorStates", "strokeColorStates", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;)V", "getContentColorStates", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "getBackgroundColorStates", "getStrokeColorStates", "BLUE_STROKE", "GREEN_STROKE", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionActionItemDisplayType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OrionActionItemDisplayType[] $VALUES;
    public static final OrionActionItemDisplayType BLUE_STROKE;
    public static final OrionActionItemDisplayType GREEN_STROKE;

    @NotNull
    private final MAHyperionColorSelectionStates backgroundColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates contentColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates strokeColorStates;

    private static final /* synthetic */ OrionActionItemDisplayType[] $values() {
        return new OrionActionItemDisplayType[]{BLUE_STROKE, GREEN_STROKE};
    }

    static {
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        long j = mAHyperionColors.getSlate().getColor900-0d7_KjU();
        androidx.compose.ui.graphics.i0.a aVar = androidx.compose.ui.graphics.i0.b;
        BLUE_STROKE = new OrionActionItemDisplayType("BLUE_STROKE", 0, new MAHyperionColorSelectionStates(j, aVar.k(), mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(aVar.k(), mAHyperionColors.getBlue().getColor900-0d7_KjU(), aVar.k(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700-0d7_KjU(), mAHyperionColors.getBlue().getColor900-0d7_KjU(), mAHyperionColors.getCoolGrey().getColor300-0d7_KjU(), (DefaultConstructorMarker) null));
        GREEN_STROKE = new OrionActionItemDisplayType("GREEN_STROKE", 1, new MAHyperionColorSelectionStates(mAHyperionColors.getSlate().getColor900-0d7_KjU(), aVar.k(), mAHyperionColors.getSlate().getColor900-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getGreen().getColor000-0d7_KjU(), mAHyperionColors.getGreen().getColor900-0d7_KjU(), mAHyperionColors.getGreen().getColor000-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getGreen().getColor800-0d7_KjU(), mAHyperionColors.getGreen().getColor900-0d7_KjU(), mAHyperionColors.getGreen().getColor800-0d7_KjU(), (DefaultConstructorMarker) null));
        OrionActionItemDisplayType[] orionActionItemDisplayTypeArr$values = $values();
        $VALUES = orionActionItemDisplayTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orionActionItemDisplayTypeArr$values);
    }

    private OrionActionItemDisplayType(String str, int i, MAHyperionColorSelectionStates mAHyperionColorSelectionStates, MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, MAHyperionColorSelectionStates mAHyperionColorSelectionStates3) {
        super(str, i);
        this.contentColorStates = mAHyperionColorSelectionStates;
        this.backgroundColorStates = mAHyperionColorSelectionStates2;
        this.strokeColorStates = mAHyperionColorSelectionStates3;
    }

    @NotNull
    public static EnumEntries<OrionActionItemDisplayType> getEntries() {
        return $ENTRIES;
    }

    public static OrionActionItemDisplayType valueOf(String str) {
        return (OrionActionItemDisplayType) Enum.valueOf(OrionActionItemDisplayType.class, str);
    }

    public static OrionActionItemDisplayType[] values() {
        return (OrionActionItemDisplayType[]) $VALUES.clone();
    }

    @NotNull
    public final MAHyperionColorSelectionStates getBackgroundColorStates() {
        return this.backgroundColorStates;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getContentColorStates() {
        return this.contentColorStates;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getStrokeColorStates() {
        return this.strokeColorStates;
    }
}
