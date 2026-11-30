package com.disney.wdpro.ma.orion.hub;

import androidx.fragment.app.Fragment;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "", "createFragment", "Landroidx/fragment/app/Fragment;", "getType", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface OrionHubTabSource {
    Fragment createFragment();

    OrionHubTabType getType();
}
