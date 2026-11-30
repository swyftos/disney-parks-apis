package com.disney.wdpro.eservices_ui.folio.data.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/data/dto/GeneralInfo;", "", "disclaimerText", "", "<init>", "(Ljava/lang/String;)V", "getDisclaimerText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class GeneralInfo {

    @Nullable
    private final String disclaimerText;

    /* JADX WARN: Illegal instructions before constructor call */
    public GeneralInfo() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ GeneralInfo copy$default(GeneralInfo generalInfo, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = generalInfo.getDisclaimerText();
        }
        return generalInfo.copy(str);
    }

    @Nullable
    public final String component1() {
        return getDisclaimerText();
    }

    @NotNull
    public final GeneralInfo copy(@Nullable String disclaimerText) {
        return new GeneralInfo(disclaimerText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeneralInfo) && Intrinsics.areEqual(getDisclaimerText(), ((GeneralInfo) other).getDisclaimerText());
    }

    @Nullable
    public String getDisclaimerText() {
        return this.disclaimerText;
    }

    public int hashCode() {
        if (getDisclaimerText() == null) {
            return 0;
        }
        return getDisclaimerText().hashCode();
    }

    @NotNull
    public String toString() {
        return "GeneralInfo(disclaimerText=" + getDisclaimerText() + ")";
    }

    public GeneralInfo(@Nullable String str) {
        this.disclaimerText = str;
    }

    public /* synthetic */ GeneralInfo(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
