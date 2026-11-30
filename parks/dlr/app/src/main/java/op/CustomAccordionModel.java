package op;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: op.n, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b$\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b%\u0010#¨\u0006&"}, d2 = {"Lop/n;", StringUtils.EMPTY, StringUtils.EMPTY, "headingText", "contentDescription", StringUtils.EMPTY, "isExpanded", "subHeadingText", StringUtils.EMPTY, "customDropdownIcon", "Landroidx/compose/ui/graphics/i0;", "customDropdownIconTint", "customHeadingIcon", "customBackgroundColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Landroidx/compose/ui/graphics/i0;Ljava/lang/Integer;Landroidx/compose/ui/graphics/i0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "a", "Z", "g", "()Z", "f", "Ljava/lang/Integer;", "getCustomDropdownIcon", "()Ljava/lang/Integer;", "Landroidx/compose/ui/graphics/i0;", "c", "()Landroidx/compose/ui/graphics/i0;", "d", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CustomAccordionModel {
    public static final int $stable = 0;

    @NotNull
    private final String contentDescription;

    @Nullable
    private final i0 customBackgroundColor;

    @Nullable
    private final Integer customDropdownIcon;

    @Nullable
    private final i0 customDropdownIconTint;

    @Nullable
    private final Integer customHeadingIcon;

    @NotNull
    private final String headingText;
    private final boolean isExpanded;

    @Nullable
    private final String subHeadingText;

    public /* synthetic */ CustomAccordionModel(String str, String str2, boolean z, String str3, Integer num, i0 i0Var, Integer num2, i0 i0Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, str3, num, i0Var, num2, i0Var2);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final i0 getCustomBackgroundColor() {
        return this.customBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final i0 getCustomDropdownIconTint() {
        return this.customDropdownIconTint;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getCustomHeadingIcon() {
        return this.customHeadingIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getHeadingText() {
        return this.headingText;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomAccordionModel)) {
            return false;
        }
        CustomAccordionModel customAccordionModel = (CustomAccordionModel) other;
        return Intrinsics.areEqual(this.headingText, customAccordionModel.headingText) && Intrinsics.areEqual(this.contentDescription, customAccordionModel.contentDescription) && this.isExpanded == customAccordionModel.isExpanded && Intrinsics.areEqual(this.subHeadingText, customAccordionModel.subHeadingText) && Intrinsics.areEqual(this.customDropdownIcon, customAccordionModel.customDropdownIcon) && Intrinsics.areEqual(this.customDropdownIconTint, customAccordionModel.customDropdownIconTint) && Intrinsics.areEqual(this.customHeadingIcon, customAccordionModel.customHeadingIcon) && Intrinsics.areEqual(this.customBackgroundColor, customAccordionModel.customBackgroundColor);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSubHeadingText() {
        return this.subHeadingText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public int hashCode() {
        int iHashCode = ((((this.headingText.hashCode() * 31) + this.contentDescription.hashCode()) * 31) + Boolean.hashCode(this.isExpanded)) * 31;
        String str = this.subHeadingText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.customDropdownIcon;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        i0 i0Var = this.customDropdownIconTint;
        int iY = (iHashCode3 + (i0Var == null ? 0 : i0.y(i0Var.A()))) * 31;
        Integer num2 = this.customHeadingIcon;
        int iHashCode4 = (iY + (num2 == null ? 0 : num2.hashCode())) * 31;
        i0 i0Var2 = this.customBackgroundColor;
        return iHashCode4 + (i0Var2 != null ? i0.y(i0Var2.A()) : 0);
    }

    @NotNull
    public String toString() {
        return "CustomAccordionModel(headingText=" + this.headingText + ", contentDescription=" + this.contentDescription + ", isExpanded=" + this.isExpanded + ", subHeadingText=" + this.subHeadingText + ", customDropdownIcon=" + this.customDropdownIcon + ", customDropdownIconTint=" + this.customDropdownIconTint + ", customHeadingIcon=" + this.customHeadingIcon + ", customBackgroundColor=" + this.customBackgroundColor + ")";
    }

    private CustomAccordionModel(String str, String str2, boolean z, String str3, Integer num, i0 i0Var, Integer num2, i0 i0Var2) {
        Intrinsics.checkNotNullParameter(str, "headingText");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        this.headingText = str;
        this.contentDescription = str2;
        this.isExpanded = z;
        this.subHeadingText = str3;
        this.customDropdownIcon = num;
        this.customDropdownIconTint = i0Var;
        this.customHeadingIcon = num2;
        this.customBackgroundColor = i0Var2;
    }

    public /* synthetic */ CustomAccordionModel(String str, String str2, boolean z, String str3, Integer num, i0 i0Var, Integer num2, i0 i0Var2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : i0Var, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : i0Var2, null);
    }
}
