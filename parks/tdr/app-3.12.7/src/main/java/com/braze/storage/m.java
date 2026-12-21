package com.braze.storage;

import android.content.Context;
import com.braze.storage.m;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ContentCardsDataStoreProvider$Companion f24690d = new ContentCardsDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f24691e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24694c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(final Context context, String str, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24692a = str;
        this.f24693b = apiKey;
        this.f24694c = p337za.l.a(new Ka.a() { // from class: a3.N1
            @Override // Ka.a
            public final Object invoke() {
                return m.a(context, this);
            }
        });
    }

    public static final String a(Context context, m mVar) {
        return StringUtils.getCacheFileSuffix(context, mVar.f24692a, mVar.f24693b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        Context context = getContext();
        String str = "com.appboy.storage.content_cards_storage_provider.cards" + ((String) this.f24694c.getValue());
        ContentCardsDataStoreProvider$Companion contentCardsDataStoreProvider$Companion = f24690d;
        return createOrGetDataStore(C4423q.n(new p301x0.a(context, str, null, null, new k(contentCardsDataStoreProvider$Companion), 12, null), new p301x0.a(getContext(), "com.braze.storage.content_cards_storage_provider.metadata" + ((String) this.f24694c.getValue()), null, null, new l(contentCardsDataStoreProvider$Companion), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24691e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.contentcards." + ((String) this.f24694c.getValue());
    }
}
