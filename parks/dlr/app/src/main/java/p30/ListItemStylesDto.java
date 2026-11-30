package p30;

import com.disney.wdpro.facility.flex.TextDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.l, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010-\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010\u0011\u001a\u0004\b.\u0010\u0013R\u0019\u0010/\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010\u0011\u001a\u0004\b0\u0010\u0013R\u0019\u00101\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010\u0011\u001a\u0004\b2\u0010\u0013¨\u00063"}, d2 = {"Lp30/l;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "backgroundColor", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/facility/flex/TextDTO;", "body", "Lcom/disney/wdpro/facility/flex/TextDTO;", "b", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "Lp30/g;", "cta", "Lp30/g;", "d", "()Lp30/g;", "Lp30/b;", "checkboxStates", "Lp30/b;", "c", "()Lp30/b;", "Lp30/m;", "mediaOptions", "Lp30/m;", "e", "()Lp30/m;", "Lp30/o;", "module", "Lp30/o;", "f", "()Lp30/o;", "Lp30/p;", "sectionHeader", "Lp30/p;", "g", "()Lp30/p;", "statusInfo", "h", "subtitle", "i", "title", "j", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ListItemStylesDto {
    public static final int $stable = 8;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final TextDTO body;

    @Nullable
    private final CheckboxStatesDto checkboxStates;

    @Nullable
    private final CtaStyleDto cta;

    @Nullable
    private final MediaOptions mediaOptions;

    @Nullable
    private final ModuleStyleDto module;

    @Nullable
    private final SectionHeaderDto sectionHeader;

    @Nullable
    private final TextDTO statusInfo;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final TextDTO title;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextDTO getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CheckboxStatesDto getCheckboxStates() {
        return this.checkboxStates;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CtaStyleDto getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final MediaOptions getMediaOptions() {
        return this.mediaOptions;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListItemStylesDto)) {
            return false;
        }
        ListItemStylesDto listItemStylesDto = (ListItemStylesDto) other;
        return Intrinsics.areEqual(this.backgroundColor, listItemStylesDto.backgroundColor) && Intrinsics.areEqual(this.body, listItemStylesDto.body) && Intrinsics.areEqual(this.cta, listItemStylesDto.cta) && Intrinsics.areEqual(this.checkboxStates, listItemStylesDto.checkboxStates) && Intrinsics.areEqual(this.mediaOptions, listItemStylesDto.mediaOptions) && Intrinsics.areEqual(this.module, listItemStylesDto.module) && Intrinsics.areEqual(this.sectionHeader, listItemStylesDto.sectionHeader) && Intrinsics.areEqual(this.statusInfo, listItemStylesDto.statusInfo) && Intrinsics.areEqual(this.subtitle, listItemStylesDto.subtitle) && Intrinsics.areEqual(this.title, listItemStylesDto.title);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final ModuleStyleDto getModule() {
        return this.module;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final SectionHeaderDto getSectionHeader() {
        return this.sectionHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextDTO getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextDTO textDTO = this.body;
        int iHashCode2 = (iHashCode + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        CtaStyleDto ctaStyleDto = this.cta;
        int iHashCode3 = (iHashCode2 + (ctaStyleDto == null ? 0 : ctaStyleDto.hashCode())) * 31;
        CheckboxStatesDto checkboxStatesDto = this.checkboxStates;
        int iHashCode4 = (iHashCode3 + (checkboxStatesDto == null ? 0 : checkboxStatesDto.hashCode())) * 31;
        MediaOptions mediaOptions = this.mediaOptions;
        int iHashCode5 = (iHashCode4 + (mediaOptions == null ? 0 : mediaOptions.hashCode())) * 31;
        ModuleStyleDto moduleStyleDto = this.module;
        int iHashCode6 = (iHashCode5 + (moduleStyleDto == null ? 0 : moduleStyleDto.hashCode())) * 31;
        SectionHeaderDto sectionHeaderDto = this.sectionHeader;
        int iHashCode7 = (iHashCode6 + (sectionHeaderDto == null ? 0 : sectionHeaderDto.hashCode())) * 31;
        TextDTO textDTO2 = this.statusInfo;
        int iHashCode8 = (iHashCode7 + (textDTO2 == null ? 0 : textDTO2.hashCode())) * 31;
        TextDTO textDTO3 = this.subtitle;
        int iHashCode9 = (iHashCode8 + (textDTO3 == null ? 0 : textDTO3.hashCode())) * 31;
        TextDTO textDTO4 = this.title;
        return iHashCode9 + (textDTO4 != null ? textDTO4.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "ListItemStylesDto(backgroundColor=" + this.backgroundColor + ", body=" + this.body + ", cta=" + this.cta + ", checkboxStates=" + this.checkboxStates + ", mediaOptions=" + this.mediaOptions + ", module=" + this.module + ", sectionHeader=" + this.sectionHeader + ", statusInfo=" + this.statusInfo + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
    }
}
