package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003JK\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MoreInfo;", "Ljava/io/Serializable;", "title", "", "subtitle", "hero", "Lcom/go/disney/disneycruise/onboard/model/Hero;", "descriptions", "", "Lcom/go/disney/disneycruise/onboard/model/Description;", "footerSection", "Lcom/go/disney/disneycruise/onboard/model/FooterSection;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/Hero;Ljava/util/List;Lcom/go/disney/disneycruise/onboard/model/FooterSection;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getHero", "()Lcom/go/disney/disneycruise/onboard/model/Hero;", "setHero", "(Lcom/go/disney/disneycruise/onboard/model/Hero;)V", "getDescriptions", "()Ljava/util/List;", "setDescriptions", "(Ljava/util/List;)V", "getFooterSection", "()Lcom/go/disney/disneycruise/onboard/model/FooterSection;", "setFooterSection", "(Lcom/go/disney/disneycruise/onboard/model/FooterSection;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MoreInfo implements Serializable {
    private List<Description> descriptions;
    private FooterSection footerSection;
    private Hero hero;
    private String subtitle;
    private String title;

    public MoreInfo() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MoreInfo copy$default(MoreInfo moreInfo, String str, String str2, Hero hero, List list, FooterSection footerSection, int i, Object obj) {
        if ((i & 1) != 0) {
            str = moreInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = moreInfo.subtitle;
        }
        if ((i & 4) != 0) {
            hero = moreInfo.hero;
        }
        if ((i & 8) != 0) {
            list = moreInfo.descriptions;
        }
        if ((i & 16) != 0) {
            footerSection = moreInfo.footerSection;
        }
        FooterSection footerSection2 = footerSection;
        Hero hero2 = hero;
        return moreInfo.copy(str, str2, hero2, list, footerSection2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Hero getHero() {
        return this.hero;
    }

    public final List<Description> component4() {
        return this.descriptions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FooterSection getFooterSection() {
        return this.footerSection;
    }

    public final MoreInfo copy(String title, String subtitle, Hero hero, List<Description> descriptions, FooterSection footerSection) {
        return new MoreInfo(title, subtitle, hero, descriptions, footerSection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreInfo)) {
            return false;
        }
        MoreInfo moreInfo = (MoreInfo) other;
        return Intrinsics.areEqual(this.title, moreInfo.title) && Intrinsics.areEqual(this.subtitle, moreInfo.subtitle) && Intrinsics.areEqual(this.hero, moreInfo.hero) && Intrinsics.areEqual(this.descriptions, moreInfo.descriptions) && Intrinsics.areEqual(this.footerSection, moreInfo.footerSection);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Hero hero = this.hero;
        int iHashCode3 = (iHashCode2 + (hero == null ? 0 : hero.hashCode())) * 31;
        List<Description> list = this.descriptions;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        FooterSection footerSection = this.footerSection;
        return iHashCode4 + (footerSection != null ? footerSection.hashCode() : 0);
    }

    public String toString() {
        return "MoreInfo(title=" + this.title + ", subtitle=" + this.subtitle + ", hero=" + this.hero + ", descriptions=" + this.descriptions + ", footerSection=" + this.footerSection + ")";
    }

    public MoreInfo(String str, String str2, Hero hero, List<Description> list, FooterSection footerSection) {
        this.title = str;
        this.subtitle = str2;
        this.hero = hero;
        this.descriptions = list;
        this.footerSection = footerSection;
    }

    public /* synthetic */ MoreInfo(String str, String str2, Hero hero, List list, FooterSection footerSection, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : hero, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : footerSection);
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final Hero getHero() {
        return this.hero;
    }

    public final void setHero(Hero hero) {
        this.hero = hero;
    }

    public final List<Description> getDescriptions() {
        return this.descriptions;
    }

    public final void setDescriptions(List<Description> list) {
        this.descriptions = list;
    }

    public final FooterSection getFooterSection() {
        return this.footerSection;
    }

    public final void setFooterSection(FooterSection footerSection) {
        this.footerSection = footerSection;
    }
}
