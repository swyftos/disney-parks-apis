package com.disney.wdpro.ma.jetpack.compose.composable.checkbox;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Default' uses external variables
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
/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;", "", "", "peptasiaText", "Landroidx/compose/ui/graphics/i0;", "iconColor", "fillColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;JJ)V", "Ljava/lang/String;", "getPeptasiaText", "()Ljava/lang/String;", "J", "getIconColor-0d7_KjU", "()J", "getFillColor-0d7_KjU", "Default", "ActiveAndHover", "Selected", "Indeterminate", "Disabled", "SelectedDisabled", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class MACheckboxState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MACheckboxState[] $VALUES;
    public static final MACheckboxState ActiveAndHover;
    public static final MACheckboxState Default;
    public static final MACheckboxState Disabled;
    public static final MACheckboxState Indeterminate;
    public static final MACheckboxState Selected;
    public static final MACheckboxState SelectedDisabled;
    private final long fillColor;
    private final long iconColor;

    @NotNull
    private final String peptasiaText;

    private static final /* synthetic */ MACheckboxState[] $values() {
        return new MACheckboxState[]{Default, ActiveAndHover, Selected, Indeterminate, Disabled, SelectedDisabled};
    }

    static {
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        long color600 = mAHyperionColors.getCoolGrey().getColor600();
        i0.a aVar = i0.b;
        Default = new MACheckboxState("Default", 0, "\ue26c", color600, aVar.k());
        ActiveAndHover = new MACheckboxState("ActiveAndHover", 1, "\ue26c", mAHyperionColors.getSlate().getColor900(), aVar.k());
        Selected = new MACheckboxState("Selected", 2, "\ue26d", mAHyperionColors.getGreen().getColor700(), aVar.k());
        Indeterminate = new MACheckboxState("Indeterminate", 3, "\ue26f", mAHyperionColors.getGreen().getColor700(), aVar.k());
        Disabled = new MACheckboxState("Disabled", 4, "\ue26c", mAHyperionColors.getCoolGrey().getColor400(), mAHyperionColors.getCoolGrey().getColor100());
        SelectedDisabled = new MACheckboxState("SelectedDisabled", 5, "\ue26e", mAHyperionColors.getCoolGrey().getColor400(), mAHyperionColors.getCoolGrey().getColor100());
        MACheckboxState[] mACheckboxStateArr$values = $values();
        $VALUES = mACheckboxStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mACheckboxStateArr$values);
    }

    private MACheckboxState(String str, int i, String str2, long j, long j2) {
        super(str, i);
        this.peptasiaText = str2;
        this.iconColor = j;
        this.fillColor = j2;
    }

    @NotNull
    public static EnumEntries<MACheckboxState> getEntries() {
        return $ENTRIES;
    }

    public static MACheckboxState valueOf(String str) {
        return (MACheckboxState) Enum.valueOf(MACheckboxState.class, str);
    }

    public static MACheckboxState[] values() {
        return (MACheckboxState[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: getFillColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getFillColor() {
        return this.fillColor;
    }

    /* JADX INFO: renamed from: getIconColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconColor() {
        return this.iconColor;
    }

    @NotNull
    public final String getPeptasiaText() {
        return this.peptasiaText;
    }
}
