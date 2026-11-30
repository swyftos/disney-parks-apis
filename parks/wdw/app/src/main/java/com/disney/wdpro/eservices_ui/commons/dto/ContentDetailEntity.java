package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JB\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "title", "", "state", ResortConfigurationModel.MB_DESC_KEY, "resortCardId", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getState", "setState", "getDescription", "setDescription", "getResortCardId", "()J", "setResortCardId", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;", "equals", "", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContentDetailEntity {

    @NotNull
    private String description;

    @Nullable
    private final Long id;
    private long resortCardId;

    @NotNull
    private String state;

    @NotNull
    private String title;

    public ContentDetailEntity(@Nullable Long l, @NotNull String str, @NotNull String str2, @NotNull String str3, long j) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "state");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        this.id = l;
        this.title = str;
        this.state = str2;
        this.description = str3;
        this.resortCardId = j;
    }

    public static /* synthetic */ ContentDetailEntity copy$default(ContentDetailEntity contentDetailEntity, Long l, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            l = contentDetailEntity.id;
        }
        if ((i & 2) != 0) {
            str = contentDetailEntity.title;
        }
        if ((i & 4) != 0) {
            str2 = contentDetailEntity.state;
        }
        if ((i & 8) != 0) {
            str3 = contentDetailEntity.description;
        }
        if ((i & 16) != 0) {
            j = contentDetailEntity.resortCardId;
        }
        long j2 = j;
        return contentDetailEntity.copy(l, str, str2, str3, j2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getResortCardId() {
        return this.resortCardId;
    }

    @NotNull
    public final ContentDetailEntity copy(@Nullable Long id, @NotNull String title, @NotNull String state, @NotNull String description, long resortCardId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        return new ContentDetailEntity(id, title, state, description, resortCardId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentDetailEntity)) {
            return false;
        }
        ContentDetailEntity contentDetailEntity = (ContentDetailEntity) other;
        return Intrinsics.areEqual(this.id, contentDetailEntity.id) && Intrinsics.areEqual(this.title, contentDetailEntity.title) && Intrinsics.areEqual(this.state, contentDetailEntity.state) && Intrinsics.areEqual(this.description, contentDetailEntity.description) && this.resortCardId == contentDetailEntity.resortCardId;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    public final long getResortCardId() {
        return this.resortCardId;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Long l = this.id;
        return ((((((((l == null ? 0 : l.hashCode()) * 31) + this.title.hashCode()) * 31) + this.state.hashCode()) * 31) + this.description.hashCode()) * 31) + Long.hashCode(this.resortCardId);
    }

    public final void setDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setResortCardId(long j) {
        this.resortCardId = j;
    }

    public final void setState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "ContentDetailEntity(id=" + this.id + ", title=" + this.title + ", state=" + this.state + ", description=" + this.description + ", resortCardId=" + this.resortCardId + ")";
    }

    public /* synthetic */ ContentDetailEntity(Long l, String str, String str2, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, str, str2, str3, j);
    }
}
