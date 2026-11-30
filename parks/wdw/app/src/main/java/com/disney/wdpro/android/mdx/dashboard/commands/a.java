package com.disney.wdpro.android.mdx.dashboard.commands;

import com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.park.dashboard.sources.g0;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.p;
import java.io.IOException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes32.dex */
public interface a {
    g0 a();

    @Async
    Future<p<NonBookableItem>> b(String str);

    p<ResortItem> c() throws IOException;

    @Async
    Future<p<ResortItem>> d();
}
