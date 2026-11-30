package com.disney.wdpro.ma.services.di;

import com.google.ar.core.ImageMetadata;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "", "getMAHeaderMap", "", "", "ma-services_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface MAHeaderProvider {
    Map<String, String> getMAHeaderMap();
}
