package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.m;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ContentCardsDataStoreProvider$Companion f15212d = new ContentCardsDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15213e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15216c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15214a = str;
        this.f15215b = str2;
        this.f15216c = za.l.a(new Ka.a() { // from class: b3.N1
            public final Object invoke() {
                return m.a(context, this);
            }
        });
    }

    public static final String a(Context context, m mVar) {
        return StringUtils.getCacheFileSuffix(context, mVar.f15214a, mVar.f15215b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        Context context = getContext();
        String str = "com.appboy.storage.content_cards_storage_provider.cards" + ((String) this.f15216c.getValue());
        ContentCardsDataStoreProvider$Companion contentCardsDataStoreProvider$Companion = f15212d;
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{new p118y0.a(context, str, null, null, new k(contentCardsDataStoreProvider$Companion), 12, null), new p118y0.a(getContext(), "com.braze.storage.content_cards_storage_provider.metadata" + ((String) this.f15216c.getValue()), null, null, new l(contentCardsDataStoreProvider$Companion), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15213e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.contentcards." + ((String) this.f15216c.getValue());
    }
}
