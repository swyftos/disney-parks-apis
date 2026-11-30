package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "", "sections", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;", ResortConfigurationModel.MB_DESC_KEY, "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDescription;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;Ljava/util/List;)V", "getSections", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;", "getDescription", "()Ljava/util/List;", "getByType", "key", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/KeyType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStaticContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStaticContent.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n1#2:257\n*E\n"})
public /* data */ class PetPolicySection {
    public static final int $stable = 8;

    @NotNull
    private final List<PetPolicyDescription> description;

    @NotNull
    private final Section sections;

    /* JADX WARN: Multi-variable type inference failed */
    public PetPolicySection() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PetPolicySection copy$default(PetPolicySection petPolicySection, Section section, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            section = petPolicySection.getSections();
        }
        if ((i & 2) != 0) {
            list = petPolicySection.getDescription();
        }
        return petPolicySection.copy(section, list);
    }

    @NotNull
    public final Section component1() {
        return getSections();
    }

    @NotNull
    public final List<PetPolicyDescription> component2() {
        return getDescription();
    }

    @NotNull
    public final PetPolicySection copy(@NotNull Section sections, @NotNull List<? extends PetPolicyDescription> description) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        return new PetPolicySection(sections, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetPolicySection)) {
            return false;
        }
        PetPolicySection petPolicySection = (PetPolicySection) other;
        return Intrinsics.areEqual(getSections(), petPolicySection.getSections()) && Intrinsics.areEqual(getDescription(), petPolicySection.getDescription());
    }

    @Nullable
    public PetPolicyDescription getByType(@NotNull KeyType key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = getDescription().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((PetPolicyDescription) next).getId() == key) {
                return (PetPolicyDescription) next;
            }
        }
        next = null;
        return (PetPolicyDescription) next;
    }

    @NotNull
    public List<PetPolicyDescription> getDescription() {
        return this.description;
    }

    @NotNull
    public Section getSections() {
        return this.sections;
    }

    public int hashCode() {
        return (getSections().hashCode() * 31) + getDescription().hashCode();
    }

    @NotNull
    public String toString() {
        return "PetPolicySection(sections=" + getSections() + ", description=" + getDescription() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PetPolicySection(@NotNull Section section, @NotNull List<? extends PetPolicyDescription> list) {
        Intrinsics.checkNotNullParameter(section, "sections");
        Intrinsics.checkNotNullParameter(list, ResortConfigurationModel.MB_DESC_KEY);
        this.sections = section;
        this.description = list;
    }

    public /* synthetic */ PetPolicySection(Section section, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Section(null, null, null, null, null, 0.0d, 0.0d, null, null, null, null, null, null, null, 16383, null) : section, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
