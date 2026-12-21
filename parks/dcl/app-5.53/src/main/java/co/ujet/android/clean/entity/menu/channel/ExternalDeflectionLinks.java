package co.ujet.android.clean.entity.menu.channel;

import androidx.annotation.Keep;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.commons.libs.uson.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/ExternalDeflectionLinks;", "Ljava/io/Serializable;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "", "Lco/ujet/android/commons/domain/ExternalDeflectionLink;", "links", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "h", "()Ljava/util/List;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ExternalDeflectionLinks extends Channel implements Serializable {

    @SerializedName("links")
    private final List<ExternalDeflectionLink> links;

    /* JADX WARN: Illegal instructions before constructor call */
    @Keep
    public ExternalDeflectionLinks() {
        List list = null;
        this(list, 1, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExternalDeflectionLinks) && Intrinsics.areEqual(this.links, ((ExternalDeflectionLinks) obj).links);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getLinks() {
        return this.links;
    }

    public final List h() {
        return this.links;
    }

    public final int hashCode() {
        List<ExternalDeflectionLink> list = this.links;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return "ExternalDeflectionLinks(links=" + this.links + ")";
    }

    @Keep
    public ExternalDeflectionLinks(List<ExternalDeflectionLink> list) {
        this.links = list;
    }

    public /* synthetic */ ExternalDeflectionLinks(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}
