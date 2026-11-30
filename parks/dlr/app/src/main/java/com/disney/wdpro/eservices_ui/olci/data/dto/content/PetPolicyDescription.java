package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDescription;", "", "id", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/KeyType;", "sections", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;", "deeplinks", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/DeepLink;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/KeyType;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;Ljava/util/List;)V", "getId", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/KeyType;", "getSections", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;", "getDeeplinks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PetPolicyDescription {
    public static final int $stable = 8;

    @NotNull
    private final List<DeepLink> deeplinks;

    @NotNull
    private final KeyType id;

    @NotNull
    private final Section sections;

    public PetPolicyDescription() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PetPolicyDescription copy$default(PetPolicyDescription petPolicyDescription, KeyType keyType, Section section, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            keyType = petPolicyDescription.getId();
        }
        if ((i & 2) != 0) {
            section = petPolicyDescription.getSections();
        }
        if ((i & 4) != 0) {
            list = petPolicyDescription.getDeeplinks();
        }
        return petPolicyDescription.copy(keyType, section, list);
    }

    @NotNull
    public final KeyType component1() {
        return getId();
    }

    @NotNull
    public final Section component2() {
        return getSections();
    }

    @NotNull
    public final List<DeepLink> component3() {
        return getDeeplinks();
    }

    @NotNull
    public final PetPolicyDescription copy(@NotNull KeyType id, @NotNull Section sections, @NotNull List<DeepLink> deeplinks) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(deeplinks, "deeplinks");
        return new PetPolicyDescription(id, sections, deeplinks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetPolicyDescription)) {
            return false;
        }
        PetPolicyDescription petPolicyDescription = (PetPolicyDescription) other;
        return getId() == petPolicyDescription.getId() && Intrinsics.areEqual(getSections(), petPolicyDescription.getSections()) && Intrinsics.areEqual(getDeeplinks(), petPolicyDescription.getDeeplinks());
    }

    @NotNull
    public List<DeepLink> getDeeplinks() {
        return this.deeplinks;
    }

    @NotNull
    public KeyType getId() {
        return this.id;
    }

    @NotNull
    public Section getSections() {
        return this.sections;
    }

    public int hashCode() {
        return (((getId().hashCode() * 31) + getSections().hashCode()) * 31) + getDeeplinks().hashCode();
    }

    @NotNull
    public String toString() {
        return "PetPolicyDescription(id=" + getId() + ", sections=" + getSections() + ", deeplinks=" + getDeeplinks() + ")";
    }

    public PetPolicyDescription(@NotNull KeyType keyType, @NotNull Section section, @NotNull List<DeepLink> list) {
        Intrinsics.checkNotNullParameter(keyType, "id");
        Intrinsics.checkNotNullParameter(section, "sections");
        Intrinsics.checkNotNullParameter(list, "deeplinks");
        this.id = keyType;
        this.sections = section;
        this.deeplinks = list;
    }

    public /* synthetic */ PetPolicyDescription(KeyType keyType, Section section, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? KeyType.DEFAULT : keyType, (i & 2) != 0 ? new Section(null, null, null, null, null, 0.0d, 0.0d, null, null, null, null, null, null, null, 16383, null) : section, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
