package com.disney.wdpro.park.linking;

import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001c\b\u0007\u0012\u0011\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/linking/d0;", "Lcom/disney/wdpro/park/linking/o;", "", "Lcom/disney/wdpro/park/linking/z;", "Lkotlin/jvm/JvmSuppressWildcards;", "tabs", "<init>", "(Ljava/util/Set;)V", "Ly70/c;", com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY, "", "", "data", "Landroidx/fragment/app/Fragment;", "a", "(Ly70/c;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "", "getSources", "()Ljava/util/List;", "mTabs", "Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkLinkingHubFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkLinkingHubFactory.kt\ncom/disney/wdpro/park/linking/ParkLinkingHubFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class d0 implements o {
    public static final int $stable = 8;

    @NotNull
    private final List<z> mTabs;

    @Inject
    public d0(@NotNull Set<z> set) {
        Intrinsics.checkNotNullParameter(set, "tabs");
        this.mTabs = CollectionsKt.toList(set);
    }

    @Override // com.disney.wdpro.park.linking.o
    @Nullable
    public Fragment a(@NotNull y70.c type, @Nullable Map<String, String> data) {
        Object next;
        Intrinsics.checkNotNullParameter(type, com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY);
        Iterator<T> it = this.mTabs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((z) next).getType() != type);
        z zVar = (z) next;
        if (zVar != null) {
            return zVar.a(data);
        }
        return null;
    }

    @Override // com.disney.wdpro.park.linking.o
    @NotNull
    public List<z> getSources() {
        return this.mTabs;
    }
}
