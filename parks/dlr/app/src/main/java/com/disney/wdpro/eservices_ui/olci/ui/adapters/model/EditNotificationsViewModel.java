package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditNotificationsViewModel;", "", "emailNotification", "", "mobileNotification", "notificationsTermsConditions", "", "notificationsTitle", "notificationsDescription", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "commonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;)V", "getEmailNotification", "()Ljava/lang/String;", "setEmailNotification", "(Ljava/lang/String;)V", "getMobileNotification", "setMobileNotification", "getNotificationsTermsConditions", "()Ljava/lang/CharSequence;", "getNotificationsTitle", "getNotificationsDescription", "getResortCommunicationSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "continueButtonText", "getContinueButtonText", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditNotificationsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CommonContent commonContent;

    @Nullable
    private String emailNotification;

    @Nullable
    private String mobileNotification;

    @Nullable
    private final CharSequence notificationsDescription;

    @Nullable
    private final CharSequence notificationsTermsConditions;

    @Nullable
    private final CharSequence notificationsTitle;

    @NotNull
    private final ResortCommunicationSection resortCommunicationSection;

    public EditNotificationsViewModel(@Nullable String str, @Nullable String str2, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, @NotNull ResortCommunicationSection resortCommunicationSection, @NotNull CommonContent commonContent) {
        Intrinsics.checkNotNullParameter(resortCommunicationSection, "resortCommunicationSection");
        Intrinsics.checkNotNullParameter(commonContent, "commonContent");
        this.emailNotification = str;
        this.mobileNotification = str2;
        this.notificationsTermsConditions = charSequence;
        this.notificationsTitle = charSequence2;
        this.notificationsDescription = charSequence3;
        this.resortCommunicationSection = resortCommunicationSection;
        this.commonContent = commonContent;
    }

    @NotNull
    public final String getContinueButtonText() {
        return this.commonContent.getContinueLabel();
    }

    @Nullable
    public final String getEmailNotification() {
        return this.emailNotification;
    }

    @Nullable
    public final String getMobileNotification() {
        return this.mobileNotification;
    }

    @Nullable
    public final CharSequence getNotificationsDescription() {
        return this.notificationsDescription;
    }

    @Nullable
    public final CharSequence getNotificationsTermsConditions() {
        return this.notificationsTermsConditions;
    }

    @Nullable
    public final CharSequence getNotificationsTitle() {
        return this.notificationsTitle;
    }

    @NotNull
    public final ResortCommunicationSection getResortCommunicationSection() {
        return this.resortCommunicationSection;
    }

    public final void setEmailNotification(@Nullable String str) {
        this.emailNotification = str;
    }

    public final void setMobileNotification(@Nullable String str) {
        this.mobileNotification = str;
    }
}
