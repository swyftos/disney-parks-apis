package com.disney.wdpro.dash.dao;

import android.content.Context;
import com.disney.wdpro.facility.model.FeaturedHappeningItem;
import com.disney.wdpro.facility.model.FeaturedHappeningModule;
import com.fasterxml.jackson.databind.module.SimpleModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dash/dao/u0;", "Lcom/disney/wdpro/dash/util/h;", "Lcom/disney/wdpro/facility/model/FeaturedHappeningModule;", "Lyn/l;", "facilityRepository", "Landroid/content/Context;", "context", "<init>", "(Lyn/l;Landroid/content/Context;)V", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "module", "", "a", "(Lcom/fasterxml/jackson/databind/module/SimpleModule;)V", "Lyn/l;", "Landroid/content/Context;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class u0 extends com.disney.wdpro.dash.util.h<FeaturedHappeningModule> {

    @NotNull
    private final Context context;

    @NotNull
    private final yn.l facilityRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(@NotNull yn.l lVar, @NotNull Context context) {
        super(FeaturedHappeningModule.class);
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.facilityRepository = lVar;
        this.context = context;
    }

    @Override // com.disney.wdpro.dash.util.h
    public void a(@NotNull SimpleModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        module.addDeserializer(FeaturedHappeningItem.class, new t0(this.facilityRepository, this.context));
    }
}
