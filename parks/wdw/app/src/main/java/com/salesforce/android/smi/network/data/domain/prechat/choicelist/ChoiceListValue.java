package com.salesforce.android.smi.network.data.domain.prechat.choicelist;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0005H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "", "order", "", "choiceListValueName", "", "choiceListValueId", "isDefaultValue", "", "label", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getOrder", "()I", "getChoiceListValueName", "()Ljava/lang/String;", "getChoiceListValueId", "()Z", "getLabel", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChoiceListValue {

    @NotNull
    private final String choiceListValueId;

    @NotNull
    private final String choiceListValueName;
    private final boolean isDefaultValue;

    @NotNull
    private final String label;
    private final int order;

    public ChoiceListValue(int i, @NotNull String str, @NotNull String str2, boolean z, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "choiceListValueName");
        Intrinsics.checkNotNullParameter(str2, "choiceListValueId");
        Intrinsics.checkNotNullParameter(str3, "label");
        this.order = i;
        this.choiceListValueName = str;
        this.choiceListValueId = str2;
        this.isDefaultValue = z;
        this.label = str3;
    }

    public static /* synthetic */ ChoiceListValue copy$default(ChoiceListValue choiceListValue, int i, String str, String str2, boolean z, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = choiceListValue.order;
        }
        if ((i2 & 2) != 0) {
            str = choiceListValue.choiceListValueName;
        }
        if ((i2 & 4) != 0) {
            str2 = choiceListValue.choiceListValueId;
        }
        if ((i2 & 8) != 0) {
            z = choiceListValue.isDefaultValue;
        }
        if ((i2 & 16) != 0) {
            str3 = choiceListValue.label;
        }
        String str4 = str3;
        String str5 = str2;
        return choiceListValue.copy(i, str, str5, z, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChoiceListValueName() {
        return this.choiceListValueName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChoiceListValueId() {
        return this.choiceListValueId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDefaultValue() {
        return this.isDefaultValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final ChoiceListValue copy(int order, @NotNull String choiceListValueName, @NotNull String choiceListValueId, boolean isDefaultValue, @NotNull String label) {
        Intrinsics.checkNotNullParameter(choiceListValueName, "choiceListValueName");
        Intrinsics.checkNotNullParameter(choiceListValueId, "choiceListValueId");
        Intrinsics.checkNotNullParameter(label, "label");
        return new ChoiceListValue(order, choiceListValueName, choiceListValueId, isDefaultValue, label);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChoiceListValue)) {
            return false;
        }
        ChoiceListValue choiceListValue = (ChoiceListValue) other;
        return this.order == choiceListValue.order && Intrinsics.areEqual(this.choiceListValueName, choiceListValue.choiceListValueName) && Intrinsics.areEqual(this.choiceListValueId, choiceListValue.choiceListValueId) && this.isDefaultValue == choiceListValue.isDefaultValue && Intrinsics.areEqual(this.label, choiceListValue.label);
    }

    @NotNull
    public final String getChoiceListValueId() {
        return this.choiceListValueId;
    }

    @NotNull
    public final String getChoiceListValueName() {
        return this.choiceListValueName;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int getOrder() {
        return this.order;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.order) * 31) + this.choiceListValueName.hashCode()) * 31) + this.choiceListValueId.hashCode()) * 31) + Boolean.hashCode(this.isDefaultValue)) * 31) + this.label.hashCode();
    }

    public final boolean isDefaultValue() {
        return this.isDefaultValue;
    }

    @NotNull
    public String toString() {
        return this.label;
    }
}
