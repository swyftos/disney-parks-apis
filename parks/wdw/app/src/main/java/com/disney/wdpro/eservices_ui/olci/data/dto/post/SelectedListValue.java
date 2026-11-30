package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SelectedListValue;", "", "type", "", "id", "", "code", ResortConfigurationModel.MB_DESC_KEY, "externalReferenceValue", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getCode", "()Ljava/lang/String;", "getDescription", "getExternalReferenceValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectedListValue {
    public static final int $stable = 0;

    @NotNull
    private final String code;

    @NotNull
    private final String description;

    @Nullable
    private final String externalReferenceValue;
    private final long id;

    @NotNull
    private final String type;

    public SelectedListValue(@NotNull String str, long j, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "code");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        this.type = str;
        this.id = j;
        this.code = str2;
        this.description = str3;
        this.externalReferenceValue = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getType() {
        return this.type;
    }

    public static /* synthetic */ SelectedListValue copy$default(SelectedListValue selectedListValue, String str, long j, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selectedListValue.type;
        }
        if ((i & 2) != 0) {
            j = selectedListValue.id;
        }
        if ((i & 4) != 0) {
            str2 = selectedListValue.code;
        }
        if ((i & 8) != 0) {
            str3 = selectedListValue.description;
        }
        if ((i & 16) != 0) {
            str4 = selectedListValue.externalReferenceValue;
        }
        String str5 = str4;
        String str6 = str2;
        return selectedListValue.copy(str, j, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExternalReferenceValue() {
        return this.externalReferenceValue;
    }

    @NotNull
    public final SelectedListValue copy(@NotNull String type, long id, @NotNull String code, @NotNull String description, @Nullable String externalReferenceValue) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        return new SelectedListValue(type, id, code, description, externalReferenceValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedListValue)) {
            return false;
        }
        SelectedListValue selectedListValue = (SelectedListValue) other;
        return Intrinsics.areEqual(this.type, selectedListValue.type) && this.id == selectedListValue.id && Intrinsics.areEqual(this.code, selectedListValue.code) && Intrinsics.areEqual(this.description, selectedListValue.description) && Intrinsics.areEqual(this.externalReferenceValue, selectedListValue.externalReferenceValue);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getExternalReferenceValue() {
        return this.externalReferenceValue;
    }

    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = ((((((this.type.hashCode() * 31) + Long.hashCode(this.id)) * 31) + this.code.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str = this.externalReferenceValue;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SelectedListValue(type=" + this.type + ", id=" + this.id + ", code=" + this.code + ", description=" + this.description + ", externalReferenceValue=" + this.externalReferenceValue + ")";
    }
}
