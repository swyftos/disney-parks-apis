package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QueueTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/QueueTicket;", "Ljava/io/Serializable;", "title", "", "subtitle", "description1", "description2", "hero", "Lcom/go/disney/disneycruise/onboard/model/Hero;", "footerSection", "Lcom/go/disney/disneycruise/onboard/model/FooterSection;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/Hero;Lcom/go/disney/disneycruise/onboard/model/FooterSection;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getDescription1", "setDescription1", "getDescription2", "setDescription2", "getHero", "()Lcom/go/disney/disneycruise/onboard/model/Hero;", "setHero", "(Lcom/go/disney/disneycruise/onboard/model/Hero;)V", "getFooterSection", "()Lcom/go/disney/disneycruise/onboard/model/FooterSection;", "setFooterSection", "(Lcom/go/disney/disneycruise/onboard/model/FooterSection;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class QueueTicket implements Serializable {
    private String description1;
    private String description2;
    private FooterSection footerSection;
    private Hero hero;
    private String subtitle;
    private String title;

    public QueueTicket() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ QueueTicket copy$default(QueueTicket queueTicket, String str, String str2, String str3, String str4, Hero hero, FooterSection footerSection, int i, Object obj) {
        if ((i & 1) != 0) {
            str = queueTicket.title;
        }
        if ((i & 2) != 0) {
            str2 = queueTicket.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = queueTicket.description1;
        }
        if ((i & 8) != 0) {
            str4 = queueTicket.description2;
        }
        if ((i & 16) != 0) {
            hero = queueTicket.hero;
        }
        if ((i & 32) != 0) {
            footerSection = queueTicket.footerSection;
        }
        Hero hero2 = hero;
        FooterSection footerSection2 = footerSection;
        return queueTicket.copy(str, str2, str3, str4, hero2, footerSection2);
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
    public final String getDescription1() {
        return this.description1;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription2() {
        return this.description2;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Hero getHero() {
        return this.hero;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FooterSection getFooterSection() {
        return this.footerSection;
    }

    public final QueueTicket copy(String title, String subtitle, String description1, String description2, Hero hero, FooterSection footerSection) {
        return new QueueTicket(title, subtitle, description1, description2, hero, footerSection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueTicket)) {
            return false;
        }
        QueueTicket queueTicket = (QueueTicket) other;
        return Intrinsics.areEqual(this.title, queueTicket.title) && Intrinsics.areEqual(this.subtitle, queueTicket.subtitle) && Intrinsics.areEqual(this.description1, queueTicket.description1) && Intrinsics.areEqual(this.description2, queueTicket.description2) && Intrinsics.areEqual(this.hero, queueTicket.hero) && Intrinsics.areEqual(this.footerSection, queueTicket.footerSection);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description1;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description2;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Hero hero = this.hero;
        int iHashCode5 = (iHashCode4 + (hero == null ? 0 : hero.hashCode())) * 31;
        FooterSection footerSection = this.footerSection;
        return iHashCode5 + (footerSection != null ? footerSection.hashCode() : 0);
    }

    public String toString() {
        return "QueueTicket(title=" + this.title + ", subtitle=" + this.subtitle + ", description1=" + this.description1 + ", description2=" + this.description2 + ", hero=" + this.hero + ", footerSection=" + this.footerSection + ")";
    }

    public QueueTicket(String str, String str2, String str3, String str4, Hero hero, FooterSection footerSection) {
        this.title = str;
        this.subtitle = str2;
        this.description1 = str3;
        this.description2 = str4;
        this.hero = hero;
        this.footerSection = footerSection;
    }

    public /* synthetic */ QueueTicket(String str, String str2, String str3, String str4, Hero hero, FooterSection footerSection, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : hero, (i & 32) != 0 ? null : footerSection);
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

    public final String getDescription1() {
        return this.description1;
    }

    public final void setDescription1(String str) {
        this.description1 = str;
    }

    public final String getDescription2() {
        return this.description2;
    }

    public final void setDescription2(String str) {
        this.description2 = str;
    }

    public final Hero getHero() {
        return this.hero;
    }

    public final void setHero(Hero hero) {
        this.hero = hero;
    }

    public final FooterSection getFooterSection() {
        return this.footerSection;
    }

    public final void setFooterSection(FooterSection footerSection) {
        this.footerSection = footerSection;
    }
}
