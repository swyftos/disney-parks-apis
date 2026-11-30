package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingSection;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "options", "", "numberLabel", "emailLabel", "supportingText", ResortConfigurationModel.BUTTON_TITLE_KEY, "buttonTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getOptions", "()Ljava/util/List;", "getNumberLabel", "getEmailLabel", "getSupportingText", "getButtonTitle", "getButtonTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ResortMessagingSection {
    public static final int $stable = 8;

    @NotNull
    private final String buttonTitle;

    @NotNull
    private final String buttonTitleAccessibility;

    @NotNull
    private final String description;

    @NotNull
    private final String emailLabel;

    @NotNull
    private final String numberLabel;

    @NotNull
    private final List<String> options;

    @NotNull
    private final String supportingText;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    public ResortMessagingSection() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResortMessagingSection copy$default(ResortMessagingSection resortMessagingSection, String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = resortMessagingSection.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = resortMessagingSection.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = resortMessagingSection.getDescription();
        }
        if ((i & 8) != 0) {
            list = resortMessagingSection.getOptions();
        }
        if ((i & 16) != 0) {
            str4 = resortMessagingSection.getNumberLabel();
        }
        if ((i & 32) != 0) {
            str5 = resortMessagingSection.getEmailLabel();
        }
        if ((i & 64) != 0) {
            str6 = resortMessagingSection.getSupportingText();
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str7 = resortMessagingSection.getButtonTitle();
        }
        if ((i & 256) != 0) {
            str8 = resortMessagingSection.getButtonTitleAccessibility();
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str3;
        return resortMessagingSection.copy(str, str2, str14, list, str13, str11, str12, str9, str10);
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
    public final List<String> component4() {
        return getOptions();
    }

    @NotNull
    public final String component5() {
        return getNumberLabel();
    }

    @NotNull
    public final String component6() {
        return getEmailLabel();
    }

    @NotNull
    public final String component7() {
        return getSupportingText();
    }

    @NotNull
    public final String component8() {
        return getButtonTitle();
    }

    @NotNull
    public final String component9() {
        return getButtonTitleAccessibility();
    }

    @NotNull
    public final ResortMessagingSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull List<String> options, @NotNull String numberLabel, @NotNull String emailLabel, @NotNull String supportingText, @NotNull String buttonTitle, @NotNull String buttonTitleAccessibility) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(numberLabel, "numberLabel");
        Intrinsics.checkNotNullParameter(emailLabel, "emailLabel");
        Intrinsics.checkNotNullParameter(supportingText, "supportingText");
        Intrinsics.checkNotNullParameter(buttonTitle, ResortConfigurationModel.BUTTON_TITLE_KEY);
        Intrinsics.checkNotNullParameter(buttonTitleAccessibility, "buttonTitleAccessibility");
        return new ResortMessagingSection(title, titleAccessibility, description, options, numberLabel, emailLabel, supportingText, buttonTitle, buttonTitleAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortMessagingSection)) {
            return false;
        }
        ResortMessagingSection resortMessagingSection = (ResortMessagingSection) other;
        return Intrinsics.areEqual(getTitle(), resortMessagingSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), resortMessagingSection.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), resortMessagingSection.getDescription()) && Intrinsics.areEqual(getOptions(), resortMessagingSection.getOptions()) && Intrinsics.areEqual(getNumberLabel(), resortMessagingSection.getNumberLabel()) && Intrinsics.areEqual(getEmailLabel(), resortMessagingSection.getEmailLabel()) && Intrinsics.areEqual(getSupportingText(), resortMessagingSection.getSupportingText()) && Intrinsics.areEqual(getButtonTitle(), resortMessagingSection.getButtonTitle()) && Intrinsics.areEqual(getButtonTitleAccessibility(), resortMessagingSection.getButtonTitleAccessibility());
    }

    @NotNull
    public String getButtonTitle() {
        return this.buttonTitle;
    }

    @NotNull
    public String getButtonTitleAccessibility() {
        return this.buttonTitleAccessibility;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getEmailLabel() {
        return this.emailLabel;
    }

    @NotNull
    public String getNumberLabel() {
        return this.numberLabel;
    }

    @NotNull
    public List<String> getOptions() {
        return this.options;
    }

    @NotNull
    public String getSupportingText() {
        return this.supportingText;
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
        return (((((((((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getOptions().hashCode()) * 31) + getNumberLabel().hashCode()) * 31) + getEmailLabel().hashCode()) * 31) + getSupportingText().hashCode()) * 31) + getButtonTitle().hashCode()) * 31) + getButtonTitleAccessibility().hashCode();
    }

    @NotNull
    public String toString() {
        return "ResortMessagingSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", options=" + getOptions() + ", numberLabel=" + getNumberLabel() + ", emailLabel=" + getEmailLabel() + ", supportingText=" + getSupportingText() + ", buttonTitle=" + getButtonTitle() + ", buttonTitleAccessibility=" + getButtonTitleAccessibility() + ")";
    }

    public ResortMessagingSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(str4, "numberLabel");
        Intrinsics.checkNotNullParameter(str5, "emailLabel");
        Intrinsics.checkNotNullParameter(str6, "supportingText");
        Intrinsics.checkNotNullParameter(str7, ResortConfigurationModel.BUTTON_TITLE_KEY);
        Intrinsics.checkNotNullParameter(str8, "buttonTitleAccessibility");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.options = list;
        this.numberLabel = str4;
        this.emailLabel = str5;
        this.supportingText = str6;
        this.buttonTitle = str7;
        this.buttonTitleAccessibility = str8;
    }

    public /* synthetic */ ResortMessagingSection(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & Gestures.TYPE_LONG_PRESS) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8);
    }
}
