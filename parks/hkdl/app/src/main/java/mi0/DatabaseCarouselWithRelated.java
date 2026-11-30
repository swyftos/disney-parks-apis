package mi0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mi0.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, d2 = {"Lmi0/e;", "", "Lmi0/c;", "carousel", "", "Lmi0/h;", "carouselItems", "Lmi0/a;", "attachments", "<init>", "(Lmi0/c;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lmi0/c;", "getCarousel", "()Lmi0/c;", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCarouselWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final c carousel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List<DatabaseItemWithInteractionsWithRelated> carouselItems;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final List<DatabaseAttachment> attachments;

    public DatabaseCarouselWithRelated(c cVar, List<DatabaseItemWithInteractionsWithRelated> list, List<DatabaseAttachment> list2) {
        Intrinsics.checkNotNullParameter(cVar, "carousel");
        Intrinsics.checkNotNullParameter(list, "carouselItems");
        Intrinsics.checkNotNullParameter(list2, "attachments");
        this.carousel = cVar;
        this.carouselItems = list;
        this.attachments = list2;
    }

    public final List<DatabaseAttachment> a() {
        return this.attachments;
    }

    public final List<DatabaseItemWithInteractionsWithRelated> b() {
        return this.carouselItems;
    }

    public boolean equals(Object other) {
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

    public String toString() {
        return "DatabaseCarouselWithRelated(carousel=" + this.carousel + ", carouselItems=" + this.carouselItems + ", attachments=" + this.attachments + ")";
    }
}
