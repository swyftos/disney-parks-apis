package vh0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: vh0.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, d2 = {"Lvh0/e;", "", "Lvh0/c;", "carousel", "", "Lvh0/h;", "carouselItems", "Lvh0/a;", "attachments", "<init>", "(Lvh0/c;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lvh0/c;", "getCarousel", "()Lvh0/c;", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCarouselWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final c carousel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseItemWithInteractionsWithRelated> carouselItems;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseAttachment> attachments;

    public DatabaseCarouselWithRelated(@NotNull c cVar, @NotNull List<DatabaseItemWithInteractionsWithRelated> list, @NotNull List<DatabaseAttachment> list2) {
        Intrinsics.checkNotNullParameter(cVar, "carousel");
        Intrinsics.checkNotNullParameter(list, "carouselItems");
        Intrinsics.checkNotNullParameter(list2, "attachments");
        this.carousel = cVar;
        this.carouselItems = list;
        this.attachments = list2;
    }

    @NotNull
    public final List<DatabaseAttachment> a() {
        return this.attachments;
    }

    @NotNull
    public final List<DatabaseItemWithInteractionsWithRelated> b() {
        return this.carouselItems;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCarouselWithRelated)) {
            return false;
        }
        DatabaseCarouselWithRelated databaseCarouselWithRelated = (DatabaseCarouselWithRelated) other;
        return Intrinsics.areEqual(this.carousel, databaseCarouselWithRelated.carousel) && Intrinsics.areEqual(this.carouselItems, databaseCarouselWithRelated.carouselItems) && Intrinsics.areEqual(this.attachments, databaseCarouselWithRelated.attachments);
    }

    public int hashCode() {
        return (((this.carousel.hashCode() * 31) + this.carouselItems.hashCode()) * 31) + this.attachments.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseCarouselWithRelated(carousel=" + this.carousel + ", carouselItems=" + this.carouselItems + ", attachments=" + this.attachments + ")";
    }
}
