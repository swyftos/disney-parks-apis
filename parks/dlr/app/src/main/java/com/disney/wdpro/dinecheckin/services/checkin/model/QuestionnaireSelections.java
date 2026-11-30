package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSelections;", "Ljava/io/Serializable;", CheckInServiceConstantsKt.PROPERTY_SECTION, "", CheckInServiceConstantsKt.PROPERTY_TITLE, CheckInServiceConstantsKt.PROPERTY_SELECTIONS, "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Selection;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSection", "()Ljava/lang/String;", "getTitle", "getSelections", "()Ljava/util/List;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireSelections implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String section;

    @NotNull
    private final List<Selection> selections;

    @NotNull
    private final String title;

    public QuestionnaireSelections(@NotNull String str, @NotNull String str2, @NotNull List<Selection> list) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_SECTION);
        Intrinsics.checkNotNullParameter(str2, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(list, CheckInServiceConstantsKt.PROPERTY_SELECTIONS);
        this.section = str;
        this.title = str2;
        this.selections = list;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    @NotNull
    public final List<Selection> getSelections() {
        return this.selections;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
