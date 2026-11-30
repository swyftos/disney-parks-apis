package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J)\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JO\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR1\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Description;", "", "id", "", "sections", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "deeplinks", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/DeepLink;", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getSections", "()Ljava/util/HashMap;", "getDeeplinks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Description {
    public static final int $stable = 8;

    @Nullable
    private final List<DeepLink> deeplinks;

    @NotNull
    private final String id;

    @Nullable
    private final HashMap<String, Object> sections;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Description(@NotNull String str) {
        this(str, null, null, 6, null);
        Intrinsics.checkNotNullParameter(str, "id");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Description copy$default(Description description, String str, HashMap map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = description.id;
        }
        if ((i & 2) != 0) {
            map = description.sections;
        }
        if ((i & 4) != 0) {
            list = description.deeplinks;
        }
        return description.copy(str, map, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final HashMap<String, Object> component2() {
        return this.sections;
    }

    @Nullable
    public final List<DeepLink> component3() {
        return this.deeplinks;
    }

    @NotNull
    public final Description copy(@NotNull String id, @Nullable HashMap<String, Object> sections, @Nullable List<DeepLink> deeplinks) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Description(id, sections, deeplinks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Description)) {
            return false;
        }
        Description description = (Description) other;
        return Intrinsics.areEqual(this.id, description.id) && Intrinsics.areEqual(this.sections, description.sections) && Intrinsics.areEqual(this.deeplinks, description.deeplinks);
    }

    @Nullable
    public final List<DeepLink> getDeeplinks() {
        return this.deeplinks;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final HashMap<String, Object> getSections() {
        return this.sections;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        HashMap<String, Object> map = this.sections;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<DeepLink> list = this.deeplinks;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Description(id=" + this.id + ", sections=" + this.sections + ", deeplinks=" + this.deeplinks + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Description(@NotNull String str, @Nullable HashMap<String, Object> map) {
        this(str, map, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "id");
    }

    @JvmOverloads
    public Description(@NotNull String str, @Nullable HashMap<String, Object> map, @Nullable List<DeepLink> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.sections = map;
        this.deeplinks = list;
    }

    public /* synthetic */ Description(String str, HashMap map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : list);
    }
}
