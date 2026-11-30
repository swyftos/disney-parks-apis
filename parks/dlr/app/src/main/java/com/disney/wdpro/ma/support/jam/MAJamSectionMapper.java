package com.disney.wdpro.ma.support.jam;

import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u00042\u00020\u0005J?\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u000b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u00022\u0006\u0010\r\u001a\u00028\u0003H&¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;", "GuestModelType", "JAMContentType", "ScreenConfigType", "ProductType", "", "map", "", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "guests", "", "content", "screenConfig", "productType", "(Ljava/util/Set;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAJamSectionMapper<GuestModelType, JAMContentType, ScreenConfigType, ProductType> {
    @NotNull
    List<MAJamSection<GuestModelType>> map(@NotNull Set<? extends GuestModelType> guests, JAMContentType content, ScreenConfigType screenConfig, ProductType productType);
}
