package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JY\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AllowedFileTypes;", "", "image", "", "", "video", "audio", "text", "other", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getImage", "()Ljava/util/List;", "getVideo", "getAudio", "getText", "getOther", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AllowedFileTypes {

    @NotNull
    private final List<String> audio;

    @NotNull
    private final List<String> image;

    @NotNull
    private final List<String> other;

    @NotNull
    private final List<String> text;

    @NotNull
    private final List<String> video;

    public AllowedFileTypes() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AllowedFileTypes copy$default(AllowedFileTypes allowedFileTypes, List list, List list2, List list3, List list4, List list5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = allowedFileTypes.image;
        }
        if ((i & 2) != 0) {
            list2 = allowedFileTypes.video;
        }
        if ((i & 4) != 0) {
            list3 = allowedFileTypes.audio;
        }
        if ((i & 8) != 0) {
            list4 = allowedFileTypes.text;
        }
        if ((i & 16) != 0) {
            list5 = allowedFileTypes.other;
        }
        List list6 = list5;
        List list7 = list3;
        return allowedFileTypes.copy(list, list2, list7, list4, list6);
    }

    @NotNull
    public final List<String> component1() {
        return this.image;
    }

    @NotNull
    public final List<String> component2() {
        return this.video;
    }

    @NotNull
    public final List<String> component3() {
        return this.audio;
    }

    @NotNull
    public final List<String> component4() {
        return this.text;
    }

    @NotNull
    public final List<String> component5() {
        return this.other;
    }

    @NotNull
    public final AllowedFileTypes copy(@NotNull List<String> image, @NotNull List<String> video, @NotNull List<String> audio, @NotNull List<String> text, @NotNull List<String> other) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(other, "other");
        return new AllowedFileTypes(image, video, audio, text, other);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllowedFileTypes)) {
            return false;
        }
        AllowedFileTypes allowedFileTypes = (AllowedFileTypes) other;
        return Intrinsics.areEqual(this.image, allowedFileTypes.image) && Intrinsics.areEqual(this.video, allowedFileTypes.video) && Intrinsics.areEqual(this.audio, allowedFileTypes.audio) && Intrinsics.areEqual(this.text, allowedFileTypes.text) && Intrinsics.areEqual(this.other, allowedFileTypes.other);
    }

    @NotNull
    public final List<String> getAudio() {
        return this.audio;
    }

    @NotNull
    public final List<String> getImage() {
        return this.image;
    }

    @NotNull
    public final List<String> getOther() {
        return this.other;
    }

    @NotNull
    public final List<String> getText() {
        return this.text;
    }

    @NotNull
    public final List<String> getVideo() {
        return this.video;
    }

    public int hashCode() {
        return (((((((this.image.hashCode() * 31) + this.video.hashCode()) * 31) + this.audio.hashCode()) * 31) + this.text.hashCode()) * 31) + this.other.hashCode();
    }

    @NotNull
    public String toString() {
        return "AllowedFileTypes(image=" + this.image + ", video=" + this.video + ", audio=" + this.audio + ", text=" + this.text + ", other=" + this.other + ")";
    }

    public AllowedFileTypes(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, @NotNull List<String> list5) {
        Intrinsics.checkNotNullParameter(list, "image");
        Intrinsics.checkNotNullParameter(list2, "video");
        Intrinsics.checkNotNullParameter(list3, "audio");
        Intrinsics.checkNotNullParameter(list4, "text");
        Intrinsics.checkNotNullParameter(list5, "other");
        this.image = list;
        this.video = list2;
        this.audio = list3;
        this.text = list4;
        this.other = list5;
    }

    public /* synthetic */ AllowedFileTypes(List list, List list2, List list3, List list4, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.listOf(new String[]{"jpeg", "jpg", "tiff", "bmp", "gif", "png"}) : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? CollectionsKt.listOf(new String[]{"txt", "csv"}) : list4, (i & 16) != 0 ? CollectionsKt.listOf(new String[]{"pdf", "xml", "doc", "xls", "docx", "xlsx"}) : list5);
    }
}
