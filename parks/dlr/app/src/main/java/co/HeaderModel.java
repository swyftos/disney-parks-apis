package co;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.f, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lco/f;", "", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "subTitle", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "headerImage", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/Text;", "c", "()Lcom/disney/wdpro/support/dashboard/Text;", "b", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "a", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HeaderModel {

    @Nullable
    private final ImageDefinition headerImage;

    @Nullable
    private final Text subTitle;

    @Nullable
    private final Text title;

    public HeaderModel() {
        this(null, null, null, 7, null);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImageDefinition getHeaderImage() {
        return this.headerImage;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Text getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderModel)) {
            return false;
        }
        HeaderModel headerModel = (HeaderModel) other;
        return Intrinsics.areEqual(this.title, headerModel.title) && Intrinsics.areEqual(this.subTitle, headerModel.subTitle) && Intrinsics.areEqual(this.headerImage, headerModel.headerImage);
    }

    public int hashCode() {
        Text text = this.title;
        int iHashCode = (text == null ? 0 : text.hashCode()) * 31;
        Text text2 = this.subTitle;
        int iHashCode2 = (iHashCode + (text2 == null ? 0 : text2.hashCode())) * 31;
        ImageDefinition imageDefinition = this.headerImage;
        return iHashCode2 + (imageDefinition != null ? imageDefinition.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HeaderModel(title=" + this.title + ", subTitle=" + this.subTitle + ", headerImage=" + this.headerImage + ")";
    }

    public HeaderModel(@Nullable Text text, @Nullable Text text2, @Nullable ImageDefinition imageDefinition) {
        this.title = text;
        this.subTitle = text2;
        this.headerImage = imageDefinition;
    }

    public /* synthetic */ HeaderModel(Text text, Text text2, ImageDefinition imageDefinition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : text, (i & 2) != 0 ? null : text2, (i & 4) != 0 ? null : imageDefinition);
    }
}
