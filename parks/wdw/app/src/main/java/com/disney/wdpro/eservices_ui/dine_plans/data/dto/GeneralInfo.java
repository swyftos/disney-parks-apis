package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/GeneralInfo;", "Ljava/io/Serializable;", "disclaimerType", "", "disclaimerVersion", "disclaimerText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisclaimerType", "()Ljava/lang/String;", "getDisclaimerVersion", "getDisclaimerText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class GeneralInfo implements Serializable {

    @Nullable
    private final String disclaimerText;

    @Nullable
    private final String disclaimerType;

    @Nullable
    private final String disclaimerVersion;

    public GeneralInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GeneralInfo copy$default(GeneralInfo generalInfo, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = generalInfo.getDisclaimerType();
        }
        if ((i & 2) != 0) {
            str2 = generalInfo.getDisclaimerVersion();
        }
        if ((i & 4) != 0) {
            str3 = generalInfo.getDisclaimerText();
        }
        return generalInfo.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return getDisclaimerType();
    }

    @Nullable
    public final String component2() {
        return getDisclaimerVersion();
    }

    @Nullable
    public final String component3() {
        return getDisclaimerText();
    }

    @NotNull
    public final GeneralInfo copy(@Nullable String disclaimerType, @Nullable String disclaimerVersion, @Nullable String disclaimerText) {
        return new GeneralInfo(disclaimerType, disclaimerVersion, disclaimerText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneralInfo)) {
            return false;
        }
        GeneralInfo generalInfo = (GeneralInfo) other;
        return Intrinsics.areEqual(getDisclaimerType(), generalInfo.getDisclaimerType()) && Intrinsics.areEqual(getDisclaimerVersion(), generalInfo.getDisclaimerVersion()) && Intrinsics.areEqual(getDisclaimerText(), generalInfo.getDisclaimerText());
    }

    @Nullable
    public String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    public String getDisclaimerType() {
        return this.disclaimerType;
    }

    @Nullable
    public String getDisclaimerVersion() {
        return this.disclaimerVersion;
    }

    public int hashCode() {
        return ((((getDisclaimerType() == null ? 0 : getDisclaimerType().hashCode()) * 31) + (getDisclaimerVersion() == null ? 0 : getDisclaimerVersion().hashCode())) * 31) + (getDisclaimerText() != null ? getDisclaimerText().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeneralInfo(disclaimerType=" + getDisclaimerType() + ", disclaimerVersion=" + getDisclaimerVersion() + ", disclaimerText=" + getDisclaimerText() + ")";
    }

    public GeneralInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.disclaimerType = str;
        this.disclaimerVersion = str2;
        this.disclaimerText = str3;
    }

    public /* synthetic */ GeneralInfo(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
