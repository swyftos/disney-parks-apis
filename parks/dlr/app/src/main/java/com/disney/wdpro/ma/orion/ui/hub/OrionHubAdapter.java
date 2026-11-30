package com.disney.wdpro.ma.orion.ui.hub;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.ma.orion.hub.OrionHubFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubAdapter;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/r;", "fragmentActivity", "Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "fragmentFactory", "<init>", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "Ljava/lang/Class;", "getClazzAtPosition", "(I)Ljava/lang/Class;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "", "positionToClazzMap", "Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHubAdapter extends androidx.viewpager2.adapter.a {
    public static final int $stable = 8;

    @NotNull
    private final OrionHubFactory fragmentFactory;

    @NotNull
    private final Map<Integer, Class<?>> positionToClazzMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionHubAdapter(@NotNull r rVar, @NotNull OrionHubFactory orionHubFactory) {
        super(rVar);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
        Intrinsics.checkNotNullParameter(orionHubFactory, "fragmentFactory");
        this.fragmentFactory = orionHubFactory;
        this.positionToClazzMap = new LinkedHashMap();
    }

    @NotNull
    public Fragment createFragment(int position) {
        Fragment fragmentCreateFragment = this.fragmentFactory.createFragment(position);
        this.positionToClazzMap.put(Integer.valueOf(position), fragmentCreateFragment.getClass());
        return fragmentCreateFragment;
    }

    @Nullable
    public final Class<?> getClazzAtPosition(int position) {
        return this.positionToClazzMap.get(Integer.valueOf(position));
    }

    public int getItemCount() {
        return this.fragmentFactory.getSources().size();
    }
}
