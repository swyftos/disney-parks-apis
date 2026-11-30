package apptentive.com.android.feedback.textmodal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/textmodal/RichContent;", "", "url", "", "layout", "Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "alternateText", "scale", "", "(Ljava/lang/String;Lapptentive/com/android/feedback/textmodal/LayoutOptions;Ljava/lang/String;I)V", "getAlternateText", "()Ljava/lang/String;", "getLayout", "()Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "getScale", "()I", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RichContent {

    @NotNull
    private final String alternateText;

    @NotNull
    private final LayoutOptions layout;
    private final int scale;

    @NotNull
    private final String url;

    public RichContent() {
        this(null, null, null, 0, 15, null);
    }

    public static /* synthetic */ RichContent copy$default(RichContent richContent, String str, LayoutOptions layoutOptions, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = richContent.url;
        }
        if ((i2 & 2) != 0) {
            layoutOptions = richContent.layout;
        }
        if ((i2 & 4) != 0) {
            str2 = richContent.alternateText;
        }
        if ((i2 & 8) != 0) {
            i = richContent.scale;
        }
        return richContent.copy(str, layoutOptions, str2, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LayoutOptions getLayout() {
        return this.layout;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlternateText() {
        return this.alternateText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getScale() {
        return this.scale;
    }

    @NotNull
    public final RichContent copy(@NotNull String url, @NotNull LayoutOptions layout, @NotNull String alternateText, int scale) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(alternateText, "alternateText");
        return new RichContent(url, layout, alternateText, scale);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RichContent)) {
            return false;
        }
        RichContent richContent = (RichContent) other;
        return Intrinsics.areEqual(this.url, richContent.url) && this.layout == richContent.layout && Intrinsics.areEqual(this.alternateText, richContent.alternateText) && this.scale == richContent.scale;
    }

    @NotNull
    public final String getAlternateText() {
        return this.alternateText;
    }

    @NotNull
    public final LayoutOptions getLayout() {
        return this.layout;
    }

    public final int getScale() {
        return this.scale;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.layout.hashCode()) * 31) + this.alternateText.hashCode()) * 31) + Integer.hashCode(this.scale);
    }

    @NotNull
    public String toString() {
        return "RichContent(url=" + this.url + ", layout=" + this.layout + ", alternateText=" + this.alternateText + ", scale=" + this.scale + ')';
    }

    public RichContent(@NotNull String str, @NotNull LayoutOptions layoutOptions, @NotNull String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(layoutOptions, "layout");
        Intrinsics.checkNotNullParameter(str2, "alternateText");
        this.url = str;
        this.layout = layoutOptions;
        this.alternateText = str2;
        this.scale = i;
    }

    public /* synthetic */ RichContent(String str, LayoutOptions layoutOptions, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? LayoutOptions.FULL_WIDTH : layoutOptions, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 3 : i);
    }
}
