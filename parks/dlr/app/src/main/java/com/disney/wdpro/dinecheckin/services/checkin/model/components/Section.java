package com.disney.wdpro.dinecheckin.services.checkin.model.components;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "Ljava/io/Serializable;", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "order", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "type", "options", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;", "inlineMessage", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOrder", "()I", "getTitle", "getType", "getOptions", "()Ljava/util/List;", "getInlineMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class Section implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String id;

    @Nullable
    private final String inlineMessage;

    @NotNull
    private final List<Option> options;
    private final int order;

    @NotNull
    private final String title;

    @NotNull
    private final String type;

    public Section(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull List<Option> list, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(str2, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(list, "options");
        this.id = str;
        this.order = i;
        this.title = str2;
        this.type = str3;
        this.options = list;
        this.inlineMessage = str4;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getInlineMessage() {
        return this.inlineMessage;
    }

    @NotNull
    public final List<Option> getOptions() {
        return this.options;
    }

    public final int getOrder() {
        return this.order;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
