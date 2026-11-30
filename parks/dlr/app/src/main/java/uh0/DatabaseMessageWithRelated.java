package uh0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vh0.DatabaseAttachment;
import vh0.DatabaseCarouselWithRelated;
import vh0.DatabaseOptionItem;
import vh0.DatabaseRichLink;
import vh0.DatabaseWebView;
import wh0.DatabaseCitationWithRelated;
import xh0.DatabaseErrorMessageWithRelated;
import yh0.DatabaseExperienceType;
import yh0.DatabaseExperienceTypeChoices;
import yh0.DatabaseExperienceTypeResponse;
import zh0.DatabaseFormInputsWithRelated;

/* JADX INFO: renamed from: uh0.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b,\b\u0080\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b,\u00101R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00108\u001a\u0004\b6\u00109R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u00103\u001a\u0004\b=\u00105R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bE\u0010LR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010M\u001a\u0004\bI\u0010NR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010O\u001a\u0004\bA\u0010PR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010Q\u001a\u0004\bJ\u0010RR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010S\u001a\u0004\b2\u0010T¨\u0006U"}, d2 = {"Luh0/e;", "", "Luh0/c;", "base", "Lvh0/a;", "attachment", "", "Lvh0/i;", "choices", "choicesResponse", "Lvh0/e;", "carousel", "Lvh0/k;", "richLink", "Lvh0/m;", "webView", "Lzh0/c;", "form", "Lai0/e;", "formResponse", "Lwh0/c;", "citations", "Lyh0/a;", "experienceType", "Lyh0/b;", "experienceTypeChoices", "Lxh0/e;", "errorMessage", "Lyh0/e;", "experienceTypeResponse", "Luh0/a;", "cancelAction", "<init>", "(Luh0/c;Lvh0/a;Ljava/util/List;Ljava/util/List;Lvh0/e;Lvh0/k;Lvh0/m;Lzh0/c;Lai0/e;Ljava/util/List;Lyh0/a;Lyh0/b;Lxh0/e;Lyh0/e;Luh0/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Luh0/c;", "b", "()Luh0/c;", "Lvh0/a;", "()Lvh0/a;", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", "d", "f", "Lvh0/e;", "()Lvh0/e;", "Lvh0/k;", "n", "()Lvh0/k;", "g", "Lvh0/m;", "o", "()Lvh0/m;", "h", "Lzh0/c;", "l", "()Lzh0/c;", "i", "Lai0/e;", "m", "()Lai0/e;", "j", "k", "Lyh0/a;", "()Lyh0/a;", "Lyh0/b;", "()Lyh0/b;", "Lxh0/e;", "()Lxh0/e;", "Lyh0/e;", "()Lyh0/e;", "Luh0/a;", "()Luh0/a;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseMessageWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final c base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseAttachment attachment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<DatabaseOptionItem> choices;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<DatabaseOptionItem> choicesResponse;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseCarouselWithRelated carousel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseRichLink richLink;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseWebView webView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseFormInputsWithRelated form;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final ai0.e formResponse;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<DatabaseCitationWithRelated> citations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseExperienceType experienceType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseExperienceTypeChoices experienceTypeChoices;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseErrorMessageWithRelated errorMessage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseExperienceTypeResponse experienceTypeResponse;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseCancelAction cancelAction;

    public DatabaseMessageWithRelated(@NotNull c cVar, @Nullable DatabaseAttachment databaseAttachment, @Nullable List<DatabaseOptionItem> list, @Nullable List<DatabaseOptionItem> list2, @Nullable DatabaseCarouselWithRelated databaseCarouselWithRelated, @Nullable DatabaseRichLink databaseRichLink, @Nullable DatabaseWebView databaseWebView, @Nullable DatabaseFormInputsWithRelated databaseFormInputsWithRelated, @Nullable ai0.e eVar, @Nullable List<DatabaseCitationWithRelated> list3, @Nullable DatabaseExperienceType databaseExperienceType, @Nullable DatabaseExperienceTypeChoices databaseExperienceTypeChoices, @Nullable DatabaseErrorMessageWithRelated databaseErrorMessageWithRelated, @Nullable DatabaseExperienceTypeResponse databaseExperienceTypeResponse, @Nullable DatabaseCancelAction databaseCancelAction) {
        Intrinsics.checkNotNullParameter(cVar, "base");
        this.base = cVar;
        this.attachment = databaseAttachment;
        this.choices = list;
        this.choicesResponse = list2;
        this.carousel = databaseCarouselWithRelated;
        this.richLink = databaseRichLink;
        this.webView = databaseWebView;
        this.form = databaseFormInputsWithRelated;
        this.formResponse = eVar;
        this.citations = list3;
        this.experienceType = databaseExperienceType;
        this.experienceTypeChoices = databaseExperienceTypeChoices;
        this.errorMessage = databaseErrorMessageWithRelated;
        this.experienceTypeResponse = databaseExperienceTypeResponse;
        this.cancelAction = databaseCancelAction;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseAttachment getAttachment() {
        return this.attachment;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getBase() {
        return this.base;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final DatabaseCancelAction getCancelAction() {
        return this.cancelAction;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final DatabaseCarouselWithRelated getCarousel() {
        return this.carousel;
    }

    @Nullable
    public final List<DatabaseOptionItem> e() {
        return this.choices;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseMessageWithRelated)) {
            return false;
        }
        DatabaseMessageWithRelated databaseMessageWithRelated = (DatabaseMessageWithRelated) other;
        return Intrinsics.areEqual(this.base, databaseMessageWithRelated.base) && Intrinsics.areEqual(this.attachment, databaseMessageWithRelated.attachment) && Intrinsics.areEqual(this.choices, databaseMessageWithRelated.choices) && Intrinsics.areEqual(this.choicesResponse, databaseMessageWithRelated.choicesResponse) && Intrinsics.areEqual(this.carousel, databaseMessageWithRelated.carousel) && Intrinsics.areEqual(this.richLink, databaseMessageWithRelated.richLink) && Intrinsics.areEqual(this.webView, databaseMessageWithRelated.webView) && Intrinsics.areEqual(this.form, databaseMessageWithRelated.form) && Intrinsics.areEqual(this.formResponse, databaseMessageWithRelated.formResponse) && Intrinsics.areEqual(this.citations, databaseMessageWithRelated.citations) && Intrinsics.areEqual(this.experienceType, databaseMessageWithRelated.experienceType) && Intrinsics.areEqual(this.experienceTypeChoices, databaseMessageWithRelated.experienceTypeChoices) && Intrinsics.areEqual(this.errorMessage, databaseMessageWithRelated.errorMessage) && Intrinsics.areEqual(this.experienceTypeResponse, databaseMessageWithRelated.experienceTypeResponse) && Intrinsics.areEqual(this.cancelAction, databaseMessageWithRelated.cancelAction);
    }

    @Nullable
    public final List<DatabaseOptionItem> f() {
        return this.choicesResponse;
    }

    @Nullable
    public final List<DatabaseCitationWithRelated> g() {
        return this.citations;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final DatabaseErrorMessageWithRelated getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int iHashCode = this.base.hashCode() * 31;
        DatabaseAttachment databaseAttachment = this.attachment;
        int iHashCode2 = (iHashCode + (databaseAttachment == null ? 0 : databaseAttachment.hashCode())) * 31;
        List<DatabaseOptionItem> list = this.choices;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<DatabaseOptionItem> list2 = this.choicesResponse;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DatabaseCarouselWithRelated databaseCarouselWithRelated = this.carousel;
        int iHashCode5 = (iHashCode4 + (databaseCarouselWithRelated == null ? 0 : databaseCarouselWithRelated.hashCode())) * 31;
        DatabaseRichLink databaseRichLink = this.richLink;
        int iHashCode6 = (iHashCode5 + (databaseRichLink == null ? 0 : databaseRichLink.hashCode())) * 31;
        DatabaseWebView databaseWebView = this.webView;
        int iHashCode7 = (iHashCode6 + (databaseWebView == null ? 0 : databaseWebView.hashCode())) * 31;
        DatabaseFormInputsWithRelated databaseFormInputsWithRelated = this.form;
        int iHashCode8 = (iHashCode7 + (databaseFormInputsWithRelated == null ? 0 : databaseFormInputsWithRelated.hashCode())) * 31;
        ai0.e eVar = this.formResponse;
        int iHashCode9 = (iHashCode8 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        List<DatabaseCitationWithRelated> list3 = this.citations;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        DatabaseExperienceType databaseExperienceType = this.experienceType;
        int iHashCode11 = (iHashCode10 + (databaseExperienceType == null ? 0 : databaseExperienceType.hashCode())) * 31;
        DatabaseExperienceTypeChoices databaseExperienceTypeChoices = this.experienceTypeChoices;
        int iHashCode12 = (iHashCode11 + (databaseExperienceTypeChoices == null ? 0 : databaseExperienceTypeChoices.hashCode())) * 31;
        DatabaseErrorMessageWithRelated databaseErrorMessageWithRelated = this.errorMessage;
        int iHashCode13 = (iHashCode12 + (databaseErrorMessageWithRelated == null ? 0 : databaseErrorMessageWithRelated.hashCode())) * 31;
        DatabaseExperienceTypeResponse databaseExperienceTypeResponse = this.experienceTypeResponse;
        int iHashCode14 = (iHashCode13 + (databaseExperienceTypeResponse == null ? 0 : databaseExperienceTypeResponse.hashCode())) * 31;
        DatabaseCancelAction databaseCancelAction = this.cancelAction;
        return iHashCode14 + (databaseCancelAction != null ? databaseCancelAction.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final DatabaseExperienceType getExperienceType() {
        return this.experienceType;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final DatabaseExperienceTypeChoices getExperienceTypeChoices() {
        return this.experienceTypeChoices;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final DatabaseExperienceTypeResponse getExperienceTypeResponse() {
        return this.experienceTypeResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final DatabaseFormInputsWithRelated getForm() {
        return this.form;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final ai0.e getFormResponse() {
        return this.formResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final DatabaseRichLink getRichLink() {
        return this.richLink;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final DatabaseWebView getWebView() {
        return this.webView;
    }

    @NotNull
    public String toString() {
        return "DatabaseMessageWithRelated(base=" + this.base + ", attachment=" + this.attachment + ", choices=" + this.choices + ", choicesResponse=" + this.choicesResponse + ", carousel=" + this.carousel + ", richLink=" + this.richLink + ", webView=" + this.webView + ", form=" + this.form + ", formResponse=" + this.formResponse + ", citations=" + this.citations + ", experienceType=" + this.experienceType + ", experienceTypeChoices=" + this.experienceTypeChoices + ", errorMessage=" + this.errorMessage + ", experienceTypeResponse=" + this.experienceTypeResponse + ", cancelAction=" + this.cancelAction + ")";
    }
}
