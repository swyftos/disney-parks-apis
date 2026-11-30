package com.disney.wdpro.ma.orion.hub;

import androidx.fragment.app.Fragment;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getType", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "getSources", "", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface OrionHubFactory {
    Fragment createFragment(int position);

    List<OrionHubTabSource> getSources();

    OrionHubTabType getType(int position);
}
