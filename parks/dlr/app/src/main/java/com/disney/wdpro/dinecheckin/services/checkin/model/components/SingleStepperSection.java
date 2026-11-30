package com.disney.wdpro.dinecheckin.services.checkin.model.components;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/SingleStepperSection;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "order", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "type", "options", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;", "inlineMessage", "sectionName", "activeIconUrl", "completeIconUrl", "revealedText", "revealedCallToActionText", "summaryNoOptionsSelected", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSectionName", "()Ljava/lang/String;", "getActiveIconUrl", "getCompleteIconUrl", "getRevealedText", "getRevealedCallToActionText", "getSummaryNoOptionsSelected", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SingleStepperSection extends Section {
    public static final int $stable = 8;

    @NotNull
    private final String activeIconUrl;

    @NotNull
    private final String completeIconUrl;

    @NotNull
    private final String revealedCallToActionText;

    @NotNull
    private final String revealedText;

    @NotNull
    private final String sectionName;

    @NotNull
    private final String summaryNoOptionsSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleStepperSection(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull List<Option> list, @Nullable String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10) {
        super(str, i, str2, str3, list, str4);
        Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(str2, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(str5, "sectionName");
        Intrinsics.checkNotNullParameter(str6, "activeIconUrl");
        Intrinsics.checkNotNullParameter(str7, "completeIconUrl");
        Intrinsics.checkNotNullParameter(str8, "revealedText");
        Intrinsics.checkNotNullParameter(str9, "revealedCallToActionText");
        Intrinsics.checkNotNullParameter(str10, "summaryNoOptionsSelected");
        this.sectionName = str5;
        this.activeIconUrl = str6;
        this.completeIconUrl = str7;
        this.revealedText = str8;
        this.revealedCallToActionText = str9;
        this.summaryNoOptionsSelected = str10;
    }

    @NotNull
    public final String getActiveIconUrl() {
        return this.activeIconUrl;
    }

    @NotNull
    public final String getCompleteIconUrl() {
        return this.completeIconUrl;
    }

    @NotNull
    public final String getRevealedCallToActionText() {
        return this.revealedCallToActionText;
    }

    @NotNull
    public final String getRevealedText() {
        return this.revealedText;
    }

    @NotNull
    public final String getSectionName() {
        return this.sectionName;
    }

    @NotNull
    public final String getSummaryNoOptionsSelected() {
        return this.summaryNoOptionsSelected;
    }
}
