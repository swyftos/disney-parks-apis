package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetail;", "Ljava/io/Serializable;", "title", "", ResortConfigurationModel.MB_DESC_KEY, "state", "ctaLabels", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getState", "getCtaLabels", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ContentDetail implements Serializable {

    @SerializedName("ctaLabels")
    @NotNull
    private final List<CtaLabel> ctaLabels;

    @NotNull
    private final String description;

    @NotNull
    private final String state;

    @NotNull
    private final String title;

    @JvmOverloads
    public ContentDetail() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentDetail copy$default(ContentDetail contentDetail, String str, String str2, String str3, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = contentDetail.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = contentDetail.getDescription();
        }
        if ((i & 4) != 0) {
            str3 = contentDetail.getState();
        }
        if ((i & 8) != 0) {
            list = contentDetail.getCtaLabels();
        }
        return contentDetail.copy(str, str2, str3, list);
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component2() {
        return getDescription();
    }

    @NotNull
    public final String component3() {
        return getState();
    }

    @NotNull
    public final List<CtaLabel> component4() {
        return getCtaLabels();
    }

    @NotNull
    public final ContentDetail copy(@NotNull String title, @NotNull String description, @NotNull String state, @NotNull List<? extends CtaLabel> ctaLabels) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(ctaLabels, "ctaLabels");
        return new ContentDetail(title, description, state, ctaLabels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentDetail)) {
            return false;
        }
        ContentDetail contentDetail = (ContentDetail) other;
        return Intrinsics.areEqual(getTitle(), contentDetail.getTitle()) && Intrinsics.areEqual(getDescription(), contentDetail.getDescription()) && Intrinsics.areEqual(getState(), contentDetail.getState()) && Intrinsics.areEqual(getCtaLabels(), contentDetail.getCtaLabels());
    }

    @NotNull
    public List<CtaLabel> getCtaLabels() {
        return this.ctaLabels;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getState() {
        return this.state;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((getTitle().hashCode() * 31) + getDescription().hashCode()) * 31) + getState().hashCode()) * 31) + getCtaLabels().hashCode();
    }

    @NotNull
    public String toString() {
        return "ContentDetail(title=" + getTitle() + ", description=" + getDescription() + ", state=" + getState() + ", ctaLabels=" + getCtaLabels() + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ContentDetail(@NotNull String str) {
        this(str, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(str, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ContentDetail(@NotNull String str, @NotNull String str2) {
        this(str, str2, null, null, 12, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, ResortConfigurationModel.MB_DESC_KEY);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ContentDetail(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, null, 8, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str3, "state");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ContentDetail(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<? extends CtaLabel> list) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str3, "state");
        Intrinsics.checkNotNullParameter(list, "ctaLabels");
        this.title = str;
        this.description = str2;
        this.state = str3;
        this.ctaLabels = list;
    }

    public /* synthetic */ ContentDetail(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }
}
