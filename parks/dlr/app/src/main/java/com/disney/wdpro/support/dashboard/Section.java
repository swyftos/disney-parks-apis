package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.utils.Constants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Section;", "", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", Constants.VALUE, "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Section {
    public static final int $stable = 8;

    @NotNull
    private final Text title;

    @NotNull
    private final Text value;

    @JsonCreator
    public Section(@JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull Text text, @JsonProperty(Constants.VALUE) @NotNull Text text2) {
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(text2, Constants.VALUE);
        this.title = text;
        this.value = text2;
    }

    public static /* synthetic */ Section copy$default(Section section, Text text, Text text2, int i, Object obj) {
        if ((i & 1) != 0) {
            text = section.title;
        }
        if ((i & 2) != 0) {
            text2 = section.value;
        }
        return section.copy(text, text2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getValue() {
        return this.value;
    }

    @NotNull
    public final Section copy(@JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull Text title, @JsonProperty(Constants.VALUE) @NotNull Text value) {
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(value, Constants.VALUE);
        return new Section(title, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Section)) {
            return false;
        }
        Section section = (Section) other;
        return Intrinsics.areEqual(this.title, section.title) && Intrinsics.areEqual(this.value, section.value);
    }

    @NotNull
    public final Text getTitle() {
        return this.title;
    }

    @NotNull
    public final Text getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "Section(title=" + this.title + ", value=" + this.value + ")";
    }
}
