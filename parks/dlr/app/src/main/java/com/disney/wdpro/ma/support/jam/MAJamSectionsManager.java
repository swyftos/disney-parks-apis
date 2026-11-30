package com.disney.wdpro.ma.support.jam;

import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0010B-\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\nJ\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005J\u0006\u0010\u000e\u001a\u00020\fJ\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "GuestModelType", "", "conflictSections", "", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "allSetSection", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "getSectionsToDisplay", "", "removeConflictSection", "", "jamSection", "areAllConflictsResolved", "getAllSetSection", "Factory", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAJamSectionsManager<GuestModelType> {

    @Nullable
    private MAJamSection<? extends GuestModelType> allSetSection;

    @NotNull
    private final List<MAJamSection<GuestModelType>> conflictSections;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u0002*\u0004\b\u0003\u0010\u0003*\u0004\b\u0004\u0010\u00042\u00020\u0005B)\b\u0007\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0007¢\u0006\u0004\b\b\u0010\tJ?\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u000e\u001a\u00028\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00032\u0006\u0010\u0012\u001a\u00028\u0004¢\u0006\u0002\u0010\u0013R&\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;", "GuestModelType", "JamContentType", "ScreenConfigType", "ProductType", "", "mapper", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;)V", "createSectionsManager", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "guestModels", "", "maJamContent", "noConflictsVal", "Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", "screenConfig", "productType", "(Ljava/util/Set;Ljava/lang/Object;Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;Ljava/lang/Object;Ljava/lang/Object;)Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMAJamSectionsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAJamSectionsManager.kt\ncom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    public static final class Factory<GuestModelType, JamContentType, ScreenConfigType, ProductType> {

        @NotNull
        private final MAJamSectionMapper<GuestModelType, JamContentType, ScreenConfigType, ProductType> mapper;

        @Inject
        public Factory(@NotNull MAJamSectionMapper<GuestModelType, JamContentType, ScreenConfigType, ProductType> mAJamSectionMapper) {
            Intrinsics.checkNotNullParameter(mAJamSectionMapper, "mapper");
            this.mapper = mAJamSectionMapper;
        }

        @NotNull
        public final MAJamSectionsManager<GuestModelType> createSectionsManager(@NotNull Set<? extends GuestModelType> guestModels, JamContentType maJamContent, @NotNull MAJamConflictType noConflictsVal, ScreenConfigType screenConfig, ProductType productType) {
            Object next;
            Intrinsics.checkNotNullParameter(guestModels, "guestModels");
            Intrinsics.checkNotNullParameter(noConflictsVal, "noConflictsVal");
            List mutableList = CollectionsKt.toMutableList(this.mapper.map(guestModels, maJamContent, screenConfig, productType));
            Iterator it = mutableList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((MAJamSection) next).getConflictType(), noConflictsVal));
            MAJamSection mAJamSection = (MAJamSection) next;
            if (mAJamSection != null) {
                mutableList.remove(mAJamSection);
            }
            return new MAJamSectionsManager<>(mutableList, mAJamSection);
        }
    }

    public MAJamSectionsManager(@NotNull List<MAJamSection<GuestModelType>> list, @Nullable MAJamSection<? extends GuestModelType> mAJamSection) {
        Intrinsics.checkNotNullParameter(list, "conflictSections");
        this.conflictSections = list;
        this.allSetSection = mAJamSection;
    }

    public final boolean areAllConflictsResolved() {
        return this.conflictSections.isEmpty();
    }

    @Nullable
    public final MAJamSection<GuestModelType> getAllSetSection() {
        return this.allSetSection;
    }

    @NotNull
    public final List<MAJamSection<GuestModelType>> getSectionsToDisplay() {
        MAJamSection<? extends GuestModelType> mAJamSection = this.allSetSection;
        return mAJamSection != null ? CollectionsKt.plus(this.conflictSections, mAJamSection) : this.conflictSections;
    }

    public final boolean removeConflictSection(@NotNull MAJamSection<? extends GuestModelType> jamSection) {
        Intrinsics.checkNotNullParameter(jamSection, "jamSection");
        return this.conflictSections.remove(jamSection);
    }

    public /* synthetic */ MAJamSectionsManager(List list, MAJamSection mAJamSection, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : mAJamSection);
    }
}
