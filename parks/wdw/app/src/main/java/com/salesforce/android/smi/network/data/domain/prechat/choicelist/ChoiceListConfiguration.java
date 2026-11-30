package com.salesforce.android.smi.network.data.domain.prechat.choicelist;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "", "choiceList", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "choiceListValueDependencies", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValueDependency;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getChoiceList", "()Ljava/util/List;", "getChoiceListValueDependencies", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChoiceListConfiguration {

    @NotNull
    private final List<ChoiceList> choiceList;

    @NotNull
    private final List<ChoiceListValueDependency> choiceListValueDependencies;

    public ChoiceListConfiguration(@NotNull List<ChoiceList> list, @NotNull List<ChoiceListValueDependency> list2) {
        Intrinsics.checkNotNullParameter(list, "choiceList");
        Intrinsics.checkNotNullParameter(list2, "choiceListValueDependencies");
        this.choiceList = list;
        this.choiceListValueDependencies = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChoiceListConfiguration copy$default(ChoiceListConfiguration choiceListConfiguration, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = choiceListConfiguration.choiceList;
        }
        if ((i & 2) != 0) {
            list2 = choiceListConfiguration.choiceListValueDependencies;
        }
        return choiceListConfiguration.copy(list, list2);
    }

    @NotNull
    public final List<ChoiceList> component1() {
        return this.choiceList;
    }

    @NotNull
    public final List<ChoiceListValueDependency> component2() {
        return this.choiceListValueDependencies;
    }

    @NotNull
    public final ChoiceListConfiguration copy(@NotNull List<ChoiceList> choiceList, @NotNull List<ChoiceListValueDependency> choiceListValueDependencies) {
        Intrinsics.checkNotNullParameter(choiceList, "choiceList");
        Intrinsics.checkNotNullParameter(choiceListValueDependencies, "choiceListValueDependencies");
        return new ChoiceListConfiguration(choiceList, choiceListValueDependencies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChoiceListConfiguration)) {
            return false;
        }
        ChoiceListConfiguration choiceListConfiguration = (ChoiceListConfiguration) other;
        return Intrinsics.areEqual(this.choiceList, choiceListConfiguration.choiceList) && Intrinsics.areEqual(this.choiceListValueDependencies, choiceListConfiguration.choiceListValueDependencies);
    }

    @NotNull
    public final List<ChoiceList> getChoiceList() {
        return this.choiceList;
    }

    @NotNull
    public final List<ChoiceListValueDependency> getChoiceListValueDependencies() {
        return this.choiceListValueDependencies;
    }

    public int hashCode() {
        return (this.choiceList.hashCode() * 31) + this.choiceListValueDependencies.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChoiceListConfiguration(choiceList=" + this.choiceList + ", choiceListValueDependencies=" + this.choiceListValueDependencies + ")";
    }
}
