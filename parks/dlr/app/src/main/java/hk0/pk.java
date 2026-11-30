package hk0;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pk {
    public final ki a;

    public pk() {
        nh graphene = nh.a;
        Intrinsics.checkNotNullParameter(graphene, "graphene");
        this.a = graphene;
    }

    public final void a(String shortValue, gc event) throws qi {
        Intrinsics.checkNotNullParameter(shortValue, "useCase");
        Intrinsics.checkNotNullParameter(event, "event");
        ki kiVar = this.a;
        t4 t4Var = t4.MEDIA_MUXER;
        t4Var.getClass();
        Intrinsics.checkNotNullParameter("use_case", "shortKey");
        Intrinsics.checkNotNullParameter(shortValue, "shortValue");
        oj metric = new oj(t4Var, new ArrayList(12)).a("use_case", shortValue).a("event", event.name());
        ((nh) kiVar).getClass();
        Intrinsics.checkNotNullParameter(metric, "metric");
    }

    public final void b(String shortValue, gc event) throws qi {
        Intrinsics.checkNotNullParameter(shortValue, "useCase");
        Intrinsics.checkNotNullParameter(event, "event");
        ki kiVar = this.a;
        t4 t4Var = t4.MEDIA_MUXER;
        t4Var.getClass();
        Intrinsics.checkNotNullParameter("use_case", "shortKey");
        Intrinsics.checkNotNullParameter(shortValue, "shortValue");
        oj metric = new oj(t4Var, new ArrayList(12)).a("use_case", shortValue).a("event", event.name());
        ((nh) kiVar).getClass();
        Intrinsics.checkNotNullParameter(metric, "metric");
    }
}
