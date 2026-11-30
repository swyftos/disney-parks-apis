package co.ujet.android.clean.entity.menu.channel;

import androidx.annotation.Keep;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.xhtmlim.XHTMLText;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/ExternalDeflectionLinks;", "Ljava/io/Serializable;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "", "Lco/ujet/android/commons/domain/ExternalDeflectionLink;", OTUXParamsKeys.OT_UX_LINKS, "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", XHTMLText.H, "()Ljava/util/List;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ExternalDeflectionLinks extends Channel implements Serializable {

    @SerializedName(OTUXParamsKeys.OT_UX_LINKS)
    private final List<ExternalDeflectionLink> links;

    /* JADX WARN: Multi-variable type inference failed */
    @Keep
    public ExternalDeflectionLinks() {
        this(null, 1, 0 == true ? 1 : 0);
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
