package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "linkText", "linkTextAccessibility", "accept", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getLinkText", "getLinkTextAccessibility", "getAccept", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class TermsAndConditionsSection {
    public static final int $stable = 0;

    @NotNull
    private final String accept;

    @NotNull
    private final String description;

    @NotNull
    private final String linkText;

    @NotNull
    private final String linkTextAccessibility;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    public TermsAndConditionsSection() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ TermsAndConditionsSection copy$default(TermsAndConditionsSection termsAndConditionsSection, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = termsAndConditionsSection.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = termsAndConditionsSection.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = termsAndConditionsSection.getDescription();
        }
        if ((i & 8) != 0) {
            str4 = termsAndConditionsSection.getLinkText();
        }
        if ((i & 16) != 0) {
            str5 = termsAndConditionsSection.getLinkTextAccessibility();
        }
        if ((i & 32) != 0) {
            str6 = termsAndConditionsSection.getAccept();
        }
        String str7 = str5;
        String str8 = str6;
        return termsAndConditionsSection.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component3() {
        return getDescription();
    }

    @NotNull
    public final String component4() {
        return getLinkText();
    }

    @NotNull
    public final String component5() {
        return getLinkTextAccessibility();
    }

    @NotNull
    public final String component6() {
        return getAccept();
    }

    @NotNull
    public final TermsAndConditionsSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull String linkText, @NotNull String linkTextAccessibility, @NotNull String accept) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(linkTextAccessibility, "linkTextAccessibility");
        Intrinsics.checkNotNullParameter(accept, "accept");
        return new TermsAndConditionsSection(title, titleAccessibility, description, linkText, linkTextAccessibility, accept);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionsSection)) {
            return false;
        }
        TermsAndConditionsSection termsAndConditionsSection = (TermsAndConditionsSection) other;
        return Intrinsics.areEqual(getTitle(), termsAndConditionsSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), termsAndConditionsSection.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), termsAndConditionsSection.getDescription()) && Intrinsics.areEqual(getLinkText(), termsAndConditionsSection.getLinkText()) && Intrinsics.areEqual(getLinkTextAccessibility(), termsAndConditionsSection.getLinkTextAccessibility()) && Intrinsics.areEqual(getAccept(), termsAndConditionsSection.getAccept());
    }

    @NotNull
    public String getAccept() {
        return this.accept;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public String getLinkTextAccessibility() {
        return this.linkTextAccessibility;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        return (((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getLinkText().hashCode()) * 31) + getLinkTextAccessibility().hashCode()) * 31) + getAccept().hashCode();
    }

    @NotNull
    public String toString() {
        return "TermsAndConditionsSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", linkText=" + getLinkText() + ", linkTextAccessibility=" + getLinkTextAccessibility() + ", accept=" + getAccept() + ")";
    }

    public TermsAndConditionsSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str4, "linkText");
        Intrinsics.checkNotNullParameter(str5, "linkTextAccessibility");
        Intrinsics.checkNotNullParameter(str6, "accept");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.linkText = str4;
        this.linkTextAccessibility = str5;
        this.accept = str6;
    }

    public /* synthetic */ TermsAndConditionsSection(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }
}
