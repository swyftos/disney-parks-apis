package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider;
import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCTAComposite;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "", "ctaProviders", "<init>", "([Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "[Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCTAComposite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCTAComposite.kt\ncom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCTAComposite\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,23:1\n13805#2,2:24\n*S KotlinDebug\n*F\n+ 1 ResortCTAComposite.kt\ncom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCTAComposite\n*L\n17#1:24,2\n*E\n"})
public final class ResortCTAComposite implements ResortCTAProvider {

    @NotNull
    private final ResortCTAProvider[] ctaProviders;

    public ResortCTAComposite(@NotNull ResortCTAProvider... resortCTAProviderArr) {
        Intrinsics.checkNotNullParameter(resortCTAProviderArr, "ctaProviders");
        this.ctaProviders = resortCTAProviderArr;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        ArrayList arrayList = new ArrayList();
        for (ResortCTAProvider resortCTAProvider : this.ctaProviders) {
            arrayList.addAll(resortCTAProvider.getCTAs(resortReservationModel));
        }
        return arrayList;
    }
}
