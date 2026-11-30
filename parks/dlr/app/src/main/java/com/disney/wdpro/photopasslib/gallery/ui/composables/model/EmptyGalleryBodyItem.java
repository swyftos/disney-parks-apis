package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryBodyItem;", "", "text", "", "accessibilityDescription", "links", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryLink;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getAccessibilityDescription", "getLinks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EmptyGalleryBodyItem {
    public static final int $stable = 8;

    @Nullable
    private final String accessibilityDescription;

    @NotNull
    private final List<EmptyGalleryLink> links;

    @NotNull
    private final String text;

    public EmptyGalleryBodyItem(@NotNull String str, @Nullable String str2, @NotNull List<EmptyGalleryLink> list) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(list, "links");
        this.text = str;
        this.accessibilityDescription = str2;
        this.links = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmptyGalleryBodyItem copy$default(EmptyGalleryBodyItem emptyGalleryBodyItem, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emptyGalleryBodyItem.text;
        }
        if ((i & 2) != 0) {
            str2 = emptyGalleryBodyItem.accessibilityDescription;
        }
        if ((i & 4) != 0) {
            list = emptyGalleryBodyItem.links;
        }
        return emptyGalleryBodyItem.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    @NotNull
    public final List<EmptyGalleryLink> component3() {
        return this.links;
    }

    @NotNull
    public final EmptyGalleryBodyItem copy(@NotNull String text, @Nullable String accessibilityDescription, @NotNull List<EmptyGalleryLink> links) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(links, "links");
        return new EmptyGalleryBodyItem(text, accessibilityDescription, links);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyGalleryBodyItem)) {
            return false;
        }
        EmptyGalleryBodyItem emptyGalleryBodyItem = (EmptyGalleryBodyItem) other;
        return Intrinsics.areEqual(this.text, emptyGalleryBodyItem.text) && Intrinsics.areEqual(this.accessibilityDescription, emptyGalleryBodyItem.accessibilityDescription) && Intrinsics.areEqual(this.links, emptyGalleryBodyItem.links);
    }

    @Nullable
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    @NotNull
    public final List<EmptyGalleryLink> getLinks() {
        return this.links;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.accessibilityDescription;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.links.hashCode();
    }

    @NotNull
    public String toString() {
        return "EmptyGalleryBodyItem(text=" + this.text + ", accessibilityDescription=" + this.accessibilityDescription + ", links=" + this.links + ")";
    }
}
