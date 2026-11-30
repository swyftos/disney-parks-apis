package hp;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.FeaturedHappeningItem;
import com.disney.wdpro.facility.model.FeaturedHappeningModule;
import com.fasterxml.jackson.databind.module.SimpleModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lhp/x0;", "Lkp/h;", "Lcom/disney/wdpro/facility/model/FeaturedHappeningModule;", "Ljs/m;", "facilityRepository", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Ljs/m;Landroid/content/Context;)V", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "module", "", "a", "(Lcom/fasterxml/jackson/databind/module/SimpleModule;)V", "Ljs/m;", "Landroid/content/Context;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class x0 extends kp.h<FeaturedHappeningModule> {
    private final Context context;
    private final js.m facilityRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(js.m mVar, Context context) {
        super(FeaturedHappeningModule.class);
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.facilityRepository = mVar;
        this.context = context;
    }

    @Override // kp.h
    public void a(SimpleModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        module.addDeserializer(FeaturedHappeningItem.class, new w0(this.facilityRepository, this.context));
    }
}
