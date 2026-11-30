package tx;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: tx.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BV\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\u001fR2\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b$\u0010\u001f¨\u0006%"}, d2 = {"Ltx/a;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", ResortConfigurationModel.MB_DESC_KEY, "", "isChecked", "isLoading", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "onCheckedChange", "isEnabled", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZLkotlin/jvm/functions/Function1;Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Z", "d", "()Z", "f", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "e", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SettingsModalItem {
    public static final int $stable = 8;

    @Nullable
    private final TextWithAccessibility description;
    private final boolean isChecked;
    private final boolean isEnabled;
    private final boolean isLoading;

    @NotNull
    private final Function1<Boolean, Unit> onCheckedChange;

    @NotNull
    private final TextWithAccessibility title;

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsModalItem(@NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, @NotNull Function1<? super Boolean, Unit> function1, boolean z3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.isChecked = z;
        this.isLoading = z2;
        this.onCheckedChange = function1;
        this.isEnabled = z3;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final Function1<Boolean, Unit> b() {
        return this.onCheckedChange;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SettingsModalItem.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.hub.manage.settings.ui.models.SettingsModalItem");
        SettingsModalItem settingsModalItem = (SettingsModalItem) other;
        return Intrinsics.areEqual(this.title, settingsModalItem.title) && Intrinsics.areEqual(this.description, settingsModalItem.description) && this.isChecked == settingsModalItem.isChecked && this.isLoading == settingsModalItem.isLoading && this.isEnabled == settingsModalItem.isEnabled;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        TextWithAccessibility textWithAccessibility = this.description;
        return ((((((iHashCode + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0)) * 31) + Boolean.hashCode(this.isChecked)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isEnabled);
    }

    @NotNull
    public String toString() {
        return "SettingsModalItem(title=" + this.title + ", description=" + this.description + ", isChecked=" + this.isChecked + ", isLoading=" + this.isLoading + ", onCheckedChange=" + this.onCheckedChange + ", isEnabled=" + this.isEnabled + ")";
    }
}
